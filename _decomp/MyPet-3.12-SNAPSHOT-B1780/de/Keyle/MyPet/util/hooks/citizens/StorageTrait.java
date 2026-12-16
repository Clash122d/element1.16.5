// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks.citizens;

import de.Keyle.MyPet.util.hooks.CitizensHook;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.entity.HumanEntity;
import de.Keyle.MyPet.api.util.EnumSelector;
import org.bukkit.Material;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import de.Keyle.MyPet.util.hooks.VaultHook;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.api.gui.IconMenu;
import java.util.UUID;
import java.util.Optional;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.gui.selectionmenu.MyPetSelectionGui;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.WorldGroup;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.List;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.player.Permissions;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.citizensnpcs.api.trait.Trait;

public class StorageTrait extends Trait
{
    public StorageTrait() {
        super("mypet-storage");
    }
    
    @EventHandler
    public void onRightClick(final NPCRightClickEvent npcEvent) {
        if (this.npc != npcEvent.getNPC()) {
            return;
        }
        final Player player = npcEvent.getClicker();
        if (!Permissions.has(player, "MyPet.npc.storage")) {
            player.sendMessage(Translation.getString("Message.No.Allowed", player));
            return;
        }
        if (!MyPetApi.getPlayerManager().isMyPetPlayer(player)) {
            player.sendMessage(Translation.getString("Message.No.HasPet", player));
            return;
        }
        final MyPetPlayer myPetPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(player);
        assert myPetPlayer != null;
        if (myPetPlayer.hasMyPet()) {
            final NPC npc = this.npc;
            MyPetApi.getRepository().getMyPets(myPetPlayer, new RepositoryCallback<List<StoredMyPet>>() {
                @Override
                public void callback(final List<StoredMyPet> pets) {
                    final WorldGroup wg = WorldGroup.getGroupByWorld(myPetPlayer.getPlayer().getWorld().getName());
                    int inactivePetCount = 0;
                    final UUID activePetUUID = myPetPlayer.getMyPet().getUUID();
                    for (final StoredMyPet mypet : pets) {
                        if (!activePetUUID.equals(mypet.getUUID())) {
                            if (!mypet.getWorldGroup().equals("") && !mypet.getWorldGroup().equals(wg.getName())) {
                                continue;
                            }
                            ++inactivePetCount;
                        }
                    }
                    int maxPetCount = 0;
                    if (!Permissions.has(player, "MyPet.admin")) {
                        for (int i = Configuration.Misc.MAX_STORED_PET_COUNT; i > 0; --i) {
                            if (Permissions.hasLegacy(player, "MyPet.petstorage.limit.", i)) {
                                maxPetCount = i;
                                break;
                            }
                        }
                    }
                    else {
                        maxPetCount = Configuration.Misc.MAX_STORED_PET_COUNT;
                    }
                    if (inactivePetCount == 0 && maxPetCount == 0) {
                        player.sendMessage(Translation.getString("Message.No.Allowed", player));
                        return;
                    }
                    if (inactivePetCount >= maxPetCount) {
                        final String stats = "(" + inactivePetCount + "/" + maxPetCount + ")";
                        final MyPetSelectionGui gui = new MyPetSelectionGui(myPetPlayer, stats + " " + Translation.getString("Message.Npc.SwitchTitle", player));
                        gui.open(pets, new RepositoryCallback<StoredMyPet>() {
                            @Override
                            public void callback(final StoredMyPet storedMyPet) {
                                MyPetApi.getMyPetManager().deactivateMyPet(myPetPlayer, true);
                                final Optional<MyPet> activePet = MyPetApi.getMyPetManager().activateMyPet(storedMyPet);
                                if (activePet.isPresent() && myPetPlayer.isOnline()) {
                                    final Player p = myPetPlayer.getPlayer();
                                    myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Npc.ChosenPet", player), activePet.get().getPetName()));
                                    final WorldGroup wg = WorldGroup.getGroupByWorld(p.getWorld().getName());
                                    myPetPlayer.setMyPetForWorldGroup(wg, activePet.get().getUUID());
                                    switch (activePet.get().createEntity()) {
                                        case Canceled: {
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", player), activePet.get().getPetName()));
                                            break;
                                        }
                                        case NoSpace: {
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", player), activePet.get().getPetName()));
                                            break;
                                        }
                                        case NotAllowed: {
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.No.AllowedHere", player), activePet.get().getPetName()));
                                            break;
                                        }
                                        case Dead: {
                                            if (Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                                                myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead", myPetPlayer), activePet.get().getPetName()));
                                                break;
                                            }
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead.Respawn", myPetPlayer), activePet.get().getPetName(), activePet.get().getRespawnTime()));
                                            break;
                                        }
                                        case Spectator: {
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Spectator", myPetPlayer), activePet.get().getPetName()));
                                            break;
                                        }
                                    }
                                }
                            }
                        });
                    }
                    else {
                        final IconMenu menu = new IconMenu(Translation.getString("Message.Npc.HandOverTitle", myPetPlayer), event -> {
                            final Object val$myPetPlayer = myPetPlayer;
                            final Object val$npc = npc;
                            final Object val$player = player;
                            final Object val$npcEvent = npcEvent;
                            if (!myPetPlayer.hasMyPet()) {
                                return;
                            }
                            else {
                                if (event.getPosition() == 3) {
                                    boolean store = true;
                                    final double costs = StorageTrait.this.calculateStorageCosts(myPetPlayer.getMyPet());
                                    if (MyPetApi.getHookHelper().isEconomyEnabled() && costs > 0.0 && npc.hasTrait((Class)WalletTrait.class)) {
                                        final WalletTrait walletTrait = (WalletTrait)npc.getTrait((Class)WalletTrait.class);
                                        if (!MyPetApi.getHookHelper().getEconomy().canPay(myPetPlayer, costs)) {
                                            player.sendMessage(Util.formatText(Translation.getString("Message.No.Money", myPetPlayer), myPetPlayer.getMyPet().getPetName(), npcEvent.getNPC().getName()));
                                            store = false;
                                        }
                                        if (MyPetApi.getHookHelper().getEconomy().pay(myPetPlayer, costs)) {
                                            walletTrait.deposit(costs);
                                        }
                                        else {
                                            store = false;
                                        }
                                    }
                                    if (store) {
                                        final StoredMyPet storedMyPet = myPetPlayer.getMyPet();
                                        if (MyPetApi.getMyPetManager().deactivateMyPet(myPetPlayer, true)) {
                                            final String wg2 = myPetPlayer.getWorldGroupForMyPet(storedMyPet.getUUID());
                                            myPetPlayer.setMyPetForWorldGroup(wg2, null);
                                            MyPetApi.getRepository().updateMyPetPlayer(myPetPlayer, null);
                                            player.sendMessage(Util.formatText(Translation.getString("Message.Npc.HandOver", myPetPlayer), storedMyPet.getPetName(), npcEvent.getNPC().getName()));
                                        }
                                    }
                                }
                                event.setWillClose(true);
                                event.setWillDestroy(true);
                                return;
                            }
                        }, (Plugin)MyPetApi.getPlugin());
                        final double storageCosts = StorageTrait.this.calculateStorageCosts(myPetPlayer.getMyPet());
                        String[] lore;
                        if (MyPetApi.getPluginHookManager().isHookActive(VaultHook.class) && npc.hasTrait((Class)WalletTrait.class) && storageCosts > 0.0) {
                            lore = new String[] { null, "", ChatColor.RESET + Translation.getString("Name.Costs", myPetPlayer) + ": " + (MyPetApi.getHookHelper().getEconomy().canPay(myPetPlayer, storageCosts) ? ChatColor.GREEN : ChatColor.RED) + storageCosts + ChatColor.DARK_GREEN + " " + MyPetApi.getHookHelper().getEconomy().currencyNameSingular() };
                        }
                        else {
                            lore = new String[] { null };
                        }
                        lore[0] = ChatColor.RESET + Util.formatText(Translation.getString("Message.Npc.YesHandOver", myPetPlayer), myPetPlayer.getMyPet().getPetName());
                        menu.setOption(3, new IconMenuItem().setMaterial((Material)EnumSelector.find((Class<Enum>)Material.class, "WOOL", "GREEN_WOOL")).setData(5).setTitle(ChatColor.GREEN + Translation.getString("Name.Yes", myPetPlayer)).setLore(lore));
                        menu.setOption(5, new IconMenuItem().setMaterial((Material)EnumSelector.find((Class<Enum>)Material.class, "WOOL", "RED_WOOL")).setData(14).setTitle(ChatColor.RED + Translation.getString("Name.No", myPetPlayer)).setLore(ChatColor.RESET + Util.formatText(Translation.getString("Message.Npc.NoHandOver", myPetPlayer), myPetPlayer.getMyPet().getPetName())));
                        menu.open((HumanEntity)player);
                    }
                }
            });
        }
        else {
            MyPetApi.getRepository().getMyPets(myPetPlayer, new RepositoryCallback<List<StoredMyPet>>() {
                @Override
                public void callback(final List<StoredMyPet> pets) {
                    if (pets.size() > 0) {
                        int maxPetCount = 0;
                        if (!Permissions.has(player, "MyPet.admin")) {
                            for (int i = Configuration.Misc.MAX_STORED_PET_COUNT; i > 0; --i) {
                                if (Permissions.hasLegacy(player, "MyPet.petstorage.limit.", i)) {
                                    maxPetCount = i;
                                    break;
                                }
                            }
                        }
                        else {
                            maxPetCount = Configuration.Misc.MAX_STORED_PET_COUNT;
                        }
                        final String stats = "(" + pets.size() + "/" + maxPetCount + ")";
                        final MyPetSelectionGui gui = new MyPetSelectionGui(myPetPlayer, Translation.getString("Message.Npc.TakeTitle", myPetPlayer) + " " + stats);
                        gui.open(pets, new RepositoryCallback<StoredMyPet>() {
                            @Override
                            public void callback(final StoredMyPet storedMyPet) {
                                final Optional<MyPet> myPet = MyPetApi.getMyPetManager().activateMyPet(storedMyPet);
                                if (myPet.isPresent()) {
                                    final Player player = myPetPlayer.getPlayer();
                                    myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Npc.ChosenPet", myPetPlayer), myPet.get().getPetName()));
                                    final WorldGroup wg = WorldGroup.getGroupByWorld(player.getWorld().getName());
                                    myPetPlayer.setMyPetForWorldGroup(wg, myPet.get().getUUID());
                                    MyPetApi.getRepository().updateMyPetPlayer(myPetPlayer, null);
                                    switch (myPet.get().createEntity()) {
                                        case Canceled: {
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", myPetPlayer), myPet.get().getPetName()));
                                            break;
                                        }
                                        case NoSpace: {
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", myPetPlayer), myPet.get().getPetName()));
                                            break;
                                        }
                                        case NotAllowed: {
                                            myPetPlayer.sendMessage(Translation.getString("Message.No.AllowedHere", myPetPlayer).replace("%petname%", myPet.get().getPetName()));
                                            break;
                                        }
                                        case Dead: {
                                            if (Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                                                myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead", myPetPlayer), myPet.get().getPetName()));
                                                break;
                                            }
                                            myPetPlayer.sendMessage(Util.formatText(Translation.getString("Message.Call.Dead.Respawn", myPetPlayer), myPet.get().getPetName(), myPet.get().getRespawnTime()));
                                            break;
                                        }
                                    }
                                }
                            }
                        });
                    }
                    else {
                        myPetPlayer.sendMessage(Translation.getString("Message.No.HasPet", myPetPlayer), 5000);
                    }
                }
            });
        }
    }
    
    public double calculateStorageCosts(final MyPet myPet) {
        return CitizensHook.NPC_STORAGE_COSTS_FIXED + myPet.getExperience().getLevel() * CitizensHook.NPC_STORAGE_COSTS_FACTOR;
    }
}
