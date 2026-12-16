// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.lang.reflect.Proxy;
import java.sql.Clob;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DataHelper;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.io.InputStream;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.CharacterStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.lang.reflect.InvocationHandler;

@Internal
public class ClobProxy implements InvocationHandler
{
    private static final Class<?>[] PROXY_INTERFACES;
    private final CharacterStream characterStream;
    private boolean needsReset;
    
    protected ClobProxy(final String string) {
        this.characterStream = new CharacterStreamImpl(string);
    }
    
    protected ClobProxy(final Reader reader, final long length) {
        this.characterStream = new CharacterStreamImpl(reader, length);
    }
    
    protected long getLength() {
        return this.characterStream.getLength();
    }
    
    protected InputStream getAsciiStream() throws SQLException {
        return new ReaderInputStream(this.getCharacterStream());
    }
    
    protected Reader getCharacterStream() throws SQLException {
        return this.getUnderlyingStream().asReader();
    }
    
    protected CharacterStream getUnderlyingStream() throws SQLException {
        this.resetIfNeeded();
        return this.characterStream;
    }
    
    protected String getSubString(final long start, final int length) {
        final String string = this.characterStream.asString();
        final int endIndex = Math.min((int)start + length, string.length());
        return string.substring((int)start, endIndex);
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        final String methodName = method.getName();
        final int argCount = method.getParameterCount();
        if ("length".equals(methodName) && argCount == 0) {
            return this.getLength();
        }
        if ("getUnderlyingStream".equals(methodName)) {
            return this.getUnderlyingStream();
        }
        if ("getAsciiStream".equals(methodName) && argCount == 0) {
            return this.getAsciiStream();
        }
        if ("getCharacterStream".equals(methodName)) {
            if (argCount == 0) {
                return this.getCharacterStream();
            }
            if (argCount == 2) {
                final long start = (long)args[0];
                if (start < 1L) {
                    throw new SQLException("Start position 1-based; must be 1 or more.");
                }
                if (start > this.getLength()) {
                    throw new SQLException("Start position [" + start + "] cannot exceed overall CLOB length [" + this.getLength());
                }
                final int length = (int)args[1];
                if (length < 0) {
                    throw new SQLException("Length must be great-than-or-equal to zero.");
                }
                return DataHelper.subStream(this.getCharacterStream(), start - 1L, length);
            }
        }
        if ("getSubString".equals(methodName) && argCount == 2) {
            final long start = (long)args[0];
            if (start < 1L) {
                throw new SQLException("Start position 1-based; must be 1 or more.");
            }
            if (start > this.getLength()) {
                throw new SQLException("Start position [" + start + "] cannot exceed overall CLOB length [" + this.getLength());
            }
            final int length = (int)args[1];
            if (length < 0) {
                throw new SQLException("Length must be great-than-or-equal to zero.");
            }
            return this.getSubString(start - 1L, length);
        }
        else {
            if ("free".equals(methodName) && argCount == 0) {
                this.characterStream.release();
                return null;
            }
            if ("toString".equals(methodName) && argCount == 0) {
                return this.toString();
            }
            if ("equals".equals(methodName) && argCount == 1) {
                return proxy == args[0];
            }
            if ("hashCode".equals(methodName) && argCount == 0) {
                return this.hashCode();
            }
            throw new UnsupportedOperationException("Clob may not be manipulated from creating session");
        }
    }
    
    protected void resetIfNeeded() throws SQLException {
        try {
            if (this.needsReset) {
                this.characterStream.asReader().reset();
            }
        }
        catch (final IOException ioe) {
            throw new SQLException("could not reset reader", ioe);
        }
        this.needsReset = true;
    }
    
    public static Clob generateProxy(final String string) {
        return (Clob)Proxy.newProxyInstance(getProxyClassLoader(), ClobProxy.PROXY_INTERFACES, new ClobProxy(string));
    }
    
    public static Clob generateProxy(final Reader reader, final long length) {
        return (Clob)Proxy.newProxyInstance(getProxyClassLoader(), ClobProxy.PROXY_INTERFACES, new ClobProxy(reader, length));
    }
    
    protected static ClassLoader getProxyClassLoader() {
        return ClobImplementer.class.getClassLoader();
    }
    
    static {
        PROXY_INTERFACES = new Class[] { Clob.class, ClobImplementer.class };
    }
}
