// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.geo.GeoSearchArgs;
import java.util.Map;

public interface RGeo<V> extends RScoredSortedSet<V>, RGeoAsync<V>
{
    long add(final double p0, final double p1, final V p2);
    
    long add(final GeoEntry... p0);
    
    Boolean addIfExists(final double p0, final double p1, final V p2);
    
    long addIfExists(final GeoEntry... p0);
    
    boolean tryAdd(final double p0, final double p1, final V p2);
    
    long tryAdd(final GeoEntry... p0);
    
    Double dist(final V p0, final V p1, final GeoUnit p2);
    
    Map<V, String> hash(final V... p0);
    
    Map<V, GeoPosition> pos(final V... p0);
    
    List<V> search(final GeoSearchArgs p0);
    
    @Deprecated
    List<V> radius(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    List<V> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    List<V> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    List<V> radius(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    Map<V, Double> searchWithDistance(final GeoSearchArgs p0);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    Map<V, GeoPosition> searchWithPosition(final GeoSearchArgs p0);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final double p0, final double p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    @Deprecated
    List<V> radius(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    List<V> radius(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    List<V> radius(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    List<V> radius(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Map<V, Double> radiusWithDistance(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final V p0, final double p1, final GeoUnit p2);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final int p3);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3);
    
    @Deprecated
    Map<V, GeoPosition> radiusWithPosition(final V p0, final double p1, final GeoUnit p2, final GeoOrder p3, final int p4);
    
    long storeSearchTo(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    long radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    long radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    long radiusStoreTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    long radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    long radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    long radiusStoreTo(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
    
    long storeSortedSearchTo(final String p0, final GeoSearchArgs p1);
    
    @Deprecated
    long radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    @Deprecated
    long radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final int p5);
    
    @Deprecated
    long radiusStoreSortedTo(final String p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoOrder p5, final int p6);
    
    @Deprecated
    long radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3);
    
    @Deprecated
    long radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3, final int p4);
    
    @Deprecated
    long radiusStoreSortedTo(final String p0, final V p1, final double p2, final GeoUnit p3, final GeoOrder p4, final int p5);
}
