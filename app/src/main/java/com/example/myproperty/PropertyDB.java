package com.example.myproperty;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class PropertyDB extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "HomeHub.db";
    private static final int DATABASE_VERSION = 4;
    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "id";
    public static final String COL_NAME = "fullname";
    public static final String COL_EMAIL = "email";
    public static final String COL_PHONE = "phone";
    public static final String COL_OWNER_EMAIL = "owner_email";
    public static final String COL_PASSWORD = "password";
    public static final String TABLE_PROPERTIES = "properties";
    public static final String COL_PROPERTY_ID = "property_id";
    public static final String COL_TITLE = "title";
    public static final String COL_DESCRIPTION = "description";
    public static final String COL_PRICE = "price";
    public static final String COL_BEDROOMS = "bedrooms";
    public static final String COL_BATHROOMS = "bathrooms";
    public static final String COL_IMAGE = "image";
    public static final String COL_CITY = "city";
    public static final String COL_STATE = "state";
    public static final String COL_PROPERTY_TYPE = "property_type";
    public static final String COL_FAVORITE = "favorite";
    public static final String TABLE_MESSAGES = "messages";
    public static final String COL_MESSAGE_ID = "message_id";
    public static final String COL_MESSAGE_PROPERTY_ID = "property_id";
    public static final String COL_MESSAGE_SENDER = "sender_email";
    public static final String COL_MESSAGE_RECEIVER = "receiver_email";
    public static final String COL_MESSAGE_TEXT = "message";
    public static final String COL_MESSAGE_TIME = "message_time";
    public static final String TABLE_PROPERTY_IMAGES = "property_images";
    public static final String COL_IMAGE_ID = "image_id";
    public static final String COL_IMAGE_PROPERTY_ID = "property_id";
    public static final String COL_IMAGE_URI = "image_uri";

    public static final String TABLE_INSPECTIONS = "inspections";
    public static final String COL_INSPECTION_ID = "inspection_id";
    public static final String COL_INSPECTION_PROPERTY_ID = "property_id";
    public static final String COL_INSPECTION_USER_EMAIL = "user_email";
    public static final String COL_INSPECTION_DATE = "inspection_date";
    public static final String COL_INSPECTION_TIME = "inspection_time";
    public static final String COL_INSPECTION_STATUS = "status";
    public static final String TABLE_PAYMENTS = "payments";

    public static final String COL_PAYMENT_ID = "payment_id";
    public static final String COL_PAYMENT_PROPERTY_ID = "property_id";
    public static final String COL_PAYMENT_USER_EMAIL = "user_email";
    public static final String COL_PAYMENT_AMOUNT = "amount";
    public static final String COL_PAYMENT_METHOD = "payment_method";
    public static final String COL_PAYMENT_STATUS = "payment_status";
    public static final String COL_PAYMENT_REFERENCE = "payment_reference";
    public static final String COL_PAYMENT_DATE = "payment_date";

    private final String CREATE_USER = "CREATE TABLE IF NOT EXISTS " + TABLE_USERS + " (" +
            COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
            COL_NAME + " TEXT," +
            COL_EMAIL + " TEXT UNIQUE," +
            COL_PHONE + " TEXT," +
            COL_PASSWORD + " TEXT" +
            ")";

    private final String CREATE_PROPERTIES = "CREATE TABLE IF NOT EXISTS " + TABLE_PROPERTIES + " (" +
            COL_PROPERTY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
            COL_TITLE + " TEXT," +
            COL_DESCRIPTION + " TEXT," +
            COL_PRICE + " REAL," +
            COL_BEDROOMS + " INTEGER," +
            COL_BATHROOMS + " INTEGER," +
            COL_IMAGE + " TEXT," +
            COL_CITY + " TEXT," +
            COL_STATE + " TEXT," +
            COL_PROPERTY_TYPE + " TEXT," +
            COL_FAVORITE + " INTEGER DEFAULT 0," +
            COL_OWNER_EMAIL + " TEXT" +
            ")";

    private final String CREATE_MESSAGES = "CREATE TABLE IF NOT EXISTS " + TABLE_MESSAGES + " (" +
            COL_MESSAGE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
            COL_MESSAGE_PROPERTY_ID + " TEXT," +
            COL_MESSAGE_SENDER + " TEXT," +
            COL_MESSAGE_RECEIVER + " TEXT," +
            COL_MESSAGE_TEXT + " TEXT," +
            COL_MESSAGE_TIME + " TEXT" +
            ")";

    private final String CREATE_PROPERTY_IMAGES = "CREATE TABLE IF NOT EXISTS " + TABLE_PROPERTY_IMAGES + " (" +
            COL_IMAGE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
            COL_IMAGE_PROPERTY_ID + " TEXT NOT NULL," +
            COL_IMAGE_URI + " TEXT NOT NULL" + ")";

    private final String CREATE_INSPECTIONS = "CREATE TABLE IF NOT EXISTS " + TABLE_INSPECTIONS + " (" +
            COL_INSPECTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
            COL_INSPECTION_PROPERTY_ID + " TEXT NOT NULL," +
            COL_INSPECTION_USER_EMAIL + " TEXT NOT NULL," +
            COL_INSPECTION_DATE + " TEXT," +
            COL_INSPECTION_TIME + " TEXT," +
            COL_INSPECTION_STATUS + " TEXT DEFAULT 'BOOKED'" +
            ")";

    private final String CREATE_PAYMENTS = "CREATE TABLE IF NOT EXISTS " + TABLE_PAYMENTS + " (" +
            COL_PAYMENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
            COL_PAYMENT_PROPERTY_ID + " TEXT NOT NULL," +
            COL_PAYMENT_USER_EMAIL + " TEXT NOT NULL," +
            COL_PAYMENT_AMOUNT + " REAL," +
            COL_PAYMENT_METHOD + " TEXT," +
            COL_PAYMENT_STATUS + " TEXT DEFAULT 'PROCESSING'," +
            COL_PAYMENT_REFERENCE + " TEXT," +
            COL_PAYMENT_DATE + " TEXT" +
            ")";


    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public PropertyDB(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create all tables
        db.execSQL(CREATE_USER);
        db.execSQL(CREATE_PROPERTIES);
        db.execSQL(CREATE_MESSAGES);
        db.execSQL(CREATE_PROPERTY_IMAGES);
        db.execSQL(CREATE_INSPECTIONS);
        db.execSQL(CREATE_PAYMENTS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL(CREATE_USER);
        db.execSQL(CREATE_PROPERTIES);
        db.execSQL(CREATE_MESSAGES);
        db.execSQL(CREATE_PROPERTY_IMAGES);
        db.execSQL(CREATE_INSPECTIONS);
        db.execSQL(CREATE_PAYMENTS);

//        if (oldVersion < 4) {
//            // Add inspection table
//            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_INSPECTIONS + " (" +
//                            COL_INSPECTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
//                            COL_INSPECTION_PROPERTY_ID + " TEXT NOT NULL," +
//                            COL_INSPECTION_USER_EMAIL + " TEXT NOT NULL," +
//                            COL_INSPECTION_DATE + " TEXT," +
//                            COL_INSPECTION_TIME + " TEXT," +
//                            COL_INSPECTION_STATUS + " TEXT DEFAULT 'BOOKED'" +
//                            ")"
//            );
//
//
//            // Add payment table
//            db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_PAYMENTS + " (" +
//                            COL_PAYMENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
//                            COL_PAYMENT_PROPERTY_ID + " TEXT NOT NULL," +
//                            COL_PAYMENT_USER_EMAIL + " TEXT NOT NULL," +
//                            COL_PAYMENT_AMOUNT + " REAL," +
//                            COL_PAYMENT_METHOD + " TEXT," +
//                            COL_PAYMENT_STATUS + " TEXT DEFAULT 'PROCESSING'," +
//                            COL_PAYMENT_REFERENCE + " TEXT," +
//                            COL_PAYMENT_DATE + " TEXT" +
//                            ")"
//            );
//        }
    }

    public boolean registerUser(String name, String email, String phone, String password) {

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_EMAIL, email);
        values.put(COL_PHONE, phone);
        values.put(COL_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);

        db.close();

        return result != -1;
    }


    public boolean updateUser(String oldEmail, String newName, String newEmail, String newPhone) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, newName);
        values.put(COL_EMAIL, newEmail);
        values.put(COL_PHONE, newPhone);

        int result = db.update(TABLE_USERS, values, COL_EMAIL + "=?", new String[]{oldEmail});

        db.close();

        return result > 0;
    }


    public boolean checkLogin(String email, String password) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS +
                                " WHERE " + COL_EMAIL +
                                "=? AND " + COL_PASSWORD + "=?",
                                 new String[]{email, password}
        );

        boolean success = cursor.moveToFirst();

        cursor.close();
        db.close();

        return success;
    }


    public boolean emailExists(String email) {

        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS +
                                     " WHERE " + COL_EMAIL +
                                     "=?", new String[]{email}
        );

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();

        return exists;
    }


    public Cursor getUser(String email) {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery("SELECT * FROM " + TABLE_USERS +
                                 " WHERE " + COL_EMAIL + "=?",
                                 new String[]{email}
        );
    }


    public boolean resetPassword(String email, String newPassword) {

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PASSWORD, newPassword);

        int rowsUpdated = db.update(TABLE_USERS, values,
                        COL_EMAIL + "=?",
                        new String[]{email}
        );

        db.close();

        return rowsUpdated > 0;
    }


    // ============================================================
    // PROPERTY METHODS
    // ============================================================

    public long addProperty(
            String title,
            String description,
            double price,
            int bedrooms,
            int bathrooms,
            String image,
            String city,
            String state,
            String propertyType,
            String ownerEmail) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_TITLE, title);
        values.put(COL_DESCRIPTION, description);
        values.put(COL_PRICE, price);
        values.put(COL_BEDROOMS, bedrooms);
        values.put(COL_BATHROOMS, bathrooms);
        values.put(COL_IMAGE, image);
        values.put(COL_CITY, city);
        values.put(COL_STATE, state);
        values.put(COL_PROPERTY_TYPE, propertyType);
        values.put(COL_OWNER_EMAIL, ownerEmail);
        values.put(COL_FAVORITE, 0);

        long id = db.insert(TABLE_PROPERTIES, null, values);
        db.close();

        return id;
    }


    public Property getPropertyById(String propertyId) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(TABLE_PROPERTIES, null,
                        COL_PROPERTY_ID + "=?", new String[]{propertyId},
                        null, null, null
        );

        Property property = null;

        if (cursor.moveToFirst()) {

            property = new Property(

                String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PROPERTY_ID))),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_BEDROOMS)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COL_BATHROOMS)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_CITY)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_STATE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_PROPERTY_TYPE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_OWNER_EMAIL)));
            property.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE)) == 1);
        }

        cursor.close();
        db.close();

        return property;
    }


    public List<Property> getAllPropertyList() {

        List<Property> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PROPERTIES, null);
        if (cursor.moveToFirst()) {

            do {
                Property property = new Property(
                        String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PROPERTY_ID))),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_BEDROOMS)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_BATHROOMS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CITY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_STATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_PROPERTY_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_OWNER_EMAIL)));
                property.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE)) == 1);
                list.add(property);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }


    public List<Property> getUserProperties(String email) {

        List<Property> list = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PROPERTIES +
                                " WHERE " + COL_OWNER_EMAIL + "=?",
                                 new String[]{email});

        if (cursor.moveToFirst()) {

            do {

                Property property = new Property(
                        String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PROPERTY_ID))),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_BEDROOMS)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_BATHROOMS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CITY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_STATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_PROPERTY_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_OWNER_EMAIL)));
                        property.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE)) == 1);
                list.add(property);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }


    public int getPropertyCount() {

        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PROPERTIES, null);
        int count = 0;

        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return count;
    }


    public List<Property> searchProperties(String keyword) {
        List<Property> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PROPERTIES +
                                        " WHERE " + COL_TITLE + " LIKE ? OR " +
                                        COL_DESCRIPTION + " LIKE ? OR " +
                                        COL_CITY + " LIKE ? OR " +
                                        COL_STATE + " LIKE ? OR " +
                                        COL_PROPERTY_TYPE + " LIKE ?",

                new String[]{"%" + keyword + "%", "%" + keyword + "%",
                                "%" + keyword + "%",
                                "%" + keyword + "%",
                                "%" + keyword + "%"
        });

        if (cursor.moveToFirst()) {

            do {

                Property property = new Property(
                    String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PROPERTY_ID))),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_BEDROOMS)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_BATHROOMS)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_CITY)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_STATE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_PROPERTY_TYPE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_OWNER_EMAIL)));
                     list.add(property);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }


    // ============================================================
    // FAVORITES
    // ============================================================

    public void updateFavorite(String propertyId, boolean favorite) {

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_FAVORITE, favorite ? 1 : 0);
        db.update(TABLE_PROPERTIES, values, COL_PROPERTY_ID + "=?", new String[]{propertyId});
        db.close();
    }


    public boolean isFavorite(String propertyId) {

        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_FAVORITE +
                                    " FROM " + TABLE_PROPERTIES +
                                    " WHERE " + COL_PROPERTY_ID + "=?",
                                    new String[]{propertyId}
        );

        boolean favorite = false;

        if (cursor.moveToFirst()) {

            favorite = cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE)) == 1;
        }

        cursor.close();
        db.close();

        return favorite;
    }


    public List<Property> getFavoriteProperties() {

        List<Property> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PROPERTIES +
                                " WHERE " + COL_FAVORITE +
                                "=1",
                        null
        );

        if (cursor.moveToFirst()) {

            do {

                Property property = new Property(
                        String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PROPERTY_ID))),
                                cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                                cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                                cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)),
                                cursor.getInt(cursor.getColumnIndexOrThrow(COL_BEDROOMS)),
                                cursor.getInt(cursor.getColumnIndexOrThrow(COL_BATHROOMS)),
                                cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)),
                                cursor.getString(cursor.getColumnIndexOrThrow(COL_CITY)),
                                cursor.getString(cursor.getColumnIndexOrThrow(COL_STATE)),
                                cursor.getString(cursor.getColumnIndexOrThrow(COL_PROPERTY_TYPE)),
                                cursor.getString(cursor.getColumnIndexOrThrow(COL_OWNER_EMAIL)));

                property.setFavorite(true);
                list.add(property);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return list;
    }


    // ============================================================
    // DELETE PROPERTY
    // ============================================================

    public void deleteProperty(String propertyId) {

        SQLiteDatabase db = getWritableDatabase();
        // Delete property images
        db.delete(TABLE_PROPERTY_IMAGES, COL_IMAGE_PROPERTY_ID + "=?", new String[]{propertyId});

        // Delete messages
        db.delete(TABLE_MESSAGES, COL_MESSAGE_PROPERTY_ID + "=?", new String[]{propertyId});

        // Delete inspections
        db.delete(TABLE_INSPECTIONS, COL_INSPECTION_PROPERTY_ID + "=?", new String[]{propertyId});

        // Delete payments
        db.delete(TABLE_PAYMENTS, COL_PAYMENT_PROPERTY_ID + "=?", new String[]{propertyId});

        // Delete property
        int result = db.delete(TABLE_PROPERTIES, COL_PROPERTY_ID + "=?", new String[]{propertyId});

        db.close();

    }


    public Cursor getAllProperties() {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery("SELECT * FROM " + TABLE_PROPERTIES, null);
    }

    public boolean saveMessage(String propertyId, String senderEmail, String receiverEmail, String message) {

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MESSAGE_PROPERTY_ID, propertyId);
        values.put(COL_MESSAGE_SENDER, senderEmail);
        values.put(COL_MESSAGE_RECEIVER, receiverEmail);
        values.put(COL_MESSAGE_TEXT, message);
        values.put(COL_MESSAGE_TIME, String.valueOf(System.currentTimeMillis()));
        long result = db.insert(TABLE_MESSAGES, null, values);
        db.close();
        return result != -1;
    }


    public List<Message> getMessages(String propertyId) {

        List<Message> messages = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_MESSAGES + " WHERE " +
                                COL_MESSAGE_PROPERTY_ID + "=? ORDER BY " +
                                COL_MESSAGE_ID +
                                " ASC",
                                  new String[]{propertyId}
        );

        if (cursor.moveToFirst()) {

            do {

                String message = cursor.getString(cursor.getColumnIndexOrThrow(COL_MESSAGE_TEXT));
                String sender = cursor.getString(cursor.getColumnIndexOrThrow(COL_MESSAGE_SENDER));
                String receiver = cursor.getString(cursor.getColumnIndexOrThrow(COL_MESSAGE_RECEIVER));
                String time = cursor.getString(cursor.getColumnIndexOrThrow(COL_MESSAGE_TIME));
                messages.add(new Message(message, sender, receiver, time));

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return messages;
    }

    public void addPropertyImage(String propertyId, String imageUri) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_IMAGE_PROPERTY_ID, propertyId);
        values.put(COL_IMAGE_URI, imageUri);
        db.insert(TABLE_PROPERTY_IMAGES, null, values);
        db.close();
    }


    public List<String> getPropertyImages(String propertyId) {

        List<String> images = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT " + COL_IMAGE_URI +
                                " FROM " + TABLE_PROPERTY_IMAGES +
                                " WHERE " + COL_IMAGE_PROPERTY_ID +
                                "=?" + " ORDER BY " +
                                COL_IMAGE_ID + " ASC",
                                 new String[]{propertyId}
        );

        if (cursor.moveToFirst()) {

            do {
                String image = cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE_URI));
                images.add(image);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return images;
    }

    public boolean saveInspection(String propertyId, String userEmail, String date, String time) {

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_INSPECTION_PROPERTY_ID, propertyId);
        values.put(COL_INSPECTION_USER_EMAIL, userEmail);
        values.put(COL_INSPECTION_DATE, date);
        values.put(COL_INSPECTION_TIME, time);
        values.put(COL_INSPECTION_STATUS, "BOOKED");

        long result = db.insert(TABLE_INSPECTIONS, null, values);
        db.close();
        return result != -1;
    }


    public boolean hasInspection(String propertyId, String userEmail) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_INSPECTION_ID +
                                " FROM " + TABLE_INSPECTIONS +
                                " WHERE " + COL_INSPECTION_PROPERTY_ID +
                                "=?" + " AND " +
                                COL_INSPECTION_USER_EMAIL +
                                "=?" + " AND " +
                                COL_INSPECTION_STATUS +
                                "='BOOKED'",

                        new String[]{propertyId, userEmail}
        );

        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }


    public String getInspectionDate(String propertyId, String userEmail) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT " + COL_INSPECTION_DATE +
                                " FROM " + TABLE_INSPECTIONS +
                                " WHERE " + COL_INSPECTION_PROPERTY_ID +
                                "=?" + " AND " +
                                COL_INSPECTION_USER_EMAIL +
                                "=?",
                                  new String[]{propertyId, userEmail}
        );

        String date = "";

        if (cursor.moveToFirst()) {
            date = cursor.getString(cursor.getColumnIndexOrThrow(COL_INSPECTION_DATE));
        }

        cursor.close();
        db.close();
        return date;
    }


    public String getInspectionTime(String propertyId, String userEmail) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT " + COL_INSPECTION_TIME +
                                " FROM " + TABLE_INSPECTIONS +
                                " WHERE " + COL_INSPECTION_PROPERTY_ID +
                                "=?" + " AND " +
                                COL_INSPECTION_USER_EMAIL +
                                "=?",
                        new String[]{propertyId, userEmail}
        );

        String time = "";

        if (cursor.moveToFirst()) {

            time = cursor.getString(cursor.getColumnIndexOrThrow(COL_INSPECTION_TIME));
        }

        cursor.close();
        db.close();

        return time;
    }


    // ============================================================
    // PAYMENT METHODS
    // ============================================================

    public boolean savePayment(String propertyId, String userEmail, double amount, String paymentMethod, String paymentReference) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_PAYMENT_PROPERTY_ID, propertyId);
        values.put(COL_PAYMENT_USER_EMAIL, userEmail);
        values.put(COL_PAYMENT_AMOUNT, amount);
        values.put(COL_PAYMENT_METHOD, paymentMethod);
        values.put(COL_PAYMENT_STATUS, "PROCESSING");
        values.put(COL_PAYMENT_REFERENCE, paymentReference);
        values.put(COL_PAYMENT_DATE, String.valueOf(System.currentTimeMillis()));
        long result = db.insert(TABLE_PAYMENTS, null, values);
        db.close();
        return result != -1;
    }


    public boolean hasPayment(String propertyId, String userEmail) {

        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COL_PAYMENT_ID +
                                " FROM " + TABLE_PAYMENTS +
                                " WHERE " + COL_PAYMENT_PROPERTY_ID + "=?" +
                                " AND " + COL_PAYMENT_USER_EMAIL + "=?",

                        new String[]{propertyId, userEmail}
        );

        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();

        return exists;
    }


    public boolean isPaymentConfirmed(String propertyId, String userEmail) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT " + COL_PAYMENT_ID +
                                " FROM " + TABLE_PAYMENTS +
                                " WHERE " + COL_PAYMENT_PROPERTY_ID +
                                "=?" + " AND " +
                                COL_PAYMENT_USER_EMAIL + "=?" +
                                " AND " + COL_PAYMENT_STATUS +
                                "='CONFIRMED'",

                        new String[]{propertyId, userEmail}
        );

        boolean confirmed = cursor.moveToFirst();
        cursor.close();
        db.close();

        return confirmed;
    }


    public boolean updatePaymentStatus(String propertyId, String userEmail, String status) {

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PAYMENT_STATUS, status);

        int result = db.update(TABLE_PAYMENTS, values, COL_PAYMENT_PROPERTY_ID +
                                "=? AND " +
                                COL_PAYMENT_USER_EMAIL +
                                "=?",
                        new String[]{propertyId, userEmail}
        );

        db.close();

        return result > 0;
    }


    public String getPaymentStatus(String propertyId, String userEmail) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT " + COL_PAYMENT_STATUS +
                                " FROM " + TABLE_PAYMENTS +
                                " WHERE " + COL_PAYMENT_PROPERTY_ID +
                                "=?" + " AND " +
                                COL_PAYMENT_USER_EMAIL +
                                "=?",

                        new String[]{propertyId, userEmail}
        );

        String status = "";

        if (cursor.moveToFirst()) {
            status = cursor.getString(cursor.getColumnIndexOrThrow(COL_PAYMENT_STATUS));
        }

        cursor.close();
        db.close();

        return status;
    }
}
