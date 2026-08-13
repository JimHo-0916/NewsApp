package com.jim.newsapp.Presenter;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Bean.FavoriteBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.FavoriteContract;
import com.jim.newsapp.Model.FavoriteModel;

import java.util.List;

public class FavoritePresenter implements FavoriteContract.Presenter {

    private FavoriteModel _model;

    public FavoritePresenter(Context contentResolver) throws Exception {
        _model = new FavoriteModel(contentResolver);
    }

    @Override
    public void getRecycleView(BaseContract.BaseCallback<List<FavoriteBean>> callback) throws Exception {
        _model.getRecycleView(callback);
    }
}