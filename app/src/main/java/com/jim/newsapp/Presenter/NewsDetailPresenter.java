package com.jim.newsapp.Presenter;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Bean.FavoriteBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.NewsDetailContract;
import com.jim.newsapp.Model.NewsDetailModel;

public class NewsDetailPresenter implements NewsDetailContract.Presenter {

    private NewsDetailModel _model;

    public NewsDetailPresenter(Context contentResolver) throws Exception {
        _model = new NewsDetailModel(contentResolver);
    }

    @Override
    public void checkFavorite(String url, BaseContract.BaseCallback<Boolean> callback) throws Exception {
        if (url == null || url.isEmpty()) {
            callback.onFail("未找到新聞網址");
            return;
        }
        _model.checkFavorite(url, callback);
    }

    @Override
    public void insertFavorite(FavoriteBean bean, BaseContract.BaseCallback callback) throws Exception {
        _model.insertFavorite(bean, callback);
    }

    @Override
    public void deleteFavorite(String url, BaseContract.BaseCallback callback) throws Exception {
        if (url == null || url.isEmpty()) {
            callback.onFail("未找到新聞網址");
            return;
        }
        _model.deleteFavorite(url, callback);
    }
}