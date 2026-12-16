// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.BossBar;

import net.Zrips.CMILib.events.EventAnnotation;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public final class CMIBossBarHideEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private boolean cancel;
    private BossBarInfo bossBar;
    
    public CMIBossBarHideEvent(final BossBarInfo bossBar) {
        this.bossBar = null;
        this.bossBar = bossBar;
    }
    
    @EventAnnotation(info = "Fired when CMI boss bar should be hidden. Can be canceled.")
    public HandlerList getHandlers() {
        return CMIBossBarHideEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return CMIBossBarHideEvent.handlers;
    }
    
    public final void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }
    
    public final boolean isCancelled() {
        return this.cancel;
    }
    
    public BossBarInfo getBossBar() {
        return this.bossBar;
    }
    
    public void setBossBar(final BossBarInfo bossBar) {
        this.bossBar = bossBar;
    }
    
    static {
        handlers = new HandlerList();
    }
}
