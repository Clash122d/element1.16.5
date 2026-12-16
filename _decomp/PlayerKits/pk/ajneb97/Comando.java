// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import java.util.Iterator;
import pk.ajneb97.managers.JugadorManager;
import org.bukkit.configuration.file.FileConfiguration;
import pk.ajneb97.managers.InventarioManager;
import net.md_5.bungee.api.ChatColor;
import pk.ajneb97.managers.InventarioEditar;
import pk.ajneb97.otros.Utilidades;
import pk.ajneb97.managers.InventarioPreview;
import pk.ajneb97.managers.KitManager;
import pk.ajneb97.otros.MensajesUtils;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class Comando implements CommandExecutor, TabCompleter
{
    private PlayerKits plugin;
    
    public Comando(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        final FileConfiguration config = this.plugin.getConfig();
        final FileConfiguration configKits = this.plugin.getKits();
        final String prefix = config.getString("Messages.prefix");
        if (!(sender instanceof Player)) {
            if (args.length > 0) {
                if (args[0].equalsIgnoreCase("reload")) {
                    this.plugin.reloadConfig();
                    this.plugin.reloadKits();
                    this.plugin.reloadPlayerDataSaveTask();
                    this.plugin.setNbtSeparationChar();
                    sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.configReload")));
                }
                else if (args[0].equalsIgnoreCase("give")) {
                    this.give(sender, args, prefix, config, configKits);
                }
                else if (args[0].equalsIgnoreCase("open")) {
                    this.open(sender, args, prefix, config, configKits);
                }
                else if (args[0].equalsIgnoreCase("reset")) {
                    this.reset(sender, args, prefix, config, configKits);
                }
            }
            return false;
        }
        final Player jugador = (Player)sender;
        if (args.length > 0) {
            if (config.getBoolean("Config.claim_kit_short_command")) {
                final String kit = this.getKit(configKits, args[0]);
                if (kit != null) {
                    if (configKits.contains("Kits." + kit + ".slot") || jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                        KitManager.claimKit(jugador, kit, this.plugin, true, false, false);
                    }
                    else {
                        jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[0])));
                    }
                    return true;
                }
            }
            if (args[0].equalsIgnoreCase("create")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                    if (args.length >= 2) {
                        final String kit = this.getKit(configKits, args[1]);
                        if (kit == null) {
                            if (KitManager.save(args[1], configKits, config, jugador)) {
                                this.plugin.saveKits();
                                jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitCreated").replace("%name%", args[1])));
                            }
                            else {
                                jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.inventoryEmpty")));
                            }
                        }
                        else {
                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitAlreadyExists").replace("%name%", kit)));
                        }
                    }
                    else {
                        jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandCreateError")));
                    }
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (args[0].equalsIgnoreCase("delete")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                    if (args.length >= 2) {
                        final String kit = this.getKit(configKits, args[1]);
                        if (kit != null) {
                            configKits.set("Kits." + kit, (Object)null);
                            this.plugin.saveKits();
                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitRemoved").replace("%name%", kit)));
                        }
                        else {
                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
                        }
                    }
                    else {
                        jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandDeleteError")));
                    }
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (args[0].equalsIgnoreCase("open")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                    this.open(sender, args, prefix, config, configKits);
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (args[0].equalsIgnoreCase("reset")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                    this.reset(sender, args, prefix, config, configKits);
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (args[0].equalsIgnoreCase("claim") && !config.getBoolean("Config.claim_kit_short_command")) {
                if (args.length >= 2) {
                    final String kit = this.getKit(configKits, args[1]);
                    if (kit != null) {
                        if (configKits.contains("Kits." + kit + ".slot") || jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                            KitManager.claimKit(jugador, kit, this.plugin, true, false, false);
                        }
                        else {
                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
                        }
                    }
                    else {
                        jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
                    }
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandClaimError")));
                }
            }
            else if (args[0].equalsIgnoreCase("preview")) {
                if (args.length >= 2) {
                    final String kit = this.getKit(configKits, args[1]);
                    if (kit != null) {
                        if (configKits.contains("Kits." + kit + ".slot") || jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                            boolean hasPermission = true;
                            if (configKits.contains("Kits." + kit + ".permission")) {
                                final String permission = configKits.getString("Kits." + kit + ".permission");
                                if (!jugador.isOp() && !jugador.hasPermission(permission)) {
                                    hasPermission = false;
                                }
                            }
                            final boolean permissionCheck = config.getBoolean("Config.preview_inventory_requires_permission");
                            if (permissionCheck && !hasPermission) {
                                jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.cantPreviewError")));
                                return true;
                            }
                            InventarioPreview.abrirInventarioPreview(this.plugin, jugador, configKits, config, kit, 1);
                        }
                        else {
                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
                        }
                    }
                    else {
                        jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
                    }
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandPreviewError")));
                }
            }
            else if (args[0].equalsIgnoreCase("list")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin") || jugador.hasPermission("playerkits.list")) {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandList")));
                    int c = 1;
                    final JugadorManager jManager = this.plugin.getJugadorManager();
                    if (configKits.contains("Kits")) {
                        for (final String key : configKits.getConfigurationSection("Kits").getKeys(false)) {
                            if (configKits.contains("Kits." + key + ".slot") || jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                                if (configKits.contains("Kits." + key + ".permission") && !jugador.hasPermission(configKits.getString("Kits." + key + ".permission"))) {
                                    jugador.sendMessage(MensajesUtils.getMensajeColor(config.getString("Messages.commandListKitNoPermissions").replace("%number%", new StringBuilder(String.valueOf(c)).toString()).replace("%kit%", key)));
                                }
                                else if (configKits.contains("Kits." + key + ".one_time") && configKits.getString("Kits." + key + ".one_time").equals("true") && jManager.isOneTime(jugador, key)) {
                                    jugador.sendMessage(MensajesUtils.getMensajeColor(config.getString("Messages.commandListKitOneTime").replace("%number%", new StringBuilder(String.valueOf(c)).toString()).replace("%kit%", key)));
                                }
                                else {
                                    boolean cooldownReady = true;
                                    if (configKits.contains("Kits." + key + ".cooldown")) {
                                        final String cooldown = Utilidades.getCooldown(key, jugador, configKits, config, jManager);
                                        if (!cooldown.equals("ready")) {
                                            cooldownReady = false;
                                            jugador.sendMessage(MensajesUtils.getMensajeColor(config.getString("Messages.commandListKitInCooldown").replace("%number%", new StringBuilder(String.valueOf(c)).toString()).replace("%kit%", key).replace("%time%", cooldown)));
                                        }
                                    }
                                    if (cooldownReady) {
                                        jugador.sendMessage(MensajesUtils.getMensajeColor(config.getString("Messages.commandListKit").replace("%number%", new StringBuilder(String.valueOf(c)).toString()).replace("%kit%", key)));
                                    }
                                }
                                ++c;
                            }
                        }
                    }
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (args[0].equalsIgnoreCase("reload")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                    this.plugin.reloadConfig();
                    this.plugin.reloadKits();
                    this.plugin.reloadPlayerDataSaveTask();
                    this.plugin.setNbtSeparationChar();
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.configReload")));
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (args[0].equalsIgnoreCase("edit")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                    if (args.length >= 2) {
                        final String kit = this.getKit(configKits, args[1]);
                        if (kit != null) {
                            InventarioEditar.crearInventario(jugador, kit, this.plugin);
                        }
                        else {
                            jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
                        }
                    }
                    else {
                        jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandEditError")));
                    }
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (args[0].equalsIgnoreCase("give")) {
                if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                    this.give(sender, args, prefix, config, configKits);
                }
                else {
                    jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
                }
            }
            else if (jugador.isOp() || jugador.hasPermission("playerkits.admin")) {
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&7[ [ &8[&4PlayerKits&8] &7] ]"));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', ""));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit &8Open the Kits GUI."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit open <player> <page> &8Opens the Kits GUI to a player."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit create <kit> &8Creates a new kit."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit delete <kit> &8Removes a created kit."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit edit <kit> &8Edits properties of a kit."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit list &8Shows all kits."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit claim <kit> &8Claims a kit."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit preview <kit> &8Previews a kit."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit give <kit> <player> &8Gives a kit to the player."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit reset <kit> <player> &8Resets a kit data from the player."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&6/kit reload &8Reloads the config."));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', ""));
                jugador.sendMessage(ChatColor.translateAlternateColorCodes('&', "&7[ [ &8[&4PlayerKits&8] &7] ]"));
            }
            else {
                jugador.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.noPermissions")));
            }
        }
        else {
            if (!Checks.checkTodo(this.plugin, (CommandSender)jugador)) {
                return true;
            }
            InventarioManager.abrirInventarioMain(config, this.plugin, jugador, 1);
        }
        return true;
    }
    
    public void open(final CommandSender sender, final String[] args, final String prefix, final FileConfiguration config, final FileConfiguration configKits) {
        if (args.length >= 2) {
            final Player player = Bukkit.getPlayer(args[1]);
            if (!Checks.checkTodo(this.plugin, sender)) {
                return;
            }
            if (player != null) {
                int pag = 1;
                if (args.length >= 3) {
                    try {
                        pag = Integer.valueOf(args[2]);
                        final int pagsTotales = InventarioManager.getPaginasTotales(configKits);
                        if (pag > pagsTotales) {
                            sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.errorPage")));
                            return;
                        }
                    }
                    catch (final NumberFormatException e) {
                        sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.errorPage")));
                        return;
                    }
                }
                InventarioManager.abrirInventarioMain(config, this.plugin, player, pag);
                sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitInventoryOpen").replace("%player%", args[1])));
            }
            else {
                sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.playerNotOnline").replace("%player%", args[1])));
            }
        }
        else {
            sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandOpenError")));
        }
    }
    
    public void give(final CommandSender sender, final String[] args, final String prefix, final FileConfiguration config, final FileConfiguration configKits) {
        if (args.length >= 3) {
            final String kit = this.getKit(configKits, args[1]);
            if (kit != null) {
                final Player player = Bukkit.getPlayer(args[2]);
                if (player != null) {
                    KitManager.claimKit(player, kit, this.plugin, true, true, false);
                    sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitGive").replace("%player%", args[2]).replace("%kit%", kit)));
                }
                else {
                    sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.playerNotOnline").replace("%player%", args[2])));
                }
            }
            else {
                sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
            }
        }
        else {
            sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandGiveError")));
        }
    }
    
    public void reset(final CommandSender sender, final String[] args, final String prefix, final FileConfiguration config, final FileConfiguration configKits) {
        if (args.length < 3) {
            sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.commandResetError")));
            return;
        }
        final String nombreJugador = args[2];
        final String kit = this.getKit(configKits, args[1]);
        if (kit == null) {
            sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitDoesNotExists").replace("%name%", args[1])));
            return;
        }
        if (this.plugin.getJugadorManager().reiniciarKit(nombreJugador, kit)) {
            sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitResetCorrect").replace("%kit%", args[1]).replace("%player%", nombreJugador)));
        }
        else {
            sender.sendMessage(MensajesUtils.getMensajeColor(String.valueOf(prefix) + config.getString("Messages.kitResetFail").replace("%kit%", args[1]).replace("%player%", nombreJugador)));
        }
    }
    
    public String getKit(final FileConfiguration kits, final String kit) {
        if (kits.contains("Kits")) {
            for (final String key : kits.getConfigurationSection("Kits").getKeys(false)) {
                if (key.toLowerCase().equals(kit.toLowerCase())) {
                    return key;
                }
            }
        }
        return null;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        final List<String> completions = new ArrayList<String>();
        final FileConfiguration config = this.plugin.getConfig();
        final FileConfiguration kits = this.plugin.getKits();
        if (args.length == 1) {
            final List<String> commands = new ArrayList<String>();
            commands.add("preview");
            if (config.getBoolean("Config.claim_kit_short_command")) {
                final String argKit = args[0];
                for (final String key : kits.getConfigurationSection("Kits").getKeys(false)) {
                    if ((kits.contains("Kits." + key + ".slot") || sender.isOp() || sender.hasPermission("playerkits.admin")) && (argKit.toLowerCase().isEmpty() || key.toLowerCase().startsWith(argKit.toLowerCase()))) {
                        completions.add(key);
                    }
                }
            }
            else {
                commands.add("claim");
            }
            for (final String c : commands) {
                if (args[0].isEmpty() || c.startsWith(args[0].toLowerCase())) {
                    completions.add(c);
                }
            }
        }
        else if ((args[0].equalsIgnoreCase("claim") || args[0].equalsIgnoreCase("preview")) && args.length == 2) {
            final String argKit2 = args[1];
            for (final String key2 : kits.getConfigurationSection("Kits").getKeys(false)) {
                if ((argKit2.toLowerCase().isEmpty() || key2.toLowerCase().startsWith(argKit2.toLowerCase())) && (kits.contains("Kits." + key2 + ".slot") || sender.isOp() || sender.hasPermission("playerkits.admin"))) {
                    completions.add(key2);
                }
            }
        }
        if ((sender.isOp() || sender.hasPermission("playerkits.admin") || sender.hasPermission("playerkits.list")) && args.length == 1) {
            final String c2 = "list";
            if (args[0].isEmpty() || c2.startsWith(args[0].toLowerCase())) {
                completions.add(c2);
            }
        }
        if (sender.isOp() || sender.hasPermission("playerkits.admin")) {
            if (args.length == 1) {
                final List<String> commands = new ArrayList<String>();
                commands.add("open");
                commands.add("create");
                commands.add("delete");
                commands.add("edit");
                commands.add("give");
                commands.add("reset");
                commands.add("reload");
                for (final String c : commands) {
                    if (args[0].isEmpty() || c.startsWith(args[0].toLowerCase())) {
                        completions.add(c);
                    }
                }
            }
            else if ((args[0].equalsIgnoreCase("delete") || args[0].equalsIgnoreCase("edit") || args[0].equalsIgnoreCase("give") || args[0].equalsIgnoreCase("reset")) && args.length == 2) {
                final String argKit2 = args[1];
                for (final String key2 : kits.getConfigurationSection("Kits").getKeys(false)) {
                    if (argKit2.toLowerCase().isEmpty() || key2.toLowerCase().startsWith(argKit2.toLowerCase())) {
                        completions.add(key2);
                    }
                }
            }
        }
        if (completions.isEmpty()) {
            return null;
        }
        return completions;
    }
}
