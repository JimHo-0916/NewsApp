package com.jim.newsapp.Network;

import com.jim.newsapp.Bean.NewsBean;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface NewsService {

    @GET("v2/top-headlines")
    Call<NewsBean> getTopHeadlines(

            @Query("country")
            String country,

            @Query("category")
            String category,

            @Query("apiKey")
            String apiKey,

            @Query("page")
            int page,

            @Query("pageSize")
            int pageSize

    );

    @GET("v2/everything")
    Call<NewsBean> searchNews(

            @Query("q")
            String keyword,

            @Query("language")
            String language,

            @Query("sortBy")
            String sortBy,

            @Query("apiKey")
            String apiKey,

            @Query("page")
            int page,

            @Query("pageSize")
            int pageSize

    );

}
