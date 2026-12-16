// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.resource;

public enum ResourcePackStatus
{
    ACCEPTED(true), 
    DECLINED(false), 
    INVALID_URL(false), 
    FAILED_DOWNLOAD(false), 
    DOWNLOADED(true), 
    FAILED_RELOAD(false), 
    DISCARDED(false), 
    SUCCESSFULLY_LOADED(false);
    
    private final boolean intermediate;
    
    private ResourcePackStatus(final boolean intermediate) {
        this.intermediate = intermediate;
    }
    
    public boolean intermediate() {
        return this.intermediate;
    }
}
