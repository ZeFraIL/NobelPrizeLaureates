package zeev.fraiman.nobelprizelaureates.repository;

import android.content.Context;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import zeev.fraiman.nobelprizelaureates.DBHelper;
import zeev.fraiman.nobelprizelaureates.api.RetrofitClient;
import zeev.fraiman.nobelprizelaureates.model.Laureate;
import zeev.fraiman.nobelprizelaureates.model.LaureateResponse;
import java.util.List;

public class LaureateRepository {
    private DBHelper dbHelper;

    public LaureateRepository(Context context) {
        dbHelper = new DBHelper(context);
    }

    public void refreshLaureates(OnDataLoadedListener listener) {
        fetchPage(0, listener);
    }

    private void fetchPage(int offset, OnDataLoadedListener listener) {
        int limit = 100;
        RetrofitClient.getApiService().getLaureates(offset, limit).enqueue(new Callback<LaureateResponse>() {
            @Override
            public void onResponse(Call<LaureateResponse> call, Response<LaureateResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Laureate> laureates = response.body().getLaureates();
                    if (laureates != null && !laureates.isEmpty()) {
                        android.util.Log.d("Repository", "Fetched " + laureates.size() + " laureates. Offset: " + offset);
                        dbHelper.insertLaureates(laureates);
                        // Continue to next page
                        fetchPage(offset + limit, listener);
                    } else {
                        // All data loaded
                        listener.onSuccess();
                    }
                } else {
                    listener.onError("API Error: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<LaureateResponse> call, Throwable t) {
                listener.onError(t.getMessage());
            }
        });
    }

    public interface OnDataLoadedListener {
        void onSuccess();
        void onError(String error);
    }
}
