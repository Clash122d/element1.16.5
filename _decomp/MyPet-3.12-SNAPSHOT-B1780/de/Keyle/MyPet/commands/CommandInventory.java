// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Iterator;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.Configuration;
import java.util.Collections;
import java.util.List;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.BackpackImpl;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandInventory implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        final Player player = (Player)sender;
        if (WorldGroup.getGroupByWorld(player.getWorld()).isDisabled()) {
            player.sendMessage(Translation.getString("Message.No.AllowedHere", player));
            return true;
        }
        if (args.length == 0) {
            if (MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
                final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
                if (myPet.getStatus() == MyPet.PetState.Despawned) {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Call.First", player), myPet.getPetName()));
                    return true;
                }
                if (myPet.getStatus() == MyPet.PetState.Dead) {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Action.Dead", player), myPet.getPetName()));
                    return true;
                }
                if (!Permissions.hasExtended(player, "MyPet.extended.inventory") && !Permissions.has(player, "MyPet.admin", false)) {
                    myPet.getOwner().sendMessage(Translation.getString("Message.No.CanUse", player));
                    return true;
                }
                if (myPet.getSkills().has(BackpackImpl.class)) {
                    myPet.getSkills().get(BackpackImpl.class).activate();
                }
            }
            else {
                sender.sendMessage(Translation.getString("Message.No.HasPet", player));
            }
        }
        else if (args.length == 1 && Permissions.has(player, "MyPet.admin", false)) {
            final Player petOwner = Bukkit.getServer().getOfflinePlayer(args[0]).getPlayer();
            final MyPet myPet2 = MyPetApi.getMyPetManager().getMyPet(petOwner);
            if (petOwner == null) {
                sender.sendMessage(Translation.getString("Message.No.PlayerOnline", player));
            }
            else if (MyPetApi.getMyPetManager().hasActiveMyPet(petOwner) && myPet2.getSkills().isActive(BackpackImpl.class)) {
                myPet2.getSkills().get(BackpackImpl.class).openInventory(player);
            }
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player && strings.length == 1 && Permissions.has((Player)sender, "MyPet.admin", false)) {
            return null;
        }
        return Collections.emptyList();
    }
    
    private int getMaxPetCount(final Player p) {
        int maxPetCount = 0;
        if (Permissions.has(p, "MyPet.admin")) {
            maxPetCount = Configuration.Misc.MAX_STORED_PET_COUNT;
        }
        else {
            for (int i = Configuration.Misc.MAX_STORED_PET_COUNT; i > 0; --i) {
                if (Permissions.has(p, "MyPet.petstorage.limit." + i)) {
                    maxPetCount = i;
                    break;
                }
            }
        }
        return maxPetCount;
    }
    
    private int getInactivePetCount(final List<StoredMyPet> pets, final String worldGroup) {
        int inactivePetCount = 0;
        for (final StoredMyPet pet : pets) {
            if (!pet.getWorldGroup().equals(worldGroup)) {
                continue;
            }
            ++inactivePetCount;
        }
        return inactivePetCount;
    }
}
