// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event.platform;

import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.event.Event;

public abstract class PlatformEvent extends Event
{
    private final Platform platform;
    
    protected PlatformEvent(final Platform platform) {
        this.platform = platform;
    }
    
    public Platform getPlatform() {
        return this.platform;
    }
}
