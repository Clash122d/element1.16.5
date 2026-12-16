// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.MigrateParams;
import me.yic.xc_libs.redis.jedis.Response;

public interface DatabasePipelineCommands
{
    Response<String> select(final int p0);
    
    Response<Long> dbSize();
    
    Response<String> swapDB(final int p0, final int p1);
    
    Response<Long> move(final String p0, final int p1);
    
    Response<Long> move(final byte[] p0, final int p1);
    
    Response<Boolean> copy(final String p0, final String p1, final int p2, final boolean p3);
    
    Response<Boolean> copy(final byte[] p0, final byte[] p1, final int p2, final boolean p3);
    
    Response<String> migrate(final String p0, final int p1, final byte[] p2, final int p3, final int p4);
    
    Response<String> migrate(final String p0, final int p1, final int p2, final int p3, final MigrateParams p4, final byte[]... p5);
    
    Response<String> migrate(final String p0, final int p1, final String p2, final int p3, final int p4);
    
    Response<String> migrate(final String p0, final int p1, final int p2, final int p3, final MigrateParams p4, final String... p5);
}
