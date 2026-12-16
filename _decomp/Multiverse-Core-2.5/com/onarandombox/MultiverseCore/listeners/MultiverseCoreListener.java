// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import com.onarandombox.MultiverseCore.event.MVConfigReloadEvent;
import com.onarandombox.MultiverseCore.event.MVPlayerTouchedPortalEvent;
import com.onarandombox.MultiverseCore.event.MVRespawnEvent;
import com.onarandombox.MultiverseCore.event.MVTeleportEvent;
import com.onarandombox.MultiverseCore.event.MVVersionEvent;
import com.onarandombox.MultiverseCore.event.MVWorldDeleteEvent;
import org.bukkit.event.EventHandler;
import com.onarandombox.MultiverseCore.event.MVWorldPropertyChangeEvent;
import org.bukkit.event.Listener;

public abstract class MultiverseCoreListener implements Listener
{
    @EventHandler
    public void worldPropertyChange(final MVWorldPropertyChangeEvent event) {
    }
    
    @EventHandler
    public void worldDelete(final MVWorldDeleteEvent event) {
    }
    
    @EventHandler
    public void versionRequest(final MVVersionEvent event) {
    }
    
    @EventHandler
    public void playerTeleport(final MVTeleportEvent event) {
    }
    
    @EventHandler
    public void playerRespawn(final MVRespawnEvent event) {
    }
    
    @EventHandler
    public void playerTouchedPortal(final MVPlayerTouchedPortalEvent event) {
    }
    
    @EventHandler
    public void configReload(final MVConfigReloadEvent event) {
    }
}
