// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.entity.Player;
import java.util.regex.Pattern;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.Util;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionName implements CommandOptionTabCompleter
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin name " + ChatColor.RED + "<a player name>");
            return false;
        }
        if (args.length < 2) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin name " + args[0] + " " + ChatColor.RED + "<new name>");
            return false;
        }
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        final Player petOwner = Bukkit.getServer().getPlayer(args[0]);
        if (petOwner == null || !petOwner.isOnline()) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", lang));
            return true;
        }
        if (!MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Util.formatText(Translation.getString("Message.No.UserHavePet", lang), petOwner.getName()));
            return true;
        }
        final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
        String name = "";
        for (int i = 1; i < args.length; ++i) {
            if (!name.equals("")) {
                name += " ";
            }
            name += args[i];
        }
        name = Colorizer.setColors(name);
        final Pattern regex = Pattern.compile("§[abcdefklmnor0-9]");
        final Matcher regexMatcher = regex.matcher(name);
        if (regexMatcher.find()) {
            name += ChatColor.RESET;
        }
        myPet.setPetName(name);
        sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] new name is now: " + name);
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return null;
        }
        return Collections.emptyList();
    }
}
