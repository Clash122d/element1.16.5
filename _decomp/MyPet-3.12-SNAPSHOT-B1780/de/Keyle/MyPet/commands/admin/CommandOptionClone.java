// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Optional;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import org.bukkit.event.Event;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.event.MyPetSaveEvent;
import de.Keyle.MyPet.entity.InactiveMyPet;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionClone implements CommandOptionTabCompleter
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (args.length < 2) {
            return false;
        }
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        final Player oldOwner = Bukkit.getPlayer(args[0]);
        if (oldOwner == null || !oldOwner.isOnline()) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", lang));
            return true;
        }
        final Player newOwner = Bukkit.getPlayer(args[1]);
        if (newOwner == null || !newOwner.isOnline()) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", lang));
            return true;
        }
        if (!MyPetApi.getPlayerManager().isMyPetPlayer(oldOwner)) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Util.formatText(Translation.getString("Message.No.UserHavePet", lang), oldOwner.getName()));
            return true;
        }
        final MyPetPlayer oldPetOwner = MyPetApi.getPlayerManager().getMyPetPlayer(oldOwner);
        if (!oldPetOwner.hasMyPet()) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Util.formatText(Translation.getString("Message.No.UserHavePet", lang), oldOwner.getName()));
            return true;
        }
        MyPetPlayer newPetOwner;
        if (MyPetApi.getPlayerManager().isMyPetPlayer(newOwner)) {
            newPetOwner = MyPetApi.getPlayerManager().getMyPetPlayer(newOwner);
        }
        else {
            newPetOwner = MyPetApi.getPlayerManager().registerMyPetPlayer(newOwner);
        }
        if (newPetOwner.hasMyPet()) {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + newOwner.getName() + " has already an active MyPet!");
            return true;
        }
        final MyPet oldPet = oldPetOwner.getMyPet();
        final InactiveMyPet newPet = new InactiveMyPet(newPetOwner);
        newPet.setPetName(oldPet.getPetName());
        newPet.setWorldGroup(oldPet.getWorldGroup());
        newPet.setExp(oldPet.getExperience().getExp());
        newPet.setHealth(oldPet.getHealth());
        newPet.setSaturation(oldPet.getSaturation());
        newPet.setRespawnTime(oldPet.getRespawnTime());
        newPet.setInfo(oldPet.getInfo());
        newPet.setPetType(oldPet.getPetType());
        newPet.setSkilltree(oldPet.getSkilltree());
        newPet.setSkills(oldPet.getSkillInfo());
        final MyPetSaveEvent event = new MyPetSaveEvent(newPet);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        MyPetApi.getRepository().addMyPet(newPet, new RepositoryCallback<Boolean>() {
            @Override
            public void callback(final Boolean value) {
                final Optional<MyPet> myPet = MyPetApi.getMyPetManager().activateMyPet(newPet);
                if (myPet.isPresent()) {
                    final WorldGroup worldGroup = WorldGroup.getGroupByWorld(newPet.getOwner().getPlayer().getWorld().getName());
                    newPet.setWorldGroup(worldGroup.getName());
                    newPet.getOwner().setMyPetForWorldGroup(worldGroup, newPet.getUUID());
                    MyPetApi.getRepository().updateMyPetPlayer(newPetOwner, null);
                    newOwner.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] MyPet owned by " + newPetOwner.getName() + " successfully cloned!");
                }
            }
        });
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return null;
        }
        if (strings.length == 3) {
            return null;
        }
        return Collections.emptyList();
    }
}
