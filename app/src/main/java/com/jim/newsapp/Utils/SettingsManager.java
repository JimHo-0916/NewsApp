package com.jim.newsapp.Utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SettingsManager {

    private static final String PREF_NAME = "news_app_settings";

    private static final String KEY_DARK_MODE =
            "dark_mode";

    private static final String KEY_NOTIFICATION =
            "notification";

    private static final String KEY_CATEGORY =
            "category";

    private final SharedPreferences preferences;


    public SettingsManager(Context context) {

        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );

    }


    /**
     * 取得深色模式設定
     */
    public boolean isDarkMode() {

        return preferences.getBoolean(
                KEY_DARK_MODE,
                false
        );

    }


    /**
     * 儲存深色模式設定
     */
    public void setDarkMode(boolean enabled) {

        preferences.edit()
                .putBoolean(KEY_DARK_MODE, enabled)
                .apply();

    }


    /**
     * 取得新聞通知設定
     */
    public boolean isNotificationEnabled() {

        return preferences.getBoolean(
                KEY_NOTIFICATION,
                true
        );

    }


    /**
     * 儲存新聞通知設定
     */
    public void setNotificationEnabled(
            boolean enabled) {

        preferences.edit()
                .putBoolean(
                        KEY_NOTIFICATION,
                        enabled
                )
                .apply();

    }


    /**
     * 取得預設新聞分類
     */
    public String getCategory() {

        return preferences.getString(
                KEY_CATEGORY,
                "general"
        );

    }


    /**
     * 儲存預設新聞分類
     */
    public void setCategory(String category) {

        preferences.edit()
                .putString(
                        KEY_CATEGORY,
                        category
                )
                .apply();

    }

}