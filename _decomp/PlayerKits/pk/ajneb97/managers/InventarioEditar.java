// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.Inventory;
import org.bukkit.configuration.file.FileConfiguration;
import pk.ajneb97.KitEditando;
import org.bukkit.inventory.ItemFlag;
import pk.ajneb97.otros.Utilidades;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.entity.Player;
import pk.ajneb97.PlayerKits;
import org.bukkit.event.Listener;

public class InventarioEditar implements Listener
{
    private PlayerKits plugin;
    
    public InventarioEditar(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    public static void crearInventario(final Player jugador, final String kit, final PlayerKits plugin) {
        final FileConfiguration kits = plugin.getKits();
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 45, ChatColor.translateAlternateColorCodes('&', "&9Editing Kit"));
        ItemStack item = new ItemStack(Material.DROPPER);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lSlot"));
        List<String> lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define the position of the display"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7item of this kit in the Inventory."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        String slot = "none";
        if (kits.contains("Kits." + kit + ".slot")) {
            slot = kits.getString("Kits." + kit + ".slot");
        }
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Slot: &a" + slot));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(10, item);
        item = new ItemStack(Material.GHAST_TEAR);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lCooldown"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define the cooldown of"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7the kit."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        int cooldown = 0;
        if (kits.contains("Kits." + kit + ".cooldown")) {
            cooldown = Integer.valueOf(kits.getString("Kits." + kit + ".cooldown"));
        }
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Cooldown: &a" + cooldown + "(s)"));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(11, item);
        item = new ItemStack(Material.REDSTONE_BLOCK);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lPermission"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define the permission of"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7the kit."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        String permission = "none";
        if (kits.contains("Kits." + kit + ".permission")) {
            permission = kits.getString("Kits." + kit + ".permission");
        }
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Permission: &a" + permission));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(12, item);
        String firstJoin = "false";
        if (kits.contains("Kits." + kit + ".first_join")) {
            firstJoin = kits.getString("Kits." + kit + ".first_join");
        }
        if (firstJoin.equals("true")) {
            if (!Utilidades.isLegacy()) {
                item = new ItemStack(Material.LIME_DYE);
            }
            else {
                item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)10);
            }
        }
        else if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_DYE);
        }
        else {
            item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lFirst Join"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define if players should"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7receive this kit when they join for"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7the first time."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Status: &a" + firstJoin));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(19, item);
        String oneTime = "false";
        if (kits.contains("Kits." + kit + ".one_time")) {
            oneTime = kits.getString("Kits." + kit + ".one_time");
        }
        if (oneTime.equals("true")) {
            if (!Utilidades.isLegacy()) {
                item = new ItemStack(Material.LIME_DYE);
            }
            else {
                item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)10);
            }
        }
        else if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_DYE);
        }
        else {
            item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lOne Time"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define if players should"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7claim this kit just one time."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Status: &a" + oneTime));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(20, item);
        String autoArmor = "false";
        if (kits.contains("Kits." + kit + ".auto_armor")) {
            autoArmor = kits.getString("Kits." + kit + ".auto_armor");
        }
        if (autoArmor.equals("true")) {
            if (!Utilidades.isLegacy()) {
                item = new ItemStack(Material.LIME_DYE);
            }
            else {
                item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)10);
            }
        }
        else if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_DYE);
        }
        else {
            item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lAuto Armor"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to set if kit armor should"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7be equipped automatically when"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7claiming the kit."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Status: &a" + autoArmor));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(28, item);
        item = new ItemStack(Material.BEACON);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lNo Buy Item"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to edit the kit display item when"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7player has not buyed it."));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(41, item);
        item = new ItemStack(Material.BARRIER);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lNo Permission Item"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to edit the kit display item when"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7player doesn't have permissions to claim"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7the kit."));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(40, item);
        item = new ItemStack(Material.IRON_SWORD);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lDisplay Item"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to edit the kit display item."));
        meta.setLore((List)lore);
        meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        item.setItemMeta(meta);
        inv.setItem(39, item);
        final List<String> items = new ArrayList<String>();
        final FileConfiguration config = plugin.getConfig();
        if (kits.contains("Kits." + kit + ".Items")) {
            for (final String n : kits.getConfigurationSection("Kits." + kit + ".Items").getKeys(false)) {
                final String path = "Kits." + kit + ".Items." + n;
                final ItemStack itemN = KitManager.getItem(kits, path, config, jugador);
                items.add("x" + itemN.getAmount() + " " + itemN.getType());
            }
        }
        item = new ItemStack(Material.DIAMOND);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lKit Items"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to edit the kit items."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Items:"));
        for (int i = 0; i < items.size(); ++i) {
            lore.add(String.valueOf(ChatColor.translateAlternateColorCodes('&', "&8- &a")) + items.get(i));
        }
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(14, item);
        List<String> comandos = new ArrayList<String>();
        if (kits.contains("Kits." + kit + ".Commands")) {
            comandos = kits.getStringList("Kits." + kit + ".Commands");
        }
        item = new ItemStack(Material.IRON_INGOT);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lKit Commands"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to edit which commands should"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7the kit execute to the player when"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7receiving it."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Commands:"));
        if (comandos.isEmpty()) {
            lore.add(ChatColor.translateAlternateColorCodes('&', "&cNONE"));
        }
        else {
            for (int j = 0; j < comandos.size(); ++j) {
                lore.add(String.valueOf(ChatColor.translateAlternateColorCodes('&', "&8- &a")) + comandos.get(j));
            }
        }
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(15, item);
        item = new ItemStack(Material.PAPER);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lPrice"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define the price of"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7the kit."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        String price = "none";
        if (kits.contains("Kits." + kit + ".price")) {
            price = kits.getString("Kits." + kit + ".price");
        }
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Price: &a" + price));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(23, item);
        item = new ItemStack(Material.ENDER_PEARL);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lPage"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define the page of the of"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7this kit in the Inventory."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        String page = "1";
        if (kits.contains("Kits." + kit + ".page")) {
            page = kits.getString("Kits." + kit + ".page");
        }
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Page: &a" + page));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(16, item);
        String oneTimeBuy = "false";
        if (kits.contains("Kits." + kit + ".one_time_buy")) {
            oneTimeBuy = kits.getString("Kits." + kit + ".one_time_buy");
        }
        if (oneTimeBuy.equals("true")) {
            if (!Utilidades.isLegacy()) {
                item = new ItemStack(Material.LIME_DYE);
            }
            else {
                item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)10);
            }
        }
        else if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_DYE);
        }
        else {
            item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lOne Time Buy"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to set if the kit should be"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7buyed just one time. This option"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7requires a price for the kit."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Status: &a" + oneTimeBuy));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(21, item);
        jugador.openInventory(inv);
        plugin.setKitEditando(new KitEditando(jugador, kit, ""));
    }
    
    public static void crearInventarioItems(final Player jugador, final String kit, final PlayerKits plugin) {
        final FileConfiguration kits = plugin.getKits();
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 54, ChatColor.translateAlternateColorCodes('&', "&9Editing Kit Items"));
        ItemStack item = new ItemStack(Material.ARROW);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&7Go Back"));
        item.setItemMeta(meta);
        inv.setItem(45, item);
        item = new ItemStack(Material.EMERALD);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&aSave Items"));
        List<String> lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7If you made any changes in this inventory"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7it is very important to click this item"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7before closing it or going back."));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(53, item);
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        }
        else {
            item = new ItemStack(Material.valueOf("STAINED_GLASS_PANE"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', " "));
        item.setItemMeta(meta);
        for (int i = 46; i <= 52; ++i) {
            inv.setItem(i, item);
        }
        if (!Bukkit.getVersion().contains("1.8")) {
            item = new ItemStack(Material.BOOK);
            meta = item.getItemMeta();
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&aInformation"));
            lore = new ArrayList<String>();
            lore.add(ChatColor.translateAlternateColorCodes('&', "&7If you want to set an item on the offhand"));
            lore.add(ChatColor.translateAlternateColorCodes('&', "&7just right click it."));
            meta.setLore((List)lore);
            item.setItemMeta(meta);
            inv.setItem(49, item);
        }
        int slot = 0;
        if (kits.contains("Kits." + kit + ".Items")) {
            for (final String n : kits.getConfigurationSection("Kits." + kit + ".Items").getKeys(false)) {
                final String path = "Kits." + kit + ".Items." + n;
                item = KitManager.getItem(kits, path, plugin.getConfig(), jugador);
                final List<String> loreOffhand = new ArrayList<String>();
                final ItemMeta metaNuevo = item.getItemMeta();
                if (!Bukkit.getVersion().contains("1.8") && kits.contains(String.valueOf(path) + ".offhand") && kits.getString(String.valueOf(path) + ".offhand").equals("true")) {
                    loreOffhand.add(ChatColor.translateAlternateColorCodes('&', " "));
                    loreOffhand.add(ChatColor.translateAlternateColorCodes('&', "&8[&cRight Click to remove from OFFHAND&8]"));
                }
                if (!loreOffhand.isEmpty()) {
                    if (metaNuevo.hasLore()) {
                        final List<String> loreNuevo = meta.getLore();
                        loreNuevo.addAll(loreOffhand);
                        metaNuevo.setLore((List)loreNuevo);
                    }
                    else {
                        metaNuevo.setLore((List)loreOffhand);
                    }
                    item.setItemMeta(metaNuevo);
                }
                if (kits.contains(String.valueOf(path) + ".preview_slot")) {
                    inv.setItem((int)Integer.valueOf(kits.getString(String.valueOf(path) + ".preview_slot")), item);
                }
                else {
                    inv.setItem(slot, item);
                    ++slot;
                }
            }
        }
        jugador.openInventory(inv);
        plugin.setKitEditando(new KitEditando(jugador, kit, ""));
    }
    
    @EventHandler
    public void clickInventarioItems(final InventoryClickEvent event) {
        final String pathInventory = ChatColor.translateAlternateColorCodes('&', "&9Editing Kit Items");
        final String pathInventoryM = ChatColor.stripColor(pathInventory);
        if (ChatColor.stripColor(event.getView().getTitle()).equals(pathInventoryM)) {
            if (event.getSlotType() == null) {
                event.setCancelled(true);
                return;
            }
            final Player jugador = (Player)event.getWhoClicked();
            final int slot = event.getSlot();
            if (event.getClickedInventory() != null && event.getClickedInventory().equals(jugador.getOpenInventory().getTopInventory())) {
                final KitEditando kitEditando = this.plugin.getKitEditando();
                final FileConfiguration kits = this.plugin.getKits();
                if (kitEditando != null && kitEditando.getJugador().getName().equals(jugador.getName())) {
                    if (slot == 45) {
                        event.setCancelled(true);
                        crearInventario(jugador, kitEditando.getKit(), this.plugin);
                    }
                    else if (slot == 53) {
                        event.setCancelled(true);
                        kits.set("Kits." + kitEditando.getKit() + ".Items", (Object)null);
                        final ItemStack[] contents = jugador.getOpenInventory().getTopInventory().getContents();
                        int c = 1;
                        final FileConfiguration config = this.plugin.getConfig();
                        for (int i = 0; i < 44; ++i) {
                            if (contents[i] != null && !contents[i].getType().equals((Object)Material.AIR)) {
                                final String path = "Kits." + kitEditando.getKit() + ".Items." + c;
                                final ItemStack contentsClone = contents[i].clone();
                                if (!Bukkit.getVersion().contains("1.8")) {
                                    final ItemMeta meta = contentsClone.getItemMeta();
                                    final List<String> lore = meta.getLore();
                                    if (lore != null && !lore.isEmpty()) {
                                        final String ultimaLinea = ChatColor.stripColor((String)lore.get(lore.size() - 1));
                                        if (ultimaLinea.equals("[Right Click to remove from OFFHAND]")) {
                                            lore.remove(lore.size() - 1);
                                            lore.remove(lore.size() - 1);
                                            kits.set(String.valueOf(path) + ".offhand", (Object)true);
                                            if (lore.isEmpty()) {
                                                meta.setLore((List)null);
                                            }
                                            else {
                                                meta.setLore((List)lore);
                                            }
                                        }
                                        contentsClone.setItemMeta(meta);
                                    }
                                }
                                KitManager.saveItem(contentsClone, kits, path, config);
                                kits.set(String.valueOf(path) + ".preview_slot", (Object)i);
                                ++c;
                            }
                        }
                        this.plugin.saveKits();
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aKit Items saved."));
                    }
                    else if (slot >= 46 && slot <= 52) {
                        event.setCancelled(true);
                    }
                    else if (event.getClick().equals((Object)ClickType.RIGHT)) {
                        final ItemStack item = event.getCurrentItem();
                        if (item != null && !item.getType().equals((Object)Material.AIR) && !Bukkit.getVersion().contains("1.8")) {
                            event.setCancelled(true);
                            final ItemMeta meta2 = item.getItemMeta();
                            List<String> lore2 = meta2.getLore();
                            if (lore2 != null) {
                                final String ultimaLinea2 = ChatColor.stripColor((String)lore2.get(lore2.size() - 1));
                                if (ultimaLinea2.equals("[Right Click to remove from OFFHAND]")) {
                                    lore2.remove(lore2.size() - 1);
                                    lore2.remove(lore2.size() - 1);
                                    if (lore2.isEmpty()) {
                                        lore2 = null;
                                    }
                                }
                                else {
                                    lore2.add(ChatColor.translateAlternateColorCodes('&', " "));
                                    lore2.add(ChatColor.translateAlternateColorCodes('&', "&8[&cRight Click to remove from OFFHAND&8]"));
                                }
                            }
                            else {
                                lore2 = new ArrayList<String>();
                                lore2.add(ChatColor.translateAlternateColorCodes('&', " "));
                                lore2.add(ChatColor.translateAlternateColorCodes('&', "&8[&cRight Click to remove from OFFHAND&8]"));
                            }
                            meta2.setLore((List)lore2);
                            item.setItemMeta(meta2);
                        }
                    }
                }
            }
        }
    }
    
    public static void crearInventarioDisplayItem(final Player jugador, final String kit, final PlayerKits plugin, final String tipoDisplay) {
        final FileConfiguration kits = plugin.getKits();
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 27, ChatColor.translateAlternateColorCodes('&', "&9Editing Display Item"));
        ItemStack item = new ItemStack(Material.ARROW);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&7Go Back"));
        item.setItemMeta(meta);
        inv.setItem(18, item);
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        }
        else {
            item = new ItemStack(Material.valueOf("STAINED_GLASS_PANE"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', " "));
        item.setItemMeta(meta);
        for (int i = 19; i <= 26; ++i) {
            inv.setItem(i, item);
        }
        for (int i = 0; i <= 8; ++i) {
            inv.setItem(i, item);
        }
        inv.setItem(9, item);
        inv.setItem(13, item);
        inv.setItem(17, item);
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.PLAYER_HEAD);
        }
        else {
            item = new ItemStack(Material.valueOf("SKULL_ITEM"), 1, (short)3);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&7Place item here &6>>"));
        item.setItemMeta(meta);
        item = Utilidades.setSkull(item, "d513d666-0992-42c7-9aa6-e518a83e0b38", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTliZjMyOTJlMTI2YTEwNWI1NGViYTcxM2FhMWIxNTJkNTQxYTFkODkzODgyOWM1NjM2NGQxNzhlZDIyYmYifX19");
        inv.setItem(10, item);
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.PLAYER_HEAD);
        }
        else {
            item = new ItemStack(Material.valueOf("SKULL_ITEM"), 1, (short)3);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&6<< &7Place item here"));
        item.setItemMeta(meta);
        item = Utilidades.setSkull(item, "2391d533-ab09-434d-9980-adafde4057a3", "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmQ2OWUwNmU1ZGFkZmQ4NGU1ZjNkMWMyMTA2M2YyNTUzYjJmYTk0NWVlMWQ0ZDcxNTJmZGM1NDI1YmMxMmE5In19fQ==");
        inv.setItem(12, item);
        String name = "none";
        if (tipoDisplay.equals("normal")) {
            if (kits.contains("Kits." + kit + ".display_name")) {
                name = kits.getString("Kits." + kit + ".display_name");
            }
        }
        else if (kits.contains("Kits." + kit + "." + tipoDisplay + ".display_name")) {
            name = kits.getString("Kits." + kit + "." + tipoDisplay + ".display_name");
        }
        else if (kits.contains("Kits." + kit + ".display_name")) {
            name = kits.getString("Kits." + kit + ".display_name");
        }
        item = new ItemStack(Material.NAME_TAG);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lDisplay Name"));
        List<String> lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define the display item name."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Name: &a" + name));
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(14, item);
        List<String> displayLore = new ArrayList<String>();
        if (tipoDisplay.equals("normal")) {
            if (kits.contains("Kits." + kit + ".display_lore")) {
                displayLore = kits.getStringList("Kits." + kit + ".display_lore");
            }
        }
        else if (kits.contains("Kits." + kit + "." + tipoDisplay + ".display_lore")) {
            displayLore = kits.getStringList("Kits." + kit + "." + tipoDisplay + ".display_lore");
        }
        else if (kits.contains("Kits." + kit + ".display_lore")) {
            displayLore = kits.getStringList("Kits." + kit + ".display_lore");
        }
        item = new ItemStack(Material.PAPER);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lDisplay Lore"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define the display item lore."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Lore:"));
        if (displayLore.isEmpty()) {
            lore.add(ChatColor.translateAlternateColorCodes('&', "&cNONE"));
        }
        else {
            for (int j = 0; j < displayLore.size(); ++j) {
                lore.add(ChatColor.translateAlternateColorCodes('&', (String)displayLore.get(j)));
            }
        }
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(15, item);
        String glowing = "false";
        if (tipoDisplay.equals("normal")) {
            if (kits.contains("Kits." + kit + ".display_item_glowing")) {
                glowing = kits.getString("Kits." + kit + ".display_item_glowing");
            }
        }
        else if (kits.contains("Kits." + kit + "." + tipoDisplay + ".display_item_glowing")) {
            glowing = kits.getString("Kits." + kit + "." + tipoDisplay + ".display_item_glowing");
        }
        if (glowing.equals("true")) {
            if (!Utilidades.isLegacy()) {
                item = new ItemStack(Material.LIME_DYE);
            }
            else {
                item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)10);
            }
        }
        else if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_DYE);
        }
        else {
            item = new ItemStack(Material.valueOf("INK_SACK"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&eSet &6&lDisplay Item Glowing"));
        lore = new ArrayList<String>();
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Click to define if the display item"));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7should display an enchantment."));
        lore.add(ChatColor.translateAlternateColorCodes('&', ""));
        lore.add(ChatColor.translateAlternateColorCodes('&', "&7Current Status: &a" + glowing));
        meta.setLore((List)lore);
        if (glowing.equals("true")) {
            meta.addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 1, true);
            meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
        item.setItemMeta(meta);
        inv.setItem(16, item);
        ItemStack displayItem = null;
        if (tipoDisplay.equals("normal")) {
            if (kits.contains("Kits." + kit + ".display_item")) {
                displayItem = Utilidades.getDisplayItem(kits, "Kits." + kit);
            }
        }
        else if (kits.contains("Kits." + kit + "." + tipoDisplay + ".display_item")) {
            displayItem = Utilidades.getDisplayItem(kits, "Kits." + kit + "." + tipoDisplay);
        }
        if (displayItem != null) {
            meta = displayItem.getItemMeta();
            meta.setDisplayName((String)null);
            meta.setLore((List)null);
            displayItem.setItemMeta(meta);
            inv.setItem(11, displayItem);
        }
        jugador.openInventory(inv);
        plugin.setKitEditando(new KitEditando(jugador, kit, tipoDisplay));
    }
    
    @EventHandler
    public void clickInventarioDisplayItem(final InventoryClickEvent event) {
        final String pathInventory = ChatColor.translateAlternateColorCodes('&', "&9Editing Display Item");
        final String pathInventoryM = ChatColor.stripColor(pathInventory);
        if (ChatColor.stripColor(event.getView().getTitle()).equals(pathInventoryM)) {
            if (event.getCursor() == null) {
                event.setCancelled(true);
                return;
            }
            if (event.getSlotType() == null) {
                event.setCancelled(true);
                return;
            }
            final Player jugador = (Player)event.getWhoClicked();
            final int slot = event.getSlot();
            if (event.getClickedInventory() != null && event.getClickedInventory().equals(jugador.getOpenInventory().getTopInventory())) {
                final KitEditando kitEditando = this.plugin.getKitEditando();
                final FileConfiguration kits = this.plugin.getKits();
                if (slot != 11) {
                    event.setCancelled(true);
                    if (kitEditando != null && kitEditando.getJugador().getName().equals(jugador.getName())) {
                        final String tipoDisplay = kitEditando.getTipoDisplay();
                        if (slot == 18) {
                            guardarDisplayItem(event.getClickedInventory(), tipoDisplay, kits, kitEditando.getKit());
                            crearInventario(jugador, kitEditando.getKit(), this.plugin);
                        }
                        else if (slot == 14) {
                            jugador.closeInventory();
                            final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), tipoDisplay);
                            kit.setPaso("display_name");
                            this.plugin.setKitEditando(kit);
                            jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the display name of the Kit."));
                            jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7You can use color codes&8)"));
                        }
                        else if (slot == 16) {
                            guardarDisplayItem(event.getClickedInventory(), tipoDisplay, kits, kitEditando.getKit());
                            String path = "";
                            if (tipoDisplay.equals("normal")) {
                                path = "Kits." + kitEditando.getKit() + ".display_item_glowing";
                                if (kits.contains("Kits." + kitEditando.getKit() + ".display_item_glowing") && kits.getString("Kits." + kitEditando.getKit() + ".display_item_glowing").equals("true")) {
                                    kits.set(path, (Object)false);
                                }
                                else {
                                    kits.set(path, (Object)true);
                                }
                            }
                            else {
                                path = "Kits." + kitEditando.getKit() + "." + tipoDisplay + ".display_item_glowing";
                                if (kits.contains("Kits." + kitEditando.getKit() + "." + tipoDisplay + ".display_item_glowing") && kits.getString("Kits." + kitEditando.getKit() + "." + tipoDisplay + ".display_item_glowing").equals("true")) {
                                    kits.set(path, (Object)false);
                                }
                                else {
                                    kits.set(path, (Object)true);
                                }
                            }
                            Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                                @Override
                                public void run() {
                                    InventarioEditar.crearInventarioDisplayItem(jugador, kitEditando.getKit(), InventarioEditar.this.plugin, tipoDisplay);
                                }
                            }, 3L);
                        }
                        else if (slot == 15) {
                            guardarDisplayItem(event.getClickedInventory(), tipoDisplay, kits, kitEditando.getKit());
                            crearInventarioDisplayItemLore(jugador, kitEditando.getKit(), this.plugin, tipoDisplay);
                        }
                    }
                }
            }
        }
    }
    
    public static void guardarDisplayItem(final Inventory inv, final String tipoDisplay, final FileConfiguration kits, final String kit) {
        final ItemStack item = inv.getItem(11);
        String path = "";
        if (tipoDisplay.equals("normal")) {
            path = "Kits." + kit;
        }
        else {
            path = "Kits." + kit + "." + tipoDisplay;
        }
        if (item != null) {
            final Material id = item.getType();
            int datavalue = 0;
            if (Utilidades.isLegacy()) {
                if (id == Material.POTION) {
                    datavalue = item.getDurability();
                }
                else {
                    datavalue = item.getData().getData();
                }
            }
            kits.set(String.valueOf(path) + ".display_item_skulldata", (Object)null);
            kits.set(String.valueOf(path) + ".display_item_custom_model_data", (Object)null);
            if (datavalue != 0) {
                kits.set(String.valueOf(path) + ".display_item", (Object)(item.getType() + ":" + datavalue));
            }
            else {
                kits.set(String.valueOf(path) + ".display_item", (Object)new StringBuilder().append(item.getType()).toString());
            }
            kits.set(String.valueOf(path) + ".display_item_leathercolor", (Object)null);
            if (id.equals((Object)Material.LEATHER_BOOTS) || id.equals((Object)Material.LEATHER_CHESTPLATE) || id.equals((Object)Material.LEATHER_HELMET) || id.equals((Object)Material.LEATHER_LEGGINGS)) {
                final LeatherArmorMeta meta = (LeatherArmorMeta)item.getItemMeta();
                kits.set(String.valueOf(path) + ".display_item_leathercolor", (Object)new StringBuilder(String.valueOf(meta.getColor().asRGB())).toString());
            }
            if (Utilidades.isNew()) {
                final ItemMeta meta2 = item.getItemMeta();
                if (meta2.hasCustomModelData()) {
                    kits.set(String.valueOf(path) + ".display_item_custom_model_data", (Object)meta2.getCustomModelData());
                }
            }
            if (!Utilidades.isLegacy()) {
                if (id == Material.getMaterial("PLAYER_HEAD")) {
                    Utilidades.guardarSkullDisplay(item, kits, path);
                }
            }
            else if (id == Material.valueOf("SKULL_ITEM") && datavalue == 3) {
                Utilidades.guardarSkullDisplay(item, kits, path);
            }
        }
        else {
            kits.set(String.valueOf(path) + ".display_item", (Object)null);
        }
    }
    
    public static void crearInventarioDisplayItemLore(final Player jugador, final String kit, final PlayerKits plugin, final String tipoDisplay) {
        final FileConfiguration kits = plugin.getKits();
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 54, ChatColor.translateAlternateColorCodes('&', "&9Editing Display Item Lore"));
        ItemStack item = new ItemStack(Material.ARROW);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&7Go Back"));
        item.setItemMeta(meta);
        inv.setItem(45, item);
        item = new ItemStack(Material.EMERALD_BLOCK);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&aAdd new Lore Line"));
        item.setItemMeta(meta);
        inv.setItem(53, item);
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        }
        else {
            item = new ItemStack(Material.valueOf("STAINED_GLASS_PANE"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', " "));
        item.setItemMeta(meta);
        for (int i = 46; i <= 52; ++i) {
            inv.setItem(i, item);
        }
        List<String> lore = new ArrayList<String>();
        if (tipoDisplay.equals("normal")) {
            if (kits.contains("Kits." + kit + ".display_lore")) {
                lore = kits.getStringList("Kits." + kit + ".display_lore");
            }
        }
        else if (kits.contains("Kits." + kit + "." + tipoDisplay + ".display_lore")) {
            lore = kits.getStringList("Kits." + kit + "." + tipoDisplay + ".display_lore");
        }
        for (int j = 0; j < lore.size(); ++j) {
            item = new ItemStack(Material.PAPER, 1);
            meta = item.getItemMeta();
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&9Line &e#" + (j + 1)));
            final List<String> lore2 = new ArrayList<String>();
            lore2.add(String.valueOf(ChatColor.translateAlternateColorCodes('&', "&7")) + lore.get(j));
            lore2.add(ChatColor.translateAlternateColorCodes('&', ""));
            lore2.add(ChatColor.translateAlternateColorCodes('&', "&8[&cRight Click to remove&8]"));
            meta.setLore((List)lore2);
            item.setItemMeta(meta);
            inv.setItem(j, item);
        }
        jugador.openInventory(inv);
        plugin.setKitEditando(new KitEditando(jugador, kit, tipoDisplay));
    }
    
    @EventHandler
    public void clickInventarioDisplayLore(final InventoryClickEvent event) {
        final String pathInventory = ChatColor.translateAlternateColorCodes('&', "&9Editing Display Item Lore");
        final String pathInventoryM = ChatColor.stripColor(pathInventory);
        if (ChatColor.stripColor(event.getView().getTitle()).equals(pathInventoryM)) {
            if (event.getCurrentItem() == null) {
                event.setCancelled(true);
                return;
            }
            if (event.getSlotType() == null) {
                event.setCancelled(true);
                return;
            }
            final Player jugador = (Player)event.getWhoClicked();
            final int slot = event.getSlot();
            event.setCancelled(true);
            if (event.getClickedInventory().equals(jugador.getOpenInventory().getTopInventory())) {
                final KitEditando kitEditando = this.plugin.getKitEditando();
                final FileConfiguration kits = this.plugin.getKits();
                if (kitEditando != null && kitEditando.getJugador().getName().equals(jugador.getName())) {
                    final String tipoDisplay = kitEditando.getTipoDisplay();
                    if (slot == 45) {
                        crearInventarioDisplayItem(jugador, kitEditando.getKit(), this.plugin, tipoDisplay);
                    }
                    else if (slot == 53) {
                        jugador.closeInventory();
                        final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), tipoDisplay);
                        kit.setPaso("lore");
                        this.plugin.setKitEditando(kit);
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the lore line to add."));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Write 'empty' to add an empty line&8)"));
                    }
                    else if (slot >= 0 && slot <= 44 && event.getClick().equals((Object)ClickType.RIGHT)) {
                        List<String> lore = new ArrayList<String>();
                        if (tipoDisplay.equals("normal")) {
                            if (kits.contains("Kits." + kitEditando.getKit() + ".display_lore")) {
                                lore = kits.getStringList("Kits." + kitEditando.getKit() + ".display_lore");
                            }
                        }
                        else if (kits.contains("Kits." + kitEditando.getKit() + "." + tipoDisplay + ".display_lore")) {
                            lore = kits.getStringList("Kits." + kitEditando.getKit() + "." + tipoDisplay + ".display_lore");
                        }
                        for (int i = 0; i < lore.size(); ++i) {
                            if (i == slot) {
                                lore.remove(i);
                                break;
                            }
                        }
                        if (tipoDisplay.equals("normal")) {
                            kits.set("Kits." + kitEditando.getKit() + ".display_lore", (Object)lore);
                        }
                        else {
                            kits.set("Kits." + kitEditando.getKit() + "." + tipoDisplay + ".display_lore", (Object)lore);
                        }
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventarioDisplayItemLore(jugador, kitEditando.getKit(), InventarioEditar.this.plugin, tipoDisplay);
                            }
                        }, 3L);
                    }
                }
            }
        }
    }
    
    public static void crearInventarioComandos(final Player jugador, final String kit, final PlayerKits plugin) {
        final FileConfiguration kits = plugin.getKits();
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 54, ChatColor.translateAlternateColorCodes('&', "&9Editing Kit Commands"));
        ItemStack item = new ItemStack(Material.ARROW);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&7Go Back"));
        item.setItemMeta(meta);
        inv.setItem(45, item);
        item = new ItemStack(Material.EMERALD_BLOCK);
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&aAdd new Command"));
        item.setItemMeta(meta);
        inv.setItem(53, item);
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        }
        else {
            item = new ItemStack(Material.valueOf("STAINED_GLASS_PANE"), 1, (short)8);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', " "));
        item.setItemMeta(meta);
        for (int i = 46; i <= 52; ++i) {
            inv.setItem(i, item);
        }
        List<String> comandos = new ArrayList<String>();
        if (kits.contains("Kits." + kit + ".Commands")) {
            comandos = kits.getStringList("Kits." + kit + ".Commands");
        }
        for (int j = 0; j < comandos.size(); ++j) {
            item = new ItemStack(Material.PAPER, 1);
            meta = item.getItemMeta();
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&9Command &e#" + (j + 1)));
            final List<String> lore = new ArrayList<String>();
            lore.add(String.valueOf(ChatColor.translateAlternateColorCodes('&', "&7")) + comandos.get(j));
            lore.add(ChatColor.translateAlternateColorCodes('&', ""));
            lore.add(ChatColor.translateAlternateColorCodes('&', "&8[&cRight Click to remove&8]"));
            meta.setLore((List)lore);
            item.setItemMeta(meta);
            inv.setItem(j, item);
        }
        jugador.openInventory(inv);
        plugin.setKitEditando(new KitEditando(jugador, kit, ""));
    }
    
    @EventHandler
    public void clickInventarioComandos(final InventoryClickEvent event) {
        final String pathInventory = ChatColor.translateAlternateColorCodes('&', "&9Editing Kit Commands");
        final String pathInventoryM = ChatColor.stripColor(pathInventory);
        if (ChatColor.stripColor(event.getView().getTitle()).equals(pathInventoryM)) {
            if (event.getCurrentItem() == null) {
                event.setCancelled(true);
                return;
            }
            if (event.getSlotType() == null) {
                event.setCancelled(true);
                return;
            }
            final Player jugador = (Player)event.getWhoClicked();
            final int slot = event.getSlot();
            event.setCancelled(true);
            if (event.getClickedInventory().equals(jugador.getOpenInventory().getTopInventory())) {
                final KitEditando kitEditando = this.plugin.getKitEditando();
                final FileConfiguration kits = this.plugin.getKits();
                if (kitEditando != null && kitEditando.getJugador().getName().equals(jugador.getName())) {
                    if (slot == 45) {
                        crearInventario(jugador, kitEditando.getKit(), this.plugin);
                    }
                    else if (slot == 53) {
                        jugador.closeInventory();
                        final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), "");
                        kit.setPaso("comando");
                        this.plugin.setKitEditando(kit);
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the command to add."));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7This command will be executed from console&8)"));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Player variable is: &e%player%&8)"));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Write the command without the '/'&8)"));
                    }
                    else if (slot >= 0 && slot <= 44 && event.getClick().equals((Object)ClickType.RIGHT)) {
                        List<String> comandos = new ArrayList<String>();
                        if (kits.contains("Kits." + kitEditando.getKit() + ".Commands")) {
                            comandos = kits.getStringList("Kits." + kitEditando.getKit() + ".Commands");
                        }
                        for (int i = 0; i < comandos.size(); ++i) {
                            if (i == slot) {
                                comandos.remove(i);
                                break;
                            }
                        }
                        kits.set("Kits." + kitEditando.getKit() + ".Commands", (Object)comandos);
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventarioComandos(jugador, kitEditando.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void cerrarInventarioDisplay(final InventoryCloseEvent event) {
        final String pathInventory = ChatColor.stripColor(ChatColor.stripColor(ChatColor.translateAlternateColorCodes('&', "&9Editing Display Item")));
        final Player jugador = (Player)event.getPlayer();
        final KitEditando kitEditando = this.plugin.getKitEditando();
        if (kitEditando != null && kitEditando.getJugador().getName().equals(jugador.getName()) && ChatColor.stripColor(event.getView().getTitle()).equals(pathInventory)) {
            guardarDisplayItem(event.getView().getTopInventory(), kitEditando.getTipoDisplay(), this.plugin.getKits(), kitEditando.getKit());
            this.plugin.removerKitEditando();
            this.plugin.saveKits();
        }
    }
    
    @EventHandler
    public void cerrarInventario(final InventoryCloseEvent event) {
        final String pathInventory = ChatColor.stripColor(ChatColor.stripColor(ChatColor.translateAlternateColorCodes('&', "&9Editing Kit")));
        final Player jugador = (Player)event.getPlayer();
        final KitEditando kitEditando = this.plugin.getKitEditando();
        if (kitEditando != null && kitEditando.getJugador().getName().equals(jugador.getName()) && ChatColor.stripColor(event.getView().getTitle()).startsWith(pathInventory)) {
            this.plugin.removerKitEditando();
            this.plugin.saveKits();
        }
    }
    
    @EventHandler
    public void alSalir(final PlayerQuitEvent event) {
        final KitEditando kit = this.plugin.getKitEditando();
        final Player jugador = event.getPlayer();
        if (kit != null && kit.getJugador().getName().equals(jugador.getName())) {
            this.plugin.removerKitEditando();
            this.plugin.saveKits();
        }
    }
    
    @EventHandler
    public void clickInventario(final InventoryClickEvent event) {
        final FileConfiguration config = this.plugin.getConfig();
        final String pathInventory = ChatColor.translateAlternateColorCodes('&', "&9Editing Kit");
        final String pathInventoryM = ChatColor.stripColor(pathInventory);
        if (ChatColor.stripColor(event.getView().getTitle()).equals(pathInventoryM)) {
            if (event.getCurrentItem() == null) {
                event.setCancelled(true);
                return;
            }
            if (event.getSlotType() == null) {
                event.setCancelled(true);
                return;
            }
            final Player jugador = (Player)event.getWhoClicked();
            final int slot = event.getSlot();
            event.setCancelled(true);
            if (event.getClickedInventory().equals(jugador.getOpenInventory().getTopInventory())) {
                final KitEditando kitEditando = this.plugin.getKitEditando();
                final FileConfiguration kits = this.plugin.getKits();
                if (kitEditando != null && kitEditando.getJugador().getName().equals(jugador.getName())) {
                    if (slot == 10) {
                        jugador.closeInventory();
                        final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), "");
                        kit.setPaso("slot");
                        this.plugin.setKitEditando(kit);
                        final int max = Integer.valueOf(config.getString("Config.inventorySize")) - 1;
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the new slot of the Kit."));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Use a number between 0 and " + max + "&8)"));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Write 'none' to not show the kit&8)"));
                    }
                    else if (slot == 11) {
                        jugador.closeInventory();
                        final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), "");
                        kit.setPaso("cooldown");
                        this.plugin.setKitEditando(kit);
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the cooldown of the Kit."));
                    }
                    else if (slot == 12) {
                        jugador.closeInventory();
                        final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), "");
                        kit.setPaso("permission");
                        this.plugin.setKitEditando(kit);
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the permission of the Kit."));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Write 'none' to not have a permission&8)"));
                    }
                    else if (slot == 19) {
                        if (kits.contains("Kits." + kitEditando.getKit() + ".first_join") && kits.getString("Kits." + kitEditando.getKit() + ".first_join").equals("true")) {
                            kits.set("Kits." + kitEditando.getKit() + ".first_join", (Object)false);
                        }
                        else {
                            kits.set("Kits." + kitEditando.getKit() + ".first_join", (Object)true);
                        }
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kitEditando.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else if (slot == 20) {
                        if (kits.contains("Kits." + kitEditando.getKit() + ".one_time") && kits.getString("Kits." + kitEditando.getKit() + ".one_time").equals("true")) {
                            kits.set("Kits." + kitEditando.getKit() + ".one_time", (Object)false);
                        }
                        else {
                            kits.set("Kits." + kitEditando.getKit() + ".one_time", (Object)true);
                        }
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kitEditando.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else if (slot == 28) {
                        if (kits.contains("Kits." + kitEditando.getKit() + ".auto_armor") && kits.getString("Kits." + kitEditando.getKit() + ".auto_armor").equals("true")) {
                            kits.set("Kits." + kitEditando.getKit() + ".auto_armor", (Object)false);
                        }
                        else {
                            kits.set("Kits." + kitEditando.getKit() + ".auto_armor", (Object)true);
                        }
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kitEditando.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else if (slot == 15) {
                        crearInventarioComandos(jugador, kitEditando.getKit(), this.plugin);
                    }
                    else if (slot == 14) {
                        crearInventarioItems(jugador, kitEditando.getKit(), this.plugin);
                    }
                    else if (slot == 23) {
                        jugador.closeInventory();
                        final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), "");
                        kit.setPaso("price");
                        this.plugin.setKitEditando(kit);
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the price of the Kit."));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Write 'none' to not have a price&8)"));
                    }
                    else if (slot == 16) {
                        jugador.closeInventory();
                        final KitEditando kit = new KitEditando(jugador, kitEditando.getKit(), "");
                        kit.setPaso("page");
                        this.plugin.setKitEditando(kit);
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aWrite the new page of the Kit."));
                        jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8(&7Use a number greater than 0&8)"));
                    }
                    else if (slot == 21) {
                        if (kits.contains("Kits." + kitEditando.getKit() + ".one_time_buy") && kits.getString("Kits." + kitEditando.getKit() + ".one_time_buy").equals("true")) {
                            kits.set("Kits." + kitEditando.getKit() + ".one_time_buy", (Object)false);
                        }
                        else {
                            kits.set("Kits." + kitEditando.getKit() + ".one_time_buy", (Object)true);
                        }
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kitEditando.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else if (slot == 40) {
                        crearInventarioDisplayItem(jugador, kitEditando.getKit(), this.plugin, "noPermissionsItem");
                    }
                    else if (slot == 39) {
                        crearInventarioDisplayItem(jugador, kitEditando.getKit(), this.plugin, "normal");
                    }
                    else if (slot == 41) {
                        crearInventarioDisplayItem(jugador, kitEditando.getKit(), this.plugin, "noBuyItem");
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void capturarChat(final AsyncPlayerChatEvent event) {
        final KitEditando kit = this.plugin.getKitEditando();
        final Player jugador = event.getPlayer();
        final String message = ChatColor.stripColor(event.getMessage());
        if (kit != null && kit.getJugador().getName().equals(jugador.getName())) {
            final FileConfiguration kits = this.plugin.getKits();
            event.setCancelled(true);
            final FileConfiguration config = this.plugin.getConfig();
            final String prefix = ChatColor.translateAlternateColorCodes('&', config.getString("Messages.prefix"));
            final String paso = kit.getPaso();
            if (paso.equals("slot")) {
                final int max = Integer.valueOf(config.getString("Config.inventorySize")) - 1;
                try {
                    final int num = Integer.valueOf(message);
                    if (num >= 0 && num <= max) {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aSlot defined to: &e" + num));
                        kits.set("Kits." + kit.getKit() + ".slot", (Object)num);
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kit.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&cUse a valid number or write 'none'."));
                    }
                }
                catch (final NumberFormatException e) {
                    if (message.equalsIgnoreCase("none")) {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aSlot defined to: &e" + message));
                        kits.set("Kits." + kit.getKit() + ".slot", (Object)null);
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kit.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&cUse a valid number or write 'none'."));
                    }
                }
            }
            else if (paso.equals("page")) {
                try {
                    final int num2 = Integer.valueOf(message);
                    if (num2 >= 1) {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aPage defined to: &e" + num2));
                        kits.set("Kits." + kit.getKit() + ".page", (Object)num2);
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kit.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&cUse a valid number."));
                    }
                }
                catch (final NumberFormatException e2) {
                    jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&cUse a valid number."));
                }
            }
            else if (paso.equals("cooldown")) {
                try {
                    final int num2 = Integer.valueOf(message);
                    if (num2 >= 0) {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aCooldown defined to: &e" + num2));
                        kits.set("Kits." + kit.getKit() + ".cooldown", (Object)num2);
                        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                            @Override
                            public void run() {
                                InventarioEditar.crearInventario(jugador, kit.getKit(), InventarioEditar.this.plugin);
                            }
                        }, 3L);
                    }
                    else {
                        jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&cUse a valid number."));
                    }
                }
                catch (final NumberFormatException e2) {
                    jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&cUse a valid number."));
                }
            }
            else if (paso.equals("permission")) {
                if (message.equalsIgnoreCase("none")) {
                    kits.set("Kits." + kit.getKit() + ".permission", (Object)null);
                }
                else {
                    kits.set("Kits." + kit.getKit() + ".permission", (Object)message);
                }
                jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aPermission defined to: &e" + message));
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        InventarioEditar.crearInventario(jugador, kit.getKit(), InventarioEditar.this.plugin);
                    }
                }, 3L);
            }
            else if (paso.equals("comando")) {
                List<String> comandos = new ArrayList<String>();
                if (kits.contains("Kits." + kit.getKit() + ".Commands")) {
                    comandos = kits.getStringList("Kits." + kit.getKit() + ".Commands");
                }
                comandos.add(message);
                kits.set("Kits." + kit.getKit() + ".Commands", (Object)comandos);
                jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aCommand added: &e" + message));
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        InventarioEditar.crearInventarioComandos(jugador, kit.getKit(), InventarioEditar.this.plugin);
                    }
                }, 3L);
            }
            else if (paso.equals("price")) {
                if (message.equalsIgnoreCase("none")) {
                    kits.set("Kits." + kit.getKit() + ".price", (Object)null);
                }
                else {
                    kits.set("Kits." + kit.getKit() + ".price", (Object)message);
                }
                jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aPrice defined to: &e" + message));
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        InventarioEditar.crearInventario(jugador, kit.getKit(), InventarioEditar.this.plugin);
                    }
                }, 3L);
            }
            else if (paso.equals("display_name")) {
                final String tipoDisplay = kit.getTipoDisplay();
                if (tipoDisplay.equals("normal")) {
                    kits.set("Kits." + kit.getKit() + ".display_name", (Object)message);
                }
                else {
                    kits.set("Kits." + kit.getKit() + "." + tipoDisplay + ".display_name", (Object)message);
                }
                jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aDisplay Name defined to: &e" + message));
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        InventarioEditar.crearInventarioDisplayItem(jugador, kit.getKit(), InventarioEditar.this.plugin, tipoDisplay);
                    }
                }, 3L);
            }
            else if (paso.equals("lore")) {
                List<String> lore = new ArrayList<String>();
                final String tipoDisplay2 = kit.getTipoDisplay();
                if (tipoDisplay2.equals("normal")) {
                    if (kits.contains("Kits." + kit.getKit() + ".display_lore")) {
                        lore = kits.getStringList("Kits." + kit.getKit() + ".display_lore");
                    }
                }
                else if (kits.contains("Kits." + kit.getKit() + "." + tipoDisplay2 + ".display_lore")) {
                    lore = kits.getStringList("Kits." + kit.getKit() + "." + tipoDisplay2 + ".display_lore");
                }
                if (message.equals("empty")) {
                    lore.add("");
                }
                else {
                    lore.add(message);
                }
                if (tipoDisplay2.equals("normal")) {
                    kits.set("Kits." + kit.getKit() + ".display_lore", (Object)lore);
                }
                else {
                    kits.set("Kits." + kit.getKit() + "." + tipoDisplay2 + ".display_lore", (Object)lore);
                }
                jugador.sendMessage(String.valueOf(prefix) + ChatColor.translateAlternateColorCodes('&', "&aLore line added: &e" + message));
                Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Runnable() {
                    @Override
                    public void run() {
                        InventarioEditar.crearInventarioDisplayItemLore(jugador, kit.getKit(), InventarioEditar.this.plugin, tipoDisplay2);
                    }
                }, 3L);
            }
        }
    }
}
