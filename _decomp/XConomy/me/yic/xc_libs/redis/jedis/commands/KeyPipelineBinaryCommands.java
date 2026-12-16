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

public interface KeyPipelineBinaryCommands
{
    Response<Boolean> exists(final byte[] p0);
    
    Response<Long> exists(final byte[]... p0);
    
    Response<Long> persist(final byte[] p0);
    
    Response<String> type(final byte[] p0);
    
    Response<byte[]> dump(final byte[] p0);
    
    Response<String> restore(final byte[] p0, final long p1, final byte[] p2);
    
    Response<String> restore(final byte[] p0, final long p1, final byte[] p2, final RestoreParams p3);
    
    Response<Long> expire(final byte[] p0, final long p1);
    
    Response<Long> expire(final byte[] p0, final long p1, final ExpiryOption p2);
    
    Response<Long> pexpire(final byte[] p0, final long p1);
    
    Response<Long> pexpire(final byte[] p0, final long p1, final ExpiryOption p2);
    
    Response<Long> expireTime(final byte[] p0);
    
    Response<Long> pexpireTime(final byte[] p0);
    
    Response<Long> expireAt(final byte[] p0, final long p1);
    
    Response<Long> expireAt(final byte[] p0, final long p1, final ExpiryOption p2);
    
    Response<Long> pexpireAt(final byte[] p0, final long p1);
    
    Response<Long> pexpireAt(final byte[] p0, final long p1, final ExpiryOption p2);
    
    Response<Long> ttl(final byte[] p0);
    
    Response<Long> pttl(final byte[] p0);
    
    Response<Long> touch(final byte[] p0);
    
    Response<Long> touch(final byte[]... p0);
    
    Response<List<byte[]>> sort(final byte[] p0);
    
    Response<List<byte[]>> sort(final byte[] p0, final SortingParams p1);
    
    Response<List<byte[]>> sortReadonly(final byte[] p0, final SortingParams p1);
    
    Response<Long> del(final byte[] p0);
    
    Response<Long> del(final byte[]... p0);
    
    Response<Long> unlink(final byte[] p0);
    
    Response<Long> unlink(final byte[]... p0);
    
    Response<Boolean> copy(final byte[] p0, final byte[] p1, final boolean p2);
    
    Response<String> rename(final byte[] p0, final byte[] p1);
    
    Response<Long> renamenx(final byte[] p0, final byte[] p1);
    
    Response<Long> sort(final byte[] p0, final SortingParams p1, final byte[] p2);
    
    Response<Long> sort(final byte[] p0, final byte[] p1);
    
    Response<Long> memoryUsage(final byte[] p0);
    
    Response<Long> memoryUsage(final byte[] p0, final int p1);
    
    Response<Long> objectRefcount(final byte[] p0);
    
    Response<byte[]> objectEncoding(final byte[] p0);
    
    Response<Long> objectIdletime(final byte[] p0);
    
    Response<Long> objectFreq(final byte[] p0);
    
    Response<String> migrate(final String p0, final int p1, final byte[] p2, final int p3);
    
    Response<String> migrate(final String p0, final int p1, final int p2, final MigrateParams p3, final byte[]... p4);
    
    Response<Set<byte[]>> keys(final byte[] p0);
    
    Response<ScanResult<byte[]>> scan(final byte[] p0);
    
    Response<ScanResult<byte[]>> scan(final byte[] p0, final ScanParams p1);
    
    Response<ScanResult<byte[]>> scan(final byte[] p0, final ScanParams p1, final byte[] p2);
    
    Response<byte[]> randomBinaryKey();
}
