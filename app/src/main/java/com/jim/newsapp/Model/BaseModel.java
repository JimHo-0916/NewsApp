package com.jim.newsapp.Model;

import android.content.Context;

import com.jim.newsapp.Database.DBHelper;
import com.jim.newsapp.Network.NewsConfig;
import com.jim.newsapp.Network.NewsService;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class BaseModel {

    private static Retrofit retrofit;
    protected DBHelper helper;
    protected NewsService service;

    protected Context context; // 操作 ContentProvider 的物件
    protected String basicURL; // API URL
    protected final long timeout = 30;

    public BaseModel(Context context) throws Exception {

        this.context = context;

        service = getClient()
                .create(NewsService.class);

        helper = new DBHelper(context.getApplicationContext());

    }

    protected static Retrofit getClient() {

        if (retrofit == null) {

            retrofit = new Retrofit.Builder()
                    .baseUrl(NewsConfig.BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

        }

        return retrofit;
    }

    public String getCompleteExceptionMessage(Exception ex) {

        StringBuilder sbMessage = new StringBuilder();

        sbMessage.append(ex.toString());
        sbMessage.append("\r\n");

        for (StackTraceElement stackTrace : ex.getStackTrace()) {
            sbMessage.append("\t at ");
            sbMessage.append(stackTrace);
            sbMessage.append("\r\n");
        }

        return sbMessage.toString();
    }

}