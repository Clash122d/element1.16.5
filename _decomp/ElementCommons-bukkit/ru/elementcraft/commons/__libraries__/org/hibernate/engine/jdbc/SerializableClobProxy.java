// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Method;
import java.sql.Clob;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;

public class SerializableClobProxy implements InvocationHandler, Serializable
{
    private static final Class<?>[] PROXY_INTERFACES;
    private final transient Clob clob;
    
    protected SerializableClobProxy(final Clob clob) {
        this.clob = clob;
    }
    
    public Clob getWrappedClob() {
        if (this.clob == null) {
            throw new IllegalStateException("Clobs may not be accessed after serialization");
        }
        return this.clob;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        if ("getWrappedClob".equals(method.getName())) {
            return this.getWrappedClob();
        }
        try {
            return method.invoke(this.getWrappedClob(), args);
        }
        catch (final AbstractMethodError e) {
            throw new HibernateException("The JDBC driver does not implement the method: " + method, (Throwable)e);
        }
        catch (final InvocationTargetException e2) {
            throw e2.getTargetException();
        }
    }
    
    public static Clob generateProxy(final Clob clob) {
        return (Clob)Proxy.newProxyInstance(getProxyClassLoader(), SerializableClobProxy.PROXY_INTERFACES, new SerializableClobProxy(clob));
    }
    
    public static ClassLoader getProxyClassLoader() {
        return WrappedClob.class.getClassLoader();
    }
    
    static {
        PROXY_INTERFACES = new Class[] { Clob.class, WrappedClob.class, Serializable.class };
    }
}
