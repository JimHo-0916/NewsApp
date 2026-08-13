package com.jim.newsapp.Contract;

import com.jim.newsapp.Bean.NewsBean;

import java.util.List;

public interface MainContract {

    interface Model {

        void getRecycleView(String category, int page, int pageSize, BaseContract.BaseCallback<List<NewsBean.Article>> callback) throws Exception;

    }

    interface View {

    }

    interface Presenter {

        void getRecycleView(String category, int page, int pageSize, BaseContract.BaseCallback<List<NewsBean.Article>> callback) throws Exception;

    }

}