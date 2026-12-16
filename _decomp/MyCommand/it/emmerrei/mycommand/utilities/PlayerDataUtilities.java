// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.sql.SQLClass;
import java.util.Iterator;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import it.emmerrei.mycommand.Main;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.HashMap;
import java.util.logging.Logger;

public class PlayerDataUtilities
{
    static Logger log;
    public static HashMap<String, FileConfiguration> all_FileConfiguration;
    public static HashMap<String, File> all_Files;
    
    static {
        PlayerDataUtilities.log = Logger.getLogger("Minecraft");
        PlayerDataUtilities.all_FileConfiguration = new HashMap<String, FileConfiguration>();
        PlayerDataUtilities.all_Files = new HashMap<String, File>();
    }
    
    public static FileConfiguration getPlayerDataFilebyPlayer(final String UUID_or_Name, final boolean createnew) {
        final File PlayerDataFile = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(UUID_or_Name) + ".yml");
        if (!PlayerDataFile.exists() && !createnew) {
            return null;
        }
        if (!PlayerDataFile.exists() && createnew) {
            try {
                PlayerDataFile.createNewFile();
                PlayerDataUtilities.log.info("[MyCmd] Created a new MyCommand/playerdata/ file for " + UUID_or_Name);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        final FileConfiguration PlayerDataConfigurationFile = (FileConfiguration)YamlConfiguration.loadConfiguration(PlayerDataFile);
        return PlayerDataConfigurationFile;
    }
    
    public static List<String> getConfigutationSectionList(final String UUID_or_Name) {
        final List<String> config_list = new ArrayList<String>();
        String PLAYER_NAME_OR_UUID = "";
        if (Main.USE_UUID_FOR_PLAYERDATA) {
            PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(UUID_or_Name).getUniqueId());
        }
        else {
            PLAYER_NAME_OR_UUID = UUID_or_Name;
        }
        final FileConfiguration PlayerDataConfigurationFile = getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
        if (PlayerDataConfigurationFile != null) {
            final String[] saved_vars = PlayerDataConfigurationFile.getConfigurationSection(PLAYER_NAME_OR_UUID).getKeys(false).toArray(new String[0]);
            String[] array;
            for (int length = (array = saved_vars).length, i = 0; i < length; ++i) {
                final String s = array[i];
                config_list.add(s);
            }
        }
        return config_list;
    }
    
    public static void loadAllPlayerDataFiles() {
        PlayerDataUtilities.all_FileConfiguration.clear();
        final Path path = Paths.get(Main.instance.getDataFolder() + "/playerdata", new String[0]);
        if (Files.notExists(path, new LinkOption[0])) {
            PlayerDataUtilities.log.info("| Can't find the folder MyCommand/playerdata/");
            return;
        }
        final List<String> playerDataFilesFound = new ArrayList<String>();
        final File[] files = new File(Main.instance.getDataFolder() + "/playerdata/").listFiles();
        File[] array;
        for (int length = (array = files).length, i = 0; i < length; ++i) {
            final File file = array[i];
            if (file.isFile()) {
                playerDataFilesFound.add(file.getName());
            }
        }
        int count = 0;
        for (final String filename : playerDataFilesFound) {
            if (filename.substring(filename.length() - 4, filename.length()).toLowerCase().equalsIgnoreCase(".yml")) {
                final FileConfiguration newFC = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(Main.instance.getDataFolder() + "/playerdata/", filename));
                final File newFile = new File(Main.instance.getDataFolder() + "/playerdata/", filename);
                PlayerDataUtilities.all_FileConfiguration.put(filename, newFC);
                PlayerDataUtilities.all_Files.put(filename, newFile);
                ++count;
            }
        }
        PlayerDataUtilities.log.info("[MyCmd] " + count + " playerdata files found.");
    }
    
    public static void ConvertOldFileToNewStyle() {
        final String[] FlatFile_Players = Main.instance.playerdata.getConfigurationSection("").getKeys(false).toArray(new String[0]);
        String[] array;
        for (int length = (array = FlatFile_Players).length, i = 0; i < length; ++i) {
            final String player_name = array[i];
            final FileConfiguration PlayerDataConfigurationFile = getPlayerDataFilebyPlayer(player_name, true);
            final String[] values = Main.instance.playerdata.getConfigurationSection(player_name).getKeys(false).toArray(new String[0]);
            String[] array2;
            for (int length2 = (array2 = values).length, j = 0; j < length2; ++j) {
                final String data = array2[j];
                PlayerDataConfigurationFile.set(String.valueOf(player_name) + "." + data, Main.instance.playerdata.get(String.valueOf(player_name) + "." + data));
            }
            try {
                final File PlayerDataFile = new File(Main.instance.getDataFolder() + "/playerdata/", String.valueOf(player_name) + ".yml");
                PlayerDataConfigurationFile.save(PlayerDataFile);
            }
            catch (final IOException ex) {}
        }
    }
    
    public static void ConvertPerFileFlatFiletoMySQL() {
        loadAllPlayerDataFiles();
        PlayerDataUtilities.log.info("[MyCmd] Starting conversion... Depending on the size of your files, this can take a while.");
        Main.instance.getServer().getScheduler().runTaskAsynchronously((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    int fields_done = 0;
                    int files_done = 0;
                    final int n_files = PlayerDataUtilities.all_FileConfiguration.size();
                    final long time = System.currentTimeMillis();
                    for (final String file_name : PlayerDataUtilities.all_FileConfiguration.keySet()) {
                        final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.all_FileConfiguration.get(file_name);
                        final String PLAYER_NAME_OR_UUID = file_name.replace(".yml", "");
                        final String[] PlayerValues = PlayerDataConfigurationFile.getConfigurationSection(PLAYER_NAME_OR_UUID).getKeys(true).toArray(new String[0]);
                        if (PlayerValues != null) {
                            String[] array;
                            for (int length = (array = PlayerValues).length, i = 0; i < length; ++i) {
                                final String s = array[i];
                                if (!PlayerDataConfigurationFile.isConfigurationSection(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s)) {
                                    if (PlayerDataConfigurationFile.isList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s)) {
                                        final List<String> content = PlayerDataConfigurationFile.getStringList(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s);
                                        String toarray = "";
                                        for (final String listc : content) {
                                            toarray = String.valueOf(toarray) + listc + "<next_one>";
                                        }
                                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, s, toarray);
                                    }
                                    else {
                                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, s, PlayerDataConfigurationFile.getString(String.valueOf(PLAYER_NAME_OR_UUID) + "." + s));
                                    }
                                    ++fields_done;
                                }
                            }
                        }
                        ++files_done;
                        PlayerDataUtilities.log.info("[MyCmd] Progress  " + files_done + " / " + n_files + " (" + fields_done + " fields)");
                    }
                    PlayerDataUtilities.log.info("[MyCmd] FlatFile files converted to mysql in " + (System.currentTimeMillis() - time) + "ms. > " + fields_done + " queries done.");
                }
                catch (final Exception ex) {}
            }
        });
    }
}
