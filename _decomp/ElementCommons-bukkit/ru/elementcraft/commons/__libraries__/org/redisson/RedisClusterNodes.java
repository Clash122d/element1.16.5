// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ClusterNodesGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.api.ClusterNode;

@Deprecated
public class RedisClusterNodes extends RedisNodes<ClusterNode> implements ClusterNodesGroup
{
    public RedisClusterNodes(final ConnectionManager connectionManager, final ServiceManager serviceManager, final CommandAsyncExecutor commandExecutor) {
        super(connectionManager, serviceManager, commandExecutor);
    }
}
