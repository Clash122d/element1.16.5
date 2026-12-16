// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.regex.Matcher;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import java.util.regex.Pattern;
import me.yic.xc_libs.redis.jedis.util.Hashing;

public class ShardedCommandArguments extends CommandArguments
{
    private final Hashing algo;
    private final Pattern tagPattern;
    private Long keyHash;
    
    public ShardedCommandArguments(final Hashing algo, final ProtocolCommand command) {
        this(algo, null, command);
    }
    
    public ShardedCommandArguments(final Hashing algo, final Pattern tagPattern, final ProtocolCommand command) {
        super(command);
        this.keyHash = null;
        this.algo = algo;
        this.tagPattern = tagPattern;
    }
    
    public Long getKeyHash() {
        return this.keyHash;
    }
    
    @Override
    protected CommandArguments processKey(final byte[] key) {
        final long hash = this.algo.hash(key);
        if (this.keyHash == null) {
            this.keyHash = hash;
        }
        else if (this.keyHash != hash) {
            throw new JedisException("Keys must generate same hash.");
        }
        return this;
    }
    
    @Override
    protected CommandArguments processKey(String key) {
        key = this.getKeyTag(key);
        final long hash = this.algo.hash(key);
        if (this.keyHash == null) {
            this.keyHash = hash;
        }
        else if (this.keyHash != hash) {
            throw new JedisException("Keys must generate same hash.");
        }
        return this;
    }
    
    private String getKeyTag(final String key) {
        if (this.tagPattern != null) {
            final Matcher m = this.tagPattern.matcher(key);
            if (m.find()) {
                return m.group(1);
            }
        }
        return key;
    }
}
