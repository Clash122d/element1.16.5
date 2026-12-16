// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.properties;

import me.jet315.antiafkpro.actions.RegionAction;
import me.jet315.antiafkpro.actions.BroadcastAction;
import me.jet315.antiafkpro.actions.InWorldAction;
import me.jet315.antiafkpro.actions.PlayerTimeLessThan;
import me.jet315.antiafkpro.actions.PlayerTimeGreaterThan;
import me.jet315.antiafkpro.actions.SlotCountLessThanAction;
import me.jet315.antiafkpro.actions.SlotCountGreaterThanAction;
import me.jet315.antiafkpro.actions.BypassPermissionAction;
import me.jet315.antiafkpro.actions.ServerAction;
import me.jet315.antiafkpro.actions.TitleAction;
import me.jet315.antiafkpro.reflection.MinecraftVersion;
import me.jet315.antiafkpro.reflection.ReflectionUtils;
import me.jet315.antiafkpro.actions.SoundAction;
import me.jet315.antiafkpro.actions.PermissionAction;
import me.jet315.antiafkpro.actions.CommandAction;
import me.jet315.antiafkpro.actions.MessageAction;
import java.util.Iterator;
import me.jet315.antiafkpro.actions.ActionNode;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import me.jet315.antiafkpro.actions.ActionType;
import me.jet315.antiafkpro.actions.Action;
import java.util.Collection;
import org.bukkit.ChatColor;
import me.jet315.antiafkpro.utils.Utils;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import me.jet315.antiafkpro.listeners.PlaceHolderListener;
import java.util.ArrayList;
import java.util.List;
import me.jet315.antiafkpro.database.DatabaseType;

public class Properties extends DataFile
{
    private String pluginPrefix;
    private int checkDelay;
    private int stopCountingPlaytime;
    private DatabaseType databaseType;
    private boolean useInventory;
    private boolean ignoreOppedPlayers;
    private boolean shouldSpeakingResetAFKTime;
    private String afkPlaceholder;
    private String nonAfkPlaceholder;
    private boolean enableAFKCommand;
    private boolean enableAFKGodMod;
    private List<String> targetPlayerAFKMessages;
    private int secondsUntilAfk;
    private int afkCommandDelay;
    private boolean disablePlaytimeInVanish;
    private boolean storePlayerTime;
    private String sqliteDB;
    private String mySQLHost;
    private String mySQLUser;
    private String mySQLPassword;
    private String mySQLPort;
    private String mySQLDB;
    private boolean mySQLSSL;
    private int autoSaveInterval;
    private ArrayList<String> playtimeExemptWorlds;
    private ArrayList<String> afkExemptWorlds;
    public static boolean usePlaceholders;
    private PlaceHolderListener placeHolderListener;
    
    public Properties(final String s, final JetsAntiAFKPro jetsAntiAFKPro) {
        super(s, jetsAntiAFKPro);
        this.autoSaveInterval = -1;
        this.playtimeExemptWorlds = new ArrayList<String>();
        this.afkExemptWorlds = new ArrayList<String>();
    }
    
    @Override
    public void enable() {
        super.reload();
        this.loadProperties();
    }
    
    public void disable() {
    }
    
