// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.function.Predicate;
import org.bukkit.event.player.PlayerCommandSendEvent;
import net.ess3.provider.CommandSendListenerProvider;

public class BukkitCommandSendListenerProvider extends CommandSendListenerProvider
{
    public BukkitCommandSendListenerProvider(final Filter commandFilter) {
        super(commandFilter);
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onCommandSend(final PlayerCommandSendEvent event) {
        final Predicate<String> filter = this.filter(event.getPlayer());
        event.getCommands().removeIf(filter);
    }
}
