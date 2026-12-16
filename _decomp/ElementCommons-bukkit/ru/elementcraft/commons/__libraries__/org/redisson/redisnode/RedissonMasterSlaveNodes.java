// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.redisnode;

import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisSlave;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisMaster;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisMasterSlave;

public class RedissonMasterSlaveNodes extends RedissonBaseNodes implements RedisMasterSlave
{
    public RedissonMasterSlaveNodes(final ConnectionManager connectionManager, final CommandAsyncExecutor commandExecutor) {
        super(connectionManager, commandExecutor);
    }
    
    @Override
    public RedisMaster getMaster() {
        final Collection<RedisMaster> list = this.getNodes(NodeType.MASTER);
        if (list.isEmpty()) {
            return null;
        }
        return list.iterator().next();
    }
    
    @Override
    public RedisMaster getMaster(final String address) {
        return this.getNode(address, NodeType.MASTER);
    }
    
    @Override
    public Collection<RedisSlave> getSlaves() {
        return this.getNodes(NodeType.SLAVE);
    }
    
    @Override
    public RedisSlave getSlave(final String address) {
        return this.getNode(address, NodeType.SLAVE);
    }
}
