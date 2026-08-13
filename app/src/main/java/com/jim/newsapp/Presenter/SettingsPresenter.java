package com.jim.newsapp.Presenter;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.SettingsContract;
import com.jim.newsapp.Model.SettingsModel;

public class SettingsPresenter implements SettingsContract.Presenter {

    private SettingsModel _model;

    public SettingsPresenter(Context contentResolver) throws Exception {
        _model = new SettingsModel(contentResolver);
    }

    @Override
    public void delete(BaseContract.BaseCallback callback) throws Exception {
        _model.delete(callback);
    }
}