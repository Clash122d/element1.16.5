// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.listener;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.minelink.ctplus.event.CombatLogEvent;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.event.Listener;

public class InstakillListener implements Listener
{
    private final CombatTagPlus plugin;
    
    public InstakillListener(final CombatTagPlus plugin) {
        this.plugin = (CombatTagPlus)Preconditions.checkNotNull((Object)plugin, (Object)"Null plugin");
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCombatLog(final CombatLogEvent event) {
        if (!this.plugin.getSettings().instantlyKill()) {
            return;
        }
        if (event.getReason() == CombatLogEvent.Reason.TAGGED) {
            event.getPlayer().setHealth(0.0);
        }
    }
}
