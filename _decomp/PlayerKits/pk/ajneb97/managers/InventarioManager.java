// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.enchantments.Enchantment;
import pk.ajneb97.InventarioJugador;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.inventory.Inventory;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import me.clip.placeholderapi.PlaceholderAPI;
import pk.ajneb97.otros.Utilidades;
import net.md_5.bungee.api.ChatColor;
import pk.ajneb97.otros.MensajesUtils;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import pk.ajneb97.PlayerKits;

public class InventarioManager
{
    private int taskID;
    private PlayerKits plugin;
    
    public InventarioManager(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    public int getTaskID() {
        return this.taskID;
    }
    
    public void actualizarInventario(final Player jugador, final int pagina) {
        final BukkitScheduler sh = Bukkit.getServer().getScheduler();
        this.taskID = sh.scheduleSyncRepeatingTask((Plugin)this.plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!InventarioManager.this.update(jugador, pagina)) {
                    Bukkit.getScheduler().cancelTask(InventarioManager.this.taskID);
                }
            }
        }, 0L, 20L);
    }
    
    protected boolean update(final Player jugador, final int pagina) {
        final FileConfiguration config = this.plugin.getConfig();
        final FileConfiguration configKits = this.plugin.getKits();
        final String pathInventory = MensajesUtils.getMensajeColor(getInventoryPageName(config, pagina));
        final String pathInventoryM = ChatColor.stripColor(pathInventory);
        final Inventory inv = jugador.getOpenInventory().getTopInventory();
        final int paginasTotales = getPaginasTotales(configKits);
        if (inv != null && ChatColor.stripColor(jugador.getOpenInventory().getTitle()).equals(pathInventoryM)) {
            if (config.contains("Config.Inventory")) {
                for (final String key : config.getConfigurationSection("Config.Inventory").getKeys(false)) {
                    final int slot = Integer.valueOf(key);
                    ItemStack item = Utilidades.getItem(config.getString("Config.Inventory." + key + ".id"), 1, "");
                    final ItemMeta meta = item.getItemMeta();
                    if (config.contains("Config.Inventory." + key + ".name")) {
                        String name = config.getString("Config.Inventory." + key + ".name");
                        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
                            name = PlaceholderAPI.setPlaceholders(jugador, name);
                        }
                        meta.setDisplayName(MensajesUtils.getMensajeColor(name));
                    }
                    if (config.contains("Config.Inventory." + key + ".lore")) {
                        final List<String> lore = config.getStringList("Config.Inventory." + key + ".lore");
                        for (int i = 0; i < lore.size(); ++i) {
                            String linea = lore.get(i);
                            if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
                                linea = PlaceholderAPI.setPlaceholders(jugador, linea);
                            }
                            lore.set(i, MensajesUtils.getMensajeColor(linea));
                        }
                        meta.setLore((List)lore);
                    }
                    meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS });
                    if (Utilidades.isNew() && config.contains("Config.Inventory." + key + ".custom_model_data")) {
                        final int customModelData = Integer.valueOf(config.getString("Config.Inventory." + key + ".custom_model_data"));
                        meta.setCustomModelData(Integer.valueOf(customModelData));
                    }
                    item.setItemMeta(meta);
                    if (config.contains("Config.Inventory." + key + ".skulldata")) {
                        final String[] skulldata = config.getString("Config.Inventory." + key + ".skulldata").split(";");
                        item = Utilidades.setSkull(item, skulldata[0], skulldata[1]);
                    }
                    if (config.contains("Config.Inventory." + key + ".type")) {
                        if (config.getString("Config.Inventory." + key + ".type").equals("previous_page")) {
                            if (pagina == 1) {
                                continue;
                            }
                        }
                        else if (config.getString("Config.Inventory." + key + ".type").equals("next_page") && paginasTotales <= pagina) {
                            continue;
                        }
                    }
                    inv.setItem(slot, item);
                }
            }
            final JugadorManager jManager = this.plugin.getJugadorManager();
            if (configKits.contains("Kits")) {
                for (final String key2 : configKits.getConfigurationSection("Kits").getKeys(false)) {
                    if (configKits.contains("Kits." + key2 + ".slot")) {
                        final int slot2 = Integer.valueOf(configKits.getString("Kits." + key2 + ".slot"));
                        int page = 1;
                        if (configKits.contains("Kits." + key2 + ".page")) {
                            page = Integer.valueOf(configKits.getString("Kits." + key2 + ".page"));
                        }
                        if (page != pagina) {
                            continue;
                        }
                        if (configKits.contains("Kits." + key2 + ".permission") && !jugador.hasPermission(configKits.getString("Kits." + key2 + ".permission")) && config.getString("Config.hide_kits_with_permissions").equals("true")) {
                            continue;
                        }
                        if (configKits.contains("Kits." + key2 + ".permission") && !jugador.hasPermission(configKits.getString("Kits." + key2 + ".permission")) && configKits.contains("Kits." + key2 + ".noPermissionsItem")) {
                            final ItemStack item2 = this.crearItemBase("Kits." + key2 + ".noPermissionsItem", key2, configKits);
                            inv.setItem(slot2, item2);
                        }
                        else if (configKits.contains("Kits." + key2 + ".one_time_buy") && configKits.getString("Kits." + key2 + ".one_time_buy").equals("true") && !jManager.isBuyed(jugador, key2) && configKits.contains("Kits." + key2 + ".noBuyItem")) {
                            final ItemStack item2 = this.crearItemBase("Kits." + key2 + ".noBuyItem", key2, configKits);
                            inv.setItem(slot2, item2);
                        }
                        else {
                            if (!configKits.contains("Kits." + key2 + ".display_item")) {
                                continue;
                            }
                            final ItemStack item2 = this.crearItemBase("Kits." + key2, key2, configKits);
                            final ItemMeta meta2 = item2.getItemMeta();
                            if (configKits.contains("Kits." + key2 + ".one_time") && configKits.getString("Kits." + key2 + ".one_time").equals("true") && jManager.isOneTime(jugador, key2)) {
                                final List<String> lore2 = config.getStringList("Messages.kitOneTimeLore");
                                for (int j = 0; j < lore2.size(); ++j) {
                                    lore2.set(j, MensajesUtils.getMensajeColor(lore2.get(j)));
                                }
                                meta2.setLore((List)lore2);
                            }
                            else if (configKits.contains("Kits." + key2 + ".cooldown")) {
                                final String cooldown = Utilidades.getCooldown(key2, jugador, configKits, config, jManager);
                                if (!cooldown.equals("ready")) {
                                    final List<String> lore3 = config.getStringList("Messages.kitInCooldownLore");
                                    for (int k = 0; k < lore3.size(); ++k) {
                                        lore3.set(k, MensajesUtils.getMensajeColor(lore3.get(k).replace("%time%", cooldown)));
                                    }
                                    meta2.setLore((List)lore3);
                                }
                            }
                            item2.setItemMeta(meta2);
                            if (configKits.contains("Kits." + key2 + ".display_item_leathercolor")) {
                                final LeatherArmorMeta meta3 = (LeatherArmorMeta)meta2;
                                final int color = Integer.valueOf(configKits.getString("Kits." + key2 + ".display_item_leathercolor"));
                                meta3.setColor(Color.fromRGB(color));
                                item2.setItemMeta((ItemMeta)meta3);
                            }
                            inv.setItem(slot2, item2);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    public static int getPaginasTotales(final FileConfiguration kitsConfig) {
        int paginaMaxima = 1;
        if (kitsConfig.contains("Kits")) {
            for (final String key : kitsConfig.getConfigurationSection("Kits").getKeys(false)) {
                if (kitsConfig.contains("Kits." + key + ".page")) {
                    final int paginaActual = Integer.valueOf(kitsConfig.getString("Kits." + key + ".page"));
                    if (paginaActual <= paginaMaxima) {
                        continue;
                    }
                    paginaMaxima = paginaActual;
                }
            }
        }
        return paginaMaxima;
    }
    
    public static void abrirInventarioMain(final FileConfiguration config, final PlayerKits plugin, final Player jugador, final int pagina) {
        final int size = Integer.valueOf(config.getString("Config.inventorySize"));
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, size, MensajesUtils.getMensajeColor(getInventoryPageName(config, pagina)));
        jugador.openInventory(inv);
        final InventarioManager invM = new InventarioManager(plugin);
        plugin.agregarInventarioJugador(new InventarioJugador(jugador, pagina, invM, "main"));
        invM.actualizarInventario(jugador, pagina);
    }
    
    public ItemStack crearItemBase(final String path, final String kit, final FileConfiguration configKits) {
        ItemStack item = Utilidades.getItem(configKits.getString(String.valueOf(path) + ".display_item"), 1, "");
        final ItemMeta meta = item.getItemMeta();
        if (configKits.contains(String.valueOf(path) + ".display_name")) {
            meta.setDisplayName(MensajesUtils.getMensajeColor(configKits.getString(String.valueOf(path) + ".display_name")));
        }
        else if (configKits.contains("Kits." + kit + ".display_name")) {
            meta.setDisplayName(MensajesUtils.getMensajeColor(configKits.getString("Kits." + kit + ".display_name")));
        }
        if (configKits.contains(String.valueOf(path) + ".display_lore")) {
            final List<String> lore = configKits.getStringList(String.valueOf(path) + ".display_lore");
            for (int i = 0; i < lore.size(); ++i) {
                lore.set(i, MensajesUtils.getMensajeColor(lore.get(i)));
            }
            meta.setLore((List)lore);
        }
        else if (configKits.contains("Kits." + kit + ".display_lore")) {
            final List<String> lore = configKits.getStringList("Kits." + kit + ".display_lore");
            for (int i = 0; i < lore.size(); ++i) {
                lore.set(i, MensajesUtils.getMensajeColor(lore.get(i)));
            }
            meta.setLore((List)lore);
        }
        if (configKits.contains(String.valueOf(path) + ".display_item_glowing") && configKits.getString(String.valueOf(path) + ".display_item_glowing").equals("true")) {
            meta.addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 1, true);
        }
        meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS });
        if (configKits.contains(String.valueOf(path) + ".display_item_custom_model_data")) {
            final int customModelData = configKits.getInt(String.valueOf(path) + ".display_item_custom_model_data");
            meta.setCustomModelData(Integer.valueOf(customModelData));
        }
        item.setItemMeta(meta);
        if (configKits.contains(String.valueOf(path) + ".display_item_skulldata")) {
            final String[] skulldata = configKits.getString(String.valueOf(path) + ".display_item_skulldata").split(";");
            item = Utilidades.setSkull(item, skulldata[0], skulldata[1]);
        }
        return item;
    }
    
    public static String getInventoryPageName(final FileConfiguration config, final int page) {
        final String defaultPage = config.getString("Config.inventory_pages_names.1");
        for (final String key : config.getConfigurationSection("Config.inventory_pages_names").getKeys(false)) {
            if (key.equals(new StringBuilder(String.valueOf(page)).toString())) {
                return config.getString("Config.inventory_pages_names." + key);
            }
        }
        return defaultPage;
    }
}
