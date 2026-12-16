// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import org.bukkit.event.Event;
import org.bukkit.command.CommandSender;
import org.bukkit.event.server.ServerCommandEvent;
import net.Zrips.CMILib.Locale.Snd;
import net.Zrips.CMILib.commands.CommandsHandler;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import net.Zrips.CMILib.CMILib;
import org.bukkit.event.Listener;

public class CTextEditorListener implements Listener
{
    private CMILib plugin;
    
    public CTextEditorListener(final CMILib plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void AsyncPlayerChatEvent(final AsyncPlayerChatEvent event) {
        final Player player = event.getPlayer();
        if (!ListEditor.isChatEditing(player)) {
            return;
        }
        final String cmd = ListEditor.getChatEditorCmd(player);
        final String message = event.getMessage().endsWith("?") ? (event.getMessage() + "<>-<>") : event.getMessage();
        if (cmd != null) {
            CMIScheduler.get().runTask(new Runnable() {
                @Override
                public void run() {
                    player.performCommand(cmd + message);
                }
            });
        }
        ListEditor.removeChatEditor(player);
        event.setCancelled(true);
        event.getRecipients().clear();
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onShadowCommand(final PlayerCommandPreprocessEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final String message = event.getMessage();
        if (!message.startsWith("/" + CommandsHandler.getLabel() + " shadowcmd ")) {
            return;
        }
        event.setCancelled(true);
        final String id = message.substring(("/" + CommandsHandler.getLabel() + " shadowcmd ").length(), message.length()).split(" ")[0];
        final ShadowCommandInfo cmd = ListEditor.getShadowCommand(player, id);
        if (cmd != null) {
            String command = cmd.getCmd();
            final Snd snd = new Snd(player, player);
            command = this.plugin.getLM().updateSnd(snd, command);
            switch (cmd.getType()) {
                case Console: {
                    command = this.plugin.getPlaceholderAPIManager().translateOwnPlaceHolder(player, command);
                    final ServerCommandEvent e = new ServerCommandEvent((CommandSender)this.plugin.getServer().getConsoleSender(), command);
                    this.plugin.getServer().getPluginManager().callEvent((Event)e);
                    if (e.isCancelled()) {
                        return;
                    }
                    this.plugin.getServer().dispatchCommand((CommandSender)this.plugin.getServer().getConsoleSender(), e.getCommand());
                    break;
                }
                case Player: {
                    command = this.plugin.getPlaceholderAPIManager().translateOwnPlaceHolder(player, command);
                    final PlayerCommandPreprocessEvent ev = new PlayerCommandPreprocessEvent(player, "/" + command);
                    this.plugin.getServer().getPluginManager().callEvent((Event)ev);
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
