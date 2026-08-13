package com.jim.newsapp.Presenter;

import android.content.ContentResolver;
import android.content.Context;
import android.text.TextUtils;

import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.SearchContract;
import com.jim.newsapp.Model.SearchModel;

import java.util.List;

public class SearchPresenter implements SearchContract.Presenter {

    private SearchModel _model;

    public SearchPresenter(Context contentResolver) throws Exception {
        _model = new SearchModel(contentResolver);
    }

    @Override
    public void getRecycleView(String keyword, String language, String sortBy, int page, int pageSize, BaseContract.BaseCallback<List<NewsBean.Article>> callback) throws Exception {

        if(TextUtils.isEmpty(keyword)){
            callback.onFail("請輸入搜尋關鍵字");
            return;
        }

        _model.getRecycleView(keyword, language, sortBy, page, pageSize, callback);
    }
}