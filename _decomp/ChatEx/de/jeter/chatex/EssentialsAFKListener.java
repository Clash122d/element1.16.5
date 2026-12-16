// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import de.jeter.chatex.utils.Utils;
import de.jeter.chatex.utils.Config;
import net.ess3.api.events.AfkStatusChangeEvent;
import org.bukkit.event.Listener;

public class EssentialsAFKListener implements Listener
{
    @EventHandler(ignoreCancelled = true)
    public void onAFKChangeEvent(final AfkStatusChangeEvent event) {
        final Player player = event.getAffected().getBase();
        if (event.getValue()) {
            final String format = Config.TABLIST_FORMAT.getString().replace("%afk", Config.AFK_FORMAT.getString());
            player.setPlayerListName(Utils.replacePlayerPlaceholders(player, format));
            return;
        }
        player.setPlayerListName(Utils.replacePlayerPlaceholders(player, Config.TABLIST_FORMAT.getString()));
    }
}
