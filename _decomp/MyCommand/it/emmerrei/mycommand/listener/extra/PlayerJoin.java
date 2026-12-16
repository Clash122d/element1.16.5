// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.event.EventHandler;
import java.util.List;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class PlayerJoin implements Listener
{
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        if (ExtraListener.JOIN_MESSAGE != "") {
            final String message = ReplaceVariables.Replace(event.getPlayer(), ExtraListener.JOIN_MESSAGE, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            event.setJoinMessage(message);
        }
        if (Main.instance.playereventconfig.isSet("PlayerJoin.execute")) {
            EventCommandExecuter.Execute(event.getPlayer(), Main.instance.playereventconfig.getStringList("PlayerJoin.execute"), ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
        }
    }
}
