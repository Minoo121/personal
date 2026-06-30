package jp.co.example.taitter.dao.impl;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import jp.co.example.taitter.dao.UserDao;
import jp.co.example.taitter.entity.User;

@Repository
public class UserDaoImpl implements UserDao {
    NamedParameterJdbcTemplate jdbcTemplate;
    private final static String SELECT = "SELECT * "
            + "FROM users2 ";
    private final static String SELECT_ONLY = "SELECT * "
            + "FROM users2 "
            + "WHERE user_name = :userName";
    private final static String INSERT = "INSERT INTO users2(user_name, password) "
            + "VALUES(:userName, :password)";
    private final static String UPDATE = "UPDATE users2 ";
    private final static String DELETE_USER = "DELETE FROM users2 "
            + "WHERE user_id = :userId";
    private final static String DELETE_POST = "DELETE FROM posts2 "
            + "WHERE user_id = :userId";
    private final static String DELETE_good = "DELETE FROM goods "
            + "WHERE user_id = :userId";

    public UserDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<User> findAllUser() {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();

        List<User> list = jdbcTemplate.query(SELECT, param, new BeanPropertyRowMapper<User>(User.class));
        return list.isEmpty() ? null : list;
    }

    @Override
    public User findUser(String userName) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userName", userName);
        List<User> list = jdbcTemplate.query(SELECT_ONLY, param, new BeanPropertyRowMapper<User>(User.class));
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public void insertUser(String userName, Integer password) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userName", userName);
        param.addValue("password", password);
        jdbcTemplate.update(INSERT, param);
    }

    @Override
    public void updateUser(String befUserName, String aftUserName, Integer password, String userIntro) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        String sql = UPDATE + "SET ";
        final String WHERE = "WHERE user_name = :befUserName";
        // sql文にカンマを付けるかの判定
        boolean nameflag = false;
        boolean passflag = false;

        if (!aftUserName.isEmpty()) {
            sql += "user_name = :aftUserName ";
            param.addValue("aftUserName", aftUserName);
            nameflag = true;
        }
        if (password != null) {
            if (nameflag) {
                sql += ", ";
            }
            sql += "password = :password ";
            param.addValue("password", password);
            passflag = true;
        }
        if (!userIntro.isEmpty()) {
            if (passflag || nameflag) {
                sql += ", ";
                passflag = false;
            }
            sql += "user_intro = :userIntro ";
            param.addValue("userIntro", userIntro);
        }
        sql += WHERE;
        param.addValue("befUserName", befUserName);
        jdbcTemplate.update(sql, param);
    }

    @Override
    public void deleateUser(Integer userId) {
        // TODO Auto-generated method stub
        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("userId", userId);
        jdbcTemplate.update(DELETE_good, param);
        jdbcTemplate.update(DELETE_POST, param);
        jdbcTemplate.update(DELETE_USER, param);
    }
}
