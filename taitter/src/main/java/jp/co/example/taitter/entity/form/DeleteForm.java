package jp.co.example.taitter.entity.form;

import jakarta.validation.constraints.NotBlank;

public class DeleteForm {
    @NotBlank
    private String userName;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
