package com.jim.newsapp.View;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.jim.newsapp.Contract.BaseContract;
import com.jim.newsapp.Presenter.SettingsPresenter;
import com.jim.newsapp.Utils.SettingsManager;
import com.jim.newsapp.databinding.ActivitySettingsBinding;

public class SettingsActivity extends BaseActivity {

    private ActivitySettingsBinding _binding;
    private SettingsPresenter _presenter;
    private SettingsManager settingsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(_binding.getRoot());

        try {
            init();
            _presenter = new SettingsPresenter(this);

            _binding.switchDarkMode.setChecked(settingsManager.isDarkMode());

            _binding.switchNotification.setChecked(settingsManager.isNotificationEnabled());

            // 預設分類
            updateCategoryText(settingsManager.getCategory());

            _binding.tvVersion.setText(getPackageManager().getPackageInfo(getPackageName(), 0).versionName);

        } catch (Exception e) {
            String ex = getCompleteExceptionMessage(e);
            erralertDialog(ex);
            e.printStackTrace();
        }
    }

    private void init() {
        setToolbar(_binding.toolbar, "");

        settingsManager = new SettingsManager(this);

        _binding.tvDefaultCategory.setOnClickListener(tvDefaultCategory_OnClickListener);

        _binding.switchDarkMode.setOnCheckedChangeListener(switchDarkMode_OnCheckedChangeListener);

        _binding.switchNotification.setOnCheckedChangeListener(switchNotification_OnCheckedChangeListener);

        _binding.tvClearFavorite.setOnClickListener(tvClearFavorite_OnClickListener);

        _binding.layoutAbout.setOnClickListener(layoutAbout_OnClickListener);

    }

    private final MaterialSwitch.OnCheckedChangeListener switchDarkMode_OnCheckedChangeListener = new MaterialSwitch.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean isChecked) {

            settingsManager.setDarkMode(
                    isChecked
            );

            if (isChecked) {

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                );

            } else {

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO
                );

            }

        }
    };

    private final MaterialSwitch.OnCheckedChangeListener switchNotification_OnCheckedChangeListener = new MaterialSwitch.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean isChecked) {
            settingsManager
                    .setNotificationEnabled(
                            isChecked
                    );

            Toast.makeText(SettingsActivity.this, isChecked ? "已開啟新聞通知" : "已關閉新聞通知", Toast.LENGTH_SHORT).show();

        }
    };


    private final View.OnClickListener tvDefaultCategory_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            showCategoryDialog();
        }
    };

    private final View.OnClickListener tvClearFavorite_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            try {
                _presenter.delete(new BaseContract.BaseCallback() {
                    @Override
                    public void onFail(String message) {
                        showErrMsg(false,message);
                    }

                    @Override
                    public void onSuccess(Object o) {
                        Toast.makeText(SettingsActivity.this,"清除成功",Toast.LENGTH_SHORT).show();
                    }
                });
            }catch (Exception e){
                String ex = getCompleteExceptionMessage(e);
                erralertDialog(ex);
                e.printStackTrace();
            }
        }
    };

    private final View.OnClickListener layoutAbout_OnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            showAboutDialog();
        }
    };

    /**
     * 顯示分類選擇
     */
    private void showCategoryDialog() {

        String[] categories = {
                "一般",
                "科技",
                "商業",
                "娛樂",
                "健康",
                "科學",
                "運動"
        };


        String[] values = {
                "general",
                "technology",
                "business",
                "entertainment",
                "health",
                "science",
                "sports"
        };


        String currentCategory =
                settingsManager.getCategory();


        int checkedItem = 0;

        for (int i = 0; i < values.length; i++) {

            if (values[i].equals(currentCategory)) {

                checkedItem = i;

                break;

            }

        }


        new AlertDialog.Builder(this)
                .setTitle("預設新聞分類")
                .setSingleChoiceItems(
                        categories,
                        checkedItem,
                        (dialog, which) -> {

                            String category =
                                    values[which];

                            settingsManager.setCategory(category);

                            updateCategoryText(category);

                            dialog.dismiss();

                        }
                )
                .show();

    }

    /**
     * 更新分類文字
     */
    private void updateCategoryText(
            String category) {

        String text;

        switch (category) {

            case "technology":
                text = "科技";
                break;

            case "business":
                text = "商業";
                break;

            case "entertainment":
                text = "娛樂";
                break;

            case "health":
                text = "健康";
                break;

            case "science":
                text = "科學";
                break;

            case "sports":
                text = "運動";
                break;

            case "general":
            default:
                text = "一般";
                break;

        }

        _binding.tvDefaultCategory.setText(text);

    }

    /**
     * 顯示關於 App
     */
    private void showAboutDialog() {
        try {
            new AlertDialog.Builder(this)
                    .setTitle("News App")
                    .setMessage(
                            "新聞閱讀 App\n\n" +
                                    "使用 Retrofit 串接新聞 API\n" +
                                    "使用 MVP 架構\n" +
                                    "使用 Glide 載入新聞圖片\n\n" +
                                    "Version " +
                                    getPackageManager().getPackageInfo(getPackageName(), 0).versionName
                    )
                    .setPositiveButton(
                            "確定",
                            null
                    )
                    .show();
        } catch (Exception e) {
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