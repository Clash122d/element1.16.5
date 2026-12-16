// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateError;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;

public final class PgJdbcHelper
{
    public static boolean isUsable(final ServiceRegistry serviceRegistry) {
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        try {
            classLoaderService.classForName("org.postgresql.util.PGobject");
            return true;
        }
        catch (final ClassLoadingException ex) {
            return false;
        }
    }
    
    public static JdbcType getStructJdbcType(final ServiceRegistry serviceRegistry) {
        return createJdbcType(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.PostgreSQLStructPGObjectJdbcType");
    }
    
    public static JdbcType getIntervalJdbcType(final ServiceRegistry serviceRegistry) {
        return createJdbcType(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.PostgreSQLIntervalSecondJdbcType");
    }
    
    public static JdbcType getInetJdbcType(final ServiceRegistry serviceRegistry) {
        return createJdbcType(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.PostgreSQLInetJdbcType");
    }
    
    public static JdbcType getJsonJdbcType(final ServiceRegistry serviceRegistry) {
        return createJdbcType(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.PostgreSQLJsonPGObjectJsonType");
    }
    
    public static JdbcType getJsonbJdbcType(final ServiceRegistry serviceRegistry) {
        return createJdbcType(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.PostgreSQLJsonPGObjectJsonbType");
    }
    
    public static JdbcType createJdbcType(final ServiceRegistry serviceRegistry, final String className) {
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        try {
            final Class<?> clazz = classLoaderService.classForName(className);
            final Constructor<?> constructor = clazz.getConstructor((Class<?>[])new Class[0]);
            return (JdbcType)constructor.newInstance(new Object[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new HibernateError("Class does not have an empty constructor", e);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e2) {
            throw new HibernateError("Could not construct JdbcType", e2);
        }
    }
}
