// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.cmd;

import org.bukkit.permissions.Permissible;
import org.bukkit.command.RemoteConsoleCommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import dev.geco.gsit.GSitMain;
import org.bukkit.command.CommandExecutor;

public class GSitReloadCommand implements CommandExecutor
{
    private final GSitMain gSitMain;
    
    public GSitReloadCommand(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    public boolean onCommand(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String label, final String[] args) {
        if (!(sender instanceof Player) && !(sender instanceof ConsoleCommandSender) && !(sender instanceof RemoteConsoleCommandSender)) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.command-sender-error", new Object[0]);
            return true;
        }
        if (!this.gSitMain.getPermissionService().hasPermission((Permissible)sender, "Reload")) {
            this.gSitMain.getMessageService().sendMessage(sender, "Messages.command-permission-error", new Object[0]);
            return true;
        }
        this.gSitMain.reload(sender);
        this.gSitMain.getMessageService().sendMessage(sender, "Plugin.plugin-reload", new Object[0]);
        return true;
    }
}
