// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.exceptions;

public class JedisClusterOperationException extends JedisException
{
    private static final long serialVersionUID = 8124535086306604887L;
    
    public JedisClusterOperationException(final String message) {
        super(message);
    }
    
    public JedisClusterOperationException(final Throwable cause) {
        super(cause);
    }
    
    public JedisClusterOperationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
