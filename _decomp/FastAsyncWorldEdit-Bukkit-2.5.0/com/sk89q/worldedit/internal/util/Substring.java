// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.util;

import java.util.Objects;
import com.google.common.base.Preconditions;

public final class Substring
{
    private final String substring;
    private final int start;
    private final int end;
    
    public static Substring from(final String original, final int start) {
        return new Substring(original.substring(start), start, original.length());
    }
    
    public static Substring from(final String original, final int start, final int end) {
        return new Substring(original.substring(start, end), start, end);
    }
    
    public static Substring wrap(final String substring, final int start, final int end) {
        Preconditions.checkArgument(0 <= start, (Object)"Start must be greater than or equal to zero");
        Preconditions.checkArgument(start <= end, (Object)"End must be greater than or equal to start");
        return new Substring(substring, start, end);
    }
    
    private Substring(final String substring, final int start, final int end) {
        this.substring = substring;
        this.start = start;
        this.end = end;
    }
    
    public String getSubstring() {
        return this.substring;
    }
    
    public int getStart() {
        return this.start;
    }
    
    public int getEnd() {
        return this.end;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Substring substring1 = (Substring)o;
        return this.start == substring1.start && this.end == substring1.end && this.substring.equals(substring1.substring);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.substring, this.start, this.end);
    }
    
    @Override
    public String toString() {
        return "Substring{substring='" + this.substring + "',start=" + this.start + ",end=" + this.end;
    }
}
