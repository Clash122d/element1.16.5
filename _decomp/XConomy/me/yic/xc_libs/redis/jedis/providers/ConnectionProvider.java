// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.providers;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.Connection;

public interface ConnectionProvider extends AutoCloseable
{
    Connection getConnection();
    
    Connection getConnection(final CommandArguments p0);
}
