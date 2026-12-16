// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetSendAwayEvent;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandSendAway implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (args.length == 0 && !(sender instanceof Player)) {
            sender.sendMessage("You can't use this command from server console!");
            return true;
        }
        String playerName = sender.getName();
        String lang = "en_en";
        if (args.length > 0) {
            if (sender instanceof Player) {
                if (Permissions.has((Player)sender, "MyPet.admin", false)) {
                    playerName = args[0];
                    lang = MyPetApi.getPlatformHelper().getPlayerLanguage((Player)sender);
                }
            }
            else {
                playerName = args[0];
            }
        }
        if (!MyPetApi.getPlayerManager().isMyPetPlayer(playerName)) {
            if (args.length == 0) {
                sender.sendMessage(Translation.getString("Message.No.HasPet", (Player)sender));
            }
            else {
                sender.sendMessage(Util.formatText(Translation.getString("Message.No.UserHavePet", lang), args[0]));
            }
            return true;
        }
        final MyPetPlayer petOwner = MyPetApi.getPlayerManager().getMyPetPlayer(playerName);
        if (petOwner != null && !petOwner.isOnline()) {
            sender.sendMessage(Translation.getString("Message.No.PlayerOnline", lang));
            return true;
        }
        if (petOwner != null && petOwner.hasMyPet()) {
            final MyPet myPet = petOwner.getMyPet();
            if (myPet.getStatus() == MyPet.PetState.Here) {
                final MyPetSendAwayEvent event = new MyPetSendAwayEvent(myPet);
                Bukkit.getPluginManager().callEvent((Event)event);
                if (!event.isCancelled()) {
                    myPet.removePet(false);
                    sender.sendMessage(Util.formatText(Translation.getString("Message.Command.SendAway.Success", petOwner), myPet.getPetName()));
                }
            }
            else if (myPet.getStatus() == MyPet.PetState.Despawned) {
                sender.sendMessage(Util.formatText(Translation.getString("Message.Command.SendAway.AlreadyAway", petOwner), myPet.getPetName()));
            }
            else if (myPet.getStatus() == MyPet.PetState.Dead) {
                sender.sendMessage(Util.formatText(Translation.getString("Message.Action.Dead", petOwner), myPet.getPetName()));
            }
        }
        else if (args.length == 0) {
            sender.sendMessage(Translation.getString("Message.No.HasPet", lang));
        }
        else {
            sender.sendMessage(Util.formatText(Translation.getString("Message.No.UserHavePet", lang), args[0]));
        }
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player && strings.length == 1 && Permissions.has((Player)sender, "MyPet.admin", false)) {
            return null;
        }
        return Collections.emptyList();
    }
}