    private void loadProperties() {
        this.pluginPrefix = Utils.translateColorCodes(this.getConfig().getString("plugins_prefix"));
        this.checkDelay = this.getConfig().getInt("check_delay");
        this.useInventory = this.getConfig().getBoolean("enable_player_time_gui");
        this.ignoreOppedPlayers = this.getConfig().getBoolean("afk_ignore_opped_players");
        this.stopCountingPlaytime = this.getConfig().getInt("afk_stop_counting_playtime", -1);
        this.shouldSpeakingResetAFKTime = this.getConfig().getBoolean("should_player_be_afk_if_speaks", false);
        this.autoSaveInterval = this.getConfig().getInt("auto_save_seconds", -1);
        this.afkPlaceholder = ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("afk_placeholder", "&4[&cAFK&4]"));
        this.nonAfkPlaceholder = ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("non_afk_placeholder", " "));
        this.enableAFKCommand = this.getConfig().getBoolean("enable_afk_command", true);
        this.enableAFKGodMod = this.getConfig().getBoolean("enable_afk_god_mode", false);
        this.targetPlayerAFKMessages = this.getConfig().getStringList("target_player_afk_messages");
        this.secondsUntilAfk = this.getConfig().getInt("seconds_until_afk", 120);
        this.afkCommandDelay = this.getConfig().getInt("afk_command_delay", 5);
        this.disablePlaytimeInVanish = this.getConfig().getBoolean("disable_playtime_in_vanish", false);
        this.afkExemptWorlds.addAll(this.getConfig().getStringList("afk_exempt_worlds"));
        this.playtimeExemptWorlds.addAll(this.getConfig().getStringList("playtime_exempt_worlds"));
        for (final String str : super.getConfig().getConfigurationSection("actions").getKeys(false)) {
            if (super.getConfig().getConfigurationSection("actions." + str) != null) {
                for (final String s : super.getConfig().getConfigurationSection("actions." + str).getKeys(false)) {
                    final List stringList = super.getConfig().getStringList("actions." + str + "." + s);
                    if (stringList != null && stringList.size() > 0) {
                        final ArrayList<Action> list = new ArrayList<Action>();
                        for (final String str2 : stringList) {
                            final String[] split = str2.split("\\|");
                            final ActionType value = ActionType.valueOf(split[0]);
                            if (value != null) {
                                final StringBuilder sb = new StringBuilder();
                                for (int i = 1; i < split.length; ++i) {
                                    sb.append(Utils.translateColorCodes(split[i]));
                                }
                                list.add(this.getAction(value, sb.toString()));
                            }
                            else {
                                Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > The action " + split[0] + " cannot be found. (Line " + str2 + ")");
                            }
                        }
                        boolean b = false;
                        if (s.contains("%")) {
                            b = true;
                        }
                        final int intValue = Integer.valueOf(s.replaceAll("[^\\d.]", ""));
                        if (intValue <= 0) {
                            Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > The action " + s + " has an invalid timer");
                        }
                        else if (str.equalsIgnoreCase("afk")) {
                            this.instance.getActionController().addActionAFKNode(new ActionNode(intValue, list, b));
                        }
                        else if (str.equalsIgnoreCase("return_from_afk")) {
                            this.instance.getActionController().addActionReturnFromAFK(new ActionNode(intValue, list, b));
                        }
                        else {
                            this.instance.getActionController().addActionPlaytimeNode(new ActionNode(intValue, list, b));
                        }
                    }
                }
            }
        }
        if (this.getConfig().getBoolean("database.mysql.use")) {
            this.databaseType = DatabaseType.MYSQL;
        }
        else {
            this.databaseType = DatabaseType.SQLITE;
        }
        this.sqliteDB = this.getConfig().getString("database.sqlite.db");
        this.mySQLHost = this.getConfig().getString("database.mysql.host");
        this.mySQLUser = this.getConfig().getString("database.mysql.user");
        this.mySQLPassword = this.getConfig().getString("database.mysql.password");
        this.mySQLPort = this.getConfig().getString("database.mysql.port");
        this.mySQLDB = this.getConfig().getString("database.mysql.db");
        this.mySQLSSL = this.getConfig().getBoolean("database.mysql.ssl");
        this.storePlayerTime = this.getConfig().getBoolean("store_player_time");
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            this.placeHolderListener = new PlaceHolderListener(this.instance, this);
            Properties.usePlaceholders = true;
            this.placeHolderListener.register();
        }
    }
    
    private Action getAction(final ActionType actionType, final String s) {
        switch (actionType) {
            case MESSAGE: {
                return new MessageAction(actionType, s);
            }
            case COMMAND: {
                return new CommandAction(actionType, s);
            }
            case PERMISSION: {
                return new PermissionAction(actionType, s);
            }
            case SOUND: {
                return new SoundAction(actionType, s);
            }
            case TITLE: {
                if (ReflectionUtils.mcVersion == MinecraftVersion.MC1_8 && Bukkit.getPluginManager().getPlugin("TitleAPI") == null) {
                    Bukkit.getLogger().log(Level.INFO, "[JetsAntiAFKPro] Unable to load TITLE ACTION due to TitleAPI not being installed (Please download TitleAPI in order to use titles on 1.8)");
                    return new MessageAction(actionType, s);
                }
                return new TitleAction(actionType, s);
            }
            case SERVER: {
                return new ServerAction(actionType, s);
            }
            case BYPASSPERMISSION: {
                return new BypassPermissionAction(actionType, s);
            }
            case SLOTCOUNTGREATERTHAN: {
                return new SlotCountGreaterThanAction(actionType, s);
            }
            case SLOTCOUNTERLESSTHAN: {
                return new SlotCountLessThanAction(actionType, s);
            }
            case PLAYTIMEGREATERTHAN: {
                return new PlayerTimeGreaterThan(actionType, s);
            }
            case PLAYTIMELESSTHAN: {
                return new PlayerTimeLessThan(actionType, s);
            }
            case INWORLD: {
                return new InWorldAction(actionType, s);
            }
            case BROADCAST: {
                return new BroadcastAction(actionType, s);
            }
            case REGION: {
                return new RegionAction(actionType, s);
            }
            default: {
                return new MessageAction(actionType, s);
            }
        }
    }
    
    public String getPluginPrefix() {
        return this.pluginPrefix;
    }
    
    public int getCheckDelay() {
        return this.checkDelay;
    }
    
    public DatabaseType getDatabaseType() {
        return this.databaseType;
    }
    
    public String getSqliteDB() {
        return this.sqliteDB;
    }
    
    public String getMySQLHost() {
        return this.mySQLHost;
    }
    
    public String getMySQLUser() {
        return this.mySQLUser;
    }
    
    public String getMySQLPassword() {
        return this.mySQLPassword;
    }
    
    public String getMySQLPort() {
        return this.mySQLPort;
    }
    
    public String getMySQLDB() {
        return this.mySQLDB;
    }
    
    public boolean isMySQLSSL() {
        return this.mySQLSSL;
    }
    
    public boolean isStorePlayerTime() {
        return this.storePlayerTime;
    }
    
    public boolean isUseInventory() {
        return this.useInventory;
    }
    
    public boolean isIgnoreOppedPlayers() {
        return this.ignoreOppedPlayers;
    }
    
    public int getStopCountingPlaytime() {
        return this.stopCountingPlaytime;
    }
    
    public ArrayList<String> getPlaytimeExemptWorlds() {
        return this.playtimeExemptWorlds;
    }
    
    public ArrayList<String> getAfkExemptWorlds() {
        return this.afkExemptWorlds;
    }
    
    public boolean isShouldSpeakingResetAFKTime() {
        return this.shouldSpeakingResetAFKTime;
    }
    
    public boolean isUsePlaceholders() {
        return Properties.usePlaceholders;
    }
    
    public int getAutoSaveInterval() {
        return this.autoSaveInterval;
    }
    
    public String getAfkPlaceholder() {
        return this.afkPlaceholder;
    }
    
    public String getNonAfkPlaceholder() {
        return this.nonAfkPlaceholder;
    }
    
    public boolean isEnableAFKCommand() {
        return this.enableAFKCommand;
    }
    
    public boolean isEnableAFKGodMod() {
        return this.enableAFKGodMod;
    }
    
    public List<String> getTargetPlayerAFKMessages() {
        return this.targetPlayerAFKMessages;
    }
    
    public int getSecondsUntilAfk() {
        return this.secondsUntilAfk;
    }
    
    public int getAfkCommandDelay() {
        return this.afkCommandDelay;
    }
    
    public boolean isDisablePlaytimeInVanish() {
        return this.disablePlaytimeInVanish;
    }
    
    static {
        Properties.usePlaceholders = false;
    }
}
