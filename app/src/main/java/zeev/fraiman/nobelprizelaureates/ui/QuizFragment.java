package zeev.fraiman.nobelprizelaureates.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.ai.client.generativeai.GenerativeModel;
import com.google.ai.client.generativeai.java.GenerativeModelFutures;
import com.google.ai.client.generativeai.type.Content;
import com.google.ai.client.generativeai.type.GenerateContentResponse;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import zeev.fraiman.nobelprizelaureates.BuildConfig;
import zeev.fraiman.nobelprizelaureates.DBHelper;
import zeev.fraiman.nobelprizelaureates.R;
import zeev.fraiman.nobelprizelaureates.databinding.FragmentQuizBinding;
import zeev.fraiman.nobelprizelaureates.model.Laureate;

public class QuizFragment extends Fragment {

    private FragmentQuizBinding binding;
    private LaureateAdapter adapter;
    private DBHelper dbHelper;
    private Laureate targetLaureate;
    private GenerativeModelFutures model;
    private int hintsLeft = 4;
    
    private String currentCategory = "";
    private String currentYear = "";
    private String currentCountry = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentQuizBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        dbHelper = new DBHelper(requireContext());
        adapter = new LaureateAdapter();
        adapter.setOnItemClickListener(this::showDetailsDialog);
        binding.recyclerView.setAdapter(adapter);

        setupAi();
        startNewQuiz();

