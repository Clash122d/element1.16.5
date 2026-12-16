// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97;

import pk.ajneb97.otros.Utilidades;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.BufferedReader;
import java.net.URL;
import java.net.HttpURLConnection;
import java.sql.Connection;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import org.bukkit.configuration.Configuration;
import java.io.InputStreamReader;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import java.util.Iterator;
import org.bukkit.plugin.PluginManager;
import pk.ajneb97.managers.InventarioConfirmacionDinero;
import pk.ajneb97.managers.InventarioEditar;
import pk.ajneb97.managers.PlayerListener;
import pk.ajneb97.managers.InventarioPreview;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import pk.ajneb97.managers.InventarioListener;
import org.bukkit.command.CommandExecutor;
import pk.ajneb97.api.ExpansionPlayerKits;
import org.bukkit.Bukkit;
import pk.ajneb97.api.PlayerKitsAPI;
import pk.ajneb97.mysql.MySQL;
import org.bukkit.ChatColor;
import pk.ajneb97.managers.PlayerDataSaveTask;
import pk.ajneb97.mysql.ConexionMySQL;
import pk.ajneb97.managers.JugadorManager;
import java.util.ArrayList;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;

public class PlayerKits extends JavaPlugin
{
    PluginDescriptionFile pdfFile;
    public String version;
    private FileConfiguration kits;
    private File kitsFile;
    private FileConfiguration players;
    private File playersFile;
    public String latestversion;
    private String rutaConfig;
    private KitEditando kitEditando;
    public static String nombrePlugin;
    public boolean primeraVez;
    RegisteredServiceProvider<Economy> rsp;
    private static Economy econ;
    public boolean primeraVezKits;
    private ArrayList<InventarioJugador> inventarioJugadores;
    private JugadorManager jugadorManager;
    private ConexionMySQL conexionDatabase;
    private PlayerDataSaveTask playerDataSaveTask;
    private String nbtSeparationChar;
    
    static {
        PlayerKits.nombrePlugin = ChatColor.translateAlternateColorCodes('&', "&8[&4PlayerKits&8] ");
        PlayerKits.econ = null;
    }
    
    public PlayerKits() {
        this.pdfFile = this.getDescription();
        this.version = this.pdfFile.getVersion();
        this.kits = null;
        this.kitsFile = null;
        this.players = null;
        this.playersFile = null;
        this.primeraVez = false;
        this.rsp = null;
        this.primeraVezKits = false;
    }
    
