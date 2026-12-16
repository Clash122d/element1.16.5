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

public interface KeyBinaryCommands
{
    boolean exists(final byte[] p0);
    
    long exists(final byte[]... p0);
    
    long persist(final byte[] p0);
    
    String type(final byte[] p0);
    
    byte[] dump(final byte[] p0);
    
    String restore(final byte[] p0, final long p1, final byte[] p2);
    
    String restore(final byte[] p0, final long p1, final byte[] p2, final RestoreParams p3);
    
    long expire(final byte[] p0, final long p1);
    
    long expire(final byte[] p0, final long p1, final ExpiryOption p2);
    
    long pexpire(final byte[] p0, final long p1);
    
    long pexpire(final byte[] p0, final long p1, final ExpiryOption p2);
    
    long expireTime(final byte[] p0);
    
    long pexpireTime(final byte[] p0);
    
    long expireAt(final byte[] p0, final long p1);
    
    long expireAt(final byte[] p0, final long p1, final ExpiryOption p2);
    
    long pexpireAt(final byte[] p0, final long p1);
    
    long pexpireAt(final byte[] p0, final long p1, final ExpiryOption p2);
    
    long ttl(final byte[] p0);
    
    long pttl(final byte[] p0);
    
    long touch(final byte[] p0);
    
    long touch(final byte[]... p0);
    
    List<byte[]> sort(final byte[] p0);
    
    List<byte[]> sort(final byte[] p0, final SortingParams p1);
    
    long del(final byte[] p0);
    
    long del(final byte[]... p0);
    
    long unlink(final byte[] p0);
    
    long unlink(final byte[]... p0);
    
    boolean copy(final byte[] p0, final byte[] p1, final boolean p2);
    
    String rename(final byte[] p0, final byte[] p1);
    
    long renamenx(final byte[] p0, final byte[] p1);
    
    long sort(final byte[] p0, final SortingParams p1, final byte[] p2);
    
    long sort(final byte[] p0, final byte[] p1);
    
    List<byte[]> sortReadonly(final byte[] p0, final SortingParams p1);
    
    Long memoryUsage(final byte[] p0);
    
    Long memoryUsage(final byte[] p0, final int p1);
    
    Long objectRefcount(final byte[] p0);
    
    byte[] objectEncoding(final byte[] p0);
    
    Long objectIdletime(final byte[] p0);
    
    Long objectFreq(final byte[] p0);
    
    String migrate(final String p0, final int p1, final byte[] p2, final int p3);
    
    String migrate(final String p0, final int p1, final int p2, final MigrateParams p3, final byte[]... p4);
    
    Set<byte[]> keys(final byte[] p0);
    
    ScanResult<byte[]> scan(final byte[] p0);
    
    ScanResult<byte[]> scan(final byte[] p0, final ScanParams p1);
    
    ScanResult<byte[]> scan(final byte[] p0, final ScanParams p1, final byte[] p2);
    
    byte[] randomBinaryKey();
}
