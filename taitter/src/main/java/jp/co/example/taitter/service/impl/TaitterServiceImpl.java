package jp.co.example.taitter.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.example.taitter.dao.GoodDao;
import jp.co.example.taitter.dao.PostDao;
import jp.co.example.taitter.dao.UserDao;
import jp.co.example.taitter.entity.Delete;
import jp.co.example.taitter.entity.Post;
import jp.co.example.taitter.entity.User;
import jp.co.example.taitter.entity.UserAndPost;
import jp.co.example.taitter.service.TaitterService;

@Service
public class TaitterServiceImpl implements TaitterService {
    PostDao postDao;
    UserDao userDao;
    GoodDao goodDao;

    public TaitterServiceImpl(PostDao postDao, UserDao userDao, GoodDao goodDao) {
        this.postDao = postDao;
        this.userDao = userDao;
        this.goodDao = goodDao;
    }

    @Override
    public List<User> findAllUser() {
        // TODO Auto-generated method stub
        return userDao.findAllUser();
    }

    @Override
    public List<UserAndPost> findAllPost() {
        // TODO Auto-generated method stub
        return postDao.findAllPost();
    }

    @Override
    public List<UserAndPost> findpostContentPost(String postContent) {
        // TODO Auto-generated method stub
        return postDao.findpostContentPost(postContent);
    }

    @Override
    public List<UserAndPost> findOnlyPost(String userName) {
        // TODO Auto-generated method stub
        return postDao.findOnlyPost(userName);
    }

    @Override
    public Post findOnlyPost(Integer postId) {
        // TODO Auto-generated method stub
        return postDao.findOnlyPost(postId);
    }

    @Override
    public void insertPost(Integer userId, String postContent) {
        // TODO Auto-generated method stub
        postDao.insertPost(userId, postContent);
    }

    @Override
    public User findUser(String userName) {
        // TODO Auto-generated method stub
        return userDao.findUser(userName);
    }

    @Override
    public void insertUser(String userName, Integer password) {
        // TODO Auto-generated method stub
        userDao.insertUser(userName, password);
    }

    @Override
    public void updateUser(String befuserName, String aftuserName, Integer password, String userIntro) {
        // TODO Auto-generated method stub

        userDao.updateUser(befuserName, aftuserName, password, userIntro);
    }

    @Override
    public void deleateUser(String userName) {
        // TODO Auto-generated method stub
        userDao.deleateUser(userDao.findUser(userName).getUserId());
    }

    @Override
    public Delete findDeleteFlag(Integer userId, Integer postId) {
        // TODO Auto-generated method stub
        return goodDao.findDeleteFlag(userId, postId);
    }

    @Override
    public void updateDeleteFlag(Integer userId, Integer postId) {
        // TODO Auto-generated method stub
        goodDao.updateDeleteFlag(userId, postId);
    }

    @Override
    public void insertDeleteFlag(Integer userId, Integer postId) {
        // TODO Auto-generated method stub
        goodDao.insertDeleteFlag(userId, postId);
    }

    @Override
    public void updatePostGood(Integer userId, Integer postId, Delete delete) {
        // TODO Auto-generated method stub
        goodDao.updatePostGood(userId, postId, delete);
    }

}
