// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import me.jasperjh.animatedscoreboard.objects.trigger.PlayerTriggerHandler;
import org.bukkit.event.Listener;

public class TriggerListener implements Listener
{
    private final PlayerTriggerHandler triggerHandler;
    
    @EventHandler
    public void onEnable(final PluginEnableEvent event) {
        this.triggerHandler.insert();
    }
    
    public TriggerListener(final PlayerTriggerHandler triggerHandler) {
        this.triggerHandler = triggerHandler;
    }
}
