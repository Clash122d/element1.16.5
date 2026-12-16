// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.event.EventHandler;
import java.util.List;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.Listener;

public class PlayerKick implements Listener
{
    @EventHandler
    public void onPlayerKick(final PlayerKickEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (Main.instance.playereventconfig.isSet("PlayerKick.execute")) {
            EventCommandExecuter.Execute(event.getPlayer(), Main.instance.playereventconfig.getStringList("PlayerKick.execute"), ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
        }
    }
}
