// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.exception;

public class LocationParseException extends Exception
{
    private final Reason reason;
    private String worldName;
    
    public LocationParseException(final String message) {
        this(message, Reason.FORMAT);
    }
    
    public LocationParseException(final String message, final Reason reason) {
        super(message);
        this.reason = reason;
    }
    
    public LocationParseException(final String message, final Reason reason, final String worldName) {
        super(message);
        this.reason = reason;
        this.worldName = worldName;
    }
    
    public Reason getReason() {
        return this.reason;
    }
    
    public String getWorldName() {
        return this.worldName;
    }
    
    public enum Reason
    {
        WORLD, 
        FORMAT;
    }
}
