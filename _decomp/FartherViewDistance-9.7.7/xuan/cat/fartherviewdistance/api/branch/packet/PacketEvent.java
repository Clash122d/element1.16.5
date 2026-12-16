// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.branch.packet;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public abstract class PacketEvent extends Event implements Cancellable
{
    private final Player player;
    private boolean cancel;
    
    public PacketEvent(final Player player) {
        super(!Bukkit.isPrimaryThread());
        this.cancel = false;
        this.player = player;
    }
    
    public final boolean isCancelled() {
        return this.cancel;
    }
    
    public final void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }
    
    public final Player getPlayer() {
        return this.player;
    }
}
