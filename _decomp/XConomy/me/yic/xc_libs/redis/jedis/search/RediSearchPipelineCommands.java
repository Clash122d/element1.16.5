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
import me.yic.xc_libs.redis.jedis.Response;

public interface RediSearchPipelineCommands
{
    Response<String> ftCreate(final String p0, final IndexOptions p1, final Schema p2);
    
    default Response<String> ftCreate(final String indexName, final SchemaField... schemaFields) {
        return this.ftCreate(indexName, Arrays.asList(schemaFields));
    }
    
    default Response<String> ftCreate(final String indexName, final FTCreateParams createParams, final SchemaField... schemaFields) {
        return this.ftCreate(indexName, createParams, Arrays.asList(schemaFields));
    }
    
    default Response<String> ftCreate(final String indexName, final Iterable<SchemaField> schemaFields) {
        return this.ftCreate(indexName, FTCreateParams.createParams(), schemaFields);
    }
    
    Response<String> ftCreate(final String p0, final FTCreateParams p1, final Iterable<SchemaField> p2);
    
    default Response<String> ftAlter(final String indexName, final Schema.Field... fields) {
        return this.ftAlter(indexName, Schema.from(fields));
    }
    
    Response<String> ftAlter(final String p0, final Schema p1);
    
    default Response<String> ftAlter(final String indexName, final SchemaField... schemaFields) {
        return this.ftAlter(indexName, Arrays.asList(schemaFields));
    }
    
    Response<String> ftAlter(final String p0, final Iterable<SchemaField> p1);
    
    default Response<SearchResult> ftSearch(final String indexName) {
        return this.ftSearch(indexName, "*");
    }
    
    Response<SearchResult> ftSearch(final String p0, final String p1);
    
    Response<SearchResult> ftSearch(final String p0, final String p1, final FTSearchParams p2);
    
    Response<SearchResult> ftSearch(final String p0, final Query p1);
    
    Response<SearchResult> ftSearch(final byte[] p0, final Query p1);
    
    Response<String> ftExplain(final String p0, final Query p1);
    
    Response<List<String>> ftExplainCLI(final String p0, final Query p1);
    
    Response<AggregationResult> ftAggregate(final String p0, final AggregationBuilder p1);
    
    Response<AggregationResult> ftCursorRead(final String p0, final long p1, final int p2);
    
    Response<String> ftCursorDel(final String p0, final long p1);
    
    Response<String> ftDropIndex(final String p0);
    
    Response<String> ftDropIndexDD(final String p0);
    
    Response<String> ftSynUpdate(final String p0, final String p1, final String... p2);
    
    Response<Map<String, List<String>>> ftSynDump(final String p0);
    
    Response<Long> ftDictAdd(final String p0, final String... p1);
    
    Response<Long> ftDictDel(final String p0, final String... p1);
    
    Response<Set<String>> ftDictDump(final String p0);
    
    Response<Long> ftDictAddBySampleKey(final String p0, final String p1, final String... p2);
    
    Response<Long> ftDictDelBySampleKey(final String p0, final String p1, final String... p2);
    
    Response<Set<String>> ftDictDumpBySampleKey(final String p0, final String p1);
    
    Response<Map<String, Object>> ftInfo(final String p0);
    
    Response<Set<String>> ftTagVals(final String p0, final String p1);
    
    Response<String> ftAliasAdd(final String p0, final String p1);
    
    Response<String> ftAliasUpdate(final String p0, final String p1);
    
    Response<String> ftAliasDel(final String p0);
    
    Response<Map<String, String>> ftConfigGet(final String p0);
    
    Response<Map<String, String>> ftConfigGet(final String p0, final String p1);
    
    Response<String> ftConfigSet(final String p0, final String p1);
    
    Response<String> ftConfigSet(final String p0, final String p1, final String p2);
    
    Response<Long> ftSugAdd(final String p0, final String p1, final double p2);
    
    Response<Long> ftSugAddIncr(final String p0, final String p1, final double p2);
    
    Response<List<String>> ftSugGet(final String p0, final String p1);
    
    Response<List<String>> ftSugGet(final String p0, final String p1, final boolean p2, final int p3);
    
    Response<List<Tuple>> ftSugGetWithScores(final String p0, final String p1);
    
    Response<List<Tuple>> ftSugGetWithScores(final String p0, final String p1, final boolean p2, final int p3);
    
    Response<Boolean> ftSugDel(final String p0, final String p1);
    
    Response<Long> ftSugLen(final String p0);
}
