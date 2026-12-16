// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.event.EventHandler;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.Inventory;
import org.bukkit.configuration.file.FileConfiguration;
import pk.ajneb97.InventarioJugador;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import pk.ajneb97.otros.Utilidades;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import pk.ajneb97.otros.MensajesUtils;
import org.bukkit.entity.Player;
import pk.ajneb97.PlayerKits;
import org.bukkit.event.Listener;

public class InventarioConfirmacionDinero implements Listener
{
    private PlayerKits plugin;
    
    public InventarioConfirmacionDinero(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    public static void crearInventario(final Player jugador, final PlayerKits plugin, final double dinero, final String kit, final int pagina) {
        final FileConfiguration config = plugin.getConfig();
        final Inventory inv = Bukkit.createInventory((InventoryHolder)null, 9, MensajesUtils.getMensajeColor(config.getString("Messages.moneyInventoryName")));
        ItemStack item = null;
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.LIME_STAINED_GLASS_PANE, 1);
        }
        else {
            item = new ItemStack(Material.valueOf("STAINED_GLASS_PANE"), 1, (short)5);
        }
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(MensajesUtils.getMensajeColor(config.getString("Messages.moneyInventoryYes")));
        item.setItemMeta(meta);
        inv.setItem(0, item);
        inv.setItem(1, item);
        inv.setItem(2, item);
        inv.setItem(3, item);
        item = null;
        if (!Utilidades.isLegacy()) {
            item = new ItemStack(Material.RED_STAINED_GLASS_PANE, 1);
        }
        else {
            item = new ItemStack(Material.valueOf("STAINED_GLASS_PANE"), 1, (short)14);
        }
        meta = item.getItemMeta();
        meta.setDisplayName(MensajesUtils.getMensajeColor(config.getString("Messages.moneyInventoryNo")));
        item.setItemMeta(meta);
        inv.setItem(5, item);
        inv.setItem(6, item);
        inv.setItem(7, item);
        inv.setItem(8, item);
        item = new ItemStack(Material.COAL_BLOCK, 1);
        meta = item.getItemMeta();
        meta.setDisplayName(MensajesUtils.getMensajeColor(config.getString("Messages.moneyInventoryConfirmationName")));
        final List<String> lore = config.getStringList("Messages.moneyInventoryConfirmationLore");
        for (int i = 0; i < lore.size(); ++i) {
            lore.set(i, MensajesUtils.getMensajeColor(lore.get(i).replace("%price%", new StringBuilder(String.valueOf(dinero)).toString())));
        }
        meta.setLore((List)lore);
        item.setItemMeta(meta);
        inv.setItem(4, item);
        jugador.openInventory(inv);
        plugin.agregarInventarioJugador(new InventarioJugador(jugador, pagina, null, "buying: " + kit));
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
            final String prefix = config.getString("Messages.prefix");
            final int slot = event.getSlot();
            event.setCancelled(true);
            if (event.getClickedInventory().equals(jugador.getOpenInventory().getTopInventory())) {
                final String tipoInventario = inv.getTipoInventario();
                if (tipoInventario.startsWith("buying")) {
                    if (slot >= 0 && slot <= 3) {
                        final FileConfiguration configKits = this.plugin.getKits();
                        final String kit = tipoInventario.replace("buying: ", "");
                        final double price = Double.valueOf(configKits.getString("Kits." + kit + ".price"));
                        final Economy econ = this.plugin.getEconomy();
                        final double balance = econ.getBalance((OfflinePlayer)jugador);
                        if (balance < price) {
                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noMoneyError").replace("%current_money%", new StringBuilder(String.valueOf(balance)).toString()).replace("%required_money%", new StringBuilder(String.valueOf(price)).toString())));
                        }
                        else {
                            KitManager.claimKit(jugador, kit, this.plugin, true, false, true);
                            final int pag = inv.getPagina();
                            if (pag != -1) {
                                InventarioManager.abrirInventarioMain(config, this.plugin, jugador, pag);
                            }
                            else {
                                jugador.closeInventory();
                            }
                        }
                    }
                    else if (slot >= 5 && slot <= 8) {
                        final int pag2 = inv.getPagina();
                        if (pag2 != -1) {
                            InventarioManager.abrirInventarioMain(config, this.plugin, jugador, pag2);
                        }
                        else {
                            jugador.closeInventory();
                        }
                    }
                }
            }
        }
    }
}
