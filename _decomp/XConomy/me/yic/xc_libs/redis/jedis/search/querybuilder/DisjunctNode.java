// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

public class DisjunctNode extends IntersectNode
{
    @Override
    public String toString(final Node.Parenthesize mode) {
        final String ret = super.toString(Node.Parenthesize.NEVER);
        if (this.shouldParenthesize(mode)) {
            return "-(" + ret + ")";
        }
        return "-" + ret;
    }
}
