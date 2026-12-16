// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandStop implements CommandTabCompleter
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
            final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
            if (myPet.getStatus() == MyPet.PetState.Despawned) {
                sender.sendMessage(Util.formatText(Translation.getString("Message.Call.First", petOwner), myPet.getPetName()));
                return true;
            }
            if (myPet.getStatus() == MyPet.PetState.Dead) {
                sender.sendMessage(Util.formatText(Translation.getString("Message.Action.Dead", petOwner), myPet.getPetName()));
                return true;
            }
            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Stop.Attack", petOwner), myPet.getPetName()));
            myPet.getEntity().ifPresent(MyPetBukkitEntity::forgetTarget);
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
