// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.api.events;

import org.bukkit.Bukkit;
import com.loohp.imageframe.objectholders.Scheduler;
import com.loohp.imageframe.objectholders.ImageMap;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class ImageMapUpdatedEvent extends Event
{
    private static final HandlerList HANDLERS;
    private final ImageMap imageMap;
    
    public static HandlerList getHandlerList() {
        return ImageMapUpdatedEvent.HANDLERS;
    }
    
    public ImageMapUpdatedEvent(final ImageMap imageMap) {
        super(Scheduler.FOLIA || !Bukkit.isPrimaryThread());
        this.imageMap = imageMap;
    }
    
    public ImageMap getImageMap() {
        return this.imageMap;
    }
    
    public HandlerList getHandlers() {
        return ImageMapUpdatedEvent.HANDLERS;
    }
    
    static {
        HANDLERS = new HandlerList();
    }
}
