// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.ping;

public class PingParseException extends Exception
{
    private final String jsonString;
    
    public PingParseException(final String message, final String jsonString) {
        super(message);
        this.jsonString = jsonString;
    }
    
    public String getJsonString() {
        return this.jsonString;
    }
}
