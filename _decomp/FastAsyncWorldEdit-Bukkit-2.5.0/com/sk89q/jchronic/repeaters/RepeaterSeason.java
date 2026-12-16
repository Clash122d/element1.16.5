// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;

public class RepeaterSeason extends RepeaterUnit
{
    public static final int SEASON_SECONDS = 7862400;
    
    @Override
    protected Span _nextSpan(final Pointer.PointerType pointer) {
        throw new IllegalStateException("Not implemented.");
    }
    
    @Override
    protected Span _thisSpan(final Pointer.PointerType pointer) {
        throw new IllegalStateException("Not implemented.");
    }
    
    @Override
    public Span getOffset(final Span span, final int amount, final Pointer.PointerType pointer) {
        throw new IllegalStateException("Not implemented.");
    }
    
    @Override
    public int getWidth() {
        return 7862400;
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-season";
    }
}
