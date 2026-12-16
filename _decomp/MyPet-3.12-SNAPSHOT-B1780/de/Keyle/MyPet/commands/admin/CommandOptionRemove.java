// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import java.util.UUID;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.event.Event;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.event.MyPetRemoveEvent;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionRemove implements CommandOptionTabCompleter
{
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        final String lang = MyPetApi.getPlatformHelper().getCommandSenderLanguage(sender);
        if (args.length >= 1) {
            final Player player = Bukkit.getPlayer(args[0]);
            if (player == null || !player.isOnline()) {
                sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] " + Translation.getString("Message.No.PlayerOnline", lang));
                return true;
            }
            if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
                final MyPetPlayer petOwner = MyPetApi.getPlayerManager().getMyPetPlayer(player);
                if (petOwner.hasMyPet()) {
                    final MyPet myPet = petOwner.getMyPet();
                    final MyPetRemoveEvent removeEvent = new MyPetRemoveEvent(myPet, MyPetRemoveEvent.Source.AdminCommand);
                    Bukkit.getServer().getPluginManager().callEvent((Event)removeEvent);
                    myPet.getOwner().setMyPetForWorldGroup(WorldGroup.getGroupByWorld(player.getWorld().getName()), null);
                    MyPetApi.getMyPetManager().deactivateMyPet(myPet.getOwner(), false);
                    MyPetApi.getRepository().removeMyPet(myPet.getUUID(), null);
                    sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] You removed the MyPet of: " + ChatColor.YELLOW + petOwner.getName());
                }
            }
        }
        return true;
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (strings.length == 2) {
            return null;
        }
        return Collections.emptyList();
    }
}
