// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.utils;

public class Range
{
    private long _begin;
    private long _end;
    
    public Range(final long begin, final long end) {
        this._begin = begin;
        this._end = end;
    }
    
    public long getBegin() {
        return this._begin;
    }
    
    public long getEnd() {
        return this._end;
    }
    
    public long getWidth() {
        return this.getEnd() - this.getBegin();
    }
    
    public boolean isSingularity() {
        return this.getEnd() == this.getBegin();
    }
    
    public boolean contains(final long value) {
        return this._begin <= value && this._end >= value;
    }
    
    @Override
    public int hashCode() {
        return (int)(this._begin * this._end);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Range && ((Range)obj)._begin == this._begin && ((Range)obj)._end == this._end;
    }
}
