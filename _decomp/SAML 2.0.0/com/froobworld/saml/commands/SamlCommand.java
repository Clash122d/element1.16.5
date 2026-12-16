// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.commands;

import java.util.Collection;
import org.bukkit.util.StringUtil;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import com.froobworld.saml.Saml;
import org.bukkit.command.CommandExecutor;

public class SamlCommand implements CommandExecutor
{
    private Saml saml;
    public static TabCompleter tabCompleter;
    
    public SamlCommand(final Saml saml) {
        this.saml = saml;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String cl, final String[] args) {
        if (!sender.hasPermission("saml.saml")) {
            sender.sendMessage(ChatColor.RED + "You don't have permission to use this command.");
            return false;
        }
        if (args.length > 0) {
            if (args[0].equalsIgnoreCase("reload") || args[0].equalsIgnoreCase("rl")) {
                return new Saml_ReloadCommand(this.saml).onCommand(sender, command, cl, args);
            }
            if (args[0].equalsIgnoreCase("stats")) {
                return new Saml_StatsCommand().onCommand(sender, command, cl, args);
            }
            if (args[0].equalsIgnoreCase("test")) {
                return new Saml_TestCommand(this.saml).onCommand(sender, command, cl, args);
            }
        }
        sender.sendMessage(ChatColor.YELLOW + "Simple Anti-Mob Lag " + this.saml.getDescription().getVersion());
        sender.sendMessage(ChatColor.YELLOW + "Resource page: " + ChatColor.WHITE + "https://www.spigotmc.org/resources/67484/");
        sender.sendMessage("");
        sender.sendMessage("/" + cl + " reload - Reload SAML configuration.");
        sender.sendMessage("/" + cl + " stats - Display frozen mob stats.");
        sender.sendMessage("/" + cl + " test <group definition> - Test a group definition.");
        return true;
    }
    
    static {
        SamlCommand.tabCompleter = (TabCompleter)new TabCompleter() {
            public List<String> onTabComplete(final CommandSender sender, final Command command, final String cl, final String[] args) {
                final List<String> completions = new ArrayList<String>();
                if (args.length == 1) {
                    completions.add("reload");
                    completions.add("rl");
                    completions.add("stats");
                    completions.add("test");
                }
                return (List)StringUtil.copyPartialMatches(args[args.length - 1], (Iterable)completions, (Collection)new ArrayList());
            }
        };
    }
}
