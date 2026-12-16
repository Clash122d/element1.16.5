// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.providers;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.Connection;

public class ManagedConnectionProvider implements ConnectionProvider
{
    private Connection connection;
    
    public final void setConnection(final Connection connection) {
        this.connection = connection;
    }
    
    @Override
    public void close() {
    }
    
    @Override
    public final Connection getConnection() {
        return this.connection;
    }
    
    @Override
    public final Connection getConnection(final CommandArguments args) {
        return this.connection;
    }
}
