package com.jim.newsapp.Database;

public final class DBContract {

    private DBContract(){}

    public static final String DB_NAME = "news_app.db";

    public static final int DB_VERSION = 1;

    public static final String TABLE_FAVORITE = "favorite_news";

    // Columns
    public static final String COL_ID = "id";

    public static final String COL_TITLE = "title";

    public static final String COL_SOURCE = "source";

    public static final String COL_AUTHOR = "author";

    public static final String COL_DESCRIPTION = "description";

    public static final String COL_CONTENT = "content";

    public static final String COL_IMAGE_URL = "image_url";

    public static final String COL_NEWS_URL = "news_url";

    public static final String COL_PUBLISHED_AT = "published_at";

}
