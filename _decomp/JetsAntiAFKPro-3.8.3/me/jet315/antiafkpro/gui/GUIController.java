// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.gui;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.HashMap;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.properties.GUIProperties;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public class GUIController
{
    private JetsAntiAFKPro instance;
    private GUIProperties properties;
    private PlayerController playerController;
    private HashMap<AFKPlayer, Inventory> activeInventories;
    private boolean applyPlaceholders;
    
    public GUIController(final JetsAntiAFKPro instance, final GUIProperties properties, final PlayerController playerController) {
        this.activeInventories = new HashMap<AFKPlayer, Inventory>();
        this.applyPlaceholders = false;
        this.instance = instance;
        this.properties = properties;
        this.playerController = playerController;
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            this.applyPlaceholders = true;
        }
    }
    
    public Inventory getTimeInventory(final Player player) {
        final AFKPlayer afkPlayer = this.playerController.getAFKPlayer(player);
        if (afkPlayer == null) {
            return null;
        }
        final Inventory inventory = Bukkit.createInventory((InventoryHolder)player, this.properties.getInventorySlots(), this.properties.getInventoryName());
        final int[] playtime = afkPlayer.getPlaytime(true);
        final String value = String.valueOf(playtime[0]);
        final String value2 = String.valueOf(playtime[1]);
        final String value3 = String.valueOf(playtime[2]);
        final String value4 = String.valueOf(playtime[3]);
        final String value5 = String.valueOf(afkPlayer.getSecondsPlayed());
        for (final GUIItem guiItem : this.properties.getInventoryItems()) {
            final ItemStack clone = guiItem.getItem().clone();
            final ItemMeta itemMeta = clone.getItemMeta();
            itemMeta.setDisplayName(this.applyPlaceholders(player, itemMeta.getDisplayName()).replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_SECONDS_UNFORMATTED%", value5));
            if (itemMeta.hasLore()) {
                final ArrayList<String> lore = new ArrayList<String>();
                final Iterator iterator2 = itemMeta.getLore().iterator();
                while (iterator2.hasNext()) {
                    lore.add(this.applyPlaceholders(player, (String)iterator2.next()).replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_SECONDS_UNFORMATTED%", value5));
                }
                itemMeta.setLore((List)lore);
            }
            clone.setItemMeta(itemMeta);
            inventory.setItem(guiItem.getSlotID(), clone);
        }
        this.activeInventories.put(afkPlayer, inventory);
        return inventory;
    }
    
    public void refreshPlayerTimeInventories() {
        if (this.activeInventories.size() == 0) {
            return;
        }
        Bukkit.getScheduler().runTask((Plugin)this.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                for (final AFKPlayer afkPlayer : GUIController.this.activeInventories.keySet()) {
                    final Inventory inventory = GUIController.this.activeInventories.get(afkPlayer);
                    if (inventory == null) {
                        GUIController.this.activeInventories.remove(afkPlayer);
                        return;
                    }
                    final int[] playtime = afkPlayer.getPlaytime(true);
                    final String value = String.valueOf(playtime[0]);
                    final String value2 = String.valueOf(playtime[1]);
                    final String value3 = String.valueOf(playtime[2]);
                    final String value4 = String.valueOf(playtime[3]);
                    final String value5 = String.valueOf(afkPlayer.getSecondsPlayed());
                    for (final GUIItem guiItem : GUIController.this.properties.getInventoryItems()) {
                        final ItemStack clone = guiItem.getItem().clone();
                        final ItemMeta itemMeta = clone.getItemMeta();
                        itemMeta.setDisplayName(GUIController.this.applyPlaceholders(afkPlayer.getPlayer(), itemMeta.getDisplayName()).replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_SECONDS_UNFORMATTED%", value5));
                        if (itemMeta.hasLore()) {
                            final ArrayList<String> lore = new ArrayList<String>();
                            final Iterator iterator3 = itemMeta.getLore().iterator();
                            while (iterator3.hasNext()) {
                                lore.add(GUIController.this.applyPlaceholders(afkPlayer.getPlayer(), (String)iterator3.next()).replaceAll("%TIME_PLAYED_DAYS%", value).replaceAll("%TIME_PLAYED_HOURS%", value2).replaceAll("%TIME_PLAYED_MINUTES%", value3).replaceAll("%TIME_PLAYED_SECONDS%", value4).replaceAll("%TIME_PLAYED_SECONDS_UNFORMATTED%", value5));
                            }
                            itemMeta.setLore((List)lore);
                        }
                        clone.setItemMeta(itemMeta);
                        inventory.setItem(guiItem.getSlotID(), clone);
                        afkPlayer.getPlayer().updateInventory();
                    }
                }
            }
        });
    }
    
    public void removeActiveInventory(final Player player) {
        for (final AFKPlayer key : this.activeInventories.keySet()) {
            if (key.getPlayersUUID() == player.getUniqueId()) {
                this.activeInventories.remove(key);
                break;
            }
        }
    }
    
    public HashMap<AFKPlayer, Inventory> getActiveInventories() {
        return this.activeInventories;
    }
    
    public ArrayList<GUIItem> getGUIItems() {
        return this.properties.getInventoryItems();
    }
    
    private String applyPlaceholders(final Player player, final String s) {
        if (this.applyPlaceholders) {
            return PlaceholderAPI.setPlaceholders(player, s);
        }
        return s;
    }
}
