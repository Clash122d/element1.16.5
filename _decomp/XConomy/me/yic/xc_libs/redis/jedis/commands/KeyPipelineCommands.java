// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.params.MigrateParams;
import me.yic.xc_libs.redis.jedis.params.SortingParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.args.ExpiryOption;
import me.yic.xc_libs.redis.jedis.params.RestoreParams;
import me.yic.xc_libs.redis.jedis.Response;

public interface KeyPipelineCommands
{
    Response<Boolean> exists(final String p0);
    
    Response<Long> exists(final String... p0);
    
    Response<Long> persist(final String p0);
    
    Response<String> type(final String p0);
    
    Response<byte[]> dump(final String p0);
    
    Response<String> restore(final String p0, final long p1, final byte[] p2);
    
    Response<String> restore(final String p0, final long p1, final byte[] p2, final RestoreParams p3);
    
    Response<Long> expire(final String p0, final long p1);
    
    Response<Long> expire(final String p0, final long p1, final ExpiryOption p2);
    
    Response<Long> pexpire(final String p0, final long p1);
    
    Response<Long> pexpire(final String p0, final long p1, final ExpiryOption p2);
    
    Response<Long> expireTime(final String p0);
    
    Response<Long> pexpireTime(final String p0);
    
    Response<Long> expireAt(final String p0, final long p1);
    
    Response<Long> expireAt(final String p0, final long p1, final ExpiryOption p2);
    
    Response<Long> pexpireAt(final String p0, final long p1);
    
    Response<Long> pexpireAt(final String p0, final long p1, final ExpiryOption p2);
    
    Response<Long> ttl(final String p0);
    
    Response<Long> pttl(final String p0);
    
    Response<Long> touch(final String p0);
    
    Response<Long> touch(final String... p0);
    
    Response<List<String>> sort(final String p0);
    
    Response<Long> sort(final String p0, final String p1);
    
    Response<List<String>> sort(final String p0, final SortingParams p1);
    
    Response<Long> sort(final String p0, final SortingParams p1, final String p2);
    
    Response<List<String>> sortReadonly(final String p0, final SortingParams p1);
    
    Response<Long> del(final String p0);
    
    Response<Long> del(final String... p0);
    
    Response<Long> unlink(final String p0);
    
    Response<Long> unlink(final String... p0);
    
    Response<Boolean> copy(final String p0, final String p1, final boolean p2);
    
    Response<String> rename(final String p0, final String p1);
    
    Response<Long> renamenx(final String p0, final String p1);
    
    Response<Long> memoryUsage(final String p0);
    
    Response<Long> memoryUsage(final String p0, final int p1);
    
    Response<Long> objectRefcount(final String p0);
    
    Response<String> objectEncoding(final String p0);
    
    Response<Long> objectIdletime(final String p0);
    
    Response<Long> objectFreq(final String p0);
    
    Response<String> migrate(final String p0, final int p1, final String p2, final int p3);
    
    Response<String> migrate(final String p0, final int p1, final int p2, final MigrateParams p3, final String... p4);
    
    Response<Set<String>> keys(final String p0);
    
    Response<ScanResult<String>> scan(final String p0);
    
    Response<ScanResult<String>> scan(final String p0, final ScanParams p1);
    
    Response<ScanResult<String>> scan(final String p0, final ScanParams p1, final String p2);
    
    Response<String> randomKey();
}
