package zeev.fraiman.nobelprizelaureates;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.List;
import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "nobel_prize.db";
    private static final int DATABASE_VERSION = 6;

    // Table names
    public static final String TABLE_LAUREATES = "laureates";
    public static final String TABLE_PRIZES = "prizes";

    // Laureates columns
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_GENDER = "gender";
    public static final String COLUMN_BIRTH_DATE = "birth_date";
    public static final String COLUMN_BIRTH_CITY = "birth_city";
    public static final String COLUMN_BIRTH_COUNTRY = "birth_country";
    public static final String COLUMN_WIKI_URL = "wiki_url";

    // Prizes columns
    public static final String COLUMN_PRIZE_ID = "prize_id";
    public static final String COLUMN_LAUREATE_ID_FK = "laureate_id";
    public static final String COLUMN_YEAR = "year";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_MOTIVATION = "motivation";
    public static final String COLUMN_AFFILIATION_COUNTRY = "affiliation_country";

    private static final String CREATE_TABLE_LAUREATES = "CREATE TABLE " + TABLE_LAUREATES + "("
            + COLUMN_ID + " TEXT PRIMARY KEY,"
            + COLUMN_NAME + " TEXT,"
            + COLUMN_GENDER + " TEXT,"
            + COLUMN_BIRTH_DATE + " TEXT,"
            + COLUMN_BIRTH_CITY + " TEXT,"
            + COLUMN_BIRTH_COUNTRY + " TEXT,"
            + COLUMN_WIKI_URL + " TEXT"
            + ")";

    private static final String CREATE_TABLE_PRIZES = "CREATE TABLE " + TABLE_PRIZES + "("
            + COLUMN_PRIZE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_LAUREATE_ID_FK + " TEXT,"
            + COLUMN_YEAR + " INTEGER,"
            + COLUMN_CATEGORY + " TEXT,"
            + COLUMN_MOTIVATION + " TEXT,"
            + COLUMN_AFFILIATION_COUNTRY + " TEXT,"
            + "FOREIGN KEY(" + COLUMN_LAUREATE_ID_FK + ") REFERENCES " + TABLE_LAUREATES + "(" + COLUMN_ID + ")"
            + ")";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_LAUREATES);
        db.execSQL(CREATE_TABLE_PRIZES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRIZES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LAUREATES);
        onCreate(db);
    }

    // CRUD Methods
    public void insertLaureates(List<zeev.fraiman.nobelprizelaureates.model.Laureate> laureates) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        try {
            for (zeev.fraiman.nobelprizelaureates.model.Laureate laureate : laureates) {
                android.content.ContentValues values = new android.content.ContentValues();
                values.put(COLUMN_ID, laureate.getId());
                values.put(COLUMN_NAME, laureate.getName());
                values.put(COLUMN_GENDER, laureate.getGender());
                values.put(COLUMN_BIRTH_DATE, laureate.getBirthDate());
                values.put(COLUMN_BIRTH_CITY, laureate.getBirthCity());
                values.put(COLUMN_BIRTH_COUNTRY, laureate.getBirthCountry());
                values.put(COLUMN_WIKI_URL, laureate.getWikiUrl());
                db.insertWithOnConflict(TABLE_LAUREATES, null, values, SQLiteDatabase.CONFLICT_REPLACE);

                db.delete(TABLE_PRIZES, COLUMN_LAUREATE_ID_FK + " = ?", new String[]{laureate.getId()});

                if (laureate.getPrizes() != null) {
                    for (zeev.fraiman.nobelprizelaureates.model.Prize prize : laureate.getPrizes()) {
                        insertPrize(db, laureate.getId(), prize);
                    }
                }
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public void insertLaureate(zeev.fraiman.nobelprizelaureates.model.Laureate laureate) {
        List<zeev.fraiman.nobelprizelaureates.model.Laureate> list = new ArrayList<>();
        list.add(laureate);
        insertLaureates(list);
    }

    private void insertPrize(SQLiteDatabase db, String laureateId, zeev.fraiman.nobelprizelaureates.model.Prize prize) {
        android.util.Log.d("DBHelper", "Inserting prize for " + laureateId + ": " + prize.getYear() + " - " + prize.getCategoryName());
        android.content.ContentValues values = new android.content.ContentValues();
        values.put(COLUMN_LAUREATE_ID_FK, laureateId);
        values.put(COLUMN_YEAR, prize.getYear());
        values.put(COLUMN_CATEGORY, prize.getCategoryName());
        values.put(COLUMN_MOTIVATION, prize.getMotivationText());
        values.put(COLUMN_AFFILIATION_COUNTRY, prize.getAffiliationCountry());
        db.insert(TABLE_PRIZES, null, values);
    }

    public android.database.Cursor getAllLaureatesCursor() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_LAUREATES + " ORDER BY " + COLUMN_NAME, null);
    }

    public List<String> getUniqueCountries() {
        List<String> countries = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        android.database.Cursor cursor = db.rawQuery(
                "SELECT DISTINCT " + COLUMN_BIRTH_COUNTRY + " FROM " + TABLE_LAUREATES + 
                " WHERE " + COLUMN_BIRTH_COUNTRY + " IS NOT NULL AND " + COLUMN_BIRTH_COUNTRY + " != ''" +
                " ORDER BY " + COLUMN_BIRTH_COUNTRY, null);
        if (cursor.moveToFirst()) {
            do {
                countries.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return countries;
    }

    public List<String> getUniqueYears() {
        List<String> years = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        android.database.Cursor cursor = db.rawQuery(
                "SELECT DISTINCT " + COLUMN_YEAR + " FROM " + TABLE_PRIZES + 
                " WHERE " + COLUMN_YEAR + " IS NOT NULL" +
                " ORDER BY " + COLUMN_YEAR + " DESC", null);
        if (cursor.moveToFirst()) {
            do {
                String year = cursor.getString(0);
                if (year != null && !year.isEmpty() && !year.equals("0")) {
                    years.add(year);
                }
            } while (cursor.moveToNext());
        }
        cursor.close();
        android.util.Log.d("DBHelper", "Found " + years.size() + " unique years");
        return years;
    }

    public List<String> getUniqueCategories() {
        List<String> categories = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        android.database.Cursor cursor = db.rawQuery(
                "SELECT DISTINCT " + COLUMN_CATEGORY + " FROM " + TABLE_PRIZES + 
                " WHERE " + COLUMN_CATEGORY + " IS NOT NULL AND " + COLUMN_CATEGORY + " != ''" +
                " ORDER BY " + COLUMN_CATEGORY, null);
        if (cursor.moveToFirst()) {
            do {
                categories.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        android.util.Log.d("DBHelper", "Found " + categories.size() + " unique categories");
        return categories;
    }

    public android.database.Cursor getLaureatesByCountry(String country) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_LAUREATES + 
                " WHERE " + COLUMN_BIRTH_COUNTRY + " = ?" +
                " ORDER BY " + COLUMN_NAME, new String[]{country});
    }

    public android.database.Cursor getLaureatesByYear(String year) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT l.* FROM " + TABLE_LAUREATES + " l " +
                "JOIN " + TABLE_PRIZES + " p ON l." + COLUMN_ID + " = p." + COLUMN_LAUREATE_ID_FK +
                " WHERE p." + COLUMN_YEAR + " = ?" +
                " ORDER BY l." + COLUMN_NAME;
        return db.rawQuery(query, new String[]{year});
    }

    public android.database.Cursor getLaureatesByCategory(String category) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT l.* FROM " + TABLE_LAUREATES + " l " +
                "JOIN " + TABLE_PRIZES + " p ON l." + COLUMN_ID + " = p." + COLUMN_LAUREATE_ID_FK +
                " WHERE p." + COLUMN_CATEGORY + " = ?" +
                " ORDER BY l." + COLUMN_NAME;
        return db.rawQuery(query, new String[]{category});
    }

    public android.database.Cursor getScientificDiaspora() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT DISTINCT l.*, p." + COLUMN_AFFILIATION_COUNTRY + " FROM " + TABLE_LAUREATES + " l " +
                "JOIN " + TABLE_PRIZES + " p ON l." + COLUMN_ID + " = p." + COLUMN_LAUREATE_ID_FK +
                " WHERE l." + COLUMN_BIRTH_COUNTRY + " != p." + COLUMN_AFFILIATION_COUNTRY +
                " AND p." + COLUMN_AFFILIATION_COUNTRY + " != ''" +
                " AND l." + COLUMN_BIRTH_COUNTRY + " != ''" +
                " AND l." + COLUMN_BIRTH_COUNTRY + " NOT LIKE '%' || p." + COLUMN_AFFILIATION_COUNTRY + " || '%'" +
                " AND p." + COLUMN_AFFILIATION_COUNTRY + " NOT LIKE '%' || l." + COLUMN_BIRTH_COUNTRY + " || '%'" +
                " ORDER BY l." + COLUMN_NAME;
        return db.rawQuery(query, null);
    }

    public android.database.Cursor getRandomLaureate() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_LAUREATES + " ORDER BY RANDOM() LIMIT 1", null);
    }

    public android.database.Cursor getFilteredLaureates(String category, String year, String country) {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuilder query = new StringBuilder("SELECT DISTINCT l.* FROM " + TABLE_LAUREATES + " l ");
        query.append("JOIN " + TABLE_PRIZES + " p ON l." + COLUMN_ID + " = p." + COLUMN_LAUREATE_ID_FK + " ");
        query.append("WHERE 1=1 ");

        List<String> args = new ArrayList<>();
        if (category != null && !category.isEmpty()) {
            query.append("AND p." + COLUMN_CATEGORY + " = ? ");
            args.add(category);
        }
        if (year != null && !year.isEmpty()) {
            query.append("AND p." + COLUMN_YEAR + " = ? ");
            args.add(year);
        }
        if (country != null && !country.isEmpty()) {
            query.append("AND l." + COLUMN_BIRTH_COUNTRY + " = ? ");
            args.add(country);
        }

        query.append("ORDER BY l." + COLUMN_NAME);
        return db.rawQuery(query.toString(), args.toArray(new String[0]));
    }
}
