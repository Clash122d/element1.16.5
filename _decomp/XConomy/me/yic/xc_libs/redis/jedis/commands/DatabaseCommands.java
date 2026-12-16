// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.MigrateParams;
import me.yic.xc_libs.redis.jedis.args.FlushMode;

public interface DatabaseCommands
{
    String select(final int p0);
    
    long dbSize();
    
    String flushDB(final FlushMode p0);
    
    String swapDB(final int p0, final int p1);
    
    long move(final String p0, final int p1);
    
    long move(final byte[] p0, final int p1);
    
    boolean copy(final String p0, final String p1, final int p2, final boolean p3);
    
    boolean copy(final byte[] p0, final byte[] p1, final int p2, final boolean p3);
    
    String migrate(final String p0, final int p1, final String p2, final int p3, final int p4);
    
    String migrate(final String p0, final int p1, final byte[] p2, final int p3, final int p4);
    
    String migrate(final String p0, final int p1, final int p2, final int p3, final MigrateParams p4, final String... p5);
    
    String migrate(final String p0, final int p1, final int p2, final int p3, final MigrateParams p4, final byte[]... p5);
}
