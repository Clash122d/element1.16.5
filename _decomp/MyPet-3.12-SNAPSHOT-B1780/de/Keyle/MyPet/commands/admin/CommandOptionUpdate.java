// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import org.bukkit.ChatColor;
import de.Keyle.MyPet.util.Updater;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOption;

public class CommandOptionUpdate implements CommandOption
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (Updater.isUpdateAvailable()) {
            sender.sendMessage("A new version is available: " + ChatColor.GOLD + Updater.getLatest());
        }
        else {
            sender.sendMessage("Your version of MyPet is up to date.");
        }
        return true;
    }
}
