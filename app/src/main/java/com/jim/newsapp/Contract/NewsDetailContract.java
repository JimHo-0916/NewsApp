package com.jim.newsapp.Contract;

import com.jim.newsapp.Bean.FavoriteBean;

public interface NewsDetailContract {

    interface Model {

        void checkFavorite(String url, BaseContract.BaseCallback<Boolean> callback) throws Exception;

        void insertFavorite(FavoriteBean bean, BaseContract.BaseCallback callback) throws Exception;

        void deleteFavorite(String url, BaseContract.BaseCallback callback) throws Exception;

    }

    interface View {

    }

    public interface Presenter {

        void checkFavorite(String url, BaseContract.BaseCallback<Boolean> callback) throws Exception;

        void insertFavorite(FavoriteBean bean, BaseContract.BaseCallback callback) throws Exception;

        void deleteFavorite(String url, BaseContract.BaseCallback callback) throws Exception;

    }

}