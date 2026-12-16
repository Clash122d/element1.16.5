// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.commands;

import net.axay.antidisconnectspam.main.Manager;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class OpenGUI
{
    public static void onCommand(final CommandSender sender) {
        if (sender instanceof Player) {
            final Player p = (Player)sender;
            Manager.getPlugin().getPluginConfigManager().getMainSettingsGUI().open(p);
        }
        else {
            sender.sendMessage("You have to be a player to be able to execute this command!");
        }
    }
}
