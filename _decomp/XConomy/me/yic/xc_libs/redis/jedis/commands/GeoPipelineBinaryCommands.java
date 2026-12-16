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
import me.yic.xc_libs.redis.jedis.Response;

public interface GeoPipelineBinaryCommands
{
    Response<Long> geoadd(final byte[] p0, final double p1, final double p2, final byte[] p3);
    
    Response<Long> geoadd(final byte[] p0, final Map<byte[], GeoCoordinate> p1);
    
    Response<Long> geoadd(final byte[] p0, final GeoAddParams p1, final Map<byte[], GeoCoordinate> p2);
    
    Response<Double> geodist(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<Double> geodist(final byte[] p0, final byte[] p1, final byte[] p2, final GeoUnit p3);
    
    Response<List<byte[]>> geohash(final byte[] p0, final byte[]... p1);
    
    Response<List<GeoCoordinate>> geopos(final byte[] p0, final byte[]... p1);
    
    Response<List<GeoRadiusResponse>> georadius(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    Response<List<GeoRadiusResponse>> georadiusReadonly(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4);
    
    Response<List<GeoRadiusResponse>> georadius(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoRadiusParam p5);
    
    Response<List<GeoRadiusResponse>> georadiusReadonly(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoRadiusParam p5);
    
    Response<List<GeoRadiusResponse>> georadiusByMember(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3);
    
    Response<List<GeoRadiusResponse>> georadiusByMemberReadonly(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3);
    
    Response<List<GeoRadiusResponse>> georadiusByMember(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3, final GeoRadiusParam p4);
    
    Response<List<GeoRadiusResponse>> georadiusByMemberReadonly(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3, final GeoRadiusParam p4);
    
    Response<Long> georadiusStore(final byte[] p0, final double p1, final double p2, final double p3, final GeoUnit p4, final GeoRadiusParam p5, final GeoRadiusStoreParam p6);
    
    Response<Long> georadiusByMemberStore(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3, final GeoRadiusParam p4, final GeoRadiusStoreParam p5);
    
    Response<List<GeoRadiusResponse>> geosearch(final byte[] p0, final byte[] p1, final double p2, final GeoUnit p3);
    
    Response<List<GeoRadiusResponse>> geosearch(final byte[] p0, final GeoCoordinate p1, final double p2, final GeoUnit p3);
    
    Response<List<GeoRadiusResponse>> geosearch(final byte[] p0, final byte[] p1, final double p2, final double p3, final GeoUnit p4);
    
    Response<List<GeoRadiusResponse>> geosearch(final byte[] p0, final GeoCoordinate p1, final double p2, final double p3, final GeoUnit p4);
    
    Response<List<GeoRadiusResponse>> geosearch(final byte[] p0, final GeoSearchParam p1);
    
    Response<Long> geosearchStore(final byte[] p0, final byte[] p1, final byte[] p2, final double p3, final GeoUnit p4);
    
    Response<Long> geosearchStore(final byte[] p0, final byte[] p1, final GeoCoordinate p2, final double p3, final GeoUnit p4);
    
    Response<Long> geosearchStore(final byte[] p0, final byte[] p1, final byte[] p2, final double p3, final double p4, final GeoUnit p5);
    
    Response<Long> geosearchStore(final byte[] p0, final byte[] p1, final GeoCoordinate p2, final double p3, final double p4, final GeoUnit p5);
    
    Response<Long> geosearchStore(final byte[] p0, final byte[] p1, final GeoSearchParam p2);
    
    Response<Long> geosearchStoreStoreDist(final byte[] p0, final byte[] p1, final GeoSearchParam p2);
}
