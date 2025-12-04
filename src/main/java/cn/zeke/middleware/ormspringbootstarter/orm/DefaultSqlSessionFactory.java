package cn.zeke.middleware.ormspringbootstarter.orm;

/**
 * @author zeyuzhao
 * @date 12/3/25 PM2:04
 * @description Description of the Class
 */
public class DefaultSqlSessionFactory implements SqlSessionFactory {
    private final Configuration configuration;

    public DefaultSqlSessionFactory(Configuration configuration) {
        this.configuration = configuration;
    }

    @Override
    public SqlSession openSession() {
        return new DefaultSqlSession(configuration.connection, configuration.mapperElement);
    }
}
