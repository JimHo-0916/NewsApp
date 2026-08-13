package com.jim.newsapp.View;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.jim.newsapp.Adapter.NewsAdapter;
import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.MainActivity;
import com.jim.newsapp.Presenter.SearchPresenter;
import com.jim.newsapp.R;
import com.jim.newsapp.databinding.ActivitySearchBinding;

import java.util.List;

public class SearchActivity extends BaseActivity {

    private ActivitySearchBinding _binding;
    private SearchPresenter _presenter;
    private NewsAdapter newsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivitySearchBinding.inflate(getLayoutInflater());
        setContentView(_binding.getRoot());

        try {
            init();
            _presenter = new SearchPresenter(this);
        } catch (Exception e) {
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }


    }

    private void init() {

        setToolbar(_binding.toolbar, "");

        _binding.etSearch.setOnKeyListener(etSearch_OnKeyListener);

        _binding.btnSearch.setOnClickListener(btnSearch_OnClickListener);

        newsAdapter = new NewsAdapter();

        newsAdapter.setOnItemClickListener(newAdapter_onItemClickListener);

        _binding.recyclerViewSearch.setAdapter(newsAdapter);

    }

    private View.OnKeyListener etSearch_OnKeyListener = new View.OnKeyListener() {
        @Override
        public boolean onKey(View v, int keyCode, KeyEvent event) {
            if (keyCode == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP) {
                try {
                    setRecyclerView();
                } catch (Exception e) {
                    String ex = getCompleteExceptionMessage(e);
                    erralertDialog(ex);
                    e.printStackTrace();
                }
                return true;
            }
            return false;
        }
    };

    private final View.OnClickListener btnSearch_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            setRecyclerView();
        }
    };

    private final NewsAdapter.OnItemClickListener newAdapter_onItemClickListener = new NewsAdapter.OnItemClickListener() {
        @Override
        public void onItemClick(int position) {

            Intent intent =
                    new Intent(
                            SearchActivity.this,
                            NewsDetailActivity.class
                    );

            NewsBean.Article news = newsAdapter.get(position);

            String json = new Gson().toJson(news);
            intent.putExtra("newsBean", json);

            startActivity(intent);

        }
    };

    private void setRecyclerView() {
        try {
            showProgress(getString(R.string.Loading));
            _presenter.getRecycleView(_binding.etSearch.getText().toString().trim(),"en","publishedAt", 1, 20, new BaseContract.BaseCallback<List<NewsBean.Article>>() {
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