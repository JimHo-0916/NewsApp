package com.jim.newsapp.Bean;

/**
 * 收藏新聞資料 Bean
 *
 * <p>
 * 用來存放使用者收藏的新聞資料，
 * 對應 SQLite 的 favorite_news 資料表。
 * </p>
 */
public class FavoriteBean {

    /**
     * 收藏資料的資料庫 ID
     */
    private long id;

    /**
     * 新聞標題
     */
    private String title;

    /**
     * 新聞來源
     */
    private String source;

    /**
     * 新聞作者
     */
    private String author;

    /**
     * 新聞摘要
     */
    private String description;

    /**
     * 新聞內容
     */
    private String content;

    /**
     * 新聞圖片網址
     */
    private String imageUrl;

    /**
     * 新聞原文網址
     */
    private String newsUrl;

    /**
     * 新聞發布時間
     */
    private String publishedAt;


    /**
     * 取得資料庫 ID
     *
     * @return 收藏資料 ID
     */
    public long getId() {
        return id;
    }


    /**
     * 設定資料庫 ID
     *
     * @param id 收藏資料 ID
     */
    public void setId(long id) {
        this.id = id;
    }


    /**
     * 取得新聞標題
     *
     * @return 新聞標題
     */
    public String getTitle() {
        return title;
    }


    /**
     * 設定新聞標題
     *
     * @param title 新聞標題
     */
    public void setTitle(String title) {
        this.title = title;
    }


    /**
     * 取得新聞來源
     *
     * @return 新聞來源
     */
    public String getSource() {
        return source;
    }


    /**
     * 設定新聞來源
     *
     * @param source 新聞來源
     */
    public void setSource(String source) {
        this.source = source;
    }


    /**
     * 取得新聞作者
     *
     * @return 新聞作者
     */
    public String getAuthor() {
        return author;
    }


    /**
     * 設定新聞作者
     *
     * @param author 新聞作者
     */
    public void setAuthor(String author) {
        this.author = author;
    }


    /**
     * 取得新聞摘要
     *
     * @return 新聞摘要
     */
    public String getDescription() {
        return description;
    }


    /**
     * 設定新聞摘要
     *
     * @param description 新聞摘要
     */
    public void setDescription(String description) {
        this.description = description;
    }


    /**
     * 取得新聞內容
     *
     * @return 新聞內容
     */
    public String getContent() {
        return content;
    }


    /**
     * 設定新聞內容
     *
     * @param content 新聞內容
     */
    public void setContent(String content) {
        this.content = content;
    }


    /**
     * 取得新聞圖片網址
     *
     * @return 新聞圖片網址
     */
    public String getImageUrl() {
        return imageUrl;
    }


    /**
     * 設定新聞圖片網址
     *
     * @param imageUrl 新聞圖片網址
     */
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }


    /**
     * 取得新聞原文網址
     *
     * @return 新聞原文網址
     */
    public String getNewsUrl() {
        return newsUrl;
    }


    /**
     * 設定新聞原文網址
     *
     * @param newsUrl 新聞原文網址
     */
    public void setNewsUrl(String newsUrl) {
        this.newsUrl = newsUrl;
    }


    /**
     * 取得新聞發布時間
     *
     * @return 新聞發布時間
     */
    public String getPublishedAt() {
        return publishedAt;
    }


    /**
     * 設定新聞發布時間
     *
     * @param publishedAt 新聞發布時間
     */
    public void setPublishedAt(String publishedAt) {
        this.publishedAt = publishedAt;
    }
}