        binding.btnSend.setOnClickListener(v -> handleUserQuestion());
        binding.btnRestart.setOnClickListener(v -> startNewQuiz());
    }

    private void showDetailsDialog(Laureate laureate) {
        String[] options = {getString(R.string.open_web), getString(R.string.search_youtube)};
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle(laureate.getName())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        openWikipedia(laureate);
                    } else if (which == 1) {
                        searchYouTube(laureate);
                    }
                })
                .setNegativeButton(R.string.close, null);
        
        if (laureate.getName().equalsIgnoreCase(targetLaureate.getName())) {
            builder.setMessage("CONGRATULATIONS! You found the laureate!");
        } else {
            builder.setMessage("Try again! This is not the secret laureate.");
        }
        
        builder.show();
    }

    private void openWikipedia(Laureate laureate) {
        String url = laureate.getWikiUrl();
        if (url != null && !url.isEmpty()) {
            android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url));
            startActivity(intent);
        } else {
            Toast.makeText(getContext(), R.string.no_link, Toast.LENGTH_SHORT).show();
        }
    }

    private void searchYouTube(Laureate laureate) {
        String query = laureate.getName() + " Nobel Prize";
        android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_VIEW, 
                android.net.Uri.parse("https://www.youtube.com/results?search_query=" + query));
        startActivity(intent);
    }

    private void setupAi() {
        GenerativeModel gm = new GenerativeModel("gemini-3.5-flash", BuildConfig.GEMINI_API_KEY);
        model = GenerativeModelFutures.from(gm);
    }

    private void startNewQuiz() {
        currentCategory = "";
        currentYear = "";
        currentCountry = "";
        
        Cursor cursor = dbHelper.getRandomLaureate();
        if (cursor.moveToFirst()) {
            String id = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID));
            String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NAME));
            String gender = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GENDER));
            String birthDate = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_DATE));
            String country = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_COUNTRY));
            String wiki = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_WIKI_URL));
            targetLaureate = new Laureate(id, name, gender, birthDate, country, wiki, "");
        }
        cursor.close();

        hintsLeft = 4;
        updateHintCounter();
        displayFullList();
        
        binding.btnSend.setEnabled(true);
        binding.etQuestion.setEnabled(true);
        binding.btnRestart.setVisibility(View.GONE);
        binding.tvAiMessage.setText("I've picked a secret Nobel laureate. Ask me questions to find out who it is! (4 hints total)");
    }

    private void updateHintCounter() {
        binding.tvHintCounter.setText("Hints left: " + hintsLeft);
        if (hintsLeft <= 0) {
            binding.btnSend.setEnabled(false);
            binding.etQuestion.setEnabled(false);
            binding.btnRestart.setVisibility(View.VISIBLE);
        }
    }

    private void displayFullList() {
        Cursor cursor = dbHelper.getAllLaureatesCursor();
        updateAdapterFromCursor(cursor);
    }

    private void handleUserQuestion() {
        String question = binding.etQuestion.getText().toString().trim();
        if (question.isEmpty()) return;

        binding.progressBar.setVisibility(View.VISIBLE);
        binding.btnSend.setEnabled(false);

        Content content = new Content.Builder()
                .addText("You are a host of a Nobel Prize Quiz. The target laureate is: " + 
                        targetLaureate.getName() + ", Category: " + (targetLaureate.getPrizes() != null && !targetLaureate.getPrizes().isEmpty() ? targetLaureate.getPrizes().get(0).getCategoryName() : "Unknown") + 
                        ", Year: " + (targetLaureate.getPrizes() != null && !targetLaureate.getPrizes().isEmpty() ? targetLaureate.getPrizes().get(0).getYear() : "Unknown") + 
                        ", Country: " + targetLaureate.getBirthCountry() + ". " +
                        "User asked: '" + question + "'. " +
                        "Give a short helpful hint without naming the laureate. " +
                        "IMPORTANT: If you confirm a Category, Year, or Country, add tags at the end of your message in this format: [FILTER_CATEGORY: CategoryName], [FILTER_YEAR: Year], [FILTER_COUNTRY: CountryName]. Only add tags for confirmed facts.")
                .build();

        Executor executor = Executors.newSingleThreadExecutor();
        ListenableFuture<GenerateContentResponse> response = model.generateContent(content);

        Futures.addCallback(response, new FutureCallback<GenerateContentResponse>() {
            @Override
            public void onSuccess(GenerateContentResponse result) {
                String aiText = result.getText();
                processAiResponse(aiText);
            }

            @Override
            public void onFailure(Throwable t) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        binding.progressBar.setVisibility(View.GONE);
                        binding.btnSend.setEnabled(true);
                        Toast.makeText(getContext(), "AI Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    });
                }
            }
        }, executor);
    }

    private void processAiResponse(String aiText) {
        if (getActivity() == null) return;

        getActivity().runOnUiThread(() -> {
            binding.progressBar.setVisibility(View.GONE);
            binding.btnSend.setEnabled(true);
            binding.etQuestion.setText("");
            
            // Extract tags
            extractTags(aiText);
            
            // Remove tags from visible message
            String cleanText = aiText.replaceAll("\\[FILTER_.*?\\]", "").trim();
            binding.tvAiMessage.setText(cleanText);
            
            hintsLeft--;
            updateHintCounter();
            updateFilteredList();
        });
    }

    private void extractTags(String text) {
        Pattern catPattern = Pattern.compile("\\[FILTER_CATEGORY: (.*?)\\]");
        Pattern yearPattern = Pattern.compile("\\[FILTER_YEAR: (.*?)\\]");
        Pattern countryPattern = Pattern.compile("\\[FILTER_COUNTRY: (.*?)\\]");

        Matcher m = catPattern.matcher(text);
        if (m.find()) currentCategory = m.group(1);

        m = yearPattern.matcher(text);
        if (m.find()) currentYear = m.group(1);

        m = countryPattern.matcher(text);
        if (m.find()) currentCountry = m.group(1);
    }

    private void updateFilteredList() {
        Cursor cursor = dbHelper.getFilteredLaureates(currentCategory, currentYear, currentCountry);
        updateAdapterFromCursor(cursor);
    }

    private void updateAdapterFromCursor(Cursor cursor) {
        List<Laureate> list = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String id = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NAME));
                String gender = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GENDER));
                String birthDate = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_DATE));
                String country = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_COUNTRY));
                String wiki = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_WIKI_URL));
                list.add(new Laureate(id, name, gender, birthDate, country, wiki, ""));
            } while (cursor.moveToNext());
        }
        cursor.close();
        adapter.setLaureates(list);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
