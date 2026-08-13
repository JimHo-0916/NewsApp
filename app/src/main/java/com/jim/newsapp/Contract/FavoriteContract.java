package com.jim.newsapp.Contract;

import com.jim.newsapp.Bean.FavoriteBean;

import java.util.List;

public interface FavoriteContract {

    interface Model {

        void getRecycleView(BaseContract.BaseCallback<List<FavoriteBean>> callback) throws Exception;

    }

    interface View {

    }

    interface Presenter {

        void getRecycleView(BaseContract.BaseCallback<List<FavoriteBean>> callback) throws Exception;

    }

}