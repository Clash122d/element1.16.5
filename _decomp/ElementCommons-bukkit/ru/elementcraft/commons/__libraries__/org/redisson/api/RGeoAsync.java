// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.geo.GeoSearchArgs;
import java.util.Map;

public interface RGeoAsync<V> extends RScoredSortedSetAsync<V>
{
    RFuture<Long> addAsync(final double p0, final double p1, final V p2);
    
    RFuture<Long> addAsync(final GeoEntry... p0);
    
    RFuture<Boolean> addIfExistsAsync(final double p0, final double p1, final V p2);
    
    RFuture<Long> addIfExistsAsync(final GeoEntry... p0);
    
    RFuture<Boolean> tryAddAsync(final double p0, final double p1, final V p2);
    
    RFuture<Long> tryAddAsync(final GeoEntry... p0);
    
    RFuture<Double> distAsync(final V p0, final V p1, final GeoUnit p2);
    
    RFuture<Map<V, String>> hashAsync(final V... p0);
    
    RFuture<Map<V, GeoPosition>> posAsync(final V... p0);
    
    RFuture<List<V>> searchAsync(final GeoSearchArgs p0);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    RFuture<Map<V, Double>> searchWithDistanceAsync(final GeoSearchArgs p0);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    RFuture<Map<V, GeoPosition>> searchWithPositionAsync(final GeoSearchArgs p0);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    RFuture<List<V>> radiusAsync(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    RFuture<Map<V, Double>> radiusWithDistanceAsync(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    RFuture<Long> storeSearchToAsync(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    RFuture<Long> radiusStoreToAsync(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    RFuture<Long> radiusStoreToAsync(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    RFuture<Long> radiusStoreToAsync(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    RFuture<Long> radiusStoreToAsync(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    RFuture<Long> radiusStoreToAsync(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    RFuture<Long> radiusStoreToAsync(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    RFuture<Long> storeSortedSearchToAsync(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    RFuture<Long> radiusStoreSortedToAsync(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    RFuture<Long> radiusStoreSortedToAsync(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    RFuture<Long> radiusStoreSortedToAsync(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    RFuture<Long> radiusStoreSortedToAsync(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    RFuture<Long> radiusStoreSortedToAsync(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    RFuture<Long> radiusStoreSortedToAsync(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
}
