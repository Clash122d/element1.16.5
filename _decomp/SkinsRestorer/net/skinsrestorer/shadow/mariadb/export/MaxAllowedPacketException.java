// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.export;

import java.io.IOException;

public class MaxAllowedPacketException extends IOException
{
    private static final long serialVersionUID = 5669184960442818475L;
    private final boolean mustReconnect;
    
    public MaxAllowedPacketException(final String message, final boolean mustReconnect) {
        super(message);
        this.mustReconnect = mustReconnect;
    }
    
    public boolean isMustReconnect() {
        return this.mustReconnect;
    }
}
