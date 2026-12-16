// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.PickupImpl;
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

public class CommandPickup implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        final Player owner = (Player)sender;
        if (WorldGroup.getGroupByWorld(owner.getWorld()).isDisabled()) {
            owner.sendMessage(Translation.getString("Message.No.AllowedHere", owner));
            return true;
        }
        if (MyPetApi.getMyPetManager().hasActiveMyPet(owner)) {
            final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(owner);
            if (!Permissions.hasExtended(myPet.getOwner().getPlayer(), "MyPet.extended.pickup")) {
                sender.sendMessage(Translation.getString("Message.No.Allowed", owner));
                return true;
            }
            if (myPet.getStatus() == MyPet.PetState.Despawned) {
                sender.sendMessage(Util.formatText(Translation.getString("Message.Call.First", owner), myPet.getPetName()));
                return true;
            }
            if (myPet.getStatus() == MyPet.PetState.Dead) {
                sender.sendMessage(Util.formatText(Translation.getString("Message.Action.Dead", owner), myPet.getPetName()));
                return true;
            }
            if (myPet.getSkills().has(PickupImpl.class)) {
                myPet.getSkills().get(PickupImpl.class).activate();
            }
        }
        else {
            sender.sendMessage(Translation.getString("Message.No.HasPet", owner));
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        return Collections.emptyList();
    }
}
