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

public interface KeyCommands
{
    boolean exists(final String p0);
    
    long exists(final String... p0);
    
    long persist(final String p0);
    
    String type(final String p0);
    
    byte[] dump(final String p0);
    
    String restore(final String p0, final long p1, final byte[] p2);
    
    String restore(final String p0, final long p1, final byte[] p2, final RestoreParams p3);
    
    long expire(final String p0, final long p1);
    
    long expire(final String p0, final long p1, final ExpiryOption p2);
    
    long pexpire(final String p0, final long p1);
    
    long pexpire(final String p0, final long p1, final ExpiryOption p2);
    
    long expireTime(final String p0);
    
    long pexpireTime(final String p0);
    
    long expireAt(final String p0, final long p1);
    
    long expireAt(final String p0, final long p1, final ExpiryOption p2);
    
    long pexpireAt(final String p0, final long p1);
    
    long pexpireAt(final String p0, final long p1, final ExpiryOption p2);
    
    long ttl(final String p0);
    
    long pttl(final String p0);
    
    long touch(final String p0);
    
    long touch(final String... p0);
    
    List<String> sort(final String p0);
    
    long sort(final String p0, final String p1);
    
    List<String> sort(final String p0, final SortingParams p1);
    
    long sort(final String p0, final SortingParams p1, final String p2);
    
    List<String> sortReadonly(final String p0, final SortingParams p1);
    
    long del(final String p0);
    
    long del(final String... p0);
    
    long unlink(final String p0);
    
    long unlink(final String... p0);
    
    boolean copy(final String p0, final String p1, final boolean p2);
    
    String rename(final String p0, final String p1);
    
    long renamenx(final String p0, final String p1);
    
    Long memoryUsage(final String p0);
    
    Long memoryUsage(final String p0, final int p1);
    
    Long objectRefcount(final String p0);
    
    String objectEncoding(final String p0);
    
    Long objectIdletime(final String p0);
    
    Long objectFreq(final String p0);
    
    String migrate(final String p0, final int p1, final String p2, final int p3);
    
    String migrate(final String p0, final int p1, final int p2, final MigrateParams p3, final String... p4);
    
    Set<String> keys(final String p0);
    
    ScanResult<String> scan(final String p0);
    
    ScanResult<String> scan(final String p0, final ScanParams p1);
    
    ScanResult<String> scan(final String p0, final ScanParams p1, final String p2);
    
    String randomKey();
}
