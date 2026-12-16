// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.BeaconImpl;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandBeacon implements CommandTabCompleter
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
        if (!MyPetApi.getMyPetManager().hasActiveMyPet(player)) {
            sender.sendMessage(Translation.getString("Message.No.HasPet", player));
            return true;
        }
        final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(player);
        if (!Permissions.hasExtended(player, "MyPet.extended.beacon")) {
            myPet.getOwner().sendMessage(Translation.getString("Message.No.CanUse", player));
            return true;
        }
        if (myPet.getStatus() == MyPet.PetState.Despawned) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Call.First", player), myPet.getPetName()));
            return true;
        }
        if (myPet.getStatus() == MyPet.PetState.Dead) {
            sender.sendMessage(Util.formatText(Translation.getString("Message.Action.Dead", player), myPet.getPetName()));
            return true;
        }
        if (myPet.getSkills().isActive(BeaconImpl.class)) {
            myPet.getSkills().get(BeaconImpl.class).activate();
        }
        else {
            sender.sendMessage(Util.formatText(Translation.getString("Message.No.Skill", player), myPet.getPetName(), Translation.getString("Name.Skill.Beacon", player)));
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        return Collections.emptyList();
    }
}
