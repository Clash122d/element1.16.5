// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.args.SortedSetOption;
import me.yic.xc_libs.redis.jedis.params.ZParams;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import me.yic.xc_libs.redis.jedis.params.ZRangeParams;
import me.yic.xc_libs.redis.jedis.resps.Tuple;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.ZIncrByParams;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.params.ZAddParams;

public interface SortedSetBinaryCommands
{
    long zadd(final byte[] p0, final double p1, final byte[] p2);
    
    long zadd(final byte[] p0, final double p1, final byte[] p2, final ZAddParams p3);
    
    long zadd(final byte[] p0, final Map<byte[], Double> p1);
    
    long zadd(final byte[] p0, final Map<byte[], Double> p1, final ZAddParams p2);
    
    Double zaddIncr(final byte[] p0, final double p1, final byte[] p2, final ZAddParams p3);
    
    long zrem(final byte[] p0, final byte[]... p1);
    
    double zincrby(final byte[] p0, final double p1, final byte[] p2);
    
    Double zincrby(final byte[] p0, final double p1, final byte[] p2, final ZIncrByParams p3);
    
    Long zrank(final byte[] p0, final byte[] p1);
    
    Long zrevrank(final byte[] p0, final byte[] p1);
    
    List<byte[]> zrange(final byte[] p0, final long p1, final long p2);
    
    List<byte[]> zrevrange(final byte[] p0, final long p1, final long p2);
    
    List<Tuple> zrangeWithScores(final byte[] p0, final long p1, final long p2);
    
    List<Tuple> zrevrangeWithScores(final byte[] p0, final long p1, final long p2);
    
    List<byte[]> zrange(final byte[] p0, final ZRangeParams p1);
    
    List<Tuple> zrangeWithScores(final byte[] p0, final ZRangeParams p1);
    
    long zrangestore(final byte[] p0, final byte[] p1, final ZRangeParams p2);
    
    byte[] zrandmember(final byte[] p0);
    
    List<byte[]> zrandmember(final byte[] p0, final long p1);
    
    List<Tuple> zrandmemberWithScores(final byte[] p0, final long p1);
    
    long zcard(final byte[] p0);
    
    Double zscore(final byte[] p0, final byte[] p1);
    
    List<Double> zmscore(final byte[] p0, final byte[]... p1);
    
    Tuple zpopmax(final byte[] p0);
    
    List<Tuple> zpopmax(final byte[] p0, final int p1);
    
    Tuple zpopmin(final byte[] p0);
    
    List<Tuple> zpopmin(final byte[] p0, final int p1);
    
    long zcount(final byte[] p0, final double p1, final double p2);
    
    long zcount(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<byte[]> zrangeByScore(final byte[] p0, final double p1, final double p2);
    
    List<byte[]> zrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<byte[]> zrevrangeByScore(final byte[] p0, final double p1, final double p2);
    
    List<byte[]> zrangeByScore(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    List<byte[]> zrevrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<byte[]> zrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    List<byte[]> zrevrangeByScore(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    List<Tuple> zrangeByScoreWithScores(final byte[] p0, final double p1, final double p2);
    
    List<Tuple> zrevrangeByScoreWithScores(final byte[] p0, final double p1, final double p2);
    
    List<Tuple> zrangeByScoreWithScores(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    List<byte[]> zrevrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    List<Tuple> zrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<Tuple> zrevrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<Tuple> zrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    List<Tuple> zrevrangeByScoreWithScores(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    List<Tuple> zrevrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    long zremrangeByRank(final byte[] p0, final long p1, final long p2);
    
    long zremrangeByScore(final byte[] p0, final double p1, final double p2);
    
    long zremrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2);
    
    long zlexcount(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<byte[]> zrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<byte[]> zrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    List<byte[]> zrevrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2);
    
    List<byte[]> zrevrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    long zremrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2);
    
    default ScanResult<Tuple> zscan(final byte[] key, final byte[] cursor) {
        return this.zscan(key, cursor, new ScanParams());
    }
    
    ScanResult<Tuple> zscan(final byte[] p0, final byte[] p1, final ScanParams p2);
    
    List<byte[]> bzpopmax(final double p0, final byte[]... p1);
    
    List<byte[]> bzpopmin(final double p0, final byte[]... p1);
    
    Set<byte[]> zdiff(final byte[]... p0);
    
    Set<Tuple> zdiffWithScores(final byte[]... p0);
    
    long zdiffStore(final byte[] p0, final byte[]... p1);
    
    Set<byte[]> zinter(final ZParams p0, final byte[]... p1);
    
    Set<Tuple> zinterWithScores(final ZParams p0, final byte[]... p1);
    
    long zinterstore(final byte[] p0, final byte[]... p1);
    
    long zinterstore(final byte[] p0, final ZParams p1, final byte[]... p2);
    
    long zintercard(final byte[]... p0);
    
    long zintercard(final long p0, final byte[]... p1);
    
    Set<byte[]> zunion(final ZParams p0, final byte[]... p1);
    
    Set<Tuple> zunionWithScores(final ZParams p0, final byte[]... p1);
    
    long zunionstore(final byte[] p0, final byte[]... p1);
    
    long zunionstore(final byte[] p0, final ZParams p1, final byte[]... p2);
    
    KeyValue<byte[], List<Tuple>> zmpop(final SortedSetOption p0, final byte[]... p1);
    
    KeyValue<byte[], List<Tuple>> zmpop(final SortedSetOption p0, final int p1, final byte[]... p2);
    
    KeyValue<byte[], List<Tuple>> bzmpop(final long p0, final SortedSetOption p1, final byte[]... p2);
    
    KeyValue<byte[], List<Tuple>> bzmpop(final long p0, final SortedSetOption p1, final int p2, final byte[]... p3);
}
