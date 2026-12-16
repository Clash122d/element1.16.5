// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.util.Hashing;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import me.yic.xc_libs.redis.jedis.providers.ShardedConnectionProvider;
import java.util.List;
import java.util.regex.Pattern;

public class JedisSharding extends UnifiedJedis
{
    public static final Pattern DEFAULT_KEY_TAG_PATTERN;
    
    public JedisSharding(final List<HostAndPort> shards) {
        this(new ShardedConnectionProvider(shards));
    }
    
    public JedisSharding(final List<HostAndPort> shards, final JedisClientConfig clientConfig) {
        this(new ShardedConnectionProvider(shards, clientConfig));
    }
    
    public JedisSharding(final List<HostAndPort> shards, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig) {
        this(new ShardedConnectionProvider(shards, clientConfig, poolConfig));
    }
    
    public JedisSharding(final List<HostAndPort> shards, final JedisClientConfig clientConfig, final Hashing algo) {
        this(new ShardedConnectionProvider(shards, clientConfig, algo));
    }
    
    public JedisSharding(final List<HostAndPort> shards, final JedisClientConfig clientConfig, final GenericObjectPoolConfig<Connection> poolConfig, final Hashing algo) {
        this(new ShardedConnectionProvider(shards, clientConfig, poolConfig, algo));
    }
    
    public JedisSharding(final ShardedConnectionProvider provider) {
        super(provider);
    }
    
    public JedisSharding(final ShardedConnectionProvider provider, final Pattern tagPattern) {
        super(provider, tagPattern);
    }
    
    static {
        DEFAULT_KEY_TAG_PATTERN = Pattern.compile("\\{(.+?)\\}");
    }
}
