// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.exceptions;

public class JedisAccessControlException extends JedisDataException
{
    public JedisAccessControlException(final String message) {
        super(message);
    }
    
    public JedisAccessControlException(final Throwable cause) {
        super(cause);
    }
    
    public JedisAccessControlException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
