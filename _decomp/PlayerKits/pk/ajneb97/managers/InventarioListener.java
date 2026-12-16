// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import pk.ajneb97.InventarioJugador;
import pk.ajneb97.otros.MensajesUtils;
import org.bukkit.event.inventory.ClickType;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import pk.ajneb97.PlayerKits;
import org.bukkit.event.Listener;

public class InventarioListener implements Listener
{
    private PlayerKits plugin;
    
    public InventarioListener(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void clickInventario(final InventoryClickEvent event) {
        final Player jugador = (Player)event.getWhoClicked();
        final InventarioJugador inv = this.plugin.getInventarioJugador(jugador.getName());
        if (inv != null) {
            if (event.getCurrentItem() == null || event.getCurrentItem().getType().name().contains("AIR")) {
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
                if (tipoInventario.equals("main")) {
                    final int pagina = inv.getPagina();
                    final FileConfiguration configKits = this.plugin.getKits();
                    final FileConfiguration config = this.plugin.getConfig();
                    final int paginasTotales = InventarioManager.getPaginasTotales(configKits);
                    if (config.contains("Config.Inventory")) {
                        for (final String key : config.getConfigurationSection("Config.Inventory").getKeys(false)) {
                            final int slotNuevo = Integer.valueOf(key);
                            if (slot == slotNuevo) {
                                if (config.contains("Config.Inventory." + key + ".type")) {
                                    if (config.getString("Config.Inventory." + key + ".type").equals("previous_page")) {
                                        if (pagina > 1) {
                                            if (!config.getString("Config.kit_page_sound").equals("none")) {
                                                final String[] separados = config.getString("Config.kit_page_sound").split(";");
                                                try {
                                                    final Sound sound = Sound.valueOf(separados[0]);
                                                    jugador.playSound(jugador.getLocation(), sound, (float)Float.valueOf(separados[1]), (float)Float.valueOf(separados[2]));
                                                }
                                                catch (final Exception ex) {
                                                    Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', String.valueOf(PlayerKits.nombrePlugin) + "&7Sound Name: &c" + separados[0] + " &7is not valid. Change the name of the sound corresponding to your Minecraft version."));
                                                }
                                            }
                                            InventarioManager.abrirInventarioMain(config, this.plugin, jugador, pagina - 1);
                                            return;
                                        }
                                    }
                                    else if (config.getString("Config.Inventory." + key + ".type").equals("next_page") && paginasTotales > pagina) {
                                        if (!config.getString("Config.kit_page_sound").equals("none")) {
                                            final String[] separados = config.getString("Config.kit_page_sound").split(";");
                                            try {
                                                final Sound sound = Sound.valueOf(separados[0]);
                                                jugador.playSound(jugador.getLocation(), sound, (float)Float.valueOf(separados[1]), (float)Float.valueOf(separados[2]));
                                            }
                                            catch (final Exception ex) {
                                                Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', String.valueOf(PlayerKits.nombrePlugin) + "&7Sound Name: &c" + separados[0] + " &7is not valid. Change the name of the sound corresponding to your Minecraft version."));
                                            }
                                        }
                                        InventarioManager.abrirInventarioMain(config, this.plugin, jugador, pagina + 1);
                                        return;
                                    }
                                }
                                if (config.contains("Config.Inventory." + key + ".command")) {
                                    final String comando = config.getString("Config.Inventory." + key + ".command");
                                    final CommandSender console = (CommandSender)Bukkit.getServer().getConsoleSender();
                                    final String comandoAEnviar = comando.replaceAll("%player%", jugador.getName());
                                    Bukkit.dispatchCommand(console, comandoAEnviar);
                                    return;
                                }
                                continue;
                            }
                        }
                    }
                    if (configKits.contains("Kits")) {
                        for (final String key : configKits.getConfigurationSection("Kits").getKeys(false)) {
                            if (configKits.contains("Kits." + key + ".slot") && slot == Integer.valueOf(configKits.getString("Kits." + key + ".slot"))) {
                                int page = 1;
                                if (configKits.contains("Kits." + key + ".page")) {
                                    page = Integer.valueOf(configKits.getString("Kits." + key + ".page"));
                                }
                                if (page == pagina) {
                                    if (event.getClick().equals((Object)ClickType.RIGHT) && config.getString("Config.kit_preview").equals("true")) {
                                        boolean hasPermission = true;
                                        if (configKits.contains("Kits." + key + ".permission")) {
                                            final String permission = configKits.getString("Kits." + key + ".permission");
                                            if (!jugador.isOp() && !jugador.hasPermission(permission)) {
                                                hasPermission = false;
                                            }
                                        }
                                        final boolean permissionCheck = config.getBoolean("Config.preview_inventory_requires_permission");
                                        if (permissionCheck && !hasPermission) {
                                            final String prefix = config.getString("Messages.prefix");
                                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.cantPreviewError")));
                                            return;
                                        }
                                        InventarioPreview.abrirInventarioPreview(this.plugin, jugador, configKits, config, key, inv.getPagina());
                                    }
                                    else {
                                        KitManager.claimKit(jugador, key, this.plugin, true, false, false);
                                    }
                                    return;
                                }
                                continue;
                            }
                        }
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void alCerrar(final InventoryCloseEvent event) {
        final Player jugador = (Player)event.getPlayer();
        final InventarioJugador inv = this.plugin.getInventarioJugador(jugador.getName());
        if (inv != null && inv.getInventarioManager() != null) {
            Bukkit.getScheduler().cancelTask(inv.getInventarioManager().getTaskID());
        }
        this.plugin.removerInventarioJugador(jugador.getName());
    }
}
