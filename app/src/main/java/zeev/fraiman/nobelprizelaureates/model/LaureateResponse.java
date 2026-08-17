package zeev.fraiman.nobelprizelaureates.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class LaureateResponse {
    @SerializedName("laureates")
    private List<Laureate> laureates;

    @SerializedName("meta")
    private Meta meta;

    public List<Laureate> getLaureates() { return laureates; }
    public Meta getMeta() { return meta; }

    public static class Meta {
        @SerializedName("count")
        private int count;

        public int getCount() { return count; }
    }
}
