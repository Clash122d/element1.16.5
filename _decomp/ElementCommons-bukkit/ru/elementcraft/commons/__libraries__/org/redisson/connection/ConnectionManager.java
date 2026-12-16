// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ReplicatedServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ClusterServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SentinelServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SingleServerConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.BaseMasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.config.ConfigSupport;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.net.InetSocketAddress;
import java.util.Collection;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import ru.elementcraft.commons.__libraries__.org.redisson.pubsub.PublishSubscribeService;

public interface ConnectionManager
{
    void connect();
    
    PublishSubscribeService getSubscribeService();
    
    RedisURI getLastClusterNode();
    
    int calcSlot(final String p0);
    
    int calcSlot(final ByteBuf p0);
    
    int calcSlot(final byte[] p0);
    
    Collection<MasterSlaveEntry> getEntrySet();
    
    MasterSlaveEntry getEntry(final String p0);
    
    MasterSlaveEntry getEntry(final int p0);
    
    MasterSlaveEntry getWriteEntry(final int p0);
    
    MasterSlaveEntry getReadEntry(final int p0);
    
    MasterSlaveEntry getEntry(final InetSocketAddress p0);
    
    MasterSlaveEntry getEntry(final RedisURI p0);
    
    RedisClient createClient(final NodeType p0, final InetSocketAddress p1, final RedisURI p2, final String p3);
    
    RedisClient createClient(final NodeType p0, final RedisURI p1, final String p2);
    
    MasterSlaveEntry getEntry(final RedisClient p0);
    
    void shutdown();
    
    void shutdown(final long p0, final long p1, final TimeUnit p2);
    
    ServiceManager getServiceManager();
    
    CommandAsyncExecutor createCommandExecutor(final RedissonObjectBuilder p0, final RedissonObjectBuilder.ReferenceType p1);
    
    default ConnectionManager create(final Config configCopy) {
        final BaseConfig<?> cfg = ConfigSupport.getConfig(configCopy);
        ConnectionManager cm = null;
        if (cfg instanceof MasterSlaveServersConfig) {
            cm = new MasterSlaveConnectionManager((BaseMasterSlaveServersConfig<?>)cfg, configCopy);
        }
        else if (cfg instanceof SingleServerConfig) {
            cm = new SingleConnectionManager((SingleServerConfig)cfg, configCopy);
        }
        else if (cfg instanceof SentinelServersConfig) {
            cm = new SentinelConnectionManager((SentinelServersConfig)cfg, configCopy);
        }
        else if (cfg instanceof ClusterServersConfig) {
            cm = new ClusterConnectionManager((ClusterServersConfig)cfg, configCopy);
        }
        else if (cfg instanceof ReplicatedServersConfig) {
            cm = new ReplicatedConnectionManager((ReplicatedServersConfig)cfg, configCopy);
        }
        if (cm == null) {
            throw new IllegalArgumentException("server(s) address(es) not defined!");
        }
        if (!configCopy.isLazyInitialization()) {
            cm.connect();
        }
        return cm;
    }
}
