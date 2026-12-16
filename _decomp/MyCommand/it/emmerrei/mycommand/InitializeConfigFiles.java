// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand;

import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import it.emmerrei.mycommand.utilities.Scheduler;
import it.emmerrei.mycommand.execute.types.DispatchText;
import it.emmerrei.mycommand.sql.SQLClass;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import it.emmerrei.mycommand.utilities.MyCommandEconomy;
import it.emmerrei.mycommand.execute.CheckCommandCost;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.utilities.ScriptSystem;
import it.emmerrei.mycommand.listener.extra.ExtraListener;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.itemset.LoadItems;
import it.emmerrei.mycommand.utilities.Language;
import java.util.Iterator;
import java.util.List;
import java.nio.file.Path;
import java.util.ArrayList;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.apache.commons.io.FileUtils;
import java.io.IOException;
import java.io.File;
import java.util.logging.Logger;

public class InitializeConfigFiles
{
    static Logger log;
    
    static {
        InitializeConfigFiles.log = Logger.getLogger("Minecraft");
    }
    
    public static void checkConfig(final Main plugin) {
        plugin.configFile = new File(plugin.getDataFolder(), "config.yml");
        plugin.defaultCommandsFile = new File(plugin.getDataFolder() + "/commands/", "examples.yml");
        plugin.othersFile = new File(plugin.getDataFolder(), "othersdb.yml");
        plugin.blockFile = new File(plugin.getDataFolder(), "blockdatabase.yml");
        plugin.schedulerFile = new File(plugin.getDataFolder(), "scheduler.yml");
        plugin.playerdataFile = new File(plugin.getDataFolder(), "playerdata.yml");
        plugin.itemsetconfigFile = new File(plugin.getDataFolder(), "itemset.yml");
        plugin.languageconfigFile = new File(plugin.getDataFolder(), "language.yml");
        plugin.playereventconfigFile = new File(plugin.getDataFolder(), "playerevents.yml");
        plugin.SignsDBConfigFile = new File(plugin.getDataFolder(), "signsdatabase.yml");
        plugin.npcsdatabaseFile = new File(plugin.getDataFolder(), "npcsdatabase.yml");
        plugin.pending_cooldowns_File = new File(plugin.getDataFolder(), "saved_cooldowns.yml");
        plugin.hologram_databaseFile = new File(plugin.getDataFolder(), "hologram_database.yml");
        plugin.antitab_databaseFile = new File(plugin.getDataFolder(), "tabsuggestionblocker.yml");
        int filecreati = 0;
        if (!plugin.configFile.exists()) {
            plugin.configFile.getParentFile().mkdirs();
            copy(plugin.getResource("config.yml"), plugin.configFile);
            ++filecreati;
        }
        if (!plugin.blockFile.exists()) {
            plugin.blockFile.getParentFile().mkdirs();
            copy(plugin.getResource("blockdatabase.yml"), plugin.blockFile);
            ++filecreati;
        }
        if (!plugin.othersFile.exists()) {
            plugin.othersFile.getParentFile().mkdirs();
            copy(plugin.getResource("othersdb.yml"), plugin.othersFile);
            ++filecreati;
        }
        if (!plugin.schedulerFile.exists()) {
            plugin.schedulerFile.getParentFile().mkdirs();
            copy(plugin.getResource("scheduler.yml"), plugin.schedulerFile);
            ++filecreati;
        }
        if (!plugin.playerdataFile.exists()) {
            plugin.playerdataFile.getParentFile().mkdirs();
            copy(plugin.getResource("playerdata.yml"), plugin.playerdataFile);
            ++filecreati;
        }
        if (!plugin.itemsetconfigFile.exists()) {
            plugin.itemsetconfigFile.getParentFile().mkdirs();
            copy(plugin.getResource("itemset.yml"), plugin.itemsetconfigFile);
            ++filecreati;
        }
        if (!plugin.languageconfigFile.exists()) {
            plugin.languageconfigFile.getParentFile().mkdirs();
            copy(plugin.getResource("language.yml"), plugin.languageconfigFile);
            ++filecreati;
        }
        if (!plugin.playereventconfigFile.exists()) {
            plugin.playereventconfigFile.getParentFile().mkdirs();
            copy(plugin.getResource("playerevents.yml"), plugin.playereventconfigFile);
            ++filecreati;
        }
        if (!plugin.SignsDBConfigFile.exists()) {
            plugin.SignsDBConfigFile.getParentFile().mkdirs();
            copy(plugin.getResource("signsdatabase.yml"), plugin.SignsDBConfigFile);
            ++filecreati;
        }
        if (!plugin.npcsdatabaseFile.exists()) {
            plugin.npcsdatabaseFile.getParentFile().mkdirs();
            copy(plugin.getResource("npcsdatabase.yml"), plugin.npcsdatabaseFile);
            ++filecreati;
        }
        if (!plugin.hologram_databaseFile.exists()) {
            plugin.hologram_databaseFile.getParentFile().mkdirs();
            copy(plugin.getResource("hologram_database.yml"), plugin.hologram_databaseFile);
            ++filecreati;
        }
        if (!plugin.antitab_databaseFile.exists()) {
            plugin.antitab_databaseFile.getParentFile().mkdirs();
            copy(plugin.getResource("tabsuggestionblocker.yml"), plugin.antitab_databaseFile);
            ++filecreati;
        }
        final File logsDir = new File(plugin.getDataFolder() + "/logs/");
        if (!logsDir.exists()) {
            logsDir.mkdir();
            InitializeConfigFiles.log.info("| Logs Directory Created /MyCommand/logs/");
        }
        final File playerDataDir = new File(plugin.getDataFolder() + "/playerdata/");
        if (!playerDataDir.exists()) {
            playerDataDir.mkdir();
            InitializeConfigFiles.log.info("| PlayerData Directory Created /MyCommand/playerdata/");
        }
        int count = 0;
        try {
            count = LoadCommandsFiles();
        }
        catch (final IOException ex) {}
        if (count == 0) {
            final File check_old_version_file = new File(plugin.getDataFolder(), "commands.yml");
            if (check_old_version_file.exists()) {
                final File destinationFile = new File(plugin.getDataFolder() + "/commands/", "commands.yml");
                try {
                    FileUtils.copyFile(check_old_version_file, destinationFile);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                final FileConfiguration newFC = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(Main.instance.getDataFolder() + "/commands/", "commands.yml"));
                Main.instance.commands_Configuration.put("commands.yml", newFC);
                Main.instance.commands_File.put("commands.yml", destinationFile);
                InitializeConfigFiles.log.info("| Copy pasted commands.yml in /commands/commands.yml");
            }
            else {
                if (!plugin.defaultCommandsFile.exists()) {
                    plugin.defaultCommandsFile.getParentFile().mkdirs();
                    copy(plugin.getResource("examples.yml"), plugin.defaultCommandsFile);
                    ++filecreati;
                }
                final FileConfiguration newFC2 = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(Main.instance.getDataFolder() + "/commands/", "examples.yml"));
                Main.instance.commands_Configuration.put("examples.yml", newFC2);
                Main.instance.commands_File.put("examples.yml", plugin.defaultCommandsFile);
                InitializeConfigFiles.log.info("| Created /commands/examples.yml");
            }
        }
        if (filecreati > 0) {
            InitializeConfigFiles.log.info("| Created " + filecreati + " config files.");
        }
        InitializeConfigFiles.log.info("| Command file(s) found : " + count);
        plugin.config = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "config.yml"));
        plugin.blockdatabase = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "blockdatabase.yml"));
        plugin.othersdb = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "othersdb.yml"));
        plugin.scheduler = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "scheduler.yml"));
        plugin.playerdata = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "playerdata.yml"));
        plugin.itemsetconfig = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "itemset.yml"));
        plugin.languageconfig = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "language.yml"));
        plugin.playereventconfig = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "playerevents.yml"));
        plugin.SignsDBConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "signsdatabase.yml"));
        plugin.npcsdatabase = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "npcsdatabase.yml"));
        plugin.hologram_database = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "hologram_database.yml"));
        plugin.antitab_database = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "tabsuggestionblocker.yml"));
        if (plugin.pending_cooldowns_File.exists()) {
            plugin.pending_cooldowns_FC = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "saved_cooldowns.yml"));
        }
    }
    
    public static Integer LoadCommandsFiles() throws IOException {
        Main.instance.commands_Configuration.clear();
        Main.instance.commands_File.clear();
        final Path path = Paths.get(Main.instance.getDataFolder() + "/commands", new String[0]);
        if (Files.notExists(path, new LinkOption[0])) {
            try {
                Files.createDirectories(path, (FileAttribute<?>[])new FileAttribute[0]);
                InitializeConfigFiles.log.info("| Created the folder /commands/");
            }
            catch (final FileAlreadyExistsException e) {
                InitializeConfigFiles.log.info("| /commands/ already exists: " + e.getMessage());
            }
        }
        final List<String> CommandFilesFound = new ArrayList<String>();
        final File[] files = new File(Main.instance.getDataFolder() + "/commands/").listFiles();
        File[] array;
        for (int length = (array = files).length, i = 0; i < length; ++i) {
            final File file = array[i];
            if (file.isFile()) {
                CommandFilesFound.add(file.getName());
            }
        }
        int count = 0;
        for (final String filename : CommandFilesFound) {
            if (filename.substring(filename.length() - 4, filename.length()).toLowerCase().equalsIgnoreCase(".yml")) {
                final FileConfiguration newFC = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(Main.instance.getDataFolder() + "/commands/", filename));
                final File newFile = new File(Main.instance.getDataFolder() + "/commands/", filename);
                Main.instance.commands_Configuration.put(filename, newFC);
                Main.instance.commands_File.put(filename, newFile);
                ++count;
            }
        }
        Main.COMMANDS_FILE_LOADED = count;
        return count;
    }
    
    public static boolean SetupConfig() {
        SetupMainConfigFile();
        Language.Load();
        if (Main.instance.itemsetconfig.isSet("config.autoload") && Main.instance.itemsetconfig.getBoolean("config.autoload")) {
            try {
                final String setname = Main.instance.itemsetconfig.getString("config.set_name");
                LoadItems.Load(setname, null);
                Main.ITEMSET_ENABLED = true;
            }
            catch (final Exception e) {
                InitializeConfigFiles.log.info("= An error occurred on itemset autoload");
            }
        }
        if (Main.instance.itemsetconfig.isSet("config.empty_message")) {
            LoadItems.Empty_Message = Main.instance.itemsetconfig.getBoolean("config.empty_message");
        }
        else {
            Main.instance.itemsetconfig.set("config.empty_message", (Object)true);
            try {
                Main.instance.itemsetconfig.save(Main.instance.itemsetconfigFile);
                InitializeConfigFiles.log.info("= itemset.yml config file updated.");
            }
            catch (final IOException ex) {}
        }
        if (Main.EXTRA_LISTENER) {
            ExtraListener.Setup();
        }
        return true;
    }
    
    public static void SetupMainConfigFile() {
        Main.DISABLE_PERMISSIONS = Main.instance.config.getBoolean("DEBUG.DISABLE_PERMISSIONS");
        Main.DEBUG_GAME = Main.instance.config.getBoolean("DEBUG.GAME");
        Main.DEBUG_CONSOLE = Main.instance.config.getBoolean("DEBUG.CONSOLE");
        if (Main.instance.config.isSet("COMMANDS.MAX_ARGUMENTS")) {
            Main.MAX_ARGUMENTS = Main.instance.config.getInt("COMMANDS.MAX_ARGUMENTS");
        }
        if (Main.instance.config.isSet("COMMANDS.AUTO_REGISTER")) {
            Main.AUTO_REGISTER = Main.instance.config.getBoolean("COMMANDS.AUTO_REGISTER");
        }
        if (Main.instance.config.isSet("COMMANDS.DEFAULT_DESCRIPTION")) {
            Main.DEFAULT_COMMAND_DESCRIPTION = Main.instance.config.getString("COMMANDS.DEFAULT_DESCRIPTION");
        }
        if (Main.instance.config.isSet("RUN_COMMANDS.SENT_BY_CHAT")) {
            Main.RUN_COMMANDS_EXECUTING_MODE = Main.instance.config.getBoolean("RUN_COMMANDS.SENT_BY_CHAT");
        }
        if (Main.instance.config.isSet("DEBUG.USE_NAME_INSTEAD_OF_ID_IN_THE_PERMISSION_NAME")) {
            Main.USE_NAME_INSTEAD_OF_ID_IN_THE_PERMISSION_NAME = Main.instance.config.getBoolean("DEBUG.USE_NAME_INSTEAD_OF_ID_IN_THE_PERMISSION_NAME");
        }
        if (Main.instance.config.isSet("DEBUG.USE_THE_UPDATER")) {
            Main.DEBUG_USE_THE_UPDATER = Main.instance.config.getBoolean("DEBUG.USE_THE_UPDATER");
        }
        if (Main.instance.config.isSet("DEBUG.USE_UUID_FOR_PLAYERDATA")) {
            Main.USE_UUID_FOR_PLAYERDATA = Main.instance.config.getBoolean("DEBUG.USE_UUID_FOR_PLAYERDATA");
        }
        else {
            Main.USE_UUID_FOR_PLAYERDATA = false;
        }
        if (Main.instance.config.isSet("DEBUG.USE_AT_SELECTORS_PLACEHOLDERS")) {
            Main.DEBUG_USE_AT_SELECTORS_PLACEHOLDERS = Main.instance.config.getBoolean("DEBUG.USE_AT_SELECTORS_PLACEHOLDERS");
        }
        if (Main.instance.config.isSet("DEBUG.ROUND_DOUBLE_DECIMALS_AT")) {
            ScriptSystem.round_double_digits = Main.instance.config.getInt("DEBUG.ROUND_DOUBLE_DECIMALS_AT");
        }
        if (Main.instance.config.isSet("DEBUG.REPLACE_ARGS_WITH_NOTHING_IF_EMPTY")) {
            ReplaceVariables.REPLACE_ARGS_WITH_NOTHING_IF_EMPTY = Main.instance.config.getBoolean("DEBUG.REPLACE_ARGS_WITH_NOTHING_IF_EMPTY");
        }
        if (Main.instance.config.isSet("LISTENERS.NPCS_LISTENER")) {
            Main.NPCS_LISTENER = Main.instance.config.getBoolean("LISTENERS.NPCS_LISTENER");
        }
        if (Main.instance.config.isSet("LISTENERS.CHAT_LISTENER")) {
            Main.CHAT_LISTENER = Main.instance.config.getBoolean("LISTENERS.CHAT_LISTENER");
        }
        Main.CUSTOM_COMMANDS_GAME = Main.instance.config.getBoolean("LISTENERS.CUSTOM_COMMANDS_GAME");
        Main.CUSTOM_COMMANDS_CONSOLE = Main.instance.config.getBoolean("LISTENERS.CUSTOM_COMMANDS_CONSOLE");
        Main.BLOCK_LISTENER = Main.instance.config.getBoolean("LISTENERS.BLOCK_LISTENER");
        Main.ITEM_LISTENER = Main.instance.config.getBoolean("LISTENERS.ITEM_LISTENER");
        Main.SIGN_LISTENER = Main.instance.config.getBoolean("LISTENERS.SIGN_LISTENER");
        Main.VEHICLE_LISTENER = Main.instance.config.getBoolean("LISTENERS.VEHICLE_LISTENER");
        Main.MOVE_LISTENER = Main.instance.config.getBoolean("LISTENERS.MOVE_LISTENER");
        Main.EXTRA_LISTENER = Main.instance.config.getBoolean("LISTENERS.EXTRA_LISTENER");
        Main.PLUGIN_MESSAGE_LISTENER = Main.instance.config.getBoolean("LISTENERS.PLUGIN_MESSAGE_LISTENER");
        if (Main.instance.config.isSet("LISTENERS.INVENTORY_LISTENER")) {
            Main.INVENTORY_LISTENER = Main.instance.config.getBoolean("LISTENERS.INVENTORY_LISTENER");
        }
        if (Main.instance.config.isSet("LISTENERS.HOLOGRAM_LISTENER")) {
            Main.HOLOGRAM_LISTENER = Main.instance.config.getBoolean("LISTENERS.HOLOGRAM_LISTENER");
        }
        if (Main.instance.config.isSet("LISTENERS.ITEMFRAME_LISTENER")) {
            Main.ITEMFRAME_LISTENER = Main.instance.config.getBoolean("LISTENERS.ITEMFRAME_LISTENER");
        }
        if (Main.instance.config.isSet("LISTENERS.TAB_SUGGESTION_BLOCKER_LISTENER")) {
            Main.COMMANDSUGGESTION_LISTENER = Main.instance.config.getBoolean("LISTENERS.TAB_SUGGESTION_BLOCKER_LISTENER");
        }
        if (Main.instance.config.isSet("ECONOMY.ALLOW_DEBT")) {
            CheckCommandCost.ALLOW_DEBT = Main.instance.config.getBoolean("ECONOMY.ALLOW_DEBT");
        }
        if (Main.instance.config.isSet("ECONOMY.USE_MYCOMMAND_AS_ECONOMY_PLUGIN")) {
            Main.USE_MYCOMMAND_AS_ECONOMY_PLUGIN = Main.instance.config.getBoolean("ECONOMY.USE_MYCOMMAND_AS_ECONOMY_PLUGIN");
        }
        if (Main.USE_VAULT) {
            if (Main.instance.config.isSet("ECONOMY.PLAYERDATA_VALUE")) {
                MyCommandEconomy.Currency_name = Main.instance.config.getString("ECONOMY.PLAYERDATA_VALUE");
            }
            if (Main.instance.config.isSet("ECONOMY.SUFFIX")) {
                MyCommandEconomy.suffix = Main.instance.config.getString("ECONOMY.SUFFIX");
            }
        }
        if (Main.instance.config.isSet("DEBUG.SAVE_PENDING_COOLDOWNS")) {
            Main.SAVE_PENDING_COOLDOWNS = Main.instance.config.getBoolean("DEBUG.SAVE_PENDING_COOLDOWNS");
        }
        SignAndBlockCooldowns.SIGN_SEC = Main.instance.config.getInt("SIGNS.DELAY_SEC");
        SignAndBlockCooldowns.BLOCK_SEC = Main.instance.config.getInt("BLOCKS.DELAY_SEC");
        if (Main.instance.config.isSet("NPCS.DELAY_SEC")) {
            SignAndBlockCooldowns.NPCS_SEC = Main.instance.config.getInt("NPCS.DELAY_SEC");
        }
        if (Main.instance.config.isSet("INTERACTION.DELAY_SEC")) {
            SignAndBlockCooldowns.INTERACTION_SEC = Main.instance.config.getInt("INTERACTION.DELAY_SEC");
        }
        if (Main.instance.config.isSet("HOLOGRAMS.DELAY_SEC")) {
            SignAndBlockCooldowns.HOLOGRAMS_SEC = Main.instance.config.getInt("HOLOGRAMS.DELAY_SEC");
        }
        if (Main.instance.config.isSet("REGEX.USE")) {
            Main.USE_GLOBAL_REGEX_FILTER = Main.instance.config.getBoolean("REGEX.USE");
        }
        if (Main.instance.config.isSet("REGEX.PATTERN")) {
            Main.REGEX_SAFE_PATTERN = Main.instance.config.getString("REGEX.PATTERN");
        }
        if (Main.instance.config.isSet("REGEX.RAW_TEXT_SPLITTER")) {
            RawText.RAW_TEXT_SPLIT = Main.instance.config.getString("REGEX.RAW_TEXT_SPLITTER");
        }
        if (Main.instance.config.isSet("MYSQL")) {
            SQLClass.SQL_USE = Main.instance.getConfig().getBoolean("MYSQL.USE");
            SQLClass.SQL_HOST = Main.instance.getConfig().getString("MYSQL.HOST");
            SQLClass.SQL_PORT = Main.instance.getConfig().getString("MYSQL.PORT");
            SQLClass.SQL_USER = Main.instance.getConfig().getString("MYSQL.USERNAME");
            SQLClass.SQL_PASS = Main.instance.getConfig().getString("MYSQL.PASSWORD");
            SQLClass.SQL_DATA = Main.instance.getConfig().getString("MYSQL.DATABASE");
            if (Main.instance.config.isSet("MYSQL.AUTO_RECONNECT")) {
                SQLClass.SQL_AUTO_RECONNECT = Main.instance.getConfig().getBoolean("MYSQL.AUTO_RECONNECT");
            }
            if (Main.instance.config.isSet("MYSQL.AUTO_RECONNECT")) {
                SQLClass.SQL_AUTO_RECONNECT = Main.instance.getConfig().getBoolean("MYSQL.AUTO_RECONNECT");
            }
            if (Main.instance.config.isSet("MYSQL.USE_NEWER_DRIVER")) {
                SQLClass.USE_NEWER_DRIVER = Main.instance.getConfig().getBoolean("MYSQL.USE_NEWER_DRIVER");
            }
        }
        if (Main.instance.config.isSet("HOOKS.PLACEHOLDER_API")) {
            Main.HOOK_INTO_PLACEHOLDER_API = Main.instance.getConfig().getBoolean("HOOKS.PLACEHOLDER_API");
        }
        if (Main.instance.config.isSet("HOOKS.PROTOCOLLIB")) {
            Main.HOOK_INTO_PROTOCOLLIB = Main.instance.getConfig().getBoolean("HOOKS.PROTOCOLLIB");
        }
        if (Main.instance.config.isSet("TEXT_OPTIONS.BROADCAST_SHOW_NO_PLAYER_FOUND")) {
            DispatchText.BROADCAST_SHOW_NO_PLAYER_FOUND = Main.instance.getConfig().getBoolean("TEXT_OPTIONS.BROADCAST_SHOW_NO_PLAYER_FOUND");
        }
        Main.SIGN_HEADER = Main.instance.config.getString("SIGNS.HEADER");
        Scheduler.ENABLED = Main.instance.config.getBoolean("SCHEDULER.ENABLED");
        Scheduler.DATE_FORMAT = Main.instance.config.getString("SCHEDULER.DATE_FORMAT");
        Scheduler.FIRST_CHECK_AFTER_SEC = Main.instance.config.getInt("SCHEDULER.FIRST_CHECK_AFTER_SEC");
        Scheduler.LAUNCH_CHECK_ON_EVERY_N_MIN = Main.instance.config.getInt("SCHEDULER.LAUNCH_CHECK_ON_EVERY_N_MIN");
        LoadItems.Empty_Message = Main.instance.itemsetconfig.getBoolean("config.empty_message");
    }
    
    public static void copy(final InputStream in, final File file) {
        try {
            final OutputStream out = new FileOutputStream(file);
            final byte[] buf = new byte[1024];
            int len;
            while ((len = in.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            out.close();
            in.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
