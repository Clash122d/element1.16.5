// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.Inventory;
import pk.ajneb97.InventarioJugador;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import pk.ajneb97.otros.MensajesUtils;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import pk.ajneb97.PlayerKits;
import org.bukkit.event.Listener;

public class InventarioPreview implements Listener
{
    private PlayerKits plugin;
    
    public InventarioPreview(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    public static void abrirInventarioPreview(final PlayerKits plugin, final Player jugador, final FileConfiguration kits, final FileConfiguration config, final String kit, final int pagina) {
        final int slots = Integer.valueOf(config.getString("Config.previewInventorySize"));
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, slots, MensajesUtils.getMensajeColor(config.getString("Messages.previewInventoryName")));
        if (config.getString("Config.kit_preview_back_item").equals("true")) {
            final ItemStack item = new ItemStack(Material.ARROW);
            final ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(MensajesUtils.getMensajeColor(config.getString("Messages.backItemName")));
            item.setItemMeta(meta);
            inv.setItem((int)Integer.valueOf(config.getString("Config.preview_inventory_back_item_slot")), item);
        }
        int slot = 0;
        if (!kits.contains("Kits." + kit + ".Items")) {
            final String prefix = config.getString("Messages.prefix");
            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPreviewError")));
            return;
        }
        for (final String n : kits.getConfigurationSection("Kits." + kit + ".Items").getKeys(false)) {
            final String path = "Kits." + kit + ".Items." + n;
            final ItemStack item2 = KitManager.getItem(kits, path, config, jugador);
            try {
                if (kits.contains(String.valueOf(path) + ".preview_slot")) {
                    inv.setItem((int)Integer.valueOf(kits.getString(String.valueOf(path) + ".preview_slot")), item2);
                }
                else {
                    inv.setItem(slot, item2);
                    ++slot;
                }
            }
            catch (final ArrayIndexOutOfBoundsException e) {
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', String.valueOf(PlayerKits.nombrePlugin) + "&cThere is an error. Items for this kits are set on an invalid slot of the preview inventory. Change the &7previewInventorySize &coption in the config.yml file!"));
                return;
            }
        }
        jugador.openInventory(inv);
        plugin.agregarInventarioJugador(new InventarioJugador(jugador, pagina, null, "preview"));
    }
    
    @EventHandler
    public void clickInventario(final InventoryClickEvent event) {
        final FileConfiguration config = this.plugin.getConfig();
        final Player jugador = (Player)event.getWhoClicked();
        final InventarioJugador inv = this.plugin.getInventarioJugador(jugador.getName());
        if (inv != null) {
            if (event.getCurrentItem() == null) {
                event.setCancelled(true);
                return;
            }
            if (event.getSlotType() == null) {
                event.setCancelled(true);
                return;
            }
            final int slot = event.getSlot();
            event.setCancelled(true);
            if (event.getClickedInventory().equals(jugador.getOpenInventory().getTopInventory())) {
                final String tipoInventario = inv.getTipoInventario();
                if (tipoInventario.equals("preview")) {
                    final int slotAClickear = Integer.valueOf(config.getString("Config.preview_inventory_back_item_slot"));
                    if (slot == slotAClickear && !event.getCurrentItem().getType().name().contains("AIR")) {
                        InventarioManager.abrirInventarioMain(config, this.plugin, jugador, inv.getPagina());
                    }
                }
            }
        }
    }
}
