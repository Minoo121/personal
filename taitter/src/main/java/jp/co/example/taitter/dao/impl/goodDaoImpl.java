package jp.co.example.taitter.dao.impl;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import jp.co.example.taitter.dao.GoodDao;
import jp.co.example.taitter.entity.Delete;

@Repository
public class goodDaoImpl implements GoodDao {
    NamedParameterJdbcTemplate jdbcTemplate;
    private final static String SELECT = "SELECT delete_flag "
            + "FROM goods "
            + "WHERE user_id = :userId AND post_id = :postId "
            + "ORDER BY good_id";
    private final static String INSERT = "INSERT INTO goods(user_id, post_id) "
            + "VALUES(:userId, :postId)";
    private final static String UPDATE_POSTFLAG = "UPDATE goods "
            + "SET delete_flag = "
            + "CASE WHEN delete_flag = TRUE "
            + "THEN FALSE ELSE TRUE END "
            + "WHERE post_id = :postId AND user_id = :userId";
    private final static String UPDATE_INCGOOD = "UPDATE posts2 "
            + "SET post_good = post_good + 1 "
            + "WHERE post_id = :postId";
    private final static String UPDATE_DECGOOD = "UPDATE posts2 "
            + "SET  post_good = post_good - 1 "
            + "WHERE post_id = :postId";

    public goodDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Delete findDeleteFlag(Integer userId, Integer postId) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userId", userId);
        param.addValue("postId", postId);
        List<Delete> list = jdbcTemplate.query(SELECT, param, new BeanPropertyRowMapper<Delete>(Delete.class));
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public void insertDeleteFlag(Integer userId, Integer postId) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userId", userId);
        param.addValue("postId", postId);
        jdbcTemplate.update(INSERT, param);
    }

    @Override
    public void updateDeleteFlag(Integer userId, Integer postId) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userId", userId);
        param.addValue("postId", postId);
        jdbcTemplate.update(UPDATE_POSTFLAG, param);
    }

    @Override
    public void updatePostGood(Integer userId, Integer postId, Delete delete) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userId", userId);
        param.addValue("postId", postId);
        if (!delete.getDeleteFlag()) {
            jdbcTemplate.update(UPDATE_INCGOOD, param);
        } else {
            jdbcTemplate.update(UPDATE_DECGOOD, param);
        }
    }

}
