package com.jim.newsapp.View;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.jim.newsapp.Bean.FavoriteBean;
import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Presenter.NewsDetailPresenter;
import com.jim.newsapp.R;
import com.jim.newsapp.Utils.Utils;
import com.jim.newsapp.databinding.ActivityNewsDetailBinding;

public class NewsDetailActivity extends BaseActivity {

    private ActivityNewsDetailBinding _binding;
    private NewsDetailPresenter _presenter;
    private NewsBean.Article article;
    private boolean isFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivityNewsDetailBinding.inflate(getLayoutInflater());
        setContentView(_binding.getRoot());

        try {
            init();
            _presenter = new NewsDetailPresenter(this);
            String json = getIntent().getStringExtra("newsBean");
            article = new Gson().fromJson(json, NewsBean.Article.class);

            showProgress(getString(R.string.Loading));
            _presenter.checkFavorite(article.getUrl(), new BaseContract.BaseCallback<Boolean>() {
                @Override
                public void onFail(String message) {
                    closeProgress();
                    showErrMsg(true, message);
                }

                @Override
                public void onSuccess(Boolean aBoolean) {
                    closeProgress();

                    isFavorite = aBoolean;

                    _binding.tvTitle.setText(article.getTitle());
                    _binding.tvCategory.setText(article.getSource().getName());
                    _binding.tvDate.setText(Utils.formatNewsDate(article.getPublishedAt()));
                    _binding.tvAuthor.setText("作者：" + article.getAuthor());
                    _binding.tvDescription.setText(article.getDescription());
                    _binding.tvContent.setText(article.getContent());

                    Glide.with(NewsDetailActivity.this)
                            .load(article.getUrlToImage())
                            .placeholder(android.R.drawable.ic_menu_gallery)
                            .error(android.R.drawable.ic_menu_report_image)
                            .centerCrop()
                            .into(_binding.ivNews);
                }
            });

        } catch (Exception e) {
            closeProgress();
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }

    }

    private void init() {

        setToolbar(_binding.toolbar, "");

        _binding.btnFavorite.setOnClickListener(btnFavorite_OnClickListener);

        _binding.btnOpenOriginal.setOnClickListener(btnOpenOriginal_OnClickListener);

    }

    private final View.OnClickListener btnFavorite_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            try {
                if (isFavorite) {
                    _presenter.deleteFavorite(article.getUrl(), new BaseContract.BaseCallback() {
                        @Override
                        public void onFail(String message) {
                            showErrMsg(false, message);
                        }

                        @Override
                        public void onSuccess(Object o) {
                            isFavorite = false;
                            Toast.makeText(
                                    NewsDetailActivity.this,
                                    "已取消收藏",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });
                } else {
                    FavoriteBean favoriteBean = new FavoriteBean();

                    favoriteBean.setTitle(article.getTitle());
                    favoriteBean.setSource(article.getSource().getName());
                    favoriteBean.setAuthor(article.getAuthor());
                    favoriteBean.setDescription(article.getDescription());
                    favoriteBean.setContent(article.getContent());
                    favoriteBean.setImageUrl(article.getUrlToImage());
                    favoriteBean.setNewsUrl(article.getUrl());
                    favoriteBean.setPublishedAt(Utils.formatNewsDate(article.getPublishedAt()));
                    _presenter.insertFavorite(favoriteBean, new BaseContract.BaseCallback() {
                        @Override
                        public void onFail(String message) {
                            showErrMsg(false, message);
                        }

                        @Override
                        public void onSuccess(Object o) {
                            isFavorite = true;
                            Toast.makeText(
                                    NewsDetailActivity.this,
                                    "已加入收藏",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });
                }
            } catch (Exception e) {
                String ex = getCompleteExceptionMessage(e);
                erralertDialog(ex);
                e.printStackTrace();
            }
        }
    };

    private final View.OnClickListener btnOpenOriginal_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            try {
                if (article.getUrl() == null || article.getUrl().isEmpty()) {
                    showErrMsg(false, "找不到新聞網址");
                    return;
                }

                Intent browserIntent =
                        new Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(article.getUrl())
                        );

                startActivity(browserIntent);
            } catch (Exception e) {
                String ex = getCompleteExceptionMessage(e);
                erralertDialog(ex);
                e.printStackTrace();
            }
        }
    };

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