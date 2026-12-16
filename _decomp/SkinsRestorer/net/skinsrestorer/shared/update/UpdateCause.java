// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.update;

public enum UpdateCause
{
    STARTUP, 
    ERROR, 
    SCHEDULED, 
    NO_NETWORK;
    
    public boolean isError() {
        return this == UpdateCause.ERROR;
    }
}
