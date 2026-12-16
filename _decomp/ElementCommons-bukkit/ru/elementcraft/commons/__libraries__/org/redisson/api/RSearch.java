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

public interface RSearch extends RSearchAsync
{
    void createIndex(final String p0, final IndexOptions p1, final FieldIndex... p2);
    
    SearchResult search(final String p0, final String p1, final QueryOptions p2);
    
    AggregationResult aggregate(final String p0, final String p1, final AggregationOptions p2);
    
    void addAlias(final String p0, final String p1);
    
    void delAlias(final String p0);
    
    void updateAlias(final String p0, final String p1);
    
    void alter(final String p0, final boolean p1, final FieldIndex... p2);
    
    Map<String, String> getConfig(final String p0);
    
    void setConfig(final String p0, final String p1);
    
    void delCursor(final String p0, final long p1);
    
    AggregationResult readCursor(final String p0, final long p1);
    
    AggregationResult readCursor(final String p0, final long p1, final int p2);
    
    long addDict(final String p0, final String... p1);
    
    long delDict(final String p0, final String... p1);
    
    List<String> dumpDict(final String p0);
    
    void dropIndex(final String p0);
    
    void dropIndexAndDocuments(final String p0);
    
    IndexInfo info(final String p0);
    
    Map<String, Map<String, Double>> spellcheck(final String p0, final String p1, final SpellcheckOptions p2);
    
    Map<String, List<String>> dumpSynonyms(final String p0);
    
    void updateSynonyms(final String p0, final String p1, final String... p2);
    
    List<String> getIndexes();
}
