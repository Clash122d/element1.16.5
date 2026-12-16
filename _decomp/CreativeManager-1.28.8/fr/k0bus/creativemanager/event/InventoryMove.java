// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.ChatColor;
import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import java.util.HashMap;
import fr.k0bus.creativemanager.utils.SearchUtils;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Iterator;
import java.util.List;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import org.bukkit.GameMode;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.entity.HumanEntity;
import fr.k0bus.creativemanager_libs.k0buscore.K0busCore;
import fr.k0bus.creativemanager.settings.Protections;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCreativeEvent;
import org.bukkit.event.Listener;

public class InventoryMove implements Listener
{
    boolean nbt_enabled;
    
    public InventoryMove() {
        this.nbt_enabled = true;
    }
    
    public InventoryMove(final boolean nbt_enabled) {
        this.nbt_enabled = true;
        this.nbt_enabled = nbt_enabled;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onInventoryClick(final InventoryCreativeEvent e) {
        final Player player = (Player)e.getWhoClicked();
        if (e.getClick().equals((Object)ClickType.DROP) || e.getClick().equals((Object)ClickType.CONTROL_DROP) || e.getClick().equals((Object)ClickType.WINDOW_BORDER_LEFT) || e.getClick().equals((Object)ClickType.WINDOW_BORDER_RIGHT) || e.getClick().equals((Object)ClickType.UNKNOWN)) {
            if (CreativeManager.getSettings().getProtection(Protections.DROP) && !player.hasPermission("creativemanager.bypass.drop")) {
                if (CreativeManager.getSettings().getBoolean("send-player-messages")) {
                    K0busCore.sendMessage((HumanEntity)player, CreativeManager.TAG + CreativeManager.getLang().getString("permission.drop"));
                }
                e.setCancelled(true);
            }
            return;
        }
        if (!player.hasPermission("creativemanager.bypass.lore") && CreativeManager.getSettings().getProtection(Protections.LORE)) {
            boolean changeLore = !e.getSlotType().equals((Object)InventoryType.SlotType.ARMOR);
            if (!changeLore) {
                changeLore = (!CreativeManager.getSettings().getProtection(Protections.ARMOR) || player.hasPermission("creativemanager.bypass.armor"));
            }
            if (changeLore) {
                e.setCurrentItem(this.addLore(e.getCurrentItem(), player));
                e.setCursor(this.addLore(e.getCursor(), player));
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void checkNBT(final InventoryClickEvent e) {
        if (!this.nbt_enabled) {
            return;
        }
        final Player p = (Player)e.getWhoClicked();
        if (!CreativeManager.getSettings().getProtection(Protections.CUSTOM_NBT)) {
            return;
        }
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.custom_nbt")) {
            return;
        }
        final List<ItemStack> itemStackList = new ArrayList<ItemStack>();
        if (e.getCursor() != null) {
            itemStackList.add(e.getCursor());
        }
        if (e.getCurrentItem() != null) {
            itemStackList.add(e.getCurrentItem());
        }
        for (final ItemStack item : itemStackList) {
            final ItemMeta itemMeta = item.getItemMeta();
            if (itemMeta != null && !itemMeta.getPersistentDataContainer().isEmpty()) {
                for (final NamespacedKey key : itemMeta.getPersistentDataContainer().getKeys()) {
                    itemMeta.getPersistentDataContainer().remove(key);
                }
                item.setItemMeta(itemMeta);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void checkArmorClick(final InventoryCreativeEvent e) {
        final Player p = (Player)e.getWhoClicked();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (!CreativeManager.getSettings().getProtection(Protections.ARMOR)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.armor")) {
            return;
        }
        if (e.getSlotType().equals((Object)InventoryType.SlotType.ARMOR)) {
            e.setResult(Event.Result.DENY);
            e.setCursor(new ItemStack(Material.AIR));
            e.setCurrentItem(e.getCurrentItem());
            p.updateInventory();
            e.setCancelled(true);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void checkEnchantAndPotion(final InventoryClickEvent e) {
        final Player p = (Player)e.getWhoClicked();
        if (!CreativeManager.getSettings().getProtection(Protections.ENCHANT_AND_POTION)) {
            return;
        }
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.enchants-and-potions")) {
            return;
        }
        final List<ItemStack> itemStackList = new ArrayList<ItemStack>();
        if (e.getCursor() != null) {
            itemStackList.add(e.getCursor());
        }
        if (e.getCurrentItem() != null) {
            itemStackList.add(e.getCurrentItem());
        }
        for (final ItemStack item : itemStackList) {
            if (!item.getEnchantments().isEmpty()) {
                for (final Map.Entry<Enchantment, Integer> enc : item.getEnchantments().entrySet()) {
                    item.removeEnchantment((Enchantment)enc.getKey());
                }
            }
            final ItemMeta meta = item.getItemMeta();
            if (meta instanceof PotionMeta) {
                final PotionMeta potionMeta = (PotionMeta)meta;
                for (final PotionEffect effect : potionMeta.getCustomEffects()) {
                    potionMeta.removeCustomEffect(effect.getType());
                }
                item.setItemMeta((ItemMeta)potionMeta);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void checkBlackList(final InventoryClickEvent e) {
        final Player p = (Player)e.getWhoClicked();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blacklist.get")) {
            return;
        }
        final List<String> blacklist = CreativeManager.getSettings().getGetBL();
        final List<ItemStack> itemStackList = new ArrayList<ItemStack>();
        if (e.getCursor() != null) {
            itemStackList.add(e.getCursor());
        }
        if (e.getCurrentItem() != null) {
            itemStackList.add(e.getCurrentItem());
        }
        for (final ItemStack item : itemStackList) {
            final String itemName = item.getType().name().toLowerCase();
            if (p.hasPermission("creativemanager.bypass.blacklist.get." + itemName)) {
                return;
            }
            if (p.hasPermission("creativemanager.bypass.blacklist.get" + itemName)) {
                return;
            }
            if (SearchUtils.inList(blacklist, item.getType().name())) {
                final HashMap<String, String> replaceMap = new HashMap<String, String>();
                replaceMap.put("{ITEM}", StringUtils.proper(item.getType().name()));
                K0busCore.sendMessage((HumanEntity)p, CreativeManager.TAG + CreativeManager.getLang().getString("blacklist.get", replaceMap));
                e.setCancelled(true);
                p.updateInventory();
            }
        }
    }
    
    private ItemStack addLore(final ItemStack item, final Player p) {
        if (item == null) {
            return null;
        }
        if (p == null) {
            return null;
        }
        final ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }
        final List<?> lore = CreativeManager.getSettings().getLore();
        final List<String> lore_t = new ArrayList<String>();
        if (lore != null) {
            for (final Object obj : lore) {
                if (obj instanceof String) {
                    String string = (String)obj;
                    string = string.replace("{PLAYER}", p.getName()).replace("{UUID}", p.getUniqueId().toString()).replace("{ITEM}", StringUtils.proper(item.getType().name()));
                    lore_t.add(ChatColor.translateAlternateColorCodes('&', string));
                }
            }
        }
        meta.setLore((List)lore_t);
        item.setItemMeta(meta);
        return item;
    }
}
