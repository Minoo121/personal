package jp.co.example.taitter.dao;

import java.util.List;

import jp.co.example.taitter.entity.Post;
import jp.co.example.taitter.entity.UserAndPost;

public interface PostDao {
    List<UserAndPost> findAllPost();

    List<UserAndPost> findpostContentPost(String postContent);

    List<UserAndPost> findOnlyPost(String UserName);

    Post findOnlyPost(Integer postId);

    void insertPost(Integer userId, String postContent);
}
