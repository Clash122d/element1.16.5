// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.Util;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.CommandSender;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionExp implements CommandOptionTabCompleter
{
    private static List<String> addSetRemoveList;
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin exp " + ChatColor.RED + "<a player name>");
            return false;
        }
        if (args.length < 2) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin exp " + args[0] + " " + ChatColor.RED + "<amount>");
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
        int valueInd = 1;
        int operatorInd = 2;
        if (args.length > 2 && Util.isDouble(args[2])) {
            valueInd = 2;
            operatorInd = 1;
        }
        String value = args[valueInd];
        boolean level = false;
        double exp = myPet.getExp();
        if (value.endsWith("l") || value.endsWith("L")) {
            level = true;
            value = value.substring(0, value.length() - 1);
        }
        if (args.length == 2 || args[operatorInd].equalsIgnoreCase("set")) {
            if (level) {
                if (Util.isInt(value)) {
                    exp = myPet.getExperience().getExpByLevel(Math.min(Integer.parseInt(value), Configuration.LevelSystem.Experience.LEVEL_CAP));
                }
            }
            else if (Util.isDouble(value)) {
                exp = Math.min(Double.parseDouble(value), myPet.getExperience().getMaxExp());
            }
        }
        else if (args[operatorInd].equalsIgnoreCase("add")) {
            if (level) {
                if (Util.isInt(value)) {
                    final int newLevel = Math.min(myPet.getExperience().getLevel() + Integer.parseInt(value), Configuration.LevelSystem.Experience.LEVEL_CAP);
                    exp = myPet.getExperience().getExpByLevel(newLevel);
                }
            }
            else if (Util.isDouble(value)) {
                exp = Math.min(Double.parseDouble(value) + exp, myPet.getExperience().getMaxExp());
            }
        }
        else if (args[operatorInd].equalsIgnoreCase("remove")) {
            if (level) {
                if (Util.isInt(value)) {
                    final int oldLevel = myPet.getExperience().getLevel();
                    if (oldLevel - Integer.parseInt(value) <= 1) {
                        exp = 0.0;
                    }
                    else {
                        exp = myPet.getExperience().getExpByLevel(oldLevel - Integer.parseInt(value));
                    }
                }
            }
            else if (Util.isDouble(value)) {
                exp -= Double.parseDouble(value);
            }
        }
        myPet.getExperience().setExp(exp);
        sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] set exp to " + exp + ". Pet is now level " + myPet.getExperience().getLevel() + ".");
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return null;
        }
        if (strings.length == 4) {
            return this.filterTabCompletionResults(CommandOptionExp.addSetRemoveList, strings[3]);
        }
        return Collections.emptyList();
    }
    
    static {
        (CommandOptionExp.addSetRemoveList = new ArrayList<String>()).add("add");
        CommandOptionExp.addSetRemoveList.add("set");
        CommandOptionExp.addSetRemoveList.add("remove");
    }
}
