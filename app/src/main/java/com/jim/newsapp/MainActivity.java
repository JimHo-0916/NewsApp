package com.jim.newsapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;

import com.google.gson.Gson;
import com.jim.newsapp.Adapter.NewsAdapter;
import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Presenter.MainPresenter;
import com.jim.newsapp.View.BaseActivity;
import com.jim.newsapp.View.FavoriteActivity;
import com.jim.newsapp.View.NewsDetailActivity;
import com.jim.newsapp.View.SearchActivity;
import com.jim.newsapp.View.SettingsActivity;
import com.jim.newsapp.databinding.ActivityMainBinding;

import java.util.List;

public class MainActivity extends BaseActivity {

    private ActivityMainBinding _binding;
    private MainPresenter _presenter;
    private NewsAdapter newsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(_binding.getRoot());

        try {
            init();
            _presenter = new MainPresenter(this);

//            setRecyclerView("general");
            initBottomNavigation();
        } catch (Exception e) {
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }

    }

    private void init() {

        setToolbar(_binding.toolbar, getString(R.string.app_name));

        _binding.chipAll.setOnClickListener(chipAll_OnClickListener);

        _binding.chipTechnology.setOnClickListener(chipTechnology_OnClickListener);

        _binding.chipBusiness.setOnClickListener(chipBusiness_OnClickListener);

        _binding.chipEntertainment.setOnClickListener(chipEntertainment_OnClickListener);

        _binding.chipSport.setOnClickListener(chipSport_OnClickListener);

        _binding.btnSearch.setOnClickListener(btnSearch_OnClickListener);

        newsAdapter = new NewsAdapter();

        newsAdapter.setOnItemClickListener(newAdapter_onItemClickListener);

        _binding.recyclerViewNews.setAdapter(newsAdapter);

    }

    private final View.OnClickListener chipAll_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            setRecyclerView("general");
        }
    };

    private final View.OnClickListener chipTechnology_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            setRecyclerView("technology");
        }
    };

    private final View.OnClickListener chipBusiness_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            setRecyclerView("business");
        }
    };

    private final View.OnClickListener chipEntertainment_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            setRecyclerView("entertainment");
        }
    };

    private final View.OnClickListener chipSport_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            setRecyclerView("sports");
        }
    };

    private final View.OnClickListener btnSearch_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {

            Intent intent =
                    new Intent(MainActivity.this, SearchActivity.class);

            startActivity(intent);
        }
    };

    private final NewsAdapter.OnItemClickListener newAdapter_onItemClickListener = new NewsAdapter.OnItemClickListener() {
        @Override
        public void onItemClick(int position) {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            NewsDetailActivity.class
                    );

            NewsBean.Article news = newsAdapter.get(position);

            String json = new Gson().toJson(news);
            intent.putExtra("newsBean", json);

            startActivity(intent);

        }
    };

    private void setRecyclerView(String category) {
        try {
            showProgress(getString(R.string.Loading));
            _presenter.getRecycleView(category, 1, 20, new BaseContract.BaseCallback<List<NewsBean.Article>>() {
                @Override
                public void onFail(String message) {
                    closeProgress();
                    showErrMsg(false, message);
                }

                @Override
                public void onSuccess(List<NewsBean.Article> data) {
                    closeProgress();
                    runOnUiThread(() -> newsAdapter.setData(data));
                }
            });
        } catch (Exception e) {
            closeProgress();
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }
    }

    private void initBottomNavigation() {

        _binding.bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.navigation_home) {

                return true;

            } else if (id == R.id.navigation_favorite) {

                Intent intent =
                        new Intent(
                                MainActivity.this,
                                FavoriteActivity.class
                        );

                startActivity(intent);

                return true;

            } else if (id == R.id.navigation_settings) {

                Intent intent =
                        new Intent(
                                MainActivity.this,
                                SettingsActivity.class
                        );

                startActivity(intent);

                return true;

            }

            return false;

        });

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