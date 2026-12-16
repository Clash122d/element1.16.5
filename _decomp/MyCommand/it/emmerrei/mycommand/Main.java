// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand;

import it.emmerrei.mycommand.execute.DispatchCommands;
import it.emmerrei.mycommand.execute.types.Tasks;
import it.emmerrei.mycommand.execute.CheckWarmUps;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicePriority;
import it.emmerrei.mycommand.utilities.MyCommandEconomy;
import java.util.Iterator;
import it.emmerrei.mycommand.utilities.ImageOnMaps;
import it.emmerrei.mycommand.utilities.CustomRegion;
import it.emmerrei.mycommand.utilities.Scheduler;
import it.emmerrei.updater.SendUpdaterMessage;
import org.bukkit.plugin.PluginManager;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import it.emmerrei.mycommand.listener.PlaceHolderAPI;
import it.emmerrei.mycommand.listener.CommandSuggestionListener;
import it.emmerrei.mycommand.listener.ItemFrameListener;
import it.emmerrei.mycommand.listener.HologramsListener;
import it.emmerrei.mycommand.listener.InventoryListener;
import org.bukkit.plugin.messaging.PluginMessageListener;
import it.emmerrei.mycommand.listener.PluginMessageEvent;
import it.emmerrei.mycommand.listener.ChatListener;
import it.emmerrei.mycommand.listener.NPCsListener;
import it.emmerrei.mycommand.listener.extra.ExtraListener;
import it.emmerrei.mycommand.listener.MoveEvent;
import it.emmerrei.mycommand.listener.VehicleListener;
import it.emmerrei.mycommand.listener.SignListener;
import it.emmerrei.mycommand.listener.ItemsListener;
import it.emmerrei.mycommand.listener.ItemsListener_Deprecated;
import it.emmerrei.mycommand.listener.BlockListener;
import it.emmerrei.mycommand.listener.ConsoleListener;
import org.bukkit.event.Listener;
import it.emmerrei.mycommand.listener.PreprocessEvent;
import it.emmerrei.bstats.Metrics;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.execute.types.WarmupsAndCooldowns;
import it.emmerrei.mycommand.execute.CheckCooldown;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.sql.SQLClass;
import it.emmerrei.mycommand.utilities.HolographicFeatures;
import it.emmerrei.mycommand.npcs.NPCsSpawn;
import java.util.ArrayList;
import it.emmerrei.mycommand.signmenu.SignMenuFactory;
import it.emmerrei.updater.Updater;
import org.bukkit.Material;
import java.util.List;
import net.milkbowl.vault.chat.Chat;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.permission.Permission;
import net.milkbowl.vault.Vault;
import java.util.HashMap;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.commands.completions.GenericCommandsCompletions;
import it.emmerrei.mycommand.commands.completions.CustomCommandsCompletions;
import it.emmerrei.mycommand.commands.CmdNPCs;
import it.emmerrei.mycommand.commands.mycmd.CmdMycmd;
import it.emmerrei.mycommand.commands.CmdReload;
import it.emmerrei.mycommand.commands.CmdPlayerData;
import it.emmerrei.mycommand.commands.CmdScheduler;
import it.emmerrei.mycommand.commands.CmdVariables;
import it.emmerrei.mycommand.commands.CmdSignSet;
import it.emmerrei.mycommand.commands.CmdRunAs;
import it.emmerrei.mycommand.commands.CmdBlockSet;
import it.emmerrei.mycommand.commands.CmdItemSet;
import it.emmerrei.mycommand.commands.CmdEdit;
import it.emmerrei.mycommand.commands.CmdOthers;
import it.emmerrei.mycommand.commands.CmdCustomCommands;
import org.bukkit.command.ConsoleCommandSender;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin
{
    Logger log;
    public static Main instance;
    public static String PLUGIN_VERSION;
    public ConsoleCommandSender ConsoleSender;
    public CmdCustomCommands CmdCustomExecutor;
    private CmdOthers cmdothersExecutor;
    private CmdEdit cmdeditExecutor;
    private CmdItemSet cmditemsetExecutor;
    private CmdBlockSet cmdblocksetExecutor;
    private CmdRunAs cmdrunasExecutor;
    private CmdSignSet cmdsignsetExecutor;
    private CmdVariables cmdvariablesExecutor;
    private CmdScheduler cmdschedulerExecutor;
    private CmdPlayerData cmdplayerdataExecutor;
    private CmdReload cmdreloadExecutor;
    private CmdMycmd cmdmycmdExecutor;
    private CmdNPCs cmdnpcsExecutor;
    public CustomCommandsCompletions CustomTabCompleter;
    private GenericCommandsCompletions GenericTabCompleter;
    public FileConfiguration config;
    public File configFile;
    public HashMap<String, FileConfiguration> commands_Configuration;
    public HashMap<String, File> commands_File;
    public File defaultCommandsFile;
    public FileConfiguration blockdatabase;
    public File blockFile;
    public FileConfiguration othersdb;
    public File othersFile;
    public FileConfiguration scheduler;
    public File schedulerFile;
    public FileConfiguration playerdata;
    public File playerdataFile;
    public FileConfiguration itemsetconfig;
    public File itemsetconfigFile;
    public FileConfiguration languageconfig;
    public File languageconfigFile;
    public FileConfiguration playereventconfig;
    public File playereventconfigFile;
    public FileConfiguration SignsDBConfig;
    public File SignsDBConfigFile;
    public FileConfiguration npcsdatabase;
    public File npcsdatabaseFile;
    public FileConfiguration pending_cooldowns_FC;
    public File pending_cooldowns_File;
    public FileConfiguration hologram_database;
    public File hologram_databaseFile;
    public FileConfiguration antitab_database;
    public File antitab_databaseFile;
    public static Boolean USE_VAULT;
    public static Boolean USE_PLACE_HOLDER_API;
    public static Boolean USE_MYCOMMAND_AS_ECONOMY_PLUGIN;
    public static Boolean USE_PROTOCOL_LIB;
    private static Vault vault;
    public static Permission permission;
    public Economy economy;
    public static Chat chat;
    public static Integer MAX_ARGUMENTS;
    public static Boolean AUTO_REGISTER;
    public static String DEFAULT_COMMAND_DESCRIPTION;
    public static Boolean CHAT_LISTENER;
    public static Boolean CUSTOM_COMMANDS_GAME;
    public static Boolean CUSTOM_COMMANDS_CONSOLE;
    public static Boolean BLOCK_LISTENER;
    public static Boolean ITEM_LISTENER;
    public static Boolean SIGN_LISTENER;
    public static Boolean VEHICLE_LISTENER;
    public static Boolean MOVE_LISTENER;
    public static Boolean EXTRA_LISTENER;
    public static Boolean NPCS_LISTENER;
    public static Boolean PLUGIN_MESSAGE_LISTENER;
    public static Boolean HOLOGRAM_LISTENER;
    public static Boolean INVENTORY_LISTENER;
    public static Boolean ITEMFRAME_LISTENER;
    public static Boolean COMMANDSUGGESTION_LISTENER;
    public static Boolean HOOK_INTO_PLACEHOLDER_API;
    public static Boolean HOOK_INTO_PROTOCOLLIB;
    public static Boolean USE_UUID_FOR_PLAYERDATA;
    public static Boolean USE_GLOBAL_REGEX_FILTER;
    public static Boolean DISABLE_PERMISSIONS;
    public static Boolean USE_NAME_INSTEAD_OF_ID_IN_THE_PERMISSION_NAME;
    public static Boolean DEBUG_GAME;
    public static Boolean DEBUG_CONSOLE;
    public static Boolean DEBUG_USE_THE_UPDATER;
    public static Boolean DEBUG_USE_AT_SELECTORS_PLACEHOLDERS;
    public static Boolean SAVE_PENDING_COOLDOWNS;
    public static String SIGN_HEADER;
    public static Boolean ITEMSET_ENABLED;
    public static HashMap<String, String> COMMANDS_NAME;
    public List<Material> InteractItemsRightClick;
    public List<Material> InteractItemsLeftClick;
    public List<Material> InteractItemsPhysical;
    public String MYCMD_HEAD_TITLE;
    public String PlStatus;
    public static String version;
    public static boolean FIX_FOR_VERY_OLDS_VERSION;
    public static boolean FIX_FOR_OLD_VERSION_ITEMNAMES;
    public static boolean FIX_FOR_OLD_VERSION_AT_SELECTORS;
    public static boolean FIX_113;
    public static boolean FIX_USE_OLD_SCOREBOARD;
    public static boolean BOOK_COMMAND_TYPE_SUPPORTED;
    public static boolean BOSSBAR_SUPPORTED_ON_THIS_VERSION;
    public static boolean SUPPORTS_HEX_COLORS;
    public static boolean SUPPORTS_ANTITAB;
    public static boolean IS_AFTER_1_13;
    public static int COMMANDS_FILE_LOADED;
    public static boolean RUNNING_ON_SPIGOT;
    public static String REGEX_SAFE_PATTERN;
    public static String THIS_SERVER_BUNGEE_NAME;
    public static boolean RUN_COMMANDS_EXECUTING_MODE;
    public Updater updater;
    public SignMenuFactory signMenuFactory;
    
    static {
        Main.PLUGIN_VERSION = "5.7.4";
        Main.USE_VAULT = false;
        Main.USE_PLACE_HOLDER_API = false;
        Main.USE_MYCOMMAND_AS_ECONOMY_PLUGIN = false;
        Main.USE_PROTOCOL_LIB = false;
        Main.vault = null;
        Main.permission = null;
        Main.chat = null;
        Main.MAX_ARGUMENTS = 9;
        Main.AUTO_REGISTER = false;
        Main.DEFAULT_COMMAND_DESCRIPTION = "Registered MyCommand Command";
        Main.CHAT_LISTENER = false;
        Main.CUSTOM_COMMANDS_GAME = true;
        Main.CUSTOM_COMMANDS_CONSOLE = true;
        Main.BLOCK_LISTENER = true;
        Main.ITEM_LISTENER = true;
        Main.SIGN_LISTENER = true;
        Main.VEHICLE_LISTENER = false;
        Main.MOVE_LISTENER = false;
        Main.EXTRA_LISTENER = false;
        Main.NPCS_LISTENER = false;
        Main.PLUGIN_MESSAGE_LISTENER = false;
        Main.HOLOGRAM_LISTENER = false;
        Main.INVENTORY_LISTENER = true;
        Main.ITEMFRAME_LISTENER = false;
        Main.COMMANDSUGGESTION_LISTENER = false;
        Main.HOOK_INTO_PLACEHOLDER_API = true;
        Main.HOOK_INTO_PROTOCOLLIB = true;
        Main.USE_UUID_FOR_PLAYERDATA = true;
        Main.USE_GLOBAL_REGEX_FILTER = true;
        Main.DISABLE_PERMISSIONS = false;
        Main.USE_NAME_INSTEAD_OF_ID_IN_THE_PERMISSION_NAME = true;
        Main.DEBUG_GAME = false;
        Main.DEBUG_CONSOLE = false;
        Main.DEBUG_USE_THE_UPDATER = true;
        Main.DEBUG_USE_AT_SELECTORS_PLACEHOLDERS = false;
        Main.SAVE_PENDING_COOLDOWNS = true;
        Main.SIGN_HEADER = "[MYCMD]";
        Main.ITEMSET_ENABLED = false;
        Main.COMMANDS_NAME = new HashMap<String, String>();
        Main.version = "";
        Main.FIX_FOR_VERY_OLDS_VERSION = false;
        Main.FIX_FOR_OLD_VERSION_ITEMNAMES = false;
        Main.FIX_FOR_OLD_VERSION_AT_SELECTORS = false;
        Main.FIX_113 = false;
        Main.FIX_USE_OLD_SCOREBOARD = false;
        Main.BOOK_COMMAND_TYPE_SUPPORTED = true;
        Main.BOSSBAR_SUPPORTED_ON_THIS_VERSION = true;
        Main.SUPPORTS_HEX_COLORS = true;
        Main.SUPPORTS_ANTITAB = true;
        Main.IS_AFTER_1_13 = true;
        Main.COMMANDS_FILE_LOADED = 0;
        Main.RUNNING_ON_SPIGOT = true;
        Main.REGEX_SAFE_PATTERN = "^[-a-zA-Z0-9._ ]+";
        Main.THIS_SERVER_BUNGEE_NAME = "lobby";
        Main.RUN_COMMANDS_EXECUTING_MODE = true;
    }
    
    public Main() {
        this.log = Logger.getLogger("Minecraft");
        this.config = null;
        this.commands_Configuration = new HashMap<String, FileConfiguration>();
        this.commands_File = new HashMap<String, File>();
        this.defaultCommandsFile = null;
        this.blockdatabase = null;
        this.blockFile = null;
        this.othersdb = null;
        this.othersFile = null;
        this.scheduler = null;
        this.schedulerFile = null;
        this.playerdata = null;
        this.playerdataFile = null;
        this.itemsetconfig = null;
        this.itemsetconfigFile = null;
        this.languageconfig = null;
        this.languageconfigFile = null;
        this.playereventconfig = null;
        this.playereventconfigFile = null;
        this.SignsDBConfig = null;
        this.SignsDBConfigFile = null;
        this.npcsdatabase = null;
        this.npcsdatabaseFile = null;
        this.pending_cooldowns_FC = null;
        this.pending_cooldowns_File = null;
        this.hologram_database = null;
        this.hologram_databaseFile = null;
        this.antitab_database = null;
        this.antitab_databaseFile = null;
        this.economy = null;
        this.InteractItemsRightClick = new ArrayList<Material>();
        this.InteractItemsLeftClick = new ArrayList<Material>();
        this.InteractItemsPhysical = new ArrayList<Material>();
        this.MYCMD_HEAD_TITLE = "> §a§lM§2§ly§6§lC§e§lo§d§lm§5§lm§4§la§c§ln§6§ld §3§lby §c§le§6§lmm§c§le§5§lrr§c§le§4§li                         §2§lv§a§o" + Main.PLUGIN_VERSION;
        this.PlStatus = "";
    }
    
    public void onDisable() {
        this.log.info("*-=-=-=-=-=-=-=-=-* MyCommand v." + this.getDescription().getVersion() + "*-=-=-=-=-=-=-=-=-=-*");
        if (Main.NPCS_LISTENER) {
            NPCsSpawn.onDisable();
        }
        try {
            HolographicFeatures.onDisable();
        }
        catch (final Exception holo_error) {
            this.log.info("| Holograms : Error occurred while removing holograms...");
        }
        if (SQLClass.SQL_USE) {
            SQLClass.SQL_DSC = true;
            SQLClass.SQLdisconnect();
        }
        try {
            this.getServer().getScheduler().cancelTasks((Plugin)this);
            this.log.info("| Tasks : Stopped all tasks.");
        }
        catch (final Exception e) {
            this.log.info("| Tasks : Error occurred while stopping the tasks...");
            e.printStackTrace();
        }
        if (Main.SAVE_PENDING_COOLDOWNS) {
            CheckCooldown.saveOnDisable();
            WarmupsAndCooldowns.saveOnDisable();
        }
        this.log.info("*-=-=-=-=-=-=-=-=-=-*    Bye!   *-=-=-=-=-=-=-=-=-=-=-*");
    }
    
    public void onEnable() {
        Main.instance = this;
        this.log.info("*-=-=-=-=-=-=-=-=-* MyCommand v." + this.getDescription().getVersion() + "*-=-=-=-=-=-=-=-=-=-*");
        try {
            try {
                Main.version = Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
                if (Main.version.equals("v1_8_R1") || Main.version.equals("v1_8_R2") || Main.version.equals("v1_8_R3") || Main.version.equals("v1_7_R1") || Main.version.equals("v1_7_R2") || Main.version.equals("v1_7_R3") || Main.version.equals("v1_7_R4")) {
                    this.log.info("| You're using a not fully supported server version. (" + Main.version + ")");
                    Main.FIX_FOR_VERY_OLDS_VERSION = true;
                    Main.FIX_FOR_OLD_VERSION_ITEMNAMES = true;
                    Main.FIX_FOR_OLD_VERSION_AT_SELECTORS = true;
                    Main.FIX_USE_OLD_SCOREBOARD = true;
                    Main.BOOK_COMMAND_TYPE_SUPPORTED = false;
                    Main.BOSSBAR_SUPPORTED_ON_THIS_VERSION = false;
                    Main.FIX_113 = true;
                    Main.SUPPORTS_HEX_COLORS = false;
                    Main.SUPPORTS_ANTITAB = false;
                    Main.IS_AFTER_1_13 = false;
                }
                if (Main.version.equals("v1_12_R1") || Main.version.equals("v1_12_R2") || Main.version.equals("v1_11_R1") || Main.version.equals("v1_11_R2") || Main.version.equals("v1_10_R1") || Main.version.equals("v1_10_R2") || Main.version.equals("v1_9_R1") || Main.version.equals("v1_9_R2") || Main.version.equals("v1_9_R3")) {
                    this.log.info("| You're using a not fully supported server version. (" + Main.version + ")");
                    Main.FIX_FOR_OLD_VERSION_ITEMNAMES = true;
                    Main.FIX_FOR_OLD_VERSION_AT_SELECTORS = true;
                    Main.FIX_USE_OLD_SCOREBOARD = true;
                    Main.BOOK_COMMAND_TYPE_SUPPORTED = false;
                    Main.FIX_113 = true;
                    Main.SUPPORTS_HEX_COLORS = false;
                    Main.SUPPORTS_ANTITAB = false;
                    Main.IS_AFTER_1_13 = false;
                }
                if (Main.version.equals("v1_13_R1") || Main.version.equals("v1_13_R2")) {
                    Main.BOOK_COMMAND_TYPE_SUPPORTED = false;
                    Main.FIX_113 = true;
                    Main.SUPPORTS_HEX_COLORS = false;
                }
                if (Main.version.equals("v1_14_R1") || Main.version.equals("v1_14_R2") || Main.version.equals("v1_15_R1") || Main.version.equals("v1_15_R2")) {
                    Main.SUPPORTS_HEX_COLORS = false;
                }
                if (Main.version.equals("v1_15_R1") || Main.version.equals("v1_16_R1") || Main.version.equals("v1_16_R2") || Main.version.equals("v1_16_R3") || Main.version.equals("v1_17_R1") || Main.version.equals("v1_17_1_R1")) {
                    Main.IS_AFTER_1_13 = true;
                }
            }
            catch (final ArrayIndexOutOfBoundsException ex) {}
            this.SetupVault();
            if (Main.USE_MYCOMMAND_AS_ECONOMY_PLUGIN) {
                this.hookMyCommandAsEconomy();
            }
            InitializeConfigFiles.checkConfig(this);
            if (!InitializeConfigFiles.SetupConfig()) {
                this.log.info("| Config : Outdated or Broken.");
                this.onDisable();
                return;
            }
            this.log.info("| Config : Ready.");
            if (Main.HOOK_INTO_PROTOCOLLIB) {
                this.SetupProtocolLib();
            }
            this.LoadAllowedItemsForBlockset();
            CmdEdit.InitializeEditArrays();
        }
        catch (final Exception e) {
            e.printStackTrace();
            this.onDisable();
            return;
        }
        try {
            final Metrics metrics = new Metrics((Plugin)this);
        }
        catch (final Exception e2) {
            this.log.info("| Metrics : bStats failed");
        }
        this.ConsoleSender = this.getServer().getConsoleSender();
        final PluginManager pm = this.getServer().getPluginManager();
        if (Main.CUSTOM_COMMANDS_GAME) {
            final PreprocessEvent preListener = new PreprocessEvent(this);
            pm.registerEvents((Listener)preListener, (Plugin)this);
        }
        if (Main.CUSTOM_COMMANDS_CONSOLE) {
            final ConsoleListener consoleListener = new ConsoleListener(this);
            pm.registerEvents((Listener)consoleListener, (Plugin)this);
        }
        if (Main.BLOCK_LISTENER) {
            final BlockListener BListener = new BlockListener(this);
            pm.registerEvents((Listener)BListener, (Plugin)this);
        }
        if (Main.ITEM_LISTENER) {
            if (Main.FIX_FOR_VERY_OLDS_VERSION) {
                final ItemsListener_Deprecated IListener = new ItemsListener_Deprecated(this);
                pm.registerEvents((Listener)IListener, (Plugin)this);
            }
            else {
                final ItemsListener IListener2 = new ItemsListener(this);
                pm.registerEvents((Listener)IListener2, (Plugin)this);
            }
        }
        if (Main.SIGN_LISTENER) {
            final SignListener SListener = new SignListener(this);
            pm.registerEvents((Listener)SListener, (Plugin)this);
        }
        if (Main.VEHICLE_LISTENER) {
            final VehicleListener vListener = new VehicleListener(this);
            pm.registerEvents((Listener)vListener, (Plugin)this);
        }
        if (Main.MOVE_LISTENER) {
            final MoveEvent moveListener = new MoveEvent(this);
            pm.registerEvents((Listener)moveListener, (Plugin)this);
        }
        if (Main.EXTRA_LISTENER) {
            ExtraListener.RegisterEvents();
        }
        if (Main.NPCS_LISTENER) {
            final NPCsListener npcsListener = new NPCsListener(this);
            pm.registerEvents((Listener)npcsListener, (Plugin)this);
        }
        if (Main.CHAT_LISTENER) {
            final ChatListener chatListener = new ChatListener(this);
            pm.registerEvents((Listener)chatListener, (Plugin)this);
        }
        if (Main.PLUGIN_MESSAGE_LISTENER) {
            this.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)this, "BungeeCord");
            PluginMessageEvent.access();
            this.getServer().getMessenger().registerIncomingPluginChannel((Plugin)this, "BungeeCord", (PluginMessageListener)PluginMessageEvent.instance);
        }
        if (Main.INVENTORY_LISTENER) {
            final InventoryListener InvListener = new InventoryListener(this);
            pm.registerEvents((Listener)InvListener, (Plugin)this);
        }
        if (Main.HOLOGRAM_LISTENER) {
            final HologramsListener HoloListener = new HologramsListener(this);
            pm.registerEvents((Listener)HoloListener, (Plugin)this);
        }
        if (Main.ITEMFRAME_LISTENER) {
            final ItemFrameListener IFListener = new ItemFrameListener(this);
            pm.registerEvents((Listener)IFListener, (Plugin)this);
        }
        if (Main.COMMANDSUGGESTION_LISTENER) {
            if (Main.SUPPORTS_ANTITAB) {
                final CommandSuggestionListener PLListener = new CommandSuggestionListener(this);
                pm.registerEvents((Listener)PLListener, (Plugin)this);
                CommandSuggestionListener.TabFilterPrepare();
            }
            else {
                this.log.info("| The TabSuggestion Blocker isn't supported on this server version. 1.13+");
            }
        }
        if (Main.HOOK_INTO_PLACEHOLDER_API) {
            if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                try {
                    new PlaceHolderAPI().register();
                    Main.USE_PLACE_HOLDER_API = true;
                    this.log.info("| Placeholder_API : Hooked, Ok.");
                }
                catch (final NoClassDefFoundError e3) {
                    this.log.info("| Placeholder_API : An error occurred. Outdated Plugin?");
                    Main.USE_PLACE_HOLDER_API = false;
                }
            }
            else {
                this.log.info("| PlaceholderAPI: Not Found");
            }
        }
        this.GenericTabCompleter = new GenericCommandsCompletions(this);
        this.CustomTabCompleter = new CustomCommandsCompletions(this);
        this.cmdothersExecutor = new CmdOthers(this);
        this.cmdeditExecutor = new CmdEdit(this);
        this.cmditemsetExecutor = new CmdItemSet(this);
        this.cmdblocksetExecutor = new CmdBlockSet(this);
        this.cmdrunasExecutor = new CmdRunAs(this);
        this.cmdsignsetExecutor = new CmdSignSet(this);
        this.cmdvariablesExecutor = new CmdVariables(this);
        this.cmdschedulerExecutor = new CmdScheduler(this);
        this.cmdplayerdataExecutor = new CmdPlayerData(this);
        this.cmdreloadExecutor = new CmdReload(this);
        this.cmdmycmdExecutor = new CmdMycmd(this);
        this.cmdnpcsExecutor = new CmdNPCs(this);
        this.CmdCustomExecutor = new CmdCustomCommands(this);
        this.getCommand("mycmd").setExecutor((CommandExecutor)this.cmdmycmdExecutor);
        this.getCommand("mycmd-reload").setExecutor((CommandExecutor)this.cmdreloadExecutor);
        this.getCommand("mycmd-edit").setExecutor((CommandExecutor)this.cmdeditExecutor);
        this.getCommand("mycmd-runas").setExecutor((CommandExecutor)this.cmdrunasExecutor);
        this.getCommand("mycmd-itemset").setExecutor((CommandExecutor)this.cmditemsetExecutor);
        this.getCommand("mycmd-blockset").setExecutor((CommandExecutor)this.cmdblocksetExecutor);
        this.getCommand("mycmd-signset").setExecutor((CommandExecutor)this.cmdsignsetExecutor);
        this.getCommand("mycmd-scheduler").setExecutor((CommandExecutor)this.cmdschedulerExecutor);
        this.getCommand("mycmd-variables").setExecutor((CommandExecutor)this.cmdvariablesExecutor);
        this.getCommand("mycmd-playerdata").setExecutor((CommandExecutor)this.cmdplayerdataExecutor);
        this.getCommand("mycmd-npcs").setExecutor((CommandExecutor)this.cmdnpcsExecutor);
        this.getCommand("mycommand").setExecutor((CommandExecutor)this.cmdothersExecutor);
        this.getCommand("emptycommand").setExecutor((CommandExecutor)this.cmdothersExecutor);
        this.getCommand("mycmd").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.getCommand("mycmd-blockset").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.getCommand("mycmd-reload").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.getCommand("mycmd-itemset").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.getCommand("mycmd-edit").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.getCommand("mycmd-playerdata").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.getCommand("mycmd-scheduler").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.getCommand("mycmd-npcs").setTabCompleter((TabCompleter)this.GenericTabCompleter);
        this.LoadCommands("startup");
        this.PostEnable();
        this.log.info("|          by emmerrei a.k.a. ivanfromitaly.           ");
        this.log.info("*-=-=-=-=-=-=-=-=-=-*   Done!   *-=-=-=-=-=-=-=-=-=-=-*");
    }
    
    public void PostEnable() {
        if (Bukkit.getVersion().contains("Bukkit")) {
            Main.RUNNING_ON_SPIGOT = false;
        }
        try {
            if (Main.DEBUG_USE_THE_UPDATER) {
                this.updater = new Updater((Plugin)this, 37488, this.getFile(), Updater.UpdateType.NO_DOWNLOAD, false);
                if (this.updater.getResult() == Updater.UpdateResult.UPDATE_AVAILABLE) {
                    this.log.info("| New update available : " + this.updater.getLatestName());
                    SendUpdaterMessage.Send();
                }
                else {
                    this.log.info("| You're running the latest version of MyCommand.");
                }
            }
        }
        catch (final Exception e) {
            this.log.info("| The updater generated an error. " + e);
        }
        if (Scheduler.ENABLED) {
            Scheduler.StartScheduler(true);
        }
        if (Main.NPCS_LISTENER) {
            NPCsSpawn.onStartup_Task();
        }
        if (Main.SAVE_PENDING_COOLDOWNS) {
            CheckCooldown.onEnable();
            WarmupsAndCooldowns.onEnable();
        }
        if (SQLClass.SQL_USE) {
            this.log.info("| Using MySQL database for PlayerData storage.");
            SQLClass.SetupSQL();
        }
        HolographicFeatures.onStartup_Task();
        CustomRegion.loadRegionsFromDb();
        try {
            ImageOnMaps.onServerStart();
        }
        catch (final Exception e) {
            this.log.info("| Can't load images to be applied on custom maps");
        }
        try {
            if (Main.USE_PROTOCOL_LIB) {
                this.signMenuFactory = new SignMenuFactory((Plugin)this);
            }
        }
        catch (final Exception e) {
            this.log.info("| Can't prepare the SignMenu features. Is ProtocolLib installed?");
        }
    }
    
    public void LoadCommands(final String mode) {
        LoadCommands.LoadCommandsFromConfigFile();
        Main.COMMANDS_NAME.clear();
        try {
            boolean show_once = false;
            for (final MyCommand command : LoadCommands.Plugin_Commands) {
                if (command.getCommand() == null) {
                    continue;
                }
                if (command.getName() == null) {
                    continue;
                }
                if (!Main.COMMANDS_NAME.containsKey(command.getCommand().toLowerCase())) {
                    Main.COMMANDS_NAME.put(command.getCommand().toLowerCase(), command.getName());
                }
                else if (mode.equalsIgnoreCase("reload")) {
                    if (!show_once) {
                        this.log.info("[!]                 MyCommand Info                 [!]");
                        show_once = true;
                    }
                    this.log.info("[!] Duplicated command found. " + command.getName() + " in " + command.getFileName());
                }
                else {
                    this.log.info("| Duplicated command found. " + command.getName() + " in " + command.getFileName());
                }
            }
            final ArrayList<String> AllTheCommandWhoStartWithTheSamePiece = new ArrayList<String>();
            for (final String s : Main.COMMANDS_NAME.keySet()) {
                if (s.split(" ").length > 1 && !AllTheCommandWhoStartWithTheSamePiece.contains(s)) {
                    AllTheCommandWhoStartWithTheSamePiece.add(s);
                }
            }
            for (final String s : AllTheCommandWhoStartWithTheSamePiece) {
                if (!Main.COMMANDS_NAME.containsKey(s.split(" ")[0])) {
                    Main.COMMANDS_NAME.put(s.split(" ")[0], "Just_a_fix_for_long_commands");
                }
            }
        }
        catch (final Exception e) {
            this.log.warning("[MyCmd] Error while testing the commands ( " + e + " )");
        }
        if (mode.equalsIgnoreCase("reload")) {
            this.log.info("[MyCmd] Reloaded custom commands. Loaded " + LoadCommands.Plugin_Commands.size() + " commands.");
        }
        else {
            this.log.info("| Custom commands loaded : " + LoadCommands.Plugin_Commands.size());
        }
    }
    
    public void SetupProtocolLib() {
        final Plugin ProtocolLib = this.getServer().getPluginManager().getPlugin("ProtocolLib");
        if (ProtocolLib == null) {
            this.log.info("| ProtocolLib not found.");
            Main.USE_PROTOCOL_LIB = false;
        }
        else {
            this.log.info("| ProtocolLib found, features availables (SignMenu)");
            Main.USE_PROTOCOL_LIB = true;
        }
    }
    
    public void SetupVault() {
        final Plugin VaultPlugin = this.getServer().getPluginManager().getPlugin("Vault");
        if (VaultPlugin != null) {
            if (VaultPlugin instanceof Vault) {
                Main.vault = (Vault)VaultPlugin;
                this.setupPermissions();
                this.setupEconomy();
                this.setupChat();
                Main.USE_VAULT = true;
                this.log.info(String.format("| Hooked %s %s %s", "on", Main.vault.getDescription().getName(), Main.vault.getDescription().getVersion()));
            }
            else {
                Main.USE_VAULT = false;
            }
        }
        else {
            Main.USE_VAULT = false;
        }
        if (!Main.USE_VAULT) {
            this.log.info(String.format("| Vault plugin not found. Using BukkitPermissions", this.getDescription().getName()));
            this.log.info(String.format("| No Economy support without Vault!", this.getDescription().getName()));
        }
    }
    
    public void hookMyCommandAsEconomy() {
        final Plugin vault = this.getServer().getPluginManager().getPlugin("Vault");
        if (vault == null) {
            this.log.info("| Vault plugin not found. Can't use MyCommand as Economy plugin");
        }
        else {
            this.getServer().getServicesManager().register((Class)Economy.class, (Object)new MyCommandEconomy(this), (Plugin)this, ServicePriority.Highest);
            this.log.info("| Using MyCommand as Economy plugin through Vault.");
        }
    }
    
    private boolean setupPermissions() {
        final RegisteredServiceProvider<Permission> permissionProvider = (RegisteredServiceProvider<Permission>)this.getServer().getServicesManager().getRegistration((Class)Permission.class);
        if (permissionProvider != null) {
            Main.permission = (Permission)permissionProvider.getProvider();
        }
        return Main.permission != null;
    }
    
    private boolean setupEconomy() {
        final RegisteredServiceProvider<Economy> economyProvider = (RegisteredServiceProvider<Economy>)this.getServer().getServicesManager().getRegistration((Class)Economy.class);
        if (economyProvider != null) {
            this.economy = (Economy)economyProvider.getProvider();
        }
        return this.economy != null;
    }
    
    private boolean setupChat() {
        final RegisteredServiceProvider<Chat> chatProvider = (RegisteredServiceProvider<Chat>)this.getServer().getServicesManager().getRegistration((Class)Chat.class);
        if (chatProvider != null) {
            Main.chat = (Chat)chatProvider.getProvider();
        }
        return Main.chat != null;
    }
    
    public boolean checkPermissions(final Player player, final String permesso) {
        if (player == null) {
            return true;
        }
        if (Main.USE_VAULT) {
            return Main.permission.has(player, permesso);
        }
        return player.hasPermission(permesso);
    }
    
    public void RunCommandsAsConsoleSender(final String command) {
        this.getServer().dispatchCommand((CommandSender)this.ConsoleSender, command);
    }
    
    public void LoadAllowedItemsForBlockset() {
        try {
            for (String id : this.config.getStringList("BLOCKS.MATERIAL.RIGHT_CLICK_INTERACTION")) {
                if (Material.getMaterial(id) == null) {
                    id = "LEGACY_" + id;
                    if (Material.getMaterial(id) == null) {
                        this.log.info("[MyCmd] RIGHT_CLICK_INTERACTION Block set item is null, check config.yml");
                    }
                    else {
                        this.InteractItemsRightClick.add(Material.getMaterial(id));
                    }
                }
                else {
                    this.InteractItemsRightClick.add(Material.getMaterial(id));
                }
            }
        }
        catch (final Exception e) {
            this.log.info("[Mycmd] Error on import stringlist - BLOCKS.MATERIAL.RIGHT_CLICK_INTERACTION");
        }
        try {
            for (String id : this.config.getStringList("BLOCKS.MATERIAL.LEFT_CLICK_INTERACTION")) {
                if (Material.getMaterial(id) == null) {
                    id = "LEGACY_" + id;
                    if (Material.getMaterial(id) == null) {
                        this.log.info("[MyCmd] LEFT_CLICK_INTERACTION Block set item is null, check config.yml");
                    }
                    else {
                        this.InteractItemsLeftClick.add(Material.getMaterial(id));
                    }
                }
                else {
                    this.InteractItemsLeftClick.add(Material.getMaterial(id));
                }
            }
        }
        catch (final Exception e) {
            this.log.info("[Mycmd] Error on import stringlist - BLOCKS.MATERIAL.LEFT_CLICK_INTERACTION");
        }
        try {
            for (String id : this.config.getStringList("BLOCKS.MATERIAL.PHYSICAL_INTERACTION")) {
                if (Material.getMaterial(id) == null) {
                    id = "LEGACY_" + id;
                    if (Material.getMaterial(id) == null) {
                        this.log.info("[MyCmd] PHYSICAL_INTERACTION Block set item is null, check config.yml");
                    }
                    else {
                        this.InteractItemsPhysical.add(Material.getMaterial(id));
                    }
                }
                else {
                    this.InteractItemsPhysical.add(Material.getMaterial(id));
                }
            }
        }
        catch (final Exception e) {
            this.log.severe("[Mycmd] Error on import stringlist - BLOCKS.MATERIAL.PHYSICAL_INTERACTION");
        }
    }
    
    public void ReloadConfigFile(final String mode) {
        if (mode.equalsIgnoreCase("onlycmd")) {
            try {
                InitializeConfigFiles.LoadCommandsFiles();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            this.LoadCommands("reload");
        }
        else {
            this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.configFile);
            try {
                InitializeConfigFiles.LoadCommandsFiles();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            this.blockdatabase = (FileConfiguration)YamlConfiguration.loadConfiguration(this.blockFile);
            this.othersdb = (FileConfiguration)YamlConfiguration.loadConfiguration(this.othersFile);
            this.scheduler = (FileConfiguration)YamlConfiguration.loadConfiguration(this.schedulerFile);
            this.playerdata = (FileConfiguration)YamlConfiguration.loadConfiguration(this.playerdataFile);
            this.itemsetconfig = (FileConfiguration)YamlConfiguration.loadConfiguration(this.itemsetconfigFile);
            this.languageconfig = (FileConfiguration)YamlConfiguration.loadConfiguration(this.languageconfigFile);
            this.playereventconfig = (FileConfiguration)YamlConfiguration.loadConfiguration(this.playereventconfigFile);
            this.SignsDBConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(this.SignsDBConfigFile);
            this.npcsdatabase = (FileConfiguration)YamlConfiguration.loadConfiguration(this.npcsdatabaseFile);
            this.hologram_database = (FileConfiguration)YamlConfiguration.loadConfiguration(this.hologram_databaseFile);
            this.antitab_database = (FileConfiguration)YamlConfiguration.loadConfiguration(this.antitab_databaseFile);
            this.LoadCommands("reload");
            InitializeConfigFiles.SetupMainConfigFile();
            Language.Load();
            if (Main.COMMANDSUGGESTION_LISTENER) {
                CommandSuggestionListener.TabFilterPrepare();
            }
            WarmupsAndCooldowns.WarmUpPlayerlist.clear();
            WarmupsAndCooldowns.CoolDownPlayerlist.clear();
            SignAndBlockCooldowns.inOnBlockCooldown.clear();
            SignAndBlockCooldowns.inOnSignCooldown.clear();
            SignAndBlockCooldowns.inOnNPCsCooldown.clear();
            CheckCooldown.Players_in_cooldown.clear();
            CheckWarmUps.Players_in_warmup.clear();
            CheckWarmUps.Players_Can_Execute.clear();
            Tasks.ActiveTasks.clear();
            if (!DispatchCommands.OppedPlayers.isEmpty()) {
                for (final Player p : DispatchCommands.OppedPlayers) {
                    p.setOp(false);
                }
            }
        }
    }
    
    public SignMenuFactory getSignMenuFactory() {
        return this.signMenuFactory;
    }
}
