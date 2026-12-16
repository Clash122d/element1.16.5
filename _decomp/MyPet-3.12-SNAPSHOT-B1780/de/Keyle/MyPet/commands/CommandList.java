// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.Iterator;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.chat.FancyMessage;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.List;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandList implements CommandTabCompleter
{
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        String lang;
        if (sender instanceof Player) {
            lang = MyPetApi.getPlatformHelper().getPlayerLanguage((Player)sender);
        }
        else {
            lang = "en";
        }
        Player petOwner;
        if (args.length <= 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("You can't use this command from server console!");
                return true;
            }
            petOwner = (Player)sender;
        }
        else {
            if (!(sender instanceof Player)) {
                sender.sendMessage("You can't use this command from server console!");
                return true;
            }
            if (Permissions.has((Player)sender, "MyPet.admin", false)) {
                petOwner = Bukkit.getPlayer(args[0]);
            }
            else {
                petOwner = (Player)sender;
            }
        }
        if (petOwner == null || !petOwner.isOnline()) {
            sender.sendMessage(Translation.getString("Message.No.PlayerOnline", lang));
            return true;
        }
        if (MyPetApi.getPlayerManager().isMyPetPlayer(petOwner)) {
            final MyPetPlayer owner = MyPetApi.getPlayerManager().getMyPetPlayer(petOwner);
            if (owner != null) {
                MyPetApi.getRepository().getMyPets(owner, new RepositoryCallback<List<StoredMyPet>>() {
                    @Override
                    public void callback(final List<StoredMyPet> value) {
                        if (petOwner == sender) {
                            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.List.Yours", lang), owner.getName()));
                        }
                        else {
                            sender.sendMessage(Util.formatText(Translation.getString("Message.Command.List.Player", lang), owner.getName()));
                        }
                        boolean doComma = false;
                        final FancyMessage message = new FancyMessage("");
                        for (final StoredMyPet mypet : value) {
                            if (doComma) {
                                message.then(", ");
                            }
                            message.then(mypet.getPetName()).color(ChatColor.AQUA).itemTooltip(Util.myPetToItemTooltip(mypet, lang));
                            if (!doComma) {
                                doComma = true;
                            }
                        }
                        MyPetApi.getPlatformHelper().sendMessageRaw((Player)sender, message.toJSONString());
                    }
                });
            }
            return true;
        }
        sender.sendMessage(Util.formatText(Translation.getString("Message.No.UserHavePet", lang), petOwner.getName()));
        return true;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player && strings.length == 1 && Permissions.has((Player)sender, "MyPet.admin", false)) {
            return null;
        }
        return Collections.emptyList();
    }
}
