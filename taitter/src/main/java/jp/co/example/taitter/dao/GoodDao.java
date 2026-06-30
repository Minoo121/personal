package jp.co.example.taitter.dao;

import jp.co.example.taitter.entity.Delete;

public interface GoodDao {
    Delete findDeleteFlag(Integer userId, Integer postId);

    void insertDeleteFlag(Integer userId, Integer postId);

    void updateDeleteFlag(Integer userId, Integer postId);

    void updatePostGood(Integer userId, Integer postId, Delete delete);
}
