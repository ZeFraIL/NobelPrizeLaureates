package zeev.fraiman.nobelprizelaureates.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Laureate {
    @SerializedName("id")
    private String id;

    @SerializedName("knownName")
    private Name knownName;

    @SerializedName("orgName")
    private Name orgName;

    @SerializedName("gender")
    private String gender;

    @SerializedName("birth")
    private Birth birth;

    @SerializedName("founded")
    private Birth founded;

    @SerializedName("nobelPrizes")
    private List<Prize> nobelPrizes;

    @SerializedName("wikipedia")
    private Wikipedia wikipedia;

    private String affiliationCountry;

    public Laureate() {}

    public Laureate(String id, String name, String gender, String birthDate, String country, String wikiUrl) {
        this.id = id;
        this.knownName = new Name(name);
        this.gender = gender;
        this.birth = new Birth(birthDate, country);
        this.wikipedia = new Wikipedia(wikiUrl);
    }

    public Laureate(String id, String name, String gender, String birthDate, String country, String wikiUrl, String affiliationCountry) {
        this(id, name, gender, birthDate, country, wikiUrl);
        this.affiliationCountry = affiliationCountry;
    }

    public String getId() { return id; }
    
    public String getWikiUrl() {
        return (wikipedia != null) ? wikipedia.getEnglish() : "";
    }

    public String getAffiliationCountry() {
        return affiliationCountry != null ? affiliationCountry : "";
    }

    public String getName() { 
        if (knownName != null && knownName.getEn() != null) return knownName.getEn();
        if (orgName != null && orgName.getEn() != null) return orgName.getEn();
        return "";
    }
    
    public String getGender() { return gender != null ? gender : "organization"; }
    
    public String getBirthDate() { 
        if (birth != null) return birth.getDate();
        if (founded != null) return founded.getDate();
        return "";
    }
    
    public String getBirthCity() {
        Birth b = (birth != null) ? birth : founded;
        return (b != null && b.getPlace() != null && b.getPlace().getCity() != null) 
            ? b.getPlace().getCity().getEn() : "";
    }

    public String getBirthCountry() {
        Birth b = (birth != null) ? birth : founded;
        if (b == null || b.getPlace() == null) return "";
        Place p = b.getPlace();
        if (p.getCountry() != null) return p.getCountry().getEn();
        if (p.getCountryNow() != null) return p.getCountryNow().getEn();
        return "";
    }

    public List<Prize> getPrizes() { return nobelPrizes; }

    public static class Name {
        @SerializedName("en")
        private String en;

        public Name(String en) { this.en = en; }
        public String getEn() { return en; }
    }

    public static class Birth {
        @SerializedName("date")
        private String date;
        @SerializedName("place")
        private Place place;

        public Birth(String date, String country) {
            this.date = date;
            this.place = new Place(country);
        }

        public String getDate() { return date; }
        public Place getPlace() { return place; }
    }

    public static class Place {
        @SerializedName("city")
        private Name city;
        @SerializedName("country")
        private Name country;
        @SerializedName("countryNow")
        private Name countryNow;

        public Place(String country) {
            this.country = new Name(country);
        }

        public Name getCity() { return city; }
        public Name getCountry() { return country; }
        public Name getCountryNow() { return countryNow; }
    }

    public static class Wikipedia {
        @SerializedName("english")
        private String english;

        public Wikipedia(String english) { this.english = english; }
        public String getEnglish() { return english; }
    }
}
