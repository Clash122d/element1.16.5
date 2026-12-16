// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateError;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;

public class OracleJdbcHelper
{
    public static boolean isUsable(final ServiceRegistry serviceRegistry) {
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        try {
            classLoaderService.classForName("oracle.jdbc.OracleConnection");
            return true;
        }
        catch (final ClassLoadingException ex) {
            return false;
        }
    }
    
    public static JdbcTypeConstructor getArrayJdbcTypeConstructor(final ServiceRegistry serviceRegistry) {
        return create(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.OracleArrayJdbcTypeConstructor");
    }
    
    public static JdbcTypeConstructor getNestedTableJdbcTypeConstructor(final ServiceRegistry serviceRegistry) {
        return create(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.OracleNestedTableJdbcTypeConstructor");
    }
    
    public static JdbcType getStructJdbcType(final ServiceRegistry serviceRegistry) {
        return create(serviceRegistry, "ru.elementcraft.commons.__libraries__.org.hibernate.dialect.OracleStructJdbcType");
    }
    
    private static <X> X create(final ServiceRegistry serviceRegistry, final String className) {
        final ClassLoaderService classLoaderService = serviceRegistry.requireService(ClassLoaderService.class);
        try {
            return classLoaderService.classForName(className).getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new HibernateError("Class does not have an empty constructor", e);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException e2) {
            throw new HibernateError("Could not construct JdbcType", e2);
        }
    }
}
