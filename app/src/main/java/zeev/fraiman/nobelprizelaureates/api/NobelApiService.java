package zeev.fraiman.nobelprizelaureates.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import zeev.fraiman.nobelprizelaureates.model.LaureateResponse;

public interface NobelApiService {
    @GET("2.1/laureates")
    Call<LaureateResponse> getLaureates(@Query("offset") int offset, @Query("limit") int limit);
}
