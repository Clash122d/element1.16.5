// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.search.SpellcheckOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexInfo;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate.AggregationOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.SearchResult;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.query.QueryOptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.FieldIndex;
import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexOptions;

public interface RSearchRx
{
    Completable createIndex(final String p0, final IndexOptions p1, final FieldIndex... p2);
    
    Single<SearchResult> search(final String p0, final String p1, final QueryOptions p2);
    
    Single<AggregationResult> aggregate(final String p0, final String p1, final AggregationOptions p2);
    
    Completable addAlias(final String p0, final String p1);
    
    Completable delAlias(final String p0);
    
    Completable updateAlias(final String p0, final String p1);
    
    Completable alter(final String p0, final boolean p1, final FieldIndex... p2);
    
    Maybe<Map<String, String>> getConfig(final String p0);
    
    Completable setConfig(final String p0, final String p1);
    
    Completable delCursor(final String p0, final long p1);
    
    Single<AggregationResult> readCursor(final String p0, final long p1);
    
    Single<AggregationResult> readCursor(final String p0, final long p1, final int p2);
    
    Single<Long> addDict(final String p0, final String... p1);
    
    Single<Long> delDict(final String p0, final String... p1);
    
    Maybe<List<String>> dumpDict(final String p0);
    
    Completable dropIndex(final String p0);
    
    Completable dropIndexAndDocuments(final String p0);
    
    Single<IndexInfo> info(final String p0);
    
    Single<Map<String, Map<String, Double>>> spellcheck(final String p0, final String p1, final SpellcheckOptions p2);
    
    Single<Map<String, List<String>>> dumpSynonyms(final String p0);
    
    Completable updateSynonyms(final String p0, final String p1, final String... p2);
    
    Single<List<String>> getIndexes();
}
