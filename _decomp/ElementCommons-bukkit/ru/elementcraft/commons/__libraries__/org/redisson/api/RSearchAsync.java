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
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.FieldIndex;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexOptions;

public interface RSearchAsync
{
    RFuture<Void> createIndexAsync(final String p0, final IndexOptions p1, final FieldIndex... p2);
    
    RFuture<SearchResult> searchAsync(final String p0, final String p1, final QueryOptions p2);
    
    RFuture<AggregationResult> aggregateAsync(final String p0, final String p1, final AggregationOptions p2);
    
    RFuture<Void> addAliasAsync(final String p0, final String p1);
    
    RFuture<Void> delAliasAsync(final String p0);
    
    RFuture<Void> updateAliasAsync(final String p0, final String p1);
    
    RFuture<Void> alterAsync(final String p0, final boolean p1, final FieldIndex... p2);
    
    RFuture<Map<String, String>> getConfigAsync(final String p0);
    
    RFuture<Void> setConfigAsync(final String p0, final String p1);
    
    RFuture<Void> delCursorAsync(final String p0, final long p1);
    
    RFuture<AggregationResult> readCursorAsync(final String p0, final long p1);
    
    RFuture<AggregationResult> readCursorAsync(final String p0, final long p1, final int p2);
    
    RFuture<Long> addDictAsync(final String p0, final String... p1);
    
    RFuture<Long> delDictAsync(final String p0, final String... p1);
    
    RFuture<List<String>> dumpDictAsync(final String p0);
    
    RFuture<Void> dropIndexAsync(final String p0);
    
    RFuture<Void> dropIndexAndDocumentsAsync(final String p0);
    
    RFuture<IndexInfo> infoAsync(final String p0);
    
    RFuture<Map<String, Map<String, Double>>> spellcheckAsync(final String p0, final String p1, final SpellcheckOptions p2);
    
    RFuture<Map<String, List<String>>> dumpSynonymsAsync(final String p0);
    
    RFuture<Void> updateSynonymsAsync(final String p0, final String p1, final String... p2);
    
    RFuture<List<String>> getIndexesAsync();
}