    public void onEnable() {
        this.inventarioJugadores = new ArrayList<InventarioJugador>();
        this.registerEvents();
        this.registerCommands();
        this.registerConfig();
        this.registerKits();
        this.registerPlayers();
        this.setupEconomy();
        if (this.primeraVez) {
            this.rellenarInventarioConfig();
        }
        if (this.primeraVezKits) {
            this.rellenarKitsConfig();
        }
        if (MySQL.isEnabled(this.getConfig())) {
            (this.conexionDatabase = new ConexionMySQL()).setupMySql(this, this.getConfig());
        }
        this.jugadorManager = new JugadorManager(this);
        final PlayerKitsAPI api = new PlayerKitsAPI(this);
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new ExpansionPlayerKits(this).register();
        }
        this.checkMessagesUpdate();
        this.reloadPlayerDataSaveTask();
        this.setNbtSeparationChar();
        Bukkit.getConsoleSender().sendMessage(String.valueOf(PlayerKits.nombrePlugin) + ChatColor.YELLOW + "Has been enabled! " + ChatColor.WHITE + "Version: " + this.version);
        Bukkit.getConsoleSender().sendMessage(String.valueOf(PlayerKits.nombrePlugin) + ChatColor.YELLOW + "Thanks for using my plugin!  " + ChatColor.WHITE + "~Ajneb97");
        this.updateChecker();
    }
    
    public void onDisable() {
        this.jugadorManager.guardarJugadores();
        if (this.kits != null) {
            this.saveKits();
        }
        Bukkit.getConsoleSender().sendMessage(String.valueOf(PlayerKits.nombrePlugin) + ChatColor.YELLOW + "Has been disabled! " + ChatColor.WHITE + "Version: " + this.version);
    }
    
    public void registerCommands() {
        this.getCommand("kit").setExecutor((CommandExecutor)new Comando(this));
    }
    
    public void registerEvents() {
        final PluginManager pm = this.getServer().getPluginManager();
        pm.registerEvents((Listener)new InventarioListener(this), (Plugin)this);
        pm.registerEvents((Listener)new InventarioPreview(this), (Plugin)this);
        pm.registerEvents((Listener)new PlayerListener(this), (Plugin)this);
        pm.registerEvents((Listener)new Actualizacion(this), (Plugin)this);
        pm.registerEvents((Listener)new InventarioEditar(this), (Plugin)this);
        pm.registerEvents((Listener)new InventarioConfirmacionDinero(this), (Plugin)this);
    }
    
    public void agregarInventarioJugador(final InventarioJugador inv) {
        this.inventarioJugadores.add(inv);
    }
    
    public InventarioJugador getInventarioJugador(final String jugador) {
        for (final InventarioJugador inv : this.inventarioJugadores) {
            if (inv.getJugador().getName().equals(jugador)) {
                return inv;
            }
        }
        return null;
    }
    
    public void removerInventarioJugador(final String jugador) {
        for (int i = 0; i < this.inventarioJugadores.size(); ++i) {
            if (this.inventarioJugadores.get(i).getJugador().getName().equals(jugador)) {
                this.inventarioJugadores.remove(i);
            }
        }
    }
    
    public void reloadPlayerDataSaveTask() {
        if (this.playerDataSaveTask != null) {
            this.playerDataSaveTask.end();
        }
        (this.playerDataSaveTask = new PlayerDataSaveTask(this)).start();
    }
    
    public void registerConfig() {
        final File config = new File(this.getDataFolder(), "config.yml");
        this.rutaConfig = config.getPath();
        if (!config.exists()) {
            this.primeraVez = true;
            this.getConfig().options().copyDefaults(true);
            this.saveConfig();
        }
    }
    
    public void registerKits() {
        this.kitsFile = new File(this.getDataFolder(), "kits.yml");
        if (!this.kitsFile.exists()) {
            this.primeraVezKits = true;
            this.getKits().options().copyDefaults(true);
            this.saveKits();
        }
    }
    
    public void saveKits() {
        try {
            this.kits.save(this.kitsFile);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public FileConfiguration getKits() {
        if (this.kits == null) {
            this.reloadKits();
        }
        return this.kits;
    }
    
    public void reloadKits() {
        if (this.kits == null) {
            this.kitsFile = new File(this.getDataFolder(), "kits.yml");
        }
        this.kits = (FileConfiguration)YamlConfiguration.loadConfiguration(this.kitsFile);
        try {
            final Reader defConfigStream = new InputStreamReader(this.getResource("kits.yml"), "UTF8");
            if (defConfigStream != null) {
                final YamlConfiguration defConfig = YamlConfiguration.loadConfiguration(defConfigStream);
                this.kits.setDefaults((Configuration)defConfig);
            }
        }
        catch (final UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
    
    public void registerPlayers() {
        this.playersFile = new File(this.getDataFolder(), "players.yml");
        if (!this.playersFile.exists()) {
            this.getPlayers().options().copyDefaults(true);
            this.savePlayers();
        }
    }
    
    public void savePlayers() {
        try {
            this.players.save(this.playersFile);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public FileConfiguration getPlayers() {
        if (this.players == null) {
            this.reloadPlayers();
        }
        return this.players;
    }
    
    public void reloadPlayers() {
        if (this.players == null) {
            this.playersFile = new File(this.getDataFolder(), "players.yml");
        }
        this.players = (FileConfiguration)YamlConfiguration.loadConfiguration(this.playersFile);
        try {
            final Reader defConfigStream = new InputStreamReader(this.getResource("players.yml"), "UTF8");
            if (defConfigStream != null) {
                final YamlConfiguration defConfig = YamlConfiguration.loadConfiguration(defConfigStream);
                this.players.setDefaults((Configuration)defConfig);
            }
        }
        catch (final UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
    
    public void setKitEditando(final KitEditando p) {
        this.kitEditando = p;
    }
    
    public void removerKitEditando() {
        this.kitEditando = null;
    }
    
    public KitEditando getKitEditando() {
        return this.kitEditando;
    }
    
    private boolean setupEconomy() {
        if (this.getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        final RegisteredServiceProvider<Economy> rsp = (RegisteredServiceProvider<Economy>)this.getServer().getServicesManager().getRegistration((Class)Economy.class);
        if (rsp == null) {
            return false;
        }
        PlayerKits.econ = (Economy)rsp.getProvider();
        return PlayerKits.econ != null;
    }
    
    public Economy getEconomy() {
        return PlayerKits.econ;
    }
    
    public Connection getConnection() {
        return this.conexionDatabase.getConnection();
    }
    
    public void updateChecker() {
        try {
            final HttpURLConnection con = (HttpURLConnection)new URL("https://api.spigotmc.org/legacy/update.php?resource=75185").openConnection();
            final int timed_out = 1250;
            con.setConnectTimeout(timed_out);
            con.setReadTimeout(timed_out);
            this.latestversion = new BufferedReader(new InputStreamReader(con.getInputStream())).readLine();
            if (this.latestversion.length() <= 7 && !this.version.equals(this.latestversion)) {
                Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "There is a new version available. " + ChatColor.YELLOW + "(" + ChatColor.GRAY + this.latestversion + ChatColor.YELLOW + ")");
                Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "You can download it at: " + ChatColor.WHITE + "https://www.spigotmc.org/resources/75185/");
            }
        }
        catch (final Exception ex) {
            Bukkit.getConsoleSender().sendMessage(String.valueOf(PlayerKits.nombrePlugin) + ChatColor.RED + "Error while checking update.");
        }
    }
    
    public JugadorManager getJugadorManager() {
        return this.jugadorManager;
    }
    
    public String getNbtSeparationChar() {
        return this.nbtSeparationChar;
    }
    
    public void setNbtSeparationChar() {
        if (this.getConfig().getBoolean("Config.nbt_alternative_data_save")) {
            this.nbtSeparationChar = "|";
        }
        else {
            this.nbtSeparationChar = ";";
        }
    }
    
    public void checkMessagesUpdate() {
        final Path archivo = Paths.get(this.rutaConfig, new String[0]);
        try {
            final String texto = new String(Files.readAllBytes(archivo));
            if (!texto.contains("nbt_alternative_data_save:")) {
                this.getConfig().set("Config.nbt_alternative_data_save", (Object)false);
                this.saveConfig();
            }
            if (!texto.contains("claim_kit_short_command:")) {
                this.getConfig().set("Config.claim_kit_short_command", (Object)false);
                this.getConfig().set("Config.inventory_pages_names.1", (Object)"&9Kits");
                this.getConfig().set("Config.inventory_pages_names.2", (Object)"&bVIP Kits");
                this.saveConfig();
            }
            if (!texto.contains("cantPreviewError:")) {
                this.getConfig().set("Messages.cantPreviewError", (Object)"&cYou can't preview this kit.");
                this.getConfig().set("Config.preview_inventory_requires_permission", (Object)false);
                this.saveConfig();
            }
            if (!texto.contains("player_data_save_time:")) {
                this.getConfig().set("Config.player_data_save_time", (Object)300);
                this.getConfig().set("Messages.noPreviewError", (Object)"&cThere is nothing to preview for this kit.");
                this.saveConfig();
            }
            if (!texto.contains("commandResetError:")) {
                this.getConfig().set("Messages.commandResetError", (Object)"&cYou need to use: &7/kit reset <player> <kit>");
                this.getConfig().set("Messages.kitResetCorrect", (Object)"&aKit &7%kit% &areset for &7%player%&a!");
                this.getConfig().set("Messages.kitResetFail", (Object)"&cNot possible to reset kit &7%kit% &cfor &7%player%&c!");
                this.saveConfig();
            }
            if (!texto.contains("mysql_database:")) {
                this.getConfig().set("Config.mysql_database.enabled", (Object)false);
                this.getConfig().set("Config.mysql_database.host", (Object)"localhost");
                this.getConfig().set("Config.mysql_database.port", (Object)3306);
                this.getConfig().set("Config.mysql_database.username", (Object)"root");
                this.getConfig().set("Config.mysql_database.password", (Object)"root");
                this.getConfig().set("Config.mysql_database.database", (Object)"database");
                this.getConfig().set("Config.update_notify", (Object)true);
                this.saveConfig();
            }
            if (!texto.contains("preview_inventory_back_item_slot:")) {
                this.getConfig().set("Config.preview_inventory_back_item_slot", (Object)45);
                this.getConfig().set("Config.previewInventorySize", (Object)54);
                this.saveConfig();
            }
            if (!texto.contains("cooldownPlaceholderReady:")) {
                this.getConfig().set("Messages.cooldownPlaceholderReady", (Object)"&a&lReady!");
                this.saveConfig();
            }
            if (!texto.contains("drop_items_if_full_inventory:")) {
                this.getConfig().set("Config.drop_items_if_full_inventory", (Object)false);
                this.getConfig().set("Config.commands_before_items", (Object)false);
                this.saveConfig();
            }
            if (!texto.contains("errorPage:")) {
                this.getConfig().set("Messages.errorPage", (Object)"&cWrite a valid page.");
                this.saveConfig();
            }
            if (!texto.contains("close_inventory_on_claim")) {
                this.getConfig().set("Config.close_inventory_on_claim", (Object)false);
                this.getConfig().set("Config.hide_kits_with_permissions", (Object)false);
                this.saveConfig();
            }
            if (!texto.contains("kit_page_sound")) {
                this.getConfig().set("Config.kit_page_sound", (Object)"BLOCK_LAVA_POP;10;1");
                this.saveConfig();
            }
            if (!texto.contains("kit_error_sound:")) {
                this.getConfig().set("Config.kit_error_sound", (Object)"BLOCK_NOTE_BLOCK_PLING;10;0.1");
                this.getConfig().set("Config.kit_claim_sound", (Object)"ENTITY_PLAYER_LEVELUP;10;1.5");
                this.saveConfig();
            }
            if (!texto.contains("kit_preview_back_item:")) {
                this.getConfig().set("Config.kit_preview_back_item", (Object)true);
                this.getConfig().set("Messages.commandPreviewError", (Object)"&cYou need to use: &7/kit preview <kit>");
                this.saveConfig();
            }
            if (!texto.contains("commandEditError:")) {
                this.getConfig().set("Messages.commandEditError", (Object)"&cYou need to use: &7/kit edit <kit>");
                this.saveConfig();
            }
            if (!texto.contains("playerNotOnline:")) {
                this.getConfig().set("Messages.playerNotOnline", (Object)"&cPlayer &7%player% &cis not online.");
                this.getConfig().set("Messages.commandGiveError", (Object)"&cYou need to use: &7/kit give <kit> <player>");
                this.getConfig().set("Messages.kitGive", (Object)"&aKit &7%kit% &agiven to &e%player%&a!");
                this.saveConfig();
            }
            if (!texto.contains("previewInventoryName:")) {
                this.getConfig().set("Messages.previewInventoryName", (Object)"&9Kit Preview");
                this.getConfig().set("Messages.backItemName", (Object)"&7Back");
                this.getConfig().set("Config.kit_preview", (Object)true);
                this.saveConfig();
            }
            if (!texto.contains("oneTimeError:")) {
                this.getConfig().set("Messages.oneTimeError", (Object)"&cYou can't claim this kit again.");
                final List<String> lista = new ArrayList<String>();
                lista.add("&cYou can't claim this kit again.");
                this.getConfig().set("Messages.kitOneTimeLore", (Object)lista);
                this.saveConfig();
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void rellenarInventarioConfig() {
        final FileConfiguration config = this.getConfig();
        if (!Utilidades.isLegacy()) {
            config.set("Config.Inventory.0.id", (Object)"BLACK_STAINED_GLASS_PANE");
            config.set("Config.Inventory.8.id", (Object)"BLACK_STAINED_GLASS_PANE");
            config.set("Config.Inventory.36.id", (Object)"BLACK_STAINED_GLASS_PANE");
            config.set("Config.Inventory.44.id", (Object)"BLACK_STAINED_GLASS_PANE");
            config.set("Config.Inventory.18.id", (Object)"PLAYER_HEAD");
            config.set("Config.Inventory.26.id", (Object)"PLAYER_HEAD");
        }
        else {
            config.set("Config.Inventory.0.id", (Object)"STAINED_GLASS_PANE:15");
            config.set("Config.Inventory.8.id", (Object)"STAINED_GLASS_PANE:15");
            config.set("Config.Inventory.36.id", (Object)"STAINED_GLASS_PANE:15");
            config.set("Config.Inventory.44.id", (Object)"STAINED_GLASS_PANE:15");
            config.set("Config.Inventory.18.id", (Object)"SKULL_ITEM:3");
            config.set("Config.Inventory.26.id", (Object)"SKULL_ITEM:3");
        }
        config.set("Config.Inventory.0.name", (Object)" ");
        config.set("Config.Inventory.8.name", (Object)" ");
        config.set("Config.Inventory.36.name", (Object)" ");
        config.set("Config.Inventory.44.name", (Object)" ");
        config.set("Config.Inventory.18.name", (Object)"&6Previous Page");
        config.set("Config.Inventory.18.skulldata", (Object)"2391d533-ab09-434d-9980-adafde4057a3;eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmQ2OWUwNmU1ZGFkZmQ4NGU1ZjNkMWMyMTA2M2YyNTUzYjJmYTk0NWVlMWQ0ZDcxNTJmZGM1NDI1YmMxMmE5In19fQ==");
        config.set("Config.Inventory.18.type", (Object)"previous_page");
        config.set("Config.Inventory.26.name", (Object)"&6Next Page");
        config.set("Config.Inventory.26.skulldata", (Object)"d513d666-0992-42c7-9aa6-e518a83e0b38;eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTliZjMyOTJlMTI2YTEwNWI1NGViYTcxM2FhMWIxNTJkNTQxYTFkODkzODgyOWM1NjM2NGQxNzhlZDIyYmYifX19");
        config.set("Config.Inventory.26.type", (Object)"next_page");
        this.saveConfig();
    }
    
    public void rellenarKitsConfig() {
        final FileConfiguration kits = this.getKits();
        kits.set("Kits.iron.Items.1.id", (Object)"IRON_AXE");
        kits.set("Kits.iron.Items.1.amount", (Object)1);
        kits.set("Kits.iron.Items.2.id", (Object)"IRON_PICKAXE");
        kits.set("Kits.iron.Items.2.amount", (Object)1);
        kits.set("Kits.iron.Items.3.id", (Object)"IRON_SWORD");
        kits.set("Kits.iron.Items.3.amount", (Object)1);
        kits.set("Kits.iron.slot", (Object)10);
        kits.set("Kits.iron.display_item", (Object)"IRON_AXE");
        kits.set("Kits.iron.display_name", (Object)"&6&lIron &aKit");
        List<String> lore = new ArrayList<String>();
        lore.add("&eThis kit includes:");
        lore.add("&8- &7x1 Iron Axe");
        lore.add("&8- &7x1 Iron Pickaxe");
        lore.add("&8- &7x1 Iron Sword");
        lore.add("");
        lore.add("&7Cooldown: &c3 hours");
        lore.add("");
        lore.add("&aLeft Click to claim!");
        lore.add("&bRight Click to preview!");
        kits.set("Kits.iron.display_lore", (Object)lore);
        kits.set("Kits.iron.cooldown", (Object)10800);
        kits.set("Kits.diamond.Items.1.id", (Object)"DIAMOND_AXE");
        kits.set("Kits.diamond.Items.1.amount", (Object)1);
        kits.set("Kits.diamond.Items.2.id", (Object)"DIAMOND_PICKAXE");
        kits.set("Kits.diamond.Items.2.amount", (Object)1);
        kits.set("Kits.diamond.Items.3.id", (Object)"DIAMOND_SWORD");
        kits.set("Kits.diamond.Items.3.name", (Object)"&4Super Sword");
        lore = new ArrayList<String>();
        lore.add("&7Best sword on the server.");
        lore.add("");
        lore.add("&7Owner: &6%player%");
        kits.set("Kits.diamond.Items.3.lore", (Object)lore);
        lore = new ArrayList<String>();
        lore.add("DAMAGE_ALL;5");
        kits.set("Kits.diamond.Items.3.enchants", (Object)lore);
        kits.set("Kits.diamond.Items.3.amount", (Object)1);
        lore = new ArrayList<String>();
        lore.add("bc &6%player% &ejust claimed a &aDIAMOND KIT&e!");
        kits.set("Kits.diamond.Commands", (Object)lore);
        kits.set("Kits.diamond.slot", (Object)11);
        kits.set("Kits.diamond.display_item", (Object)"DIAMOND_SWORD");
        kits.set("Kits.diamond.display_name", (Object)"&6&lDiamond &aKit");
        lore = new ArrayList<String>();
        lore.add("&eThis kit includes:");
        lore.add("&8- &7x1 Diamond Axe");
        lore.add("&8- &7x1 Diamond Pickaxe");
        lore.add("&8- &7x1 Diamond Sword");
        lore.add("");
        lore.add("&7Cooldown: &c12 hours");
        lore.add("&7Price: &a$5000");
        lore.add("");
        lore.add("&aLeft Click to buy!");
        lore.add("&bRight Click to preview!");
        kits.set("Kits.diamond.display_lore", (Object)lore);
        kits.set("Kits.diamond.display_item_glowing", (Object)true);
        kits.set("Kits.diamond.cooldown", (Object)43200);
        kits.set("Kits.diamond.price", (Object)5000);
        kits.set("Kits.diamond.permission", (Object)"playerkits.kit.diamond");
        kits.set("Kits.diamond.noPermissionsItem.display_item", (Object)"BARRIER");
        kits.set("Kits.diamond.noPermissionsItem.display_name", (Object)"&6&lDiamond &aKit");
        lore = new ArrayList<String>();
        lore.add("&cYou don't have permissions to claim");
        lore.add("&cthis kit.");
        lore.add("");
        lore.add("&7You need: &bVIP&6+ &7rank.");
        kits.set("Kits.diamond.noPermissionsItem.display_lore", (Object)lore);
        this.saveKits();
    }
}
