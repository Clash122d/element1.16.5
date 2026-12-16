// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.repeaters;

import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.tags.Pointer;
import java.util.Iterator;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;
import com.sk89q.jchronic.tags.Tag;

public abstract class Repeater<T> extends Tag<T> implements Comparable<Repeater<?>>
{
    public Repeater(final T type) {
        super(type);
    }
    
    public static List<Token> scan(final List<Token> tokens) {
        return scan(tokens, new Options());
    }
    
    public static List<Token> scan(final List<Token> tokens, final Options options) {
        for (final Token token : tokens) {
            Tag<?> t = RepeaterMonthName.scan(token);
            if (t != null) {
                token.tag(t);
            }
            t = RepeaterDayName.scan(token);
            if (t != null) {
                token.tag(t);
            }
            t = RepeaterDayPortion.scan(token);
            if (t != null) {
                token.tag(t);
            }
            t = RepeaterTime.scan(token, tokens, options);
            if (t != null) {
                token.tag(t);
            }
            t = RepeaterUnit.scan(token);
            if (t != null) {
                token.tag(t);
            }
        }
        return tokens;
    }
    
    public int compareTo(final Repeater<?> other) {
        return Integer.valueOf(this.getWidth()).compareTo(other.getWidth());
    }
    
    public abstract int getWidth();
    
    public Span nextSpan(final Pointer.PointerType pointer) {
        if (this.getNow() == null) {
            throw new IllegalStateException("Start point must be set before calling #next");
        }
        return this._nextSpan(pointer);
    }
    
    protected abstract Span _nextSpan(final Pointer.PointerType p0);
    
    public Span thisSpan(final Pointer.PointerType pointer) {
        if (this.getNow() == null) {
            throw new IllegalStateException("Start point must be set before calling #this");
        }
        return this._thisSpan(pointer);
    }
    
    protected abstract Span _thisSpan(final Pointer.PointerType p0);
    
    public abstract Span getOffset(final Span p0, final int p1, final Pointer.PointerType p2);
    
    @Override
    public String toString() {
        return "repeater";
    }
}
