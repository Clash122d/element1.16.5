// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

public abstract class RangeValue extends Value
{
    private boolean inclusiveMin;
    private boolean inclusiveMax;
    
    public RangeValue() {
        this.inclusiveMin = true;
        this.inclusiveMax = true;
    }
    
    @Override
    public boolean isCombinable() {
        return false;
    }
    
    protected abstract void appendFrom(final StringBuilder p0, final boolean p1);
    
    protected abstract void appendTo(final StringBuilder p0, final boolean p1);
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append('[');
        this.appendFrom(sb, this.inclusiveMin);
        sb.append(' ');
        this.appendTo(sb, this.inclusiveMax);
        sb.append(']');
        return sb.toString();
    }
    
    public RangeValue inclusiveMin(final boolean val) {
        this.inclusiveMin = val;
        return this;
    }
    
    public RangeValue inclusiveMax(final boolean val) {
        this.inclusiveMax = val;
        return this;
    }
}
