// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.event.EventHandler;
import java.util.List;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.Listener;

public class PlayerChangeWorld implements Listener
{
    @EventHandler
    public void onPlayerChangedWorldEvent(final PlayerChangedWorldEvent event) {
        if (Main.instance.playereventconfig.isSet("PlayerChangedWorld.execute")) {
            EventCommandExecuter.Execute(event.getPlayer(), Main.instance.playereventconfig.getStringList("PlayerChangedWorld.execute"), ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
        }
    }
}
