// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

public abstract class Value
{
    public boolean isCombinable() {
        return false;
    }
    
    @Override
    public abstract String toString();
}
