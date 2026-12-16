// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.logging;

@FunctionalInterface
public interface ProcessLogger
{
    void log(final String p0, final Object... p1);
    
    default void debug(final String message, final Object... args) {
    }
}
