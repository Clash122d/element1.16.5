// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.event.platform;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.event.Event;

public class ConfigurationLoadEvent extends Event
{
    private final LocalConfiguration configuration;
    
    public ConfigurationLoadEvent(final LocalConfiguration configuration) {
        Preconditions.checkNotNull((Object)configuration);
        this.configuration = configuration;
    }
    
    public LocalConfiguration getConfiguration() {
        return this.configuration;
    }
}
