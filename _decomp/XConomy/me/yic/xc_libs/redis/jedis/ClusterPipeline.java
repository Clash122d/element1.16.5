// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.providers.ConnectionProvider;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.providers.ClusterConnectionProvider;

public class ClusterPipeline extends MultiNodePipelineBase
{
    private final ClusterConnectionProvider provider;
    private AutoCloseable closeable;
    
    public ClusterPipeline(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig) {
        this(new ClusterConnectionProvider(clusterNodes, clientConfig));
        this.closeable = this.provider;
    }
    
    public ClusterPipeline(final Set<HostAndPort> clusterNodes, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(new ClusterConnectionProvider(clusterNodes, clientConfig, poolConfig));
        this.closeable = this.provider;
    }
    
    public ClusterPipeline(final ClusterConnectionProvider provider) {
        super(new ClusterCommandObjects());
        this.closeable = null;
        this.provider = provider;
    }
    
    @Override
    public void close() {
        try {
            super.close();
        }
        finally {
            IOUtils.closeQuietly(this.closeable);
        }
    }
    
    @Override
    protected HostAndPort getNodeKey(final CommandArguments args) {
        return this.provider.getNode(((ClusterCommandArguments)args).getCommandHashSlot());
    }
    
    @Override
    protected Connection getConnection(final HostAndPort nodeKey) {
        return this.provider.getConnection(nodeKey);
    }
    
    public void prepareGraphCommands() {
        super.prepareGraphCommands(this.provider);
    }
}
