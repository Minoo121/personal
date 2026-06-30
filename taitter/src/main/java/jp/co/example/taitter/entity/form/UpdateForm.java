package jp.co.example.taitter.entity.form;

import jakarta.validation.constraints.NotBlank;

public class UpdateForm {
    @NotBlank
    private String befUserName;
    private String aftUserName;
    private Integer newpassword;
    private String userIntro;

    public String getBefUserName() {
        return befUserName;
    }

    public void setBefUserName(String befUserName) {
        this.befUserName = befUserName;
    }

    public String getUserIntro() {
        return userIntro;
    }

    public void setUserIntro(String userIntro) {
        this.userIntro = userIntro;
    }

    public String getAftUserName() {
        return aftUserName;
    }

    public void setAftUserName(String aftUserName) {
        this.aftUserName = aftUserName;
    }

    public Integer getNewpassword() {
        return newpassword;
    }

    public void setNewpassword(Integer newpassword) {
        this.newpassword = newpassword;
    }

}
