package com.jim.newsapp.Model;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.MainContract;
import com.jim.newsapp.Network.NewsConfig;
import com.jim.newsapp.Utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainModel extends BaseModel implements MainContract.Model {

    public MainModel(Context resolver) throws Exception {
        super(resolver);
    }

    @Override
    public void getRecycleView(String category, int page, int pageSize, BaseContract.BaseCallback<List<NewsBean.Article>> callback) throws Exception {

        Call<NewsBean> call =
                service.getTopHeadlines(
                        NewsConfig.COUNTRY,
                        category,
                        NewsConfig.API_KEY,
                        page,
                        pageSize
                );

        call.enqueue(new Callback<NewsBean>() {
            @Override
            public void onResponse(Call<NewsBean> call, Response<NewsBean> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    if (!response.body().getStatus().equals("ok")) {
                        callback.onFail("取得資料失敗");
                        return;
                    }

                    callback.onSuccess(response.body().getArticles());

                } else {

                    callback.onFail("取得資料失敗");

                }
            }

            @Override
            public void onFailure(Call<NewsBean> call, Throwable t) {

                callback.onFail(t.getMessage());
            }
        });
    }
}