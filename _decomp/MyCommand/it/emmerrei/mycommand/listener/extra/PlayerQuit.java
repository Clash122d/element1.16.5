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
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.Listener;

public class PlayerQuit implements Listener
{
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        if (ExtraListener.QUIT_MESSAGE != "") {
            final String message = ReplaceVariables.Replace(event.getPlayer(), ExtraListener.QUIT_MESSAGE, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            event.setQuitMessage(message);
        }
        if (Main.instance.playereventconfig.isSet("PlayerQuit.execute")) {
            EventCommandExecuter.Execute(event.getPlayer(), Main.instance.playereventconfig.getStringList("PlayerQuit.execute"), ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
        }
    }
}
