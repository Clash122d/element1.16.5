// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.event.EventHandler;
import java.util.List;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.Listener;

public class PlayerRespawn implements Listener
{
    @EventHandler
    public void onPlayerRespawn(final PlayerRespawnEvent event) {
        if (Main.instance.playereventconfig.isSet("PlayerRespawn.execute")) {
            EventCommandExecuter.Execute(event.getPlayer(), Main.instance.playereventconfig.getStringList("PlayerRespawn.execute"), ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
        }
    }
}
