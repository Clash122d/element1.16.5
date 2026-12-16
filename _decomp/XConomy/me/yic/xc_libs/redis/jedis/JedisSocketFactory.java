// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.exceptions.JedisConnectionException;
import java.net.Socket;

public interface JedisSocketFactory
{
    Socket createSocket() throws JedisConnectionException;
}
