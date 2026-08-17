package zeev.fraiman.nobelprizelaureates.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import zeev.fraiman.nobelprizelaureates.databinding.ItemLaureateBinding;
import zeev.fraiman.nobelprizelaureates.model.Laureate;
import java.util.ArrayList;
import java.util.List;

public class LaureateAdapter extends RecyclerView.Adapter<LaureateAdapter.ViewHolder> {
    private List<Laureate> laureates = new ArrayList<>();
    private List<Laureate> laureatesFull = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Laureate laureate);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setLaureates(List<Laureate> laureates) {
        this.laureates = laureates;
        this.laureatesFull = new ArrayList<>(laureates);
        notifyDataSetChanged();
    }

    public void filter(String query) {
        List<Laureate> filteredList = new ArrayList<>();
        if (query == null || query.isEmpty()) {
            filteredList.addAll(laureatesFull);
        } else {
            String filterPattern = query.toLowerCase().trim();
            for (Laureate item : laureatesFull) {
                if (item.getName().toLowerCase().contains(filterPattern)) {
                    filteredList.add(item);
                }
            }
        }
        this.laureates = filteredList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLaureateBinding binding = ItemLaureateBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Laureate laureate = laureates.get(position);
        holder.binding.tvName.setText(laureate.getName());
        
        String date = laureate.getBirthDate();
        String country = laureate.getBirthCountry();
        String details = "";
        
        if (!date.isEmpty() && !country.isEmpty()) {
            details = date + " | " + country;
        } else if (!date.isEmpty()) {
            details = date;
        } else if (!country.isEmpty()) {
            details = country;
        }
        
        holder.binding.tvDetails.setText(details);
        
        String affCountry = laureate.getAffiliationCountry();
        if (!affCountry.isEmpty() && !affCountry.equals(laureate.getBirthCountry())) {
            String route = laureate.getBirthCountry() + " \u2794 " + affCountry;
            holder.binding.tvDetails.setText(details + "\n" + route);
        }

        holder.binding.tvDetails.setVisibility(details.isEmpty() ? android.view.View.GONE : android.view.View.VISIBLE);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(laureate);
            }
        });
    }

    @Override
    public int getItemCount() {
        return laureates.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemLaureateBinding binding;
        ViewHolder(ItemLaureateBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
