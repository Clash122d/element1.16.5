// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.exceptions;

public class PacketEventsLoadFailureException extends RuntimeException
{
    public PacketEventsLoadFailureException(final String message) {
        super(message);
    }
    
    public PacketEventsLoadFailureException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public PacketEventsLoadFailureException() {
        this("PacketEvents failed to load...");
    }
    
    public PacketEventsLoadFailureException(final Throwable t) {
        this("PacketEvents failed to load...", t);
    }
}
