// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionExpRate implements CommandOptionTabCompleter
{
    private static List<String> addSetRemoveList;
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        if (args.length == 0 || !args[0].toLowerCase().equals("global")) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", lang));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin exp-rate " + ChatColor.RED + "global");
            return false;
        }
        if (args.length == 1) {
            sender.sendMessage("Global Exp Rate: " + ChatColor.DARK_AQUA + Configuration.LevelSystem.Experience.Modifier.GLOBAL);
        }
        else {
            if (!Util.isDouble(args[1])) {
                sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", lang));
                sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin exp-rate " + args[0].toLowerCase() + " " + ChatColor.RED + "<amount>");
                return false;
            }
            final String s = args[0];
            switch (s) {
                case "global": {
                    Configuration.LevelSystem.Experience.Modifier.GLOBAL = Double.parseDouble(args[1]);
                    break;
                }
            }
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return this.filterTabCompletionResults(CommandOptionExpRate.addSetRemoveList, strings[1]);
        }
        return Collections.emptyList();
    }
    
    static {
        (CommandOptionExpRate.addSetRemoveList = new ArrayList<String>()).add("global");
    }
}
