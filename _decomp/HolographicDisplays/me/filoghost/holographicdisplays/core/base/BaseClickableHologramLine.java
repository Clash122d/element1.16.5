// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.base;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import org.bukkit.entity.Player;

public abstract class BaseClickableHologramLine extends BaseHologramLine
{
    protected BaseClickableHologramLine(final BaseHologram hologram) {
        super(hologram);
    }
    
    public void onClick(final Player player) {
        try {
            this.invokeExternalClickCallback(player);
        }
        catch (final Throwable t) {
            Log.warning("The plugin " + this.getCreatorPlugin().getName() + " generated an exception when the player " + player.getName() + " clicked a hologram.", t);
        }
    }
    
    public abstract boolean hasClickCallback();
    
    protected abstract void invokeExternalClickCallback(final Player p0);
}
