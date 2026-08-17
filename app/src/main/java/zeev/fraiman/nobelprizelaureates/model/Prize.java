package zeev.fraiman.nobelprizelaureates.model;

import com.google.gson.annotations.SerializedName;

public class Prize {
    @SerializedName("awardYear")
    private String year;
    
    @SerializedName("category")
    private Category category;
    
    @SerializedName("motivation")
    private Motivation motivation;

    @SerializedName("affiliations")
    private java.util.List<Affiliation> affiliations;

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getCategoryName() { 
        return category != null ? category.getEn() : ""; 
    }

    public String getMotivationText() {
        return motivation != null ? motivation.getEn() : "";
    }

    public String getAffiliationCountry() {
        if (affiliations != null && !affiliations.isEmpty()) {
            Affiliation aff = affiliations.get(0);
            if (aff.country != null) {
                return aff.country.getEn();
            }
        }
        return "";
    }

    public static class Category {
        @SerializedName("en")
        private String en;
        public String getEn() { return en; }
    }

    public static class Motivation {
        @SerializedName("en")
        private String en;
        public String getEn() { return en; }
    }

    public static class Affiliation {
        @SerializedName("country")
        private Category country;
    }
}
