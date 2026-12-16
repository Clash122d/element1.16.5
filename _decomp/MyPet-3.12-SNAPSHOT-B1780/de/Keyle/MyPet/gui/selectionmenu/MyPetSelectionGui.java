// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.gui.selectionmenu;

import java.util.Optional;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.entity.HumanEntity;
import de.Keyle.MyPet.api.util.EnumSelector;
import org.bukkit.Material;
import de.Keyle.MyPet.api.util.service.types.EggIconService;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.Configuration;
import java.util.ArrayList;
import de.Keyle.MyPet.api.gui.IconMenu;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import de.Keyle.MyPet.api.WorldGroup;
import java.util.HashMap;
import java.util.List;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.player.MyPetPlayer;

public class MyPetSelectionGui
{
    MyPetPlayer player;
    String title;
    
    public MyPetSelectionGui(final MyPetPlayer player) {
        this(player, Translation.getString("Message.SelectMyPet", player));
    }
    
    public MyPetSelectionGui(final MyPetPlayer player, final String title) {
        this.player = player;
        this.title = title;
    }
    
    public void open(final RepositoryCallback<StoredMyPet> callback) {
        MyPetApi.getRepository().getMyPets(this.player, new RepositoryCallback<List<StoredMyPet>>() {
            @Override
            public void callback(final List<StoredMyPet> pets) {
                MyPetSelectionGui.this.open(pets, callback);
            }
        });
    }
    
    public void open(final List<StoredMyPet> pets, final RepositoryCallback<StoredMyPet> callback) {
        this.open(pets, 1, callback);
    }
    
    public void open(final List<StoredMyPet> pets, int page, final RepositoryCallback<StoredMyPet> callback) {
        if (pets.size() > 0) {
            if (page < 1 || Math.ceil(pets.size() / 45.0) < page) {
                page = 1;
            }
            final Map<Integer, StoredMyPet> petSlotList = new HashMap<Integer, StoredMyPet>();
            final WorldGroup wg = WorldGroup.getGroupByWorld(this.player.getPlayer().getWorld().getName());
            final Iterator<StoredMyPet> iterator = pets.iterator();
            StoredMyPet mypet = null;
            while (iterator.hasNext()) {
                mypet = iterator.next();
                if (mypet.getWorldGroup().equals("") || !mypet.getWorldGroup().equals(wg.getName())) {
                    iterator.remove();
                }
                if (this.player.hasMyPet() && this.player.getMyPet().getUUID().equals(mypet.getUUID())) {
                    iterator.remove();
                }
            }
            final int previousPage = (page == 1) ? ((int)Math.ceil(pets.size() / 45.0)) : (page - 1);
            final int nextPage = (page == Math.ceil(pets.size() / 45.0)) ? 1 : (page + 1);
            final IconMenu menu = new IconMenu(this.title, event -> {
                if (event.getPosition() == 45) {
                    new BukkitRunnable() {
                        final /* synthetic */ List val$pets;
                        final /* synthetic */ int val$previousPage;
                        final /* synthetic */ RepositoryCallback val$callback;
                        
                        public void run() {
                            MyPetSelectionGui.this.open(this.val$pets, this.val$previousPage, this.val$callback);
                        }
                    }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
                }
                else if (event.getPosition() == 53) {
                    new BukkitRunnable() {
                        final /* synthetic */ List val$pets;
                        final /* synthetic */ int val$nextPage;
                        final /* synthetic */ RepositoryCallback val$callback;
                        
                        public void run() {
                            MyPetSelectionGui.this.open(this.val$pets, this.val$nextPage, this.val$callback);
                        }
                    }.runTaskLater((Plugin)MyPetApi.getPlugin(), 1L);
                }
                else if (event.getPosition() > 45) {
                    return;
                }
                else if (petSlotList.containsKey(event.getPosition())) {
                    final StoredMyPet storedMyPet = petSlotList.get(event.getPosition());
                    if (storedMyPet != null && callback != null) {
                        callback.callback(storedMyPet);
                    }
                }
                event.setWillClose(true);
                event.setWillDestroy(true);
                return;
            }, (Plugin)MyPetApi.getPlugin());
            for (int pagePets = pets.size() - (page - 1) * 45, i = 0; i < pagePets && i <= 45; ++i) {
                final StoredMyPet mypet2 = pets.get(i + (page - 1) * 45);
                final List<String> lore = new ArrayList<String>();
                if (Configuration.HungerSystem.USE_HUNGER_SYSTEM) {
                    lore.add(ChatColor.RESET + Translation.getString("Name.Hunger", this.player) + ": " + ChatColor.GOLD + Math.round(mypet2.getSaturation()));
                }
                if (mypet2.getRespawnTime() > 0) {
                    lore.add(ChatColor.RESET + Translation.getString("Name.Respawntime", this.player) + ": " + ChatColor.GOLD + mypet2.getRespawnTime() + "sec");
                }
                else {
                    lore.add(ChatColor.RESET + Translation.getString("Name.HP", this.player) + ": " + ChatColor.GOLD + String.format("%1.2f", mypet2.getHealth()));
                }
                boolean levelFound = false;
                if (mypet2.getInfo().containsKey("storage")) {
                    final TagCompound storage = mypet2.getInfo().getAs("storage", TagCompound.class);
                    if (storage.containsKey("level")) {
                        lore.add(ChatColor.RESET + Translation.getString("Name.Level", this.player) + ": " + ChatColor.GOLD + storage.getAs("level", TagInt.class).getIntData());
                        levelFound = true;
                    }
                }
                if (!levelFound) {
                    lore.add(ChatColor.RESET + Translation.getString("Name.Exp", this.player) + ": " + ChatColor.GOLD + String.format("%1.2f", mypet2.getExp()));
                }
                lore.add(ChatColor.RESET + Translation.getString("Name.Type", this.player) + ": " + ChatColor.GOLD + Translation.getString("Name." + mypet2.getPetType().name(), this.player));
                lore.add(ChatColor.RESET + Translation.getString("Name.Skilltree", this.player) + ": " + ChatColor.GOLD + Colorizer.setColors((mypet2.getSkilltree() != null) ? mypet2.getSkilltree().getDisplayName() : "-"));
                final IconMenuItem icon = new IconMenuItem();
                icon.setTitle(ChatColor.RESET + mypet2.getPetName());
                icon.addLore(lore);
                final Optional<EggIconService> egg = MyPetApi.getServiceManager().getService((Class<? extends EggIconService>)EggIconService.class);
                egg.ifPresent(service -> service.updateIcon(mypet.getPetType(), icon));
                final int pos = menu.addOption(icon);
                petSlotList.put(pos, mypet2);
            }
            if (previousPage != page) {
                menu.setOption(45, new IconMenuItem().setMaterial((Material)EnumSelector.find((Class<Enum>)Material.class, "SIGN", "OAK_SIGN")).setTitle("" + previousPage + " \u226a\u226a"));
            }
            if (previousPage != page) {
                menu.setOption(53, new IconMenuItem().setMaterial((Material)EnumSelector.find((Class<Enum>)Material.class, "SIGN", "OAK_SIGN")).setTitle(ChatColor.BOLD + "\u226b\u226b " + ChatColor.RESET + nextPage));
            }
            menu.open((HumanEntity)this.player.getPlayer());
        }
    }
}
