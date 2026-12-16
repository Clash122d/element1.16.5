// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationResult;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationBuilder;
import java.util.List;
import me.yic.xc_libs.redis.jedis.search.SearchResult;
import me.yic.xc_libs.redis.jedis.search.Query;
import me.yic.xc_libs.redis.jedis.search.Schema;
import me.yic.xc_libs.redis.jedis.search.IndexOptions;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import me.yic.xc_libs.redis.jedis.util.JedisClusterHashTag;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;

public class ClusterCommandObjects extends CommandObjects
{
    private static final String CLUSTER_UNSUPPORTED_MESSAGE = "Not supported in cluster mode.";
    private static final String KEYS_PATTERN_MESSAGE = "Cluster mode only supports KEYS command with pattern containing hash-tag ( curly-brackets enclosed string )";
    private static final String SCAN_PATTERN_MESSAGE = "Cluster mode only supports SCAN command with MATCH pattern containing hash-tag ( curly-brackets enclosed string )";
    
    @Override
    protected ClusterCommandArguments commandArguments(final ProtocolCommand command) {
        return new ClusterCommandArguments(command);
    }
    
    @Override
    public CommandObject<Long> dbSize() {
        throw new UnsupportedOperationException("Not supported in cluster mode.");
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
        throw new UnsupportedOperationException("Not supported in cluster mode.");
    }
    
    private <T> CommandObject<T> processSearchCommand(final String indexName, final CommandObject<T> command) {
        command.getArguments().processKey(indexName);
        return command;
    }
    
    @Override
    public final CommandObject<String> ftCreate(final String indexName, final IndexOptions indexOptions, final Schema schema) {
        return this.processSearchCommand(indexName, super.ftCreate(indexName, indexOptions, schema));
    }
    
    @Override
    public final CommandObject<String> ftAlter(final String indexName, final Schema schema) {
        return this.processSearchCommand(indexName, super.ftAlter(indexName, schema));
    }
    
    @Override
    public final CommandObject<SearchResult> ftSearch(final String indexName, final Query query) {
        return this.processSearchCommand(indexName, super.ftSearch(indexName, query));
    }
    
    @Override
    public final CommandObject<SearchResult> ftSearch(final byte[] indexName, final Query query) {
        final CommandObject<SearchResult> command = super.ftSearch(indexName, query);
        command.getArguments().processKey(indexName);
        return command;
    }
    
    @Override
    public CommandObject<String> ftExplain(final String indexName, final Query query) {
        return this.processSearchCommand(indexName, super.ftExplain(indexName, query));
    }
    
    @Override
    public CommandObject<List<String>> ftExplainCLI(final String indexName, final Query query) {
        return this.processSearchCommand(indexName, super.ftExplainCLI(indexName, query));
    }
    
    @Override
    public CommandObject<AggregationResult> ftAggregate(final String indexName, final AggregationBuilder aggr) {
        return this.processSearchCommand(indexName, super.ftAggregate(indexName, aggr));
    }
    
    @Override
    public CommandObject<AggregationResult> ftCursorRead(final String indexName, final long cursorId, final int count) {
        return this.processSearchCommand(indexName, super.ftCursorRead(indexName, cursorId, count));
    }
    
    @Override
    public CommandObject<String> ftCursorDel(final String indexName, final long cursorId) {
        return this.processSearchCommand(indexName, super.ftCursorDel(indexName, cursorId));
    }
    
    @Override
    public CommandObject<String> ftDropIndex(final String indexName) {
        return this.processSearchCommand(indexName, super.ftDropIndex(indexName));
    }
    
    @Override
    public CommandObject<String> ftDropIndexDD(final String indexName) {
        return this.processSearchCommand(indexName, super.ftDropIndexDD(indexName));
    }
    
    @Override
    public CommandObject<String> ftSynUpdate(final String indexName, final String synonymGroupId, final String... terms) {
        return this.processSearchCommand(indexName, super.ftSynUpdate(indexName, synonymGroupId, terms));
    }
    
    @Override
    public CommandObject<Map<String, List<String>>> ftSynDump(final String indexName) {
        return this.processSearchCommand(indexName, super.ftSynDump(indexName));
    }
    
    @Override
    public CommandObject<Map<String, Object>> ftInfo(final String indexName) {
        return this.processSearchCommand(indexName, super.ftInfo(indexName));
    }
    
    @Override
    public CommandObject<Set<String>> ftTagVals(final String indexName, final String fieldName) {
        return this.processSearchCommand(indexName, super.ftTagVals(indexName, fieldName));
    }
    
    @Override
    public CommandObject<String> ftAliasAdd(final String aliasName, final String indexName) {
        return this.processSearchCommand(indexName, super.ftAliasAdd(aliasName, indexName));
    }
    
    @Override
    public CommandObject<String> ftAliasUpdate(final String aliasName, final String indexName) {
        return this.processSearchCommand(indexName, super.ftAliasUpdate(aliasName, indexName));
    }
    
    @Override
    public CommandObject<String> ftAliasDel(final String aliasName) {
        return this.processSearchCommand(aliasName, super.ftAliasDel(aliasName));
    }
    
    @Override
    public CommandObject<Map<String, String>> ftConfigGet(final String indexName, final String option) {
        return this.processSearchCommand(indexName, super.ftConfigGet(indexName, option));
    }
    
    @Override
    public CommandObject<String> ftConfigSet(final String indexName, final String option, final String value) {
        return this.processSearchCommand(indexName, super.ftConfigSet(indexName, option, value));
    }
}
