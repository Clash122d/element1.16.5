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
import me.yic.xc_libs.redis.jedis.Response;

public interface SortedSetPipelineCommands
{
    Response<Long> zadd(final String p0, final double p1, final String p2);
    
    Response<Long> zadd(final String p0, final double p1, final String p2, final ZAddParams p3);
    
    Response<Long> zadd(final String p0, final Map<String, Double> p1);
    
    Response<Long> zadd(final String p0, final Map<String, Double> p1, final ZAddParams p2);
    
    Response<Double> zaddIncr(final String p0, final double p1, final String p2, final ZAddParams p3);
    
    Response<Long> zrem(final String p0, final String... p1);
    
    Response<Double> zincrby(final String p0, final double p1, final String p2);
    
    Response<Double> zincrby(final String p0, final double p1, final String p2, final ZIncrByParams p3);
    
    Response<Long> zrank(final String p0, final String p1);
    
    Response<Long> zrevrank(final String p0, final String p1);
    
    Response<List<String>> zrange(final String p0, final long p1, final long p2);
    
    Response<List<String>> zrevrange(final String p0, final long p1, final long p2);
    
    Response<List<Tuple>> zrangeWithScores(final String p0, final long p1, final long p2);
    
    Response<List<Tuple>> zrevrangeWithScores(final String p0, final long p1, final long p2);
    
    Response<String> zrandmember(final String p0);
    
    Response<List<String>> zrandmember(final String p0, final long p1);
    
    Response<List<Tuple>> zrandmemberWithScores(final String p0, final long p1);
    
    Response<Long> zcard(final String p0);
    
    Response<Double> zscore(final String p0, final String p1);
    
    Response<List<Double>> zmscore(final String p0, final String... p1);
    
    Response<Tuple> zpopmax(final String p0);
    
    Response<List<Tuple>> zpopmax(final String p0, final int p1);
    
    Response<Tuple> zpopmin(final String p0);
    
    Response<List<Tuple>> zpopmin(final String p0, final int p1);
    
    Response<Long> zcount(final String p0, final double p1, final double p2);
    
    Response<Long> zcount(final String p0, final String p1, final String p2);
    
    Response<List<String>> zrangeByScore(final String p0, final double p1, final double p2);
    
    Response<List<String>> zrangeByScore(final String p0, final String p1, final String p2);
    
    Response<List<String>> zrevrangeByScore(final String p0, final double p1, final double p2);
    
    Response<List<String>> zrangeByScore(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<String>> zrevrangeByScore(final String p0, final String p1, final String p2);
    
    Response<List<String>> zrangeByScore(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    Response<List<String>> zrevrangeByScore(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final String p0, final double p1, final double p2);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final String p0, final double p1, final double p2);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<String>> zrevrangeByScore(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final String p0, final String p1, final String p2);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final String p0, final String p1, final String p2);
    
    Response<List<Tuple>> zrangeByScoreWithScores(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final String p0, final double p1, final double p2, final int p3, final int p4);
    
    Response<List<Tuple>> zrevrangeByScoreWithScores(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    Response<List<String>> zrange(final String p0, final ZRangeParams p1);
    
    Response<List<Tuple>> zrangeWithScores(final String p0, final ZRangeParams p1);
    
    Response<Long> zrangestore(final String p0, final String p1, final ZRangeParams p2);
    
    Response<Long> zremrangeByRank(final String p0, final long p1, final long p2);
    
    Response<Long> zremrangeByScore(final String p0, final double p1, final double p2);
    
    Response<Long> zremrangeByScore(final String p0, final String p1, final String p2);
    
    Response<Long> zlexcount(final String p0, final String p1, final String p2);
    
    Response<List<String>> zrangeByLex(final String p0, final String p1, final String p2);
    
    Response<List<String>> zrangeByLex(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    Response<List<String>> zrevrangeByLex(final String p0, final String p1, final String p2);
    
    Response<List<String>> zrevrangeByLex(final String p0, final String p1, final String p2, final int p3, final int p4);
    
    Response<Long> zremrangeByLex(final String p0, final String p1, final String p2);
    
    default Response<ScanResult<Tuple>> zscan(final String key, final String cursor) {
        return this.zscan(key, cursor, new ScanParams());
    }
    
    Response<ScanResult<Tuple>> zscan(final String p0, final String p1, final ScanParams p2);
    
    Response<KeyedZSetElement> bzpopmax(final double p0, final String... p1);
    
    Response<KeyedZSetElement> bzpopmin(final double p0, final String... p1);
    
    Response<Set<String>> zdiff(final String... p0);
    
    Response<Set<Tuple>> zdiffWithScores(final String... p0);
    
    Response<Long> zdiffStore(final String p0, final String... p1);
    
    Response<Long> zinterstore(final String p0, final String... p1);
    
    Response<Long> zinterstore(final String p0, final ZParams p1, final String... p2);
    
    Response<Set<String>> zinter(final ZParams p0, final String... p1);
    
    Response<Set<Tuple>> zinterWithScores(final ZParams p0, final String... p1);
    
    Response<Long> zintercard(final String... p0);
    
    Response<Long> zintercard(final long p0, final String... p1);
    
    Response<Set<String>> zunion(final ZParams p0, final String... p1);
    
    Response<Set<Tuple>> zunionWithScores(final ZParams p0, final String... p1);
    
    Response<Long> zunionstore(final String p0, final String... p1);
    
    Response<Long> zunionstore(final String p0, final ZParams p1, final String... p2);
    
    Response<KeyValue<String, List<Tuple>>> zmpop(final SortedSetOption p0, final String... p1);
    
    Response<KeyValue<String, List<Tuple>>> zmpop(final SortedSetOption p0, final int p1, final String... p2);
    
    Response<KeyValue<String, List<Tuple>>> bzmpop(final long p0, final SortedSetOption p1, final String... p2);
    
    Response<KeyValue<String, List<Tuple>>> bzmpop(final long p0, final SortedSetOption p1, final int p2, final String... p3);
}
