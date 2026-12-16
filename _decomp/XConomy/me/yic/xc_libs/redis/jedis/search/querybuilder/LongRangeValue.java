// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

public class LongRangeValue extends RangeValue
{
    private final long from;
    private final long to;
    
    @Override
    public boolean isCombinable() {
        return false;
    }
    
    private static void appendNum(final StringBuilder sb, final long n, final boolean inclusive) {
        if (!inclusive) {
            sb.append("(");
        }
        if (n == Long.MIN_VALUE) {
            sb.append("-inf");
        }
        else if (n == Long.MAX_VALUE) {
            sb.append("inf");
        }
        else {
            sb.append(Long.toString(n));
        }
    }
    
    public LongRangeValue(final long from, final long to) {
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
