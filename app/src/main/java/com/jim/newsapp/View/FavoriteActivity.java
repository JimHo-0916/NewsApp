package com.jim.newsapp.View;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.jim.newsapp.Adapter.FavoriteAdapter;
import com.jim.newsapp.Adapter.NewsAdapter;
import com.jim.newsapp.Bean.FavoriteBean;
import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.MainActivity;
import com.jim.newsapp.Presenter.FavoritePresenter;
import com.jim.newsapp.R;
import com.jim.newsapp.databinding.ActivityFavoriteBinding;

import java.util.List;

public class FavoriteActivity extends BaseActivity {

    private ActivityFavoriteBinding _binding;
    private FavoritePresenter _presenter;
    private FavoriteAdapter favoriteAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivityFavoriteBinding.inflate(getLayoutInflater());
        setContentView(_binding.getRoot());

        try {
            init();
            _presenter = new FavoritePresenter(this);
            setRecyclerView();
        } catch (Exception e) {
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }
    }

    private void init() {

        setToolbar(_binding.toolbar, "");

        favoriteAdapter = new FavoriteAdapter();

        favoriteAdapter.setOnItemClickListener(favoriteAdapter_onItemClickListener);

        _binding.recyclerViewFavorite.setAdapter(favoriteAdapter);

        _binding.tvFavoriteCount.setText("共" + favoriteAdapter.getItemCount() + "則新聞");

    }

    private final FavoriteAdapter.OnItemClickListener favoriteAdapter_onItemClickListener = new FavoriteAdapter.OnItemClickListener() {
        @Override
        public void onItemClick(int position) {
            Intent intent =
                    new Intent(
                            FavoriteActivity.this,
                            NewsDetailActivity.class
                    );

            FavoriteBean favoriteBean = favoriteAdapter.get(position);

            NewsBean.Article newsBean = new NewsBean.Article();
            NewsBean.Source source = new NewsBean.Source();
            source.setName(favoriteBean.getSource());

            newsBean.setTitle(favoriteBean.getTitle());
            newsBean.setSource(source);
            newsBean.setPublishedAt(favoriteBean.getPublishedAt());
            newsBean.setAuthor(favoriteBean.getAuthor());
            newsBean.setDescription(favoriteBean.getDescription());
            newsBean.setContent(favoriteBean.getContent());
            newsBean.setUrlToImage(favoriteBean.getImageUrl());
            newsBean.setUrl(favoriteBean.getNewsUrl());

            String json = new Gson().toJson(newsBean);
            intent.putExtra("newsBean", json);

            startActivity(intent);

        }
    };

    private void setRecyclerView() {
        try {
            showProgress(getString(R.string.Loading));
            _presenter.getRecycleView(new BaseContract.BaseCallback<List<FavoriteBean>>() {
                @Override
                public void onFail(String message) {
                    closeProgress();
                    showErrMsg(false, message);
                }

                @Override
                public void onSuccess(List<FavoriteBean> data) {
                    closeProgress();
                    runOnUiThread(() -> {
                        favoriteAdapter.setData(data);
                        updateEmptyView();
                    });
                }
            });
        } catch (Exception e) {
            closeProgress();
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }
    }

    /**
     * 更新空資料畫面
     */
    private void updateEmptyView() {

        if (favoriteAdapter.getItemCount() == 0) {

            _binding.layoutEmpty.setVisibility(
                    android.view.View.VISIBLE
            );

            _binding.recyclerViewFavorite.setVisibility(
                    android.view.View.GONE
            );

        } else {

            _binding.layoutEmpty.setVisibility(
                    android.view.View.GONE
            );

            _binding.recyclerViewFavorite.setVisibility(
                    android.view.View.VISIBLE
            );

        }
    }

    //region 返回
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK || keyCode == KeyEvent.KEYCODE_ESCAPE) {
            finish();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
    //endregion
}