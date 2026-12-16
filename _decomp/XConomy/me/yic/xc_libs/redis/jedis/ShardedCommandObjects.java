// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import me.yic.xc_libs.redis.jedis.util.JedisClusterHashTag;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import java.util.regex.Pattern;
import me.yic.xc_libs.redis.jedis.util.Hashing;

public class ShardedCommandObjects extends CommandObjects
{
    private final Hashing algo;
    private final Pattern tagPattern;
    private static final String KEYS_PATTERN_MESSAGE = "Cluster mode only supports KEYS command with pattern containing hash-tag ( curly-brackets enclosed string )";
    private static final String SCAN_PATTERN_MESSAGE = "Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )";
    
    public ShardedCommandObjects(final Hashing algo) {
        this(algo, null);
    }
    
    public ShardedCommandObjects(final Hashing algo, final Pattern tagPattern) {
        this.algo = algo;
        this.tagPattern = tagPattern;
    }
    
    @Override
    protected ShardedCommandArguments commandArguments(final ProtocolCommand command) {
        return new ShardedCommandArguments(this.algo, this.tagPattern, command);
    }
    
    @Override
    public CommandObject<Long> dbSize() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public final CommandObject<Set<String>> keys(final String pattern) {
        if (!JedisClusterHashTag.isClusterCompliantMatchPattern(pattern)) {
            throw new IllegalArgumentException("Cluster mode only supports KEYS command with pattern containing hash-tag ( curly-brackets enclosed string )");
        }
        return new CommandObject<Set<String>>(this.commandArguments(Protocol.Command.KEYS).key(pattern).processKey(pattern), BuilderFactory.STRING_SET);
    }
    
    @Override
    public final CommandObject<Set<byte[]>> keys(final byte[] pattern) {
        if (!JedisClusterHashTag.isClusterCompliantMatchPattern(pattern)) {
            throw new IllegalArgumentException("Cluster mode only supports KEYS command with pattern containing hash-tag ( curly-brackets enclosed string )");
        }
        return new CommandObject<Set<byte[]>>(this.commandArguments(Protocol.Command.KEYS).key(pattern).processKey(pattern), BuilderFactory.BINARY_SET);
    }
    
    @Override
    public final CommandObject<ScanResult<String>> scan(final String cursor) {
        throw new IllegalArgumentException("Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )");
    }
    
    @Override
    public final CommandObject<ScanResult<String>> scan(final String cursor, final ScanParams params) {
        final String match = params.match();
        if (match == null || !JedisClusterHashTag.isClusterCompliantMatchPattern(match)) {
            throw new IllegalArgumentException("Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )");
        }
        return new CommandObject<ScanResult<String>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params).processKey(match), BuilderFactory.SCAN_RESPONSE);
    }
    
    @Override
    public final CommandObject<ScanResult<String>> scan(final String cursor, final ScanParams params, final String type) {
        final String match = params.match();
        if (match == null || !JedisClusterHashTag.isClusterCompliantMatchPattern(match)) {
            throw new IllegalArgumentException("Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )");
        }
        return new CommandObject<ScanResult<String>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params).processKey(match).add(Protocol.Keyword.TYPE).add(type), BuilderFactory.SCAN_RESPONSE);
    }
    
    @Override
    public final CommandObject<ScanResult<byte[]>> scan(final byte[] cursor) {
        throw new IllegalArgumentException("Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )");
    }
    
    @Override
    public final CommandObject<ScanResult<byte[]>> scan(final byte[] cursor, final ScanParams params) {
        final byte[] match = params.binaryMatch();
        if (match == null || !JedisClusterHashTag.isClusterCompliantMatchPattern(match)) {
            throw new IllegalArgumentException("Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )");
        }
        return new CommandObject<ScanResult<byte[]>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params).processKey(match), BuilderFactory.SCAN_BINARY_RESPONSE);
    }
    
    @Override
    public final CommandObject<ScanResult<byte[]>> scan(final byte[] cursor, final ScanParams params, final byte[] type) {
        final byte[] match = params.binaryMatch();
        if (match == null || !JedisClusterHashTag.isClusterCompliantMatchPattern(match)) {
            throw new IllegalArgumentException("Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )");
        }
        return new CommandObject<ScanResult<byte[]>>(this.commandArguments(Protocol.Command.SCAN).add(cursor).addParams(params).processKey(match).add(Protocol.Keyword.TYPE).add(type), BuilderFactory.SCAN_BINARY_RESPONSE);
    }
    
    @Override
    public final CommandObject<Long> waitReplicas(final int replicas, final long timeout) {
        throw new UnsupportedOperationException();
    }
}
