package cn.zeke.middleware.ormspringbootstarter.orm;

/**
 * @author zeyuzhao
 * @date 12/3/25 PM2:01
 * @description Description of the Class
 */
public interface SqlSessionFactory {
    SqlSession openSession();
}
