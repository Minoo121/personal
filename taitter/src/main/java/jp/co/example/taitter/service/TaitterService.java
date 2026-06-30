package jp.co.example.taitter.service;

import java.util.List;

import jp.co.example.taitter.entity.Delete;
import jp.co.example.taitter.entity.Post;
import jp.co.example.taitter.entity.User;
import jp.co.example.taitter.entity.UserAndPost;

public interface TaitterService {
    List<User> findAllUser();

    List<UserAndPost> findAllPost();

    List<UserAndPost> findpostContentPost(String postContent);

    List<UserAndPost> findOnlyPost(String userName);

    Post findOnlyPost(Integer postId);

    void insertPost(Integer userId, String postContent);

    User findUser(String userName);

    void insertUser(String userName, Integer password);

    void updateUser(String befuserName, String aftuserName, Integer password, String userIntro);

    void deleateUser(String userName);

    Delete findDeleteFlag(Integer userId, Integer postId);

    void updateDeleteFlag(Integer userId, Integer postId);

    void insertDeleteFlag(Integer userId, Integer postId);

    void updatePostGood(Integer userId, Integer postId, Delete delete);

}
