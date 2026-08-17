package zeev.fraiman.nobelprizelaureates.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import zeev.fraiman.nobelprizelaureates.DBHelper;
import zeev.fraiman.nobelprizelaureates.R;
import zeev.fraiman.nobelprizelaureates.databinding.FragmentScientificDiasporaBinding;
import zeev.fraiman.nobelprizelaureates.model.Laureate;
import java.util.ArrayList;
import java.util.List;

public class ScientificDiasporaFragment extends Fragment {

    private FragmentScientificDiasporaBinding binding;
    private LaureateAdapter adapter;
    private DBHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentScientificDiasporaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        dbHelper = new DBHelper(requireContext());
        adapter = new LaureateAdapter();
        adapter.setOnItemClickListener(this::showDetailsDialog);
        binding.recyclerView.setAdapter(adapter);

        displayDiaspora();
    }

    private void showDetailsDialog(Laureate laureate) {
        String[] options = {getString(R.string.open_web), getString(R.string.search_youtube)};
        new AlertDialog.Builder(requireContext())
                .setTitle(laureate.getName())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        openWikipedia(laureate);
                    } else if (which == 1) {
                        searchYouTube(laureate);
                    }
                })
                .setNegativeButton(R.string.close, null)
                .show();
    }

    private void openWikipedia(Laureate laureate) {
        String url = laureate.getWikiUrl();
        if (url != null && !url.isEmpty()) {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } else {
            Toast.makeText(getContext(), R.string.no_link, Toast.LENGTH_SHORT).show();
        }
    }

    private void searchYouTube(Laureate laureate) {
        String query = laureate.getName() + " Nobel Prize";
        Intent intent = new Intent(Intent.ACTION_VIEW, 
                Uri.parse("https://www.youtube.com/results?search_query=" + query));
        startActivity(intent);
    }

    private void displayDiaspora() {
        Cursor cursor = dbHelper.getScientificDiaspora();
        List<Laureate> list = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                String id = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NAME));
                String gender = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GENDER));
                String birthDate = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_DATE));
                String countryName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_COUNTRY));
                String wikiUrl = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_WIKI_URL));
                String affCountry = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_AFFILIATION_COUNTRY));
                list.add(new Laureate(id, name, gender, birthDate, countryName, wikiUrl, affCountry));
            } while (cursor.moveToNext());
        }
        cursor.close();
        if (list.isEmpty()) {
            Toast.makeText(requireContext(), "No diaspora data yet. Please refresh the main list.", Toast.LENGTH_LONG).show();
        }
        adapter.setLaureates(list);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
