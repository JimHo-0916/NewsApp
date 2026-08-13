package com.jim.newsapp.Presenter;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.MainContract;
import com.jim.newsapp.Model.MainModel;

import java.util.List;

public class MainPresenter implements MainContract.Presenter {

    private MainModel _model;

    public MainPresenter(Context contentResolver) throws Exception {
        _model = new MainModel(contentResolver);
    }

    @Override
    public void getRecycleView(String category, int page, int pageSize, BaseContract.BaseCallback<List<NewsBean.Article>> callback) throws Exception {
        _model.getRecycleView(category, page, pageSize, callback);
    }
}