// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandCall implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        final Player petOwner = (Player)sender;
        if (WorldGroup.getGroupByWorld(petOwner.getWorld()).isDisabled()) {
            sender.sendMessage(Translation.getString("Message.No.AllowedHere", petOwner));
            return true;
        }
        if (MyPetApi.getMyPetManager().hasActiveMyPet(petOwner)) {
            final MyPet myPet = MyPetApi.getMyPetManager().getMyPet(petOwner);
            if (myPet.getEntity().isPresent()) {
                myPet.removePet(true);
            }
            switch (myPet.createEntity()) {
                case Success: {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Call.Success", petOwner), myPet.getPetName()));
                    break;
                }
                case Canceled: {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", petOwner), myPet.getPetName()));
                    break;
                }
                case NoSpace: {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", petOwner), myPet.getPetName()));
                    break;
                }
                case NotAllowed: {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.No.AllowedHere", petOwner), myPet.getPetName()));
                    break;
                }
                case Dead: {
                    if (Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                        sender.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead", petOwner), myPet.getPetName()));
                        break;
                    }
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead.Respawn", petOwner), myPet.getPetName(), myPet.getRespawnTime()));
                    break;
                }
                case Flying: {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Flying", petOwner), myPet.getPetName()));
                    break;
                }
                case Spectator: {
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Spectator", petOwner), myPet.getPetName()));
                    break;
                }
            }
            return true;
        }
        sender.sendMessage(Translation.getString("Message.No.HasPet", petOwner));
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        return Collections.emptyList();
    }
}
