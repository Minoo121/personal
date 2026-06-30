package jp.co.example.taitter.entity;

import java.time.LocalDateTime;

public class UserAndPost {
    private Integer postId;
    private String postContent;
    private Integer postGood;
    private LocalDateTime postTime;
    private Integer userId;
    private String userName;
    private String userIntro;
    private Integer password;
    // 時間差
    private String elapsed;
    // デクリメントフラグ
    private Boolean deleteFlag;

    public UserAndPost() {

    }

    public UserAndPost(Integer postId, String postContent, Integer postGood, LocalDateTime postTime, Integer userId,
            String userName, String userIntro, Integer password, Boolean deleteFlag) {
        this.postId = postId;
        this.postContent = postContent;
        this.postGood = postGood;
        this.postTime = postTime;
        this.userId = userId;
        this.userName = userName;
        this.userIntro = userIntro;
        this.password = password;
        this.deleteFlag = deleteFlag;
    }

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public String getPostContent() {
        return postContent;
    }

    public String getElapsed() {
        return elapsed;
    }

    public void setElapsed(String elapsed) {
        this.elapsed = elapsed;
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

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserIntro() {
        return userIntro;
    }

    public void setUserIntro(String userIntro) {
        this.userIntro = userIntro;
    }

    public Integer getPassword() {
        return password;
    }

    public void setPassword(Integer password) {
        this.password = password;
    }

    public LocalDateTime getPostTime() {
        return postTime;
    }

    public void setPostTime(LocalDateTime postTime) {
        this.postTime = postTime;
    }

    public Boolean getDeleteFlag() {
        return deleteFlag;
    }

    public void setDeleteFlag(Boolean deleteFlag) {
        this.deleteFlag = deleteFlag;
    }

}
