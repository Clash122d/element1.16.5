// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.sql.NClob;
import java.sql.Clob;

public class SerializableNClobProxy extends SerializableClobProxy
{
    private static final Class<?>[] PROXY_INTERFACES;
    
    protected SerializableNClobProxy(final Clob clob) {
        super(clob);
    }
    
    public static NClob generateProxy(final NClob nclob) {
        return (NClob)Proxy.newProxyInstance(getProxyClassLoader(), SerializableNClobProxy.PROXY_INTERFACES, new SerializableNClobProxy(nclob));
    }
    
    public static ClassLoader getProxyClassLoader() {
        return SerializableClobProxy.getProxyClassLoader();
    }
    
    static {
        PROXY_INTERFACES = new Class[] { NClob.class, WrappedNClob.class };
    }
}
