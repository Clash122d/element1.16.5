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
import me.yic.xc_libs.redis.jedis.Response;

public interface SortedSetPipelineBinaryCommands
{
    Response<Long> zadd(final byte[] p0, final double p1, final byte[] p2);
    
    Response<Long> zadd(final byte[] p0, final double p1, final byte[] p2, final ZAddParams p3);
    
    Response<Long> zadd(final byte[] p0, final Map<byte[], Double> p1);
    
    Response<Long> zadd(final byte[] p0, final Map<byte[], Double> p1, final ZAddParams p2);
    
    Response<Double> zaddIncr(final byte[] p0, final double p1, final byte[] p2, final ZAddParams p3);
    
    Response<Long> zrem(final byte[] p0, final byte[]... p1);
    
    Response<Double> zincrby(final byte[] p0, final double p1, final byte[] p2);
    
    Response<Double> zincrby(final byte[] p0, final double p1, final byte[] p2, final ZIncrByParams p3);
    
    Response<Long> zrank(final byte[] p0, final byte[] p1);
    
    Response<Long> zrevrank(final byte[] p0, final byte[] p1);
    
    Response<List<byte[]>> zrange(final byte[] p0, final long p1, final long p2);
    
    Response<List<byte[]>> zrevrange(final byte[] p0, final long p1, final long p2);
    
    Response<List<Tuple>> zrangeWithScores(final byte[] p0, final long p1, final long p2);
    
    Response<List<Tuple>> zrevrangeWithScores(final byte[] p0, final long p1, final long p2);
    
    Response<byte[]> zrandmember(final byte[] p0);
    
    Response<List<byte[]>> zrandmember(final byte[] p0, final long p1);
    
    Response<List<Tuple>> zrandmemberWithScores(final byte[] p0, final long p1);
    
    Response<Long> zcard(final byte[] p0);
    
    Response<Double> zscore(final byte[] p0, final byte[] p1);
    
    Response<List<Double>> zmscore(final byte[] p0, final byte[]... p1);
    
    Response<Tuple> zpopmax(final byte[] p0);
    
    Response<List<Tuple>> zpopmax(final byte[] p0, final int p1);
    
    Response<Tuple> zpopmin(final byte[] p0);
    
    Response<List<Tuple>> zpopmin(final byte[] p0, final int p1);
    
    Response<Long> zcount(final byte[] p0, final double p1, final double p2);
    
    Response<Long> zcount(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> zrangeByScore(final byte[] p0, final double p1, final double p2);
    
    Response<List<byte[]>> zrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> zrevrangeByScore(final byte[] p0, final double p1, final double p2);
    
    Response<List<byte[]>> zrangeByScore(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<byte[]>> zrevrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> zrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    Response<List<byte[]>> zrevrangeByScore(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final byte[] p0, final double p1, final double p2);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] p0, final double p1, final double p2);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<byte[]>> zrevrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    Response<Long> zremrangeByRank(final byte[] p0, final long p1, final long p2);
    
    Response<Long> zremrangeByScore(final byte[] p0, final double p1, final double p2);
    
    Response<Long> zremrangeByScore(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<Long> zlexcount(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> zrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> zrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    Response<List<byte[]>> zrevrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> zrevrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2, final int p3, final int p4);
    
    Response<List<byte[]>> zrange(final byte[] p0, final ZRangeParams p1);
    
    Response<List<Tuple>> zrangeWithScores(final byte[] p0, final ZRangeParams p1);
    
    Response<Long> zrangestore(final byte[] p0, final byte[] p1, final ZRangeParams p2);
    
    Response<Long> zremrangeByLex(final byte[] p0, final byte[] p1, final byte[] p2);
    
    default Response<ScanResult<Tuple>> zscan(final byte[] key, final byte[] cursor) {
        return this.zscan(key, cursor, new ScanParams());
    }
    
    Response<ScanResult<Tuple>> zscan(final byte[] p0, final byte[] p1, final ScanParams p2);
    
    Response<List<byte[]>> bzpopmax(final double p0, final byte[]... p1);
    
    Response<List<byte[]>> bzpopmin(final double p0, final byte[]... p1);
    
    Response<Set<byte[]>> zdiff(final byte[]... p0);
    
    Response<Set<Tuple>> zdiffWithScores(final byte[]... p0);
    
    Response<Long> zdiffStore(final byte[] p0, final byte[]... p1);
    
    Response<Set<byte[]>> zinter(final ZParams p0, final byte[]... p1);
    
    Response<Set<Tuple>> zinterWithScores(final ZParams p0, final byte[]... p1);
    
    Response<Long> zinterstore(final byte[] p0, final byte[]... p1);
    
    Response<Long> zinterstore(final byte[] p0, final ZParams p1, final byte[]... p2);
    
    Response<Long> zintercard(final byte[]... p0);
    
    Response<Long> zintercard(final long p0, final byte[]... p1);
    
    Response<Set<byte[]>> zunion(final ZParams p0, final byte[]... p1);
    
    Response<Set<Tuple>> zunionWithScores(final ZParams p0, final byte[]... p1);
    
    Response<Long> zunionstore(final byte[] p0, final byte[]... p1);
    
    Response<Long> zunionstore(final byte[] p0, final ZParams p1, final byte[]... p2);
    
    Response<KeyValue<byte[], List<Tuple>>> zmpop(final SortedSetOption p0, final byte[]... p1);
    
    Response<KeyValue<byte[], List<Tuple>>> zmpop(final SortedSetOption p0, final int p1, final byte[]... p2);
    
    Response<KeyValue<byte[], List<Tuple>>> bzmpop(final long p0, final SortedSetOption p1, final byte[]... p2);
    
    Response<KeyValue<byte[], List<Tuple>>> bzmpop(final long p0, final SortedSetOption p1, final int p2, final byte[]... p3);
}
