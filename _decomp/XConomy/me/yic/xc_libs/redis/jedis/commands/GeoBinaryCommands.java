// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.GeoSearchParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusStoreParam;
import me.yic.xc_libs.redis.jedis.params.GeoRadiusParam;
import me.yic.xc_libs.redis.jedis.resps.GeoRadiusResponse;
import java.util.List;
import me.yic.xc_libs.redis.jedis.args.GeoUnit;
import me.yic.xc_libs.redis.jedis.params.GeoAddParams;
import me.yic.xc_libs.redis.jedis.GeoCoordinate;
import java.util.Map;

public interface GeoBinaryCommands
{
    long geoadd(final byte[] p0, final double p1, final double p2, final byte[] p3);
    
    long geoadd(final byte[] p0, final Map<byte[], GeoCoordinate> p1);
    
    long geoadd(final byte[] p0, final GeoAddParams p1, final Map<byte[], GeoCoordinate> p2);
    
    Double geodist(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Double geodist(final byte[] p0, final byte[] p1, final byte[] p2, final GeoUnit p3);
    
    List<byte[]> geohash(final byte[] p0, final byte[]... p1);
    
    List<GeoCoordinate> geopos(final byte[] p0, final byte[]... p1);
    
    List<GeoRadiusResponse> georadius(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    List<GeoRadiusResponse> georadiusReadonly(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    List<GeoRadiusResponse> georadius(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoRadiusParam p5);
    
    List<GeoRadiusResponse> georadiusReadonly(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoRadiusParam p5);
    
    List<GeoRadiusResponse> georadiusByMember(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3);
    
    List<GeoRadiusResponse> georadiusByMemberReadonly(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3);
    
    List<GeoRadiusResponse> georadiusByMember(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3, final GeoRadiusParam p4);
    
    List<GeoRadiusResponse> georadiusByMemberReadonly(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3, final GeoRadiusParam p4);
    
    long georadiusStore(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoRadiusParam p5, final GeoRadiusStoreParam p6);
    
    long georadiusByMemberStore(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3, final GeoRadiusParam p4, final GeoRadiusStoreParam p5);
    
    List<GeoRadiusResponse> geosearch(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3);
    
    List<GeoRadiusResponse> geosearch(final byte[] p0, final GeoCoordinate p1, final double p2, final GeoUnit p3);
    
    List<GeoRadiusResponse> geosearch(final byte[] p0, final byte[] p1, final double p2, final double p3, final GeoUnit p4);
    
    List<GeoRadiusResponse> geosearch(final byte[] p0, final GeoCoordinate p1, final double p2, final double p3, final GeoUnit p4);
    
    List<GeoRadiusResponse> geosearch(final byte[] p0, final GeoSearchParam p1);
    
    long geosearchStore(final byte[] p0, final byte[] p1, final byte[] p2, final double p3, final GeoUnit p4);
    
    long geosearchStore(final byte[] p0, final byte[] p1, final GeoCoordinate p2, final double p3, final GeoUnit p4);
    
    long geosearchStore(final byte[] p0, final byte[] p1, final byte[] p2, final double p3, final double p4, final GeoUnit p5);
    
    long geosearchStore(final byte[] p0, final byte[] p1, final GeoCoordinate p2, final double p3, final double p4, final GeoUnit p5);
    
    long geosearchStore(final byte[] p0, final byte[] p1, final GeoSearchParam p2);
    
    long geosearchStoreStoreDist(final byte[] p0, final byte[] p1, final GeoSearchParam p2);
}
