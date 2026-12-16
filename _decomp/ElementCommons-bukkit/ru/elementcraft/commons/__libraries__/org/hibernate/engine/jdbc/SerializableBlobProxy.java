// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Method;
import java.sql.Blob;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;

public class SerializableBlobProxy implements InvocationHandler, Serializable
{
    private static final Class<?>[] PROXY_INTERFACES;
    private final transient Blob blob;
    
    private SerializableBlobProxy(final Blob blob) {
        this.blob = blob;
    }
    
    public Blob getWrappedBlob() {
        if (this.blob == null) {
            throw new IllegalStateException("Blobs may not be accessed after serialization");
        }
        return this.blob;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        if ("getWrappedBlob".equals(method.getName())) {
            return this.getWrappedBlob();
        }
        try {
            return method.invoke(this.getWrappedBlob(), args);
        }
        catch (final AbstractMethodError e) {
            throw new HibernateException("The JDBC driver does not implement the method: " + method, (Throwable)e);
        }
        catch (final InvocationTargetException e2) {
            throw e2.getTargetException();
        }
    }
    
    public static Blob generateProxy(final Blob blob) {
        return (Blob)Proxy.newProxyInstance(getProxyClassLoader(), SerializableBlobProxy.PROXY_INTERFACES, new SerializableBlobProxy(blob));
    }
    
    public static ClassLoader getProxyClassLoader() {
        return WrappedBlob.class.getClassLoader();
    }
    
    static {
        PROXY_INTERFACES = new Class[] { Blob.class, WrappedBlob.class, Serializable.class };
    }
}
