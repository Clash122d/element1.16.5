// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import me.yic.xc_libs.redis.jedis.resps.Tuple;
import java.util.Set;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationResult;
import me.yic.xc_libs.redis.jedis.search.aggr.AggregationBuilder;
import java.util.List;
import java.util.Arrays;
import me.yic.xc_libs.redis.jedis.search.schemafields.SchemaField;

public interface RediSearchCommands
{
    String ftCreate(final String p0, final IndexOptions p1, final Schema p2);
    
    default String ftCreate(final String indexName, final SchemaField... schemaFields) {
        return this.ftCreate(indexName, Arrays.asList(schemaFields));
    }
    
    default String ftCreate(final String indexName, final FTCreateParams createParams, final SchemaField... schemaFields) {
        return this.ftCreate(indexName, createParams, Arrays.asList(schemaFields));
    }
    
    default String ftCreate(final String indexName, final Iterable<SchemaField> schemaFields) {
        return this.ftCreate(indexName, FTCreateParams.createParams(), schemaFields);
    }
    
    String ftCreate(final String p0, final FTCreateParams p1, final Iterable<SchemaField> p2);
    
    default String ftAlter(final String indexName, final Schema.Field... fields) {
        return this.ftAlter(indexName, Schema.from(fields));
    }
    
    String ftAlter(final String p0, final Schema p1);
    
    default String ftAlter(final String indexName, final SchemaField... schemaFields) {
        return this.ftAlter(indexName, Arrays.asList(schemaFields));
    }
    
    String ftAlter(final String p0, final Iterable<SchemaField> p1);
    
    default SearchResult ftSearch(final String indexName) {
        return this.ftSearch(indexName, "*");
    }
    
    SearchResult ftSearch(final String p0, final String p1);
    
    SearchResult ftSearch(final String p0, final String p1, final FTSearchParams p2);
    
    SearchResult ftSearch(final String p0, final Query p1);
    
    SearchResult ftSearch(final byte[] p0, final Query p1);
    
    String ftExplain(final String p0, final Query p1);
    
    List<String> ftExplainCLI(final String p0, final Query p1);
    
    AggregationResult ftAggregate(final String p0, final AggregationBuilder p1);
    
    AggregationResult ftCursorRead(final String p0, final long p1, final int p2);
    
    String ftCursorDel(final String p0, final long p1);
    
    String ftDropIndex(final String p0);
    
    String ftDropIndexDD(final String p0);
    
    String ftSynUpdate(final String p0, final String p1, final String... p2);
    
    Map<String, List<String>> ftSynDump(final String p0);
    
    long ftDictAdd(final String p0, final String... p1);
    
    long ftDictDel(final String p0, final String... p1);
    
    Set<String> ftDictDump(final String p0);
    
    long ftDictAddBySampleKey(final String p0, final String p1, final String... p2);
    
    long ftDictDelBySampleKey(final String p0, final String p1, final String... p2);
    
    Set<String> ftDictDumpBySampleKey(final String p0, final String p1);
    
    Map<String, Object> ftInfo(final String p0);
    
    Set<String> ftTagVals(final String p0, final String p1);
    
    String ftAliasAdd(final String p0, final String p1);
    
    String ftAliasUpdate(final String p0, final String p1);
    
    String ftAliasDel(final String p0);
    
    Map<String, String> ftConfigGet(final String p0);
    
    Map<String, String> ftConfigGet(final String p0, final String p1);
    
    String ftConfigSet(final String p0, final String p1);
    
    String ftConfigSet(final String p0, final String p1, final String p2);
    
    long ftSugAdd(final String p0, final String p1, final double p2);
    
    long ftSugAddIncr(final String p0, final String p1, final double p2);
    
    List<String> ftSugGet(final String p0, final String p1);
    
    List<String> ftSugGet(final String p0, final String p1, final boolean p2, final int p3);
    
    List<Tuple> ftSugGetWithScores(final String p0, final String p1);
    
    List<Tuple> ftSugGetWithScores(final String p0, final String p1, final boolean p2, final int p3);
    
    boolean ftSugDel(final String p0, final String p1);
    
    long ftSugLen(final String p0);
}
