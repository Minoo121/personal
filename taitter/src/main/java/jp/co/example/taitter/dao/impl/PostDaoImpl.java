package jp.co.example.taitter.dao.impl;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import jp.co.example.taitter.dao.PostDao;
import jp.co.example.taitter.entity.Post;
import jp.co.example.taitter.entity.UserAndPost;

@Repository
public class PostDaoImpl implements PostDao {
    NamedParameterJdbcTemplate jdbcTemplate;
    private final static String SELECT = "SELECT * "
            + "FROM posts2 p JOIN users2 u "
            + "ON p.user_id = u.user_id "
            + "ORDER BY post_id";
    private final static String SELECT_POST_INFO = "SELECT * "
            + "FROM posts2 p JOIN users2 u "
            + "ON p.user_id = u.user_id "
            + "WHERE post_content LIKE :postContent";
    private final static String SELECT_USER_ONLY = "SELECT * "
            + "FROM posts2 p JOIN users2 u "
            + "ON p.user_id = u.user_id "
            + "WHERE user_name = :userName";
    private final static String SELECT_POSTID = "SELECT * "
            + "FROM posts2 "
            + "WHERE post_id = :postId";
    private final static String INSERT_POST = "INSERT INTO posts2(user_id, post_content) "
            + "VALUES(:userId, :postContent)";


    public PostDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<UserAndPost> findAllPost() {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        return jdbcTemplate.query(SELECT, param, new BeanPropertyRowMapper<UserAndPost>(UserAndPost.class));
    }

    @Override
    public List<UserAndPost> findpostContentPost(String postContent) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("postContent", "%" + postContent + "%");
        return jdbcTemplate.query(SELECT_POST_INFO, param, new BeanPropertyRowMapper<UserAndPost>(UserAndPost.class));
    }

    @Override
    public List<UserAndPost> findOnlyPost(String userName) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userName", userName);
        return jdbcTemplate.query(SELECT_USER_ONLY, param, new BeanPropertyRowMapper<UserAndPost>(UserAndPost.class));
    }

    @Override
    public Post findOnlyPost(Integer postId) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("postId", postId);
        List<Post> list = jdbcTemplate.query(SELECT_POSTID, param, new BeanPropertyRowMapper<Post>(Post.class));
        return list.get(0);
    }

    @Override
    public void insertPost(Integer userId, String postContent) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userId", userId);
        param.addValue("postContent", postContent);
        jdbcTemplate.update(INSERT_POST, param);
    }


}
