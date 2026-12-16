// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import java.util.regex.Pattern;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.util.NameFilter;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandName implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        final Player petOwner = (Player)sender;
        if (WorldGroup.getGroupByWorld(petOwner.getWorld()).isDisabled()) {
            petOwner.sendMessage(Translation.getString("Message.No.AllowedHere", petOwner));
            return true;
        }
        if (MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
            if (args.length < 1) {
                return false;
            }
            final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
            if (!Permissions.has(petOwner, "MyPet.command.name")) {
                myPet.getOwner().sendMessage(Translation.getString("Message.No.CanUse", petOwner));
                return true;
            }
            String name = "";
            for (final String arg : args) {
                if (!name.equals("")) {
                    name += " ";
                }
                name += arg;
            }
            if (!NameFilter.isClean(name)) {
                sender.sendMessage(Translation.getString("Message.Command.Name.Filter", petOwner));
                return true;
            }
            name = Colorizer.setColors(name);
            final Pattern regex = Pattern.compile("§[abcdefklmnor0-9]");
            final Matcher regexMatcher = regex.matcher(name);
            if (regexMatcher.find()) {
                name += ChatColor.RESET;
            }
            final String nameWihtoutColors = Util.cutString(ChatColor.stripColor(name), 64);
            name = Util.cutString(name, 64);
            if (nameWihtoutColors.length() <= Configuration.Name.MAX_LENGTH) {
                myPet.setPetName(name);
                if (Permissions.has(petOwner, "MyPet.command.name.color")) {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Name.New", petOwner), name));
                }
                else {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Name.New", petOwner), nameWihtoutColors));
                }
            }
            else {
                sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Name.ToLong", petOwner), name, Configuration.Name.MAX_LENGTH));
            }
        }
        else {
            sender.sendMessage(Translation.getString("Message.No.HasPet", petOwner));
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        return Collections.emptyList();
    }
}
