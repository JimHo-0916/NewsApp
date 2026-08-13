package com.jim.newsapp.Model;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.SettingsContract;
import com.jim.newsapp.Database.DBContract;
import com.jim.newsapp.Database.DBHelper;
import com.jim.newsapp.Utils.SettingsManager;

public class SettingsModel extends BaseModel implements SettingsContract.Model {

    public SettingsModel(Context resolver) throws Exception {
        super(resolver);

    }

    @Override
    public void delete(BaseContract.BaseCallback callback) throws Exception {
        helper.delete(DBContract.TABLE_FAVORITE,"",null);
    }
}