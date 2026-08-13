package com.jim.newsapp.Model;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Bean.FavoriteBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.NewsDetailContract;
import com.jim.newsapp.Database.DBContract;

public class NewsDetailModel extends BaseModel implements NewsDetailContract.Model {

    public NewsDetailModel(Context resolver) throws Exception {
        super(resolver);
    }

    @Override
    public void checkFavorite(String url, BaseContract.BaseCallback<Boolean> callback) throws Exception {

        FavoriteBean bean = helper.queryToBean(DBContract.TABLE_FAVORITE, null, DBContract.COL_NEWS_URL + " = ?", new String[]{url}, "", FavoriteBean.class);

        if (bean == null) {
            callback.onSuccess(false);
            return;
        }

        callback.onSuccess(true);
    }

    @Override
    public void insertFavorite(FavoriteBean bean, BaseContract.BaseCallback callback) throws Exception {

        helper.insert(bean);

        callback.onSuccess(null);
    }

    @Override
    public void deleteFavorite(String url, BaseContract.BaseCallback callback) throws Exception {
        helper.delete(DBContract.TABLE_FAVORITE, DBContract.COL_NEWS_URL + " = ?", new String[]{url});

        callback.onSuccess(null);
    }
}