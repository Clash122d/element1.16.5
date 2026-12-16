// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

public class DoubleRangeValue extends RangeValue
{
    private final double from;
    private final double to;
    
    private static void appendNum(final StringBuilder sb, final double n, final boolean inclusive) {
        if (!inclusive) {
            sb.append("(");
        }
        if (n == Double.NEGATIVE_INFINITY) {
            sb.append("-inf");
        }
        else if (n == Double.POSITIVE_INFINITY) {
            sb.append("inf");
        }
        else {
            sb.append(n);
        }
    }
    
    public DoubleRangeValue(final double from, final double to) {
        this.from = from;
        this.to = to;
    }
    
    @Override
    protected void appendFrom(final StringBuilder sb, final boolean inclusive) {
        appendNum(sb, this.from, inclusive);
    }
    
    @Override
    protected void appendTo(final StringBuilder sb, final boolean inclusive) {
        appendNum(sb, this.to, inclusive);
    }
}
