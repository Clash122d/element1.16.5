// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.command;

import java.util.Arrays;
import org.bukkit.entity.Player;
import java.util.UUID;
import com.jedk1.jedcore.util.UpdateChecker;
import com.jedk1.jedcore.JedCore;
import org.bukkit.ChatColor;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.command.PKCommand;

public class JedCoreCommand extends PKCommand
{
    public JedCoreCommand() {
        super("jedcore", "/bending jedcore", "This command will show the statistics and version of JedCore.", new String[] { "jedcore", "jc" });
    }
    
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.correctLength(sender, args.size(), 0, 1) || (!this.hasPermission(sender) && !this.isSenderJedCoreDev(sender))) {
            return;
        }
        if (args.size() == 0) {
            sender.sendMessage(String.valueOf(ChatColor.GRAY) + "Running JedCore Build: " + String.valueOf(ChatColor.RED) + JedCore.plugin.getDescription().getVersion());
            sender.sendMessage(String.valueOf(ChatColor.GRAY) + "Developed by: " + String.valueOf(ChatColor.RED) + JedCore.plugin.getDescription().getAuthors().toString().replace("[", "").replace("]", ""));
            sender.sendMessage(String.valueOf(ChatColor.GRAY) + "Modified by: " + String.valueOf(ChatColor.RED) + "plushmonkey");
            sender.sendMessage(String.valueOf(ChatColor.GRAY) + "URL: " + String.valueOf(ChatColor.RED) + String.valueOf(ChatColor.ITALIC) + UpdateChecker.downloadURL);
        }
        else if (args.size() == 1 && (this.hasPermission(sender, "debug") || this.isSenderJedCoreDev(sender))) {
            if (args.get(0).equalsIgnoreCase("refresh")) {
                sender.sendMessage(String.valueOf(ChatColor.AQUA) + "Jedcore refreshed.");
            }
        }
        else {
            this.help(sender, false);
        }
    }
    
    private boolean isSenderJedCoreDev(final CommandSender sender) {
        final UUID[] devs = { UUID.fromString("4eb6315e-9dd1-49f7-b582-c1170e497ab0"), UUID.fromString("d57565a5-e6b0-44e3-a026-979d5de10c4d") };
        if (sender instanceof final Player player) {
            if (Arrays.asList(devs).contains(player.getUniqueId())) {
                return true;
            }
        }
        return false;
    }
}
