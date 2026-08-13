package com.jim.newsapp.Database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.google.gson.Gson;
import com.jim.newsapp.Bean.FavoriteBean;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(@Nullable Context context) {
        super(context,
                DBContract.DB_NAME,
                null,
                DBContract.DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql =
                "CREATE TABLE " + DBContract.TABLE_FAVORITE + "(" +

                        DBContract.COL_ID +
                        " INTEGER PRIMARY KEY AUTOINCREMENT," +

                        DBContract.COL_TITLE +
                        " TEXT NOT NULL, " +

                        DBContract.COL_SOURCE +
                        " TEXT, " +

                        DBContract.COL_AUTHOR +
                        " TEXT, " +

                        DBContract.COL_DESCRIPTION +
                        " TEXT, " +

                        DBContract.COL_CONTENT +
                        " TEXT, " +

                        DBContract.COL_IMAGE_URL +
                        " TEXT, " +

                        DBContract.COL_NEWS_URL +
                        " TEXT NOT NULL UNIQUE, " +

                        DBContract.COL_PUBLISHED_AT +
                        " TEXT" +

                        ")";

        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL(
                "DROP TABLE IF EXISTS "
                        + DBContract.TABLE_FAVORITE);

        onCreate(db);

    }

    public long insert(FavoriteBean bean) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(
                DBContract.COL_TITLE,
                bean.getTitle()
        );

        values.put(
                DBContract.COL_SOURCE,
                bean.getSource()
        );

        values.put(
                DBContract.COL_AUTHOR,
                bean.getAuthor()
        );

        values.put(
                DBContract.COL_DESCRIPTION,
                bean.getDescription()
        );

        values.put(
                DBContract.COL_CONTENT,
                bean.getContent()
        );

        values.put(
                DBContract.COL_IMAGE_URL,
                bean.getImageUrl()
        );

        values.put(
                DBContract.COL_NEWS_URL,
                bean.getNewsUrl()
        );

        values.put(
                DBContract.COL_PUBLISHED_AT,
                bean.getPublishedAt()
        );

        return db.insert(
                DBContract.TABLE_FAVORITE,
                null,
                values
        );

    }

    /**
     * 查詢資料
     *
     * @param Sql SQL語法
     * @return 查詢結果Cursor
     * @throws Exception
     */
    public Cursor query(String Sql) throws Exception {

        return query(Sql, null);

    }

    /**
     * 查詢資料
     *
     * @param Sql           SQL語法
     * @param selectionArgs 條件參數
     * @return 查詢結果Cursor
     * @throws Exception
     */
    public Cursor query(String Sql, String[] selectionArgs) throws Exception {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = null;

        try {

            cursor = db.rawQuery(Sql, selectionArgs);

        } catch (Exception e) {

            e.printStackTrace();

        }

        return cursor;

    }

    /**
     * 查詢資料
     *
     * @param table         資料表名稱
     * @param projection    查詢欄位
     * @param selection     查詢條件
     * @param selectionArgs 條件參數
     * @param sortOrder     排序欄位
     * @return 查詢結果Cursor
     * @throws Exception
     */
    public Cursor query(String table
            , String[] projection, String selection, String[] selectionArgs, String sortOrder) throws Exception {

        SQLiteDatabase db = getReadableDatabase();

        return db.query(
                table,
                projection,
                selection,
                selectionArgs,
                null,
                null,
                sortOrder
        );
    }


    public int update(FavoriteBean bean) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();


        values.put(
                DBContract.COL_TITLE,
                bean.getTitle()
        );

        values.put(
                DBContract.COL_SOURCE,
                bean.getSource()
        );

        values.put(
                DBContract.COL_AUTHOR,
                bean.getAuthor()
        );

        values.put(
                DBContract.COL_DESCRIPTION,
                bean.getDescription()
        );

        values.put(
                DBContract.COL_CONTENT,
                bean.getContent()
        );

        values.put(
                DBContract.COL_IMAGE_URL,
                bean.getImageUrl()
        );

        values.put(
                DBContract.COL_NEWS_URL,
                bean.getNewsUrl()
        );

        values.put(
                DBContract.COL_PUBLISHED_AT,
                bean.getPublishedAt()
        );

        return db.update(DBContract.TABLE_FAVORITE, values, "id = ?", new String[]{String.valueOf(bean.getId())});
    }

    /**
     * 刪除資料
     *
     * @param table         資料表名稱
     * @param selection     刪除條件
     * @param selectionArgs 條件參數
     * @return 刪除的資料筆數
     * @throws Exception
     */
    public int delete(
            String table,
            String selection,
            String[] selectionArgs
    ) throws Exception {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                table,
                selection,
                selectionArgs
        );
    }

    public List<FavoriteBean> getAll() {

        List<FavoriteBean> list = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(
                DBContract.TABLE_FAVORITE,
                null,
                null,
                null,
                null,
                null,
                DBContract.COL_ID + " DESC");

        while (cursor.moveToNext()) {

            FavoriteBean bean = new FavoriteBean();

            bean.setId(
                    cursor.getLong(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_ID
                            )
                    )
            );

            bean.setTitle(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_TITLE
                            )
                    )
            );

            bean.setSource(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_SOURCE
                            )
                    )
            );

            bean.setAuthor(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_AUTHOR
                            )
                    )
            );

            bean.setDescription(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_DESCRIPTION
                            )
                    )
            );

            bean.setContent(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_CONTENT
                            )
                    )
            );

            bean.setImageUrl(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_IMAGE_URL
                            )
                    )
            );

            bean.setNewsUrl(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_NEWS_URL
                            )
                    )
            );

            bean.setPublishedAt(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DBContract.COL_PUBLISHED_AT
                            )
                    )
            );

            list.add(bean);

        }

        cursor.close();

        return list;

    }

    /**
     * 判斷新聞是否已收藏
     */
    public boolean isFavorite(String newsUrl) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(
                DBContract.TABLE_FAVORITE,
                new String[]{
                        DBContract.COL_ID
                },
                DBContract.COL_NEWS_URL + " = ?",
                new String[]{newsUrl},
                null,
                null,
                null
        );


        try {
            return cursor.moveToFirst();
        } finally {
            cursor.close();
        }
    }

    /**
     * 查詢資料並轉換為Bean回傳，查詢的資料欄位必須與Bean內的變數名稱相同
     *
     * @param table         資料表名稱
     * @param projection    查詢欄位
     * @param selection     查詢條件
     * @param selectionArgs 條件參數
     * @param sortOrder     排序欄位
     * @param classz        查詢結果後轉換的Bean型態
     * @param <E>
     * @return
     * @throws Exception
     */
    public <E> E queryToBean(String table
            , String[] projection, String selection, String[] selectionArgs, String sortOrder, Class<E> classz) throws Exception {

        Cursor cursor = null;

        try {

            cursor = query(
                    table,
                    projection,
                    selection,
                    selectionArgs,
                    sortOrder);

            if (cursor == null || cursor.getCount() == 0) {
                return null;
            }

            return cursorToBean(cursor, classz);

        } finally {

            if (cursor != null) {
                cursor.close();
            }

        }

    }

    /**
     * 查詢資料並轉換為Bean回傳，查詢的資料欄位必須與Bean內的變數名稱相同
     *
     * @param table         資料表名稱
     * @param projection    查詢欄位
     * @param selection     查詢條件
     * @param selectionArgs 條件參數
     * @param sortOrder     排序欄位
     * @param classz        查詢結果後轉換的Bean型態
     * @param <E>
     * @return
     * @throws Exception
     */
    public <E> List<E> queryToBeans(String table
            , String[] projection, String selection, String[] selectionArgs, String sortOrder, Class<E> classz) throws Exception {

        try {

            Cursor cursor = query(table, projection, selection, selectionArgs, sortOrder);

            if (cursor == null) {
                return null;
            }

            List<E> ret = cursorToBeans(cursor, classz);

            cursor.close();

            return ret;

        } catch (Exception e) {
            throw e;
        }

    }

    /**
     * 查詢資料並轉換為Bean回傳，查詢的資料欄位必須與Bean內的變數名稱相同
     *
     * @param Sql    SQL語法
     * @param classz 查詢結果後轉換的Bean型態
     * @param <E>
     * @return
     * @throws Exception
     */
    public <E> E queryToBean(String Sql, Class<E> classz) throws Exception {

        try {

            return queryToBean(Sql, null, classz);

        } catch (Exception e) {
            throw e;
        }

    }

    /**
     * 查詢資料並轉換為Bean回傳，查詢的資料欄位必須與Bean內的變數名稱相同
     *
     * @param Sql           SQL語法
     * @param selectionArgs 條件參數
     * @param classz        查詢結果後轉換的Bean型態
     * @param <E>
     * @return
     * @throws Exception
     */
    public <E> E queryToBean(String Sql, String[] selectionArgs, Class<E> classz) throws Exception {

        try {

            Cursor cursor = query(Sql, selectionArgs);

            if (cursor == null) {
                return null;
            }

            E ret = cursorToBean(cursor, classz);

            cursor.close();

            return ret;

        } catch (Exception e) {
            throw e;
        }

    }

    /**
     * 查詢資料並轉換為List Bean回傳，查詢的資料欄位必須與Bean內的變數名稱相同
     *
     * @param Sql    SQL語法
     * @param classz 查詢結果後轉換的Bean型態
     * @param <E>
     * @return
     * @throws Exception
     */
    public <E> List<E> queryToBeans(String Sql, Class<E> classz) throws Exception {

        try {

            return queryToBeans(Sql, null, classz);

        } catch (Exception e) {
            throw e;
        }

    }

    /**
     * 查詢資料並轉換為List Bean回傳，查詢的資料欄位必須與Bean內的變數名稱相同
     *
     * @param Sql           SQL語法
     * @param selectionArgs 條件參數
     * @param classz        查詢結果後轉換的Bean型態
     * @param <E>
     * @return
     * @throws Exception
     */
    public <E> List<E> queryToBeans(String Sql, String[] selectionArgs, Class<E> classz) throws Exception {

        try {

            Cursor cursor = query(Sql, selectionArgs);

            if (cursor == null) {
                return null;
            }

            List<E> ret = cursorToBeans(cursor, classz);

            cursor.close();

            return ret;

        } catch (Exception e) {
            throw e;
        }

    }

    /**
     * 將Cursor轉為一個 Bean，若Bean中有List或Object則一律以Json格式轉換<br/>
     * Cursor資料欄位必須與Bean內的變數名稱相同，名稱無大小寫區分
     *
     * @param cursor
     * @param classz
     * @param <E>
     * @return 內容為第一筆資料，若無資料則回傳null
     */
    public <E> E cursorToBean(Cursor cursor, Class<E> classz) throws Exception {

        E instance = null;
        Constructor<E> csr;

        try {

            csr = classz.getConstructor();

            if (cursor.moveToNext()) {

                try {

                    instance = csr.newInstance();

                    Field[] fields = instance.getClass().getFields();

                    for (Field field : fields) {

                        Type type = field.getType();
                        String fieldName = field.getName();

                        if (cursor.getColumnIndex(fieldName) == -1) {
                            continue;
                        }

                        field.setAccessible(true);

                        if (type == Double.class || type == Double.TYPE) {
                            field.set(instance, cursor.getDouble(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Float.class || type == Float.TYPE) {
                            field.set(instance, cursor.getFloat(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Long.class || type == Long.TYPE) {
                            field.set(instance, cursor.getLong(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Integer.class || type == Integer.TYPE) {
                            field.set(instance, cursor.getInt(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Short.class || type == Short.TYPE) {
                            field.set(instance, cursor.getShort(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Boolean.class || (type == Boolean.TYPE)) {
                            field.set(instance, cursor.getInt(cursor.getColumnIndexOrThrow(fieldName)) > 0);
                            continue;
                        }

                        if (type == String.class) {
                            field.set(instance, cursor.getString(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == byte[].class) {
                            field.set(instance, cursor.getBlob(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == List.class) {

                            //For Json 格式使用
                            List<Object> objectList = new Gson().fromJson(cursor.getString(cursor.getColumnIndexOrThrow(fieldName)), field.getGenericType());
                            field.set(instance, objectList);

                            continue;
                        }

                        //For Json 格式使用
                        Object object = new Gson().fromJson(cursor.getString(cursor.getColumnIndexOrThrow(fieldName)), field.getGenericType());
                        field.set(instance, object);

                    }

                } catch (InstantiationException | IllegalAccessException |
                         IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                }
            }

        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            throw e;
        }

        return instance;
    }

    /**
     * 將Cursor轉為 List Bean，若Bean中有List或Object則一律以Json格式轉換<br/>
     * Cursor資料欄位必須與Bean內的變數名稱相同，名稱無大小寫區分
     *
     * @param cursor
     * @param classz
     * @param <E>
     * @return
     */
    public <E> List<E> cursorToBeans(Cursor cursor, Class<E> classz) throws Exception {

        List<E> ret = new ArrayList<>();
        E instance = null;
        Constructor<E> csr;

        try {

            csr = classz.getConstructor();

            while (cursor.moveToNext()) {

                try {

                    instance = csr.newInstance();
                    Field[] fields = instance.getClass().getFields();

                    for (Field field : fields) {

                        Type type = field.getType();
                        String fieldName = field.getName();

                        if (cursor.getColumnIndex(fieldName) == -1) {
                            continue;
                        }

                        field.setAccessible(true);

                        if (type == Double.class || type == Double.TYPE) {
                            field.set(instance, cursor.getDouble(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Float.class || type == Float.TYPE) {
                            field.set(instance, cursor.getFloat(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Long.class || type == Long.TYPE) {
                            field.set(instance, cursor.getLong(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Integer.class || type == Integer.TYPE) {
                            field.set(instance, cursor.getInt(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Short.class || type == Short.TYPE) {
                            field.set(instance, cursor.getShort(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == Boolean.class || (type == Boolean.TYPE)) {
                            field.set(instance, cursor.getInt(cursor.getColumnIndexOrThrow(fieldName)) > 0);
                            continue;
                        }

                        if (type == String.class) {
                            field.set(instance, cursor.getString(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == byte[].class) {
                            field.set(instance, cursor.getBlob(cursor.getColumnIndexOrThrow(fieldName)));
                            continue;
                        }

                        if (type == List.class) {

                            //For Json 格式使用
                            List<Object> objectList = new Gson().fromJson(cursor.getString(cursor.getColumnIndexOrThrow(fieldName)), field.getGenericType());
                            field.set(instance, objectList);

                            continue;
                        }

                        //For Json 格式使用
                        Object object = new Gson().fromJson(cursor.getString(cursor.getColumnIndexOrThrow(fieldName)), field.getGenericType());
                        field.set(instance, object);

                    }

                    ret.add(instance);
                } catch (InstantiationException | IllegalAccessException |
                         IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                }
            }

        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            throw e;
        }

        return ret;
    }

}