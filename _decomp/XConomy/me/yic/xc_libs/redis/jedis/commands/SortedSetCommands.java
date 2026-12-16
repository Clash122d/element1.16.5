// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.util.KeyValue;
import me.yic.xc_libs.redis.jedis.args.SortedSetOption;
import me.yic.xc_libs.redis.jedis.params.ZParams;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.resps.KeyedZSetElement;
import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import me.yic.xc_libs.redis.jedis.params.ZRangeParams;
import me.yic.xc_libs.redis.jedis.resps.Tuple;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.ZIncrByParams;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.params.ZAddParams;

public interface SortedSetCommands
{
    long zadd(final String p0, final double p1, final String p2);
    
    long zadd(final String p0, final double p1, final String p2, final ZAddParams p3);
    
    long zadd(final String p0, final Map<String, Double> p1);
    
    long zadd(final String p0, final Map<String, Double> p1, final ZAddParams p2);
    
    Double zaddIncr(final String p0, final double p1, final String p2, final ZAddParams p3);
    
    long zrem(final String p0, final String... p1);
    
    double zincrby(final String p0, final double p1, final String p2);
    
    Double zincrby(final String p0, final double p1, final String p2, final ZIncrByParams p3);
    
    Long zrank(final String p0, final String p1);
    
    Long zrevrank(final String p0, final String p1);
    
    List<String> zrange(final String p0, final long p1, final long p2);
    
    List<String> zrevrange(final String p0, final long p1, final long p2);
    
    List<Tuple> zrangeWithScores(final String p0, final long p1, final long p2);
    
    List<Tuple> zrevrangeWithScores(final String p0, final long p1, final long p2);
    
    List<String> zrange(final String p0, final ZRangeParams p1);
    
    List<Tuple> zrangeWithScores(final String p0, final ZRangeParams p1);
    
    long zrangestore(final String p0, final String p1, final ZRangeParams p2);
    
    String zrandmember(final String p0);
    
    List<String> zrandmember(final String p0, final long p1);
    
    List<Tuple> zrandmemberWithScores(final String p0, final long p1);
    
    long zcard(final String p0);
    
    Double zscore(final String p0, final String p1);
    
    List<Double> zmscore(final String p0, final String... p1);
    
    Tuple zpopmax(final String p0);
    
    List<Tuple> zpopmax(final String p0, final int p1);
    
    Tuple zpopmin(final String p0);
    
    List<Tuple> zpopmin(final String p0, final int p1);
    
    long zcount(final String p0, final double p1, final double p2);
    
    long zcount(final String p0, final String p1, final String p2);
    
    List<String> zrangeByScore(final String p0, final double p1, final double p2);
    
    List<String> zrangeByScore(final String p0, final String p1, final String p2);
    
    List<String> zrevrangeByScore(final String p0, final double p1, final double p2);
    
    List<String> zrangeByScore(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    List<String> zrevrangeByScore(final String p0, final String p1, final String p2);
    
    List<String> zrangeByScore(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    List<String> zrevrangeByScore(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    List<Tuple> zrangeByScoreWithScores(final String p0, final double p1, final double p2);
    
    List<Tuple> zrevrangeByScoreWithScores(final String p0, final double p1, final double p2);
    
    List<Tuple> zrangeByScoreWithScores(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    List<String> zrevrangeByScore(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    List<Tuple> zrangeByScoreWithScores(final String p0, final String p1, final String p2);
    
    List<Tuple> zrevrangeByScoreWithScores(final String p0, final String p1, final String p2);
    
    List<Tuple> zrangeByScoreWithScores(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    List<Tuple> zrevrangeByScoreWithScores(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    List<Tuple> zrevrangeByScoreWithScores(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    long zremrangeByRank(final String p0, final long p1, final long p2);
    
    long zremrangeByScore(final String p0, final double p1, final double p2);
    
    long zremrangeByScore(final String p0, final String p1, final String p2);
    
    long zlexcount(final String p0, final String p1, final String p2);
    
    List<String> zrangeByLex(final String p0, final String p1, final String p2);
    
    List<String> zrangeByLex(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    List<String> zrevrangeByLex(final String p0, final String p1, final String p2);
    
    List<String> zrevrangeByLex(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    long zremrangeByLex(final String p0, final String p1, final String p2);
    
    default ScanResult<Tuple> zscan(final String key, final String cursor) {
        return this.zscan(key, cursor, new ScanParams());
    }
    
    ScanResult<Tuple> zscan(final String p0, final String p1, final ScanParams p2);
    
    KeyedZSetElement bzpopmax(final double p0, final String... p1);
    
    KeyedZSetElement bzpopmin(final double p0, final String... p1);
    
    Set<String> zdiff(final String... p0);
    
    Set<Tuple> zdiffWithScores(final String... p0);
    
    long zdiffStore(final String p0, final String... p1);
    
    Set<String> zinter(final ZParams p0, final String... p1);
    
    Set<Tuple> zinterWithScores(final ZParams p0, final String... p1);
    
    long zinterstore(final String p0, final String... p1);
    
    long zinterstore(final String p0, final ZParams p1, final String... p2);
    
    long zintercard(final String... p0);
    
    long zintercard(final long p0, final String... p1);
    
    Set<String> zunion(final ZParams p0, final String... p1);
    
    Set<Tuple> zunionWithScores(final ZParams p0, final String... p1);
    
    long zunionstore(final String p0, final String... p1);
    
    long zunionstore(final String p0, final ZParams p1, final String... p2);
    
    KeyValue<String, List<Tuple>> zmpop(final SortedSetOption p0, final String... p1);
    
    KeyValue<String, List<Tuple>> zmpop(final SortedSetOption p0, final int p1, final String... p2);
    
    KeyValue<String, List<Tuple>> bzmpop(final long p0, final SortedSetOption p1, final String... p2);
    
    KeyValue<String, List<Tuple>> bzmpop(final long p0, final SortedSetOption p1, final int p2, final String... p3);
}
