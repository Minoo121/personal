package jp.co.example.taitter.entity;

public class User {
    private Integer userId;
    private String userName;
    private String userIntro;
    private Integer password;

    public User() {

    }

    public User(Integer userId, String userName, String userIntro, Integer password) {
        this.userId = userId;
        this.userName = userName;
        this.userIntro = userIntro;
        this.password = password;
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
}
