// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Shadow;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.command.CommandSender;
import org.bukkit.event.server.ServerCommandEvent;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Locale.Snd;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.Listener;

public class ShadowCommandListener implements Listener
{
    @EventHandler(priority = EventPriority.LOWEST)
    public void onShadowCommand(final PlayerCommandPreprocessEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final String message = event.getMessage();
        if (!message.startsWith("/" + ShadowCommand.prefix + " shadowcmd ")) {
            return;
        }
        event.setCancelled(true);
        final String id = message.substring(("/" + ShadowCommand.prefix + " shadowcmd ").length(), message.length()).split(" ")[0];
        final ShadowCommandInfo cmd = ShadowCommand.getShadowCommand(player, id);
        if (cmd != null) {
            String command = cmd.getCmd();
            final Snd snd = new Snd(player, player);
            command = CMILib.getInstance().getLM().updateSnd(snd, command);
            switch (cmd.getType()) {
                case Console: {
                    command = CMILib.getInstance().getPlaceholderAPIManager().translateOwnPlaceHolder(player, command);
                    final ServerCommandEvent e = new ServerCommandEvent((CommandSender)CMILib.getInstance().getServer().getConsoleSender(), command);
                    CMILib.getInstance().getServer().getPluginManager().callEvent((Event)e);
                    if (e.isCancelled()) {
                        return;
                    }
                    CMILib.getInstance().getServer().dispatchCommand((CommandSender)CMILib.getInstance().getServer().getConsoleSender(), e.getCommand());
                    break;
                }
                case Player: {
                    command = CMILib.getInstance().getPlaceholderAPIManager().translateOwnPlaceHolder(player, command);
                    final PlayerCommandPreprocessEvent ev = new PlayerCommandPreprocessEvent(player, "/" + command);
                    CMILib.getInstance().getServer().getPluginManager().callEvent((Event)ev);
                    if (ev.isCancelled()) {
                        return;
                    }
                    player.performCommand(cmd.getCmd());
                    break;
                }
            }
        }
    }
}
