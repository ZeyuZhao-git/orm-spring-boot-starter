package cn.zeke.middleware.ormspringbootstarter.orm;

import java.util.List;

/**
 * @author zeyuzhao
 * @date 12/3/25 PM2:01
 * @description Description of the Class
 */
public interface SqlSession {
    <T> T selectOne(String statement);

    <T> T selectOne(String statement, Object parameter);

    <T> List<T> selectList(String statement);

    <T> List<T> selectList(String statement, Object parameter);

    void close();
}
