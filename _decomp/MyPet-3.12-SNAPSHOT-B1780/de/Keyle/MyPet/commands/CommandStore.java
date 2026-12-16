// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.Iterator;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.UUID;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.List;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandStore implements CommandTabCompleter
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
        if (!Permissions.has(player, "MyPet.command.store")) {
            player.sendMessage(Translation.getString("Message.No.Allowed", player));
            return true;
        }
        if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
            final MyPetPlayer owner = MyPetApi.getPlayerManager().getMyPetPlayer(player);
            final int maxPetCount = this.getMaxPetCount(owner.getPlayer());
            if (maxPetCount == 0) {
                player.sendMessage(Translation.getString("Message.No.Allowed", player));
                return true;
            }
            if (owner.hasMyPet()) {
                MyPetApi.getRepository().getMyPets(owner, new RepositoryCallback<List<StoredMyPet>>() {
                    @Override
                    public void callback(final List<StoredMyPet> pets) {
                        if (owner.hasMyPet()) {
                            final MyPet myPet = owner.getMyPet();
                            final String worldGroup = myPet.getWorldGroup();
                            final int inactivePetCount = CommandStore.this.getInactivePetCount(pets, worldGroup) - 1;
                            if (inactivePetCount >= maxPetCount) {
                                sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Switch.Limit", player), maxPetCount));
                                return;
                            }
                            if (MyPetApi.getMyPetManager().deactivateMyPet(owner, true)) {
                                owner.setMyPetForWorldGroup(worldGroup, null);
                                sender.sendMessage(Util.formatText(Translation.getString("Message.Command.Switch.Success", player), myPet.getPetName()));
                            }
                        }
                        else {
                            player.sendMessage(Translation.getString("Message.Command.Switch.NoPet", player));
                        }
                    }
                });
                return true;
            }
        }
        player.sendMessage(Translation.getString("Message.Command.Switch.NoPet", player));
        return true;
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
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        return Collections.emptyList();
    }
}
