// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.formatting;

import org.jetbrains.annotations.Nullable;

public abstract class Format
{
    public abstract boolean matches(@Nullable final String p0, final String p1);
    
    public abstract double toDouble(final String p0) throws NumberFormatException;
    
    public abstract String toFormat(final double p0);
    
    public abstract String getName();
}
