// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import java.util.Optional;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.gui.selectionmenu.MyPetSelectionGui;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.WorldGroup;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.ArrayList;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandSwitch implements CommandTabCompleter
{
    private List<String> storeList;
    
    public CommandSwitch() {
        (this.storeList = new ArrayList<String>()).add("store");
    }
    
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
        if (!Permissions.has(player, "MyPet.command.switch")) {
            player.sendMessage(Translation.getString("Message.No.Allowed", player));
            return true;
        }
        if (MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
            final MyPetPlayer owner = MyPetApi.getPlayerManager().getMyPetPlayer(player);
            MyPetApi.getRepository().getMyPets(owner, new RepositoryCallback<List<StoredMyPet>>() {
                @Override
                public void callback(final List<StoredMyPet> pets) {
                    if (pets.size() - (owner.hasMyPet() ? 1 : 0) == 0) {
                        owner.sendMessage(Translation.getString("Message.Command.Switch.NoStoredPets", owner));
                        return;
                    }
                    if (owner.isOnline()) {
                        final String worldGroup = WorldGroup.getGroupByWorld(owner.getPlayer().getWorld().getName()).getName();
                        int inactivePetCount = CommandSwitch.this.getInactivePetCount(pets, worldGroup);
                        final int maxPetCount = CommandSwitch.this.getMaxPetCount(owner.getPlayer());
                        String title;
                        if (owner.hasMyPet()) {
                            --inactivePetCount;
                            title = Translation.getString("Message.Npc.SwitchTitle", owner);
                        }
                        else {
                            title = Translation.getString("Message.SelectMyPet", owner);
                        }
                        final String stats = "(" + inactivePetCount + "/" + maxPetCount + ")";
                        final MyPetSelectionGui gui = new MyPetSelectionGui(owner, title + " " + stats);
                        gui.open(pets, new RepositoryCallback<StoredMyPet>() {
                            @Override
                            public void callback(final StoredMyPet storedMyPet) {
                                final Optional<MyPet> activePet = MyPetApi.getMyPetManager().activateMyPet(storedMyPet);
                                if (activePet.isPresent() && owner.isOnline()) {
                                    final Player player = owner.getPlayer();
                                    activePet.get().getOwner().sendMessage(Util.formatText(Translation.getString("Message.Npc.ChosenPet", owner), activePet.get().getPetName()));
                                    final WorldGroup wg = WorldGroup.getGroupByWorld(player.getWorld().getName());
                                    owner.setMyPetForWorldGroup(wg, activePet.get().getUUID());
                                    switch (activePet.get().createEntity()) {
                                        case Canceled: {
                                            owner.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", owner), activePet.get().getPetName()));
                                            break;
                                        }
                                        case NoSpace: {
                                            owner.sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", owner), activePet.get().getPetName()));
                                            break;
                                        }
                                        case NotAllowed: {
                                            owner.sendMessage(Util.formatText(Translation.getString("Message.No.AllowedHere", owner), activePet.get().getPetName()));
                                            break;
                                        }
                                        case Dead: {
                                            if (Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                                                owner.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead", owner), activePet.get().getPetName()));
                                                break;
                                            }
                                            owner.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Respawn.In", owner), activePet.get().getPetName(), activePet.get().getRespawnTime()));
                                            break;
                                        }
                                        case Spectator: {
                                            sender.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Spectator", owner), activePet.get().getPetName()));
                                            break;
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            });
        }
        else {
            sender.sendMessage(Translation.getString("Message.No.HasPet", player));
        }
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
        if (sender instanceof Player && strings.length == 1 && MyPetApi.getMyPetManager().hasActiveMyPet((Player)sender)) {
            return this.filterTabCompletionResults(this.storeList, strings[0]);
        }
        return Collections.emptyList();
    }
}
