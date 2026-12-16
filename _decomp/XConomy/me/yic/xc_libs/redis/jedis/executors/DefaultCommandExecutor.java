// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.executors;

import me.yic.xc_libs.redis.jedis.Connection;
import me.yic.xc_libs.redis.jedis.CommandObject;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import me.yic.xc_libs.redis.jedis.providers.ConnectionProvider;

public class DefaultCommandExecutor implements CommandExecutor
{
    protected final ConnectionProvider provider;
    
    public DefaultCommandExecutor(final ConnectionProvider provider) {
        this.provider = provider;
    }
    
    @Override
    public void close() {
        IOUtils.closeQuietly(this.provider);
    }
    
    @Override
    public final <T> T executeCommand(final CommandObject<T> commandObject) {
        try (final Connection connection = this.provider.getConnection(commandObject.getArguments())) {
            return connection.executeCommand(commandObject);
        }
    }
}
