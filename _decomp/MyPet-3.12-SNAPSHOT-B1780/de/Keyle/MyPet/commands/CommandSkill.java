// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.WorldGroup;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandSkill implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        Player petOwner;
        if (args.length == 0 && sender instanceof Player) {
            petOwner = (Player)sender;
        }
        else {
            if (args.length <= 0 || (sender instanceof Player && !Permissions.has((Player)sender, "MyPet.admin"))) {
                if (sender instanceof Player) {
                    sender.sendMessage(Translation.getString("Message.No.AllowedHere", sender));
                }
                else {
                    sender.sendMessage("You can't use this command from server console!");
                }
                return true;
            }
            petOwner = Bukkit.getServer().getPlayer(args[0]);
            if (petOwner == null || !petOwner.isOnline()) {
                sender.sendMessage(Translation.getString("Message.No.PlayerOnline", sender));
                return true;
            }
            if (!MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
                sender.sendMessage(Util.formatText(Translation.getString("Message.No.UserHavePet", sender), petOwner.getName()));
                return true;
            }
        }
        if (WorldGroup.getGroupByWorld(petOwner.getWorld()).isDisabled()) {
            sender.sendMessage(Translation.getString("Message.No.AllowedHere", sender));
        }
        if (MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
            final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
            myPet.autoAssignSkilltree();
            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Skills.Show", sender), myPet.getPetName(), (myPet.getSkilltree() == null) ? "-" : Colorizer.setColors(myPet.getSkilltree().getDisplayName())));
            for (final Skill skill : myPet.getSkills().all()) {
                if (skill.isActive()) {
                    sender.sendMessage("  " + ChatColor.GREEN + skill.getName(MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender)) + ChatColor.RESET + " " + skill.toPrettyString(MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender)));
                }
            }
            return true;
        }
        sender.sendMessage(Translation.getString("Message.No.HasPet", sender));
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (strings.length == 1) {
            if (!(sender instanceof Player)) {
                return null;
            }
            if (Permissions.has((Player)sender, "MyPet.command.info.other")) {
                return null;
            }
        }
        return Collections.emptyList();
    }
}
