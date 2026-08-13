package com.jim.newsapp.Bean;

import java.util.List;

/**
 * 新聞 API 資料 Bean
 *
 * 用來接收 News API 回傳的完整 JSON 資料。
 *
 * JSON 結構：
 *
 * {
 *     "status": "ok",
 *     "totalResults": 10,
 *     "articles": [
 *         {
 *             "source": {
 *                 "id": "...",
 *                 "name": "..."
 *             },
 *             "author": "...",
 *             "title": "...",
 *             "description": "...",
 *             "url": "...",
 *             "urlToImage": "...",
 *             "publishedAt": "...",
 *             "content": "..."
 *         }
 *     ]
 * }
 *
 * 注意：
 * 本專案暫時將 API 外層資料、Article、Source
 * 全部集中在同一個 Bean 中，不另外拆 Bean。
 */
public class NewsBean {

    /**
     * API 回傳狀態
     *
     * 例如：
     * "ok"
     * "error"
     */
    private String status;

    /**
     * 符合搜尋條件的新聞總數
     */
    private int totalResults;

    /**
     * 新聞列表
     */
    private List<Article> articles;


    /**
     * 新聞資料
     *
     * 對應 API 的 articles 陣列中的單筆新聞。
     */
    public static class Article {

        /**
         * 新聞來源
         */
        private Source source;

        /**
         * 作者
         */
        private String author;

        /**
         * 新聞標題
         */
        private String title;

        /**
         * 新聞摘要
         */
        private String description;

        /**
         * 新聞原文網址
         */
        private String url;

        /**
         * 新聞圖片網址
         */
        private String urlToImage;

        /**
         * 新聞發布時間
         */
        private String publishedAt;

        /**
         * 新聞內容
         */
        private String content;


        public Source getSource() {
            return source;
        }

        public void setSource(Source source) {
            this.source = source;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getUrlToImage() {
            return urlToImage;
        }

        public void setUrlToImage(String urlToImage) {
            this.urlToImage = urlToImage;
        }

        public String getPublishedAt() {
            return publishedAt;
        }

        public void setPublishedAt(String publishedAt) {
            this.publishedAt = publishedAt;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }


    /**
     * 新聞來源資料
     *
     * 對應 API 中 article.source 的資料。
     */
    public static class Source {

        /**
         * 新聞來源 ID
         */
        private String id;

        /**
         * 新聞來源名稱
         */
        private String name;


        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }


    // =========================
    // NewsBean Getter / Setter
    // =========================

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    public List<Article> getArticles() {
        return articles;
    }

    public void setArticles(List<Article> articles) {
        this.articles = articles;
    }
}
