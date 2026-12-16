// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.event;

import org.bukkit.event.HandlerList;
import java.util.Map;
import org.bukkit.event.Event;

public class MVVersionEvent extends Event
{
    private final StringBuilder versionInfoBuilder;
    private final Map<String, String> detailedVersionInfo;
    private static final HandlerList HANDLERS;
    
    static {
        HANDLERS = new HandlerList();
    }
    
    public MVVersionEvent(final String legacyVersionInfo, final Map<String, String> files) {
        this.versionInfoBuilder = new StringBuilder(legacyVersionInfo);
        this.detailedVersionInfo = files;
    }
    
    public HandlerList getHandlers() {
        return MVVersionEvent.HANDLERS;
    }
    
    public static HandlerList getHandlerList() {
        return MVVersionEvent.HANDLERS;
    }
    
    public String getVersionInfo() {
        return this.versionInfoBuilder.toString();
    }
    
    public Map<String, String> getDetailedVersionInfo() {
        return this.detailedVersionInfo;
    }
    
    public void appendVersionInfo(final String moreVersionInfo) {
        this.versionInfoBuilder.append(moreVersionInfo);
    }
}
