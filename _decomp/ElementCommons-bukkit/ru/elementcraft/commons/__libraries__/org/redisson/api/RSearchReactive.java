// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.search.SpellcheckOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexInfo;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.SearchResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.QueryOptions;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.FieldIndex;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexOptions;

public interface RSearchReactive
{
    Mono<Void> createIndex(final String p0, final IndexOptions p1, final FieldIndex... p2);
    
    Mono<SearchResult> search(final String p0, final String p1, final QueryOptions p2);
    
    Mono<AggregationResult> aggregate(final String p0, final String p1, final AggregationOptions p2);
    
    Mono<Void> addAlias(final String p0, final String p1);
    
    Mono<Void> delAlias(final String p0);
    
    Mono<Void> updateAlias(final String p0, final String p1);
    
    Mono<Void> alter(final String p0, final boolean p1, final FieldIndex... p2);
    
    Mono<Map<String, String>> getConfig(final String p0);
    
    Mono<Void> setConfig(final String p0, final String p1);
    
    Mono<Void> delCursor(final String p0, final long p1);
    
    Mono<AggregationResult> readCursor(final String p0, final long p1);
    
    Mono<AggregationResult> readCursor(final String p0, final long p1, final int p2);
    
    Mono<Long> addDict(final String p0, final String... p1);
    
    Mono<Long> delDict(final String p0, final String... p1);
    
    Mono<List<String>> dumpDict(final String p0);
    
    Mono<Void> dropIndex(final String p0);
    
    Mono<Void> dropIndexAndDocuments(final String p0);
    
    Mono<IndexInfo> info(final String p0);
    
    Mono<Map<String, Map<String, Double>>> spellcheck(final String p0, final String p1, final SpellcheckOptions p2);
    
    Mono<Map<String, List<String>>> dumpSynonyms(final String p0);
    
    Mono<Void> updateSynonyms(final String p0, final String p1, final String... p2);
    
    Mono<List<String>> getIndexes();
}
