// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

public class DisjunctUnionNode extends DisjunctNode
{
    @Override
    protected String getJoinString() {
        return "|";
    }
}
