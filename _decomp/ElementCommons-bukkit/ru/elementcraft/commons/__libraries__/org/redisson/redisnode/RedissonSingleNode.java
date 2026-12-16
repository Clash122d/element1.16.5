// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.redisnode;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisMaster;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSingle;

public class RedissonSingleNode extends RedissonBaseNodes implements RedisSingle
{
    public RedissonSingleNode(final ConnectionManager connectionManager, final CommandAsyncExecutor commandExecutor) {
        super(connectionManager, commandExecutor);
    }
    
    @Override
    public RedisMaster getInstance() {
        final Collection<RedisMaster> list = this.getNodes(NodeType.MASTER);
        return list.iterator().next();
    }
}
