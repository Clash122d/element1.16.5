// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.geo.GeoSearchArgs;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RGeoRx<V> extends RScoredSortedSetRx<V>
{
    Single<Long> add(final double p0, final double p1, final V p2);
    
    Single<Long> add(final GeoEntry... p0);
    
    Single<Long> addIfExists(final double p0, final double p1, final V p2);
    
    Single<Long> addIfExists(final GeoEntry... p0);
    
    Single<Boolean> tryAdd(final double p0, final double p1, final V p2);
    
    Single<Long> tryAdd(final GeoEntry... p0);
    
    Single<Double> dist(final V p0, final V p1, final GeoUnit p2);
    
    Single<Map<V, String>> hash(final V... p0);
    
    Single<Map<V, GeoPosition>> pos(final V... p0);
    
    Single<List<V>> search(final GeoSearchArgs p0);
    
    @Deprecated
    Single<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Single<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Single<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Single<List<V>> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    Single<Map<V, Double>> searchWithDistance(final GeoSearchArgs p0);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    Single<Map<V, GeoPosition>> searchWithPosition(final GeoSearchArgs p0);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    @Deprecated
    Single<List<V>> radius(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Single<List<V>> radius(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Single<List<V>> radius(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Single<List<V>> radius(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Single<Map<V, Double>> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Single<Map<V, GeoPosition>> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    Single<Long> storeSearchTo(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    Single<Long> radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    Single<Long> radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    Single<Long> radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    Single<Long> radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Single<Long> radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Single<Long> radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    RFuture<Long> storeSortedSearchTo(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    Single<Long> radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    Single<Long> radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    Single<Long> radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    Single<Long> radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Single<Long> radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Single<Long> radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
}
