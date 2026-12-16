// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.executors;

import me.yic.xc_libs.redis.jedis.CommandObject;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import me.yic.xc_libs.redis.jedis.Connection;

public class SimpleCommandExecutor implements CommandExecutor
{
    protected final Connection connection;
    
    public SimpleCommandExecutor(final Connection connection) {
        this.connection = connection;
    }
    
    @Override
    public void close() {
        IOUtils.closeQuietly(this.connection);
    }
    
    @Override
    public final <T> T executeCommand(final CommandObject<T> commandObject) {
        return this.connection.executeCommand(commandObject);
    }
}
