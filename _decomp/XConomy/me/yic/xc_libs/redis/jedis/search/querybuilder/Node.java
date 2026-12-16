// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

public interface Node
{
    String toString(final Parenthesize p0);
    
    String toString();
    
    public enum Parenthesize
    {
        ALWAYS, 
        NEVER, 
        DEFAULT;
    }
}
