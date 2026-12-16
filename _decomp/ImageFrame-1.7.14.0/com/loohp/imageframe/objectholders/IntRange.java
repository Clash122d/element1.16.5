// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.Objects;
import java.util.Arrays;

public class IntRange
{
    private final int start;
    private final int end;
    
    public static IntRange of(final String input) {
        final String[] parts = Arrays.stream(input.split("-")).map(s -> s.trim()).filter(s -> !s.isEmpty()).toArray(String[]::new);
        if (parts.length == 1) {
            return of(Integer.parseInt(parts[0]));
        }
        if (parts.length == 2) {
            return of(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }
        throw new IllegalArgumentException("Invalid range format: " + input);
    }
    
    public static IntRange of(final int value) {
        return new IntRange(value, value);
    }
    
    public static IntRange of(final int start, final int end) {
        return (start <= end) ? new IntRange(start, end) : new IntRange(end, start);
    }
    
    private IntRange(final int start, final int end) {
        this.start = start;
        this.end = end;
    }
    
    public int getStart() {
        return this.start;
    }
    
    public int getEnd() {
        return this.end;
    }
    
    public boolean satisfies(final int value) {
        return this.start <= value && value <= this.end;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IntRange intRange = (IntRange)o;
        return this.start == intRange.start && this.end == intRange.end;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.start, this.end);
    }
}
