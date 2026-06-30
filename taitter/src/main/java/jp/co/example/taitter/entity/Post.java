package jp.co.example.taitter.entity;

import java.time.LocalDateTime;

public class Post {
    private Integer postId;
    private Integer userId;
    private String postContent;
    private Integer postGood;
    private LocalDateTime postTime;
    private Boolean decrementFlag;

    public Post() {

    }

    public Post(Integer postId, Integer userId, String postContent, Integer postGood, LocalDateTime postTime,
            Boolean decrementFlag) {
        this.postId = postId;
        this.userId = userId;
        this.postContent = postContent;
        this.postGood = postGood;
        this.postTime = postTime;
        this.decrementFlag = decrementFlag;
    }

    public Integer getPostId() {
        return postId;
    }

    public Boolean getDecrementFlag() {
        return decrementFlag;
    }

    public void setDecrementFlag(Boolean decrementFlag) {
        this.decrementFlag = decrementFlag;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getPostContent() {
        return postContent;
    }

    public void setPostContent(String postContent) {
        this.postContent = postContent;
    }

    public Integer getPostGood() {
        return postGood;
    }

    public void setPostGood(Integer postGood) {
        this.postGood = postGood;
    }

    public LocalDateTime getPostTime() {
        return postTime;
    }

    public void setPostTime(LocalDateTime postTime) {
        this.postTime = postTime;
    }
}
