// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.commands;

import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import joptsimple.internal.Strings;
import java.util.Arrays;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.froobworld.saml.Saml;
import org.bukkit.command.CommandExecutor;

public class Saml_TestCommand implements CommandExecutor
{
    private Saml saml;
    
    public Saml_TestCommand(final Saml saml) {
        this.saml = saml;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String cl, final String[] args) {
        if (args.length < 2) {
            sender.sendMessage("/" + cl + " test <group definition>");
            return false;
        }
        final String groupDefinition = Strings.join((String[])Arrays.copyOfRange(args, 1, args.length), " ");
        try {
            if (this.saml.getGroupStore().getGroup(groupDefinition, true) == null) {
                sender.sendMessage(ChatColor.RED + "That group does not seem to exist.");
            }
            else {
                sender.sendMessage(ChatColor.YELLOW + "Everything seems to be in order.");
            }
        }
        catch (final Exception e) {
            if (sender instanceof Player) {
                sender.sendMessage(ChatColor.RED + "There was an exception when trying to retrieve that group. See the console for more information.");
            }
            else {
                sender.sendMessage(ChatColor.RED + "An issue occured when trying to retrieve that group:");
            }
            e.printStackTrace();
        }
        return true;
    }
}
