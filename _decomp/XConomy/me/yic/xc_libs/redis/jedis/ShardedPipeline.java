// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.providers.ConnectionProvider;
import me.yic.xc_libs.redis.jedis.util.IOUtils;
import java.util.regex.Pattern;
import me.yic.xc_libs.redis.jedis.util.Hashing;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import java.util.List;
import me.yic.xc_libs.redis.jedis.providers.ShardedConnectionProvider;

public class ShardedPipeline extends MultiNodePipelineBase
{
    private final ShardedConnectionProvider provider;
    private AutoCloseable closeable;
    
    public ShardedPipeline(final List<HostAndPort> shards, final JedisClientConfig clientConfig) {
        this(new ShardedConnectionProvider(shards, clientConfig));
        this.closeable = this.provider;
    }
    
    public ShardedPipeline(final ShardedConnectionProvider provider) {
        super(new ShardedCommandObjects(provider.getHashingAlgo()));
        this.closeable = null;
        this.provider = provider;
    }
    
    public ShardedPipeline(final List<HostAndPort> shards, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig, final Hashing algo, final Pattern tagPattern) {
        this(new ShardedConnectionProvider(shards, clientConfig, poolConfig, algo), tagPattern);
        this.closeable = this.provider;
    }
    
    public ShardedPipeline(final ShardedConnectionProvider provider, final Pattern tagPattern) {
        super(new ShardedCommandObjects(provider.getHashingAlgo(), tagPattern));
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
        return this.provider.getNode(((ShardedCommandArguments)args).getKeyHash());
    }
    
    @Override
    protected Connection getConnection(final HostAndPort nodeKey) {
        return this.provider.getConnection(nodeKey);
    }
    
    public void prepareGraphCommands() {
        super.prepareGraphCommands(this.provider);
    }
}
