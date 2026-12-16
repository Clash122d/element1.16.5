// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.geo.GeoSearchArgs;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RGeoReactive<V> extends RScoredSortedSetReactive<V>
{
    Mono<Long> add(final double p0, final double p1, final V p2);
    
    Mono<Long> add(final GeoEntry... p0);
    
    Mono<Long> addIfExists(final double p0, final double p1, final V p2);
    
    Mono<Long> addIfExists(final GeoEntry... p0);
    
    Mono<Boolean> tryAdd(final double p0, final double p1, final V p2);
    
    Mono<Long> tryAdd(final GeoEntry... p0);
    
    Mono<Double> dist(final V p0, final V p1, final GeoUnit p2);
    
    Mono<Map<V, String>> hash(final V... p0);
    
    Mono<Map<V, GeoPosition>> pos(final V... p0);
    
    Mono<List<V>> search(final GeoSearchArgs p0);
    
    @Deprecated
    Mono<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Mono<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Mono<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Mono<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    Mono<Map<V, Double>> searchWithDistance(final GeoSearchArgs p0);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    Mono<Map<V, GeoPosition>> searchWithPosition(final GeoSearchArgs p0);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    @Deprecated
    Mono<List<V>> radius(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Mono<List<V>> radius(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Mono<List<V>> radius(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Mono<List<V>> radius(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Mono<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Mono<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    Mono<Long> storeSearchTo(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    Mono<Long> radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    Mono<Long> radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    Mono<Long> radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    Mono<Long> radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Mono<Long> radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Mono<Long> radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    RFuture<Long> storeSortedSearchTo(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    Mono<Long> radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    Mono<Long> radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    Mono<Long> radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    Mono<Long> radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Mono<Long> radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Mono<Long> radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
}
