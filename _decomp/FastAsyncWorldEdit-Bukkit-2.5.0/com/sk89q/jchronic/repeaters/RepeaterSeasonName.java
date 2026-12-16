// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;

public class RepeaterSeasonName extends Repeater<Object>
{
    public RepeaterSeasonName(final Object type) {
        super(type);
    }
    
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
        return String.valueOf(super.toString()) + "-season-" + this.getType();
    }
}
