package com.jim.newsapp.Model;

import android.content.ContentResolver;
import android.content.Context;

import com.jim.newsapp.Bean.FavoriteBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Contract.FavoriteContract;

import java.util.List;

public class FavoriteModel extends BaseModel implements FavoriteContract.Model {

    public FavoriteModel(Context resolver) throws Exception {
        super(resolver);
    }

    @Override
    public void getRecycleView(BaseContract.BaseCallback<List<FavoriteBean>> callback) throws Exception {
        callback.onSuccess(helper.getAll());
    }
}