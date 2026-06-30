package jp.co.example.taitter.dao;

import java.util.List;

import jp.co.example.taitter.entity.User;

public interface UserDao {
    List<User> findAllUser();

    User findUser(String userName);

    void insertUser(String userName, Integer password);

    void updateUser(String befUserName, String aftUserName, Integer password, String userIntro);

    void deleateUser(Integer userId);

}
