// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import java.util.Date;
import com.onarandombox.MultiverseCore.api.MultiverseCoreConfig;
import org.bukkit.entity.Player;

public class MVPlayerSession
{
    private Player player;
    private long teleportLast;
    private long messageLast;
    private MultiverseCoreConfig config;
    
    public MVPlayerSession(final Player player, final MultiverseCoreConfig config) {
        this.teleportLast = 0L;
        this.messageLast = 0L;
        this.player = player;
        this.config = config;
    }
    
    public void teleport() {
        this.teleportLast = new Date().getTime();
    }
    
    public boolean getTeleportable() {
        final long time = new Date().getTime();
        return time - this.teleportLast > this.config.getTeleportCooldown();
    }
}
