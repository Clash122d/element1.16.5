// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.redisnode;

import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisClusterSlave;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisClusterMaster;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode.RedisCluster;

public class RedissonClusterNodes extends RedissonBaseNodes implements RedisCluster
{
    public RedissonClusterNodes(final ConnectionManager connectionManager, final CommandAsyncExecutor commandExecutor) {
        super(connectionManager, commandExecutor);
    }
    
    @Override
    public Collection<RedisClusterMaster> getMasters() {
        return this.getNodes(NodeType.MASTER);
    }
    
    @Override
    public RedisClusterMaster getMaster(final String address) {
        return this.getNode(address, NodeType.MASTER);
    }
    
    @Override
    public Collection<RedisClusterSlave> getSlaves() {
        return this.getNodes(NodeType.SLAVE);
    }
    
    @Override
    public RedisClusterSlave getSlave(final String address) {
        return this.getNode(address, NodeType.SLAVE);
    }
}
