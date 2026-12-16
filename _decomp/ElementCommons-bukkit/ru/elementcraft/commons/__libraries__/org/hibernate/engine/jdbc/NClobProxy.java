// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.sql.NClob;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class NClobProxy extends ClobProxy
{
    public static final Class<?>[] PROXY_INTERFACES;
    
    protected NClobProxy(final String string) {
        super(string);
    }
    
    protected NClobProxy(final Reader reader, final long length) {
        super(reader, length);
    }
    
    public static NClob generateProxy(final String string) {
        return (NClob)Proxy.newProxyInstance(getProxyClassLoader(), NClobProxy.PROXY_INTERFACES, new NClobProxy(string));
    }
    
    public static NClob generateProxy(final Reader reader, final long length) {
        return (NClob)Proxy.newProxyInstance(getProxyClassLoader(), NClobProxy.PROXY_INTERFACES, new NClobProxy(reader, length));
    }
    
    protected static ClassLoader getProxyClassLoader() {
        return NClobImplementer.class.getClassLoader();
    }
    
    static {
        PROXY_INTERFACES = new Class[] { NClob.class, NClobImplementer.class };
    }
}
