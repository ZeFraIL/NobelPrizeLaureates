package zeev.fraiman.nobelprizelaureates.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AlertDialog;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import zeev.fraiman.nobelprizelaureates.DBHelper;
import zeev.fraiman.nobelprizelaureates.R;
import zeev.fraiman.nobelprizelaureates.databinding.FragmentLaureatesListBinding;
import zeev.fraiman.nobelprizelaureates.model.Laureate;
import zeev.fraiman.nobelprizelaureates.repository.LaureateRepository;
import java.util.ArrayList;
import java.util.List;

public class LaureatesListFragment extends Fragment {

    private FragmentLaureatesListBinding binding;
    private LaureateAdapter adapter;
    private LaureateRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        setHasOptionsMenu(true);
        binding = FragmentLaureatesListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        inflater.inflate(R.menu.main_menu, menu);
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setQueryHint(getString(R.string.search_hint));
        
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return true;
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_filter_country) {
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_laureatesListFragment_to_searchByCountryFragment);
            return true;
        }
        if (item.getItemId() == R.id.action_filter_year) {
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_laureatesListFragment_to_searchByYearFragment);
            return true;
        }
        if (item.getItemId() == R.id.action_filter_category) {
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_laureatesListFragment_to_searchByCategoryFragment);
            return true;
        }
        if (item.getItemId() == R.id.action_scientific_diaspora) {
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_laureatesListFragment_to_scientificDiasporaFragment);
            return true;
        }
        if (item.getItemId() == R.id.action_quiz) {
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_laureatesListFragment_to_quizFragment);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        adapter = new LaureateAdapter();
        adapter.setOnItemClickListener(this::showDetailsDialog);
        binding.recyclerView.setAdapter(adapter);
        repository = new LaureateRepository(requireContext());

        loadData();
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

    private void loadData() {
        binding.progressBar.setVisibility(View.VISIBLE);
        repository.refreshLaureates(new LaureateRepository.OnDataLoadedListener() {
            @Override
            public void onSuccess() {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        binding.progressBar.setVisibility(View.GONE);
                        displayDataFromDB();
                    });
                }
            }

            @Override
            public void onError(String error) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        binding.progressBar.setVisibility(View.GONE);
                        Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
                        displayDataFromDB();
                    });
                }
            }
        });
    }

    private void displayDataFromDB() {
        DBHelper dbHelper = new DBHelper(requireContext());
        Cursor cursor = dbHelper.getAllLaureatesCursor();
        List<Laureate> list = new ArrayList<>();
        
        if (cursor.moveToFirst()) {
            do {
                String id = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NAME));
                String gender = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GENDER));
                String birthDate = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_DATE));
                String country = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTH_COUNTRY));
                String wikiUrl = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_WIKI_URL));
                list.add(new Laureate(id, name, gender, birthDate, country, wikiUrl, ""));
            } while (cursor.moveToNext());
        }
        cursor.close();
        if (getActivity() != null) {
            getActivity().runOnUiThread(() -> adapter.setLaureates(list));
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
