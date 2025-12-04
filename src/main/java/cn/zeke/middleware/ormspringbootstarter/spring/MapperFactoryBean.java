package cn.zeke.middleware.ormspringbootstarter.spring;

import cn.zeke.middleware.ormspringbootstarter.orm.SqlSessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.FactoryBean;

import javax.annotation.Resource;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/**
 * @author zeyuzhao
 * @date 12/4/25 AM9:57
 * @description Description of the Class
 */
public class MapperFactoryBean<T> implements FactoryBean<T> {

    private final Logger logger = LoggerFactory.getLogger(MapperFactoryBean.class);

    private final Class<T> mapperInterface;
    @Resource
    private SqlSessionFactory sqlSessionFactory;

    public MapperFactoryBean(Class<T> mapperClass) {
        this.mapperInterface = mapperClass;
    }

    @Override
    public T getObject() throws Exception {
        InvocationHandler handler = (proxy, method, args) -> {
            logger.info("{Invoke proxy method: {}}", method.getName());
            if ("toString".equals(method.getName())) return null; // 排除Object方法
            try {
                return sqlSessionFactory.openSession().selectOne(mapperInterface.getName() + "." + method.getName(), args[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }

            return method.getReturnType().newInstance();
        };
        return (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{mapperInterface}, handler);
    }

    @Override
    public Class<?> getObjectType() {
        return mapperInterface;
    }
}
