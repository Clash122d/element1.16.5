// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.event.MyPetSelectSkilltreeEvent;
import de.Keyle.MyPet.api.Util;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionSkilltree implements CommandOptionTabCompleter
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin skilltree " + ChatColor.RED + "<a player name> " + ChatColor.RED + "<new skilltree>");
            return false;
        }
        if (args.length == 1) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + "/petadmin skilltree " + args[0] + " " + ChatColor.RED + "<new skilltree>");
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
        if (MyPetApi.getSkilltreeManager().hasSkilltree(args[1])) {
            final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(args[1]);
            if (skilltree.getMobTypes().contains(myPet.getPetType()) && myPet.setSkilltree(skilltree, MyPetSelectSkilltreeEvent.Source.AdminCommand)) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Util.formatText(Translation.getString("Message.Skilltree.SwitchedToFor", lang), petOwner.getName(), Colorizer.setColors(skilltree.getDisplayName())));
            }
            else {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.Skilltree.NotSwitched", lang));
            }
        }
        else {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Util.formatText(Translation.getString("Message.Command.Skilltree.CantFindSkilltree", lang), args[1]));
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return null;
        }
        if (strings.length == 3) {
            final Player player = Bukkit.getServer().getPlayer(strings[1]);
            if (player == null || !player.isOnline()) {
                return Collections.emptyList();
            }
            if (MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
                final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
                final List<String> skilltreeList = new ArrayList<String>();
                for (final Skilltree skilltree : MyPetApi.getSkilltreeManager().getSkilltrees()) {
                    if (skilltree.getMobTypes().contains(myPet.getPetType())) {
                        skilltreeList.add(skilltree.getName());
                    }
                }
                return this.filterTabCompletionResults(skilltreeList, strings[2]);
            }
        }
        return Collections.emptyList();
    }
}
