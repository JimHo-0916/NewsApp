package com.jim.newsapp.Contract;

public interface SettingsContract {

    interface Model {

        void delete(BaseContract.BaseCallback callback) throws Exception;

    }

    interface View {

    }

    interface Presenter {

        void delete(BaseContract.BaseCallback callback) throws Exception;

    }

}