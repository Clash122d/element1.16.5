// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze;

import lombok.Generated;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.event.Listener;
import me.onlyfire.firefreeze.listener.FreezeListener;
import me.onlyfire.firefreeze.command.MainCommand;
import me.onlyfire.firefreeze.command.UnfreezeCommand;
import me.onlyfire.firefreeze.command.FreezeHistoryCommand;
import org.bukkit.command.CommandExecutor;
import me.onlyfire.firefreeze.command.FreezeCommand;
import java.sql.SQLException;
import java.util.Iterator;
import me.onlyfire.firefreeze.objects.FreezeProfile;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.onlyfire.firefreeze.utils.ColorUtil;
import java.util.HashMap;
import me.onlyfire.firefreeze.tasks.FreezeMainTask;
import me.onlyfire.firefreeze.objects.FreezeTag;
import me.onlyfire.firefreeze.tasks.AnydeskTask;
import me.onlyfire.firefreeze.scoreboard.FreezeBoard;
import java.util.UUID;
import java.util.Map;
import me.onlyfire.firefreeze.backend.SQLConnection;
import me.onlyfire.firefreeze.utils.FireFreezeUpdater;
import me.onlyfire.firefreeze.config.FireFreezeConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class Firefreeze extends JavaPlugin
{
    private static Firefreeze instance;
    private FireFreezeConfiguration configFile;
    private FireFreezeConfiguration messagesFile;
    private FireFreezeConfiguration locationFile;
    private FireFreezeConfiguration scoreboardFile;
    private FireFreezeUpdater updater;
    private SQLConnection connection;
    private Map<UUID, UUID> frozenPlayers;
    private Map<UUID, FreezeBoard.ScoreBoardUpdater> scoreboardPlayers;
    private Map<UUID, AnydeskTask> anydeskTask;
    private Map<UUID, FreezeTag> prefixSuffix;
    private FreezeMainTask mainTask;
    private String prefix;
    
    public Firefreeze() {
        this.frozenPlayers = new HashMap<UUID, UUID>();
        this.scoreboardPlayers = new HashMap<UUID, FreezeBoard.ScoreBoardUpdater>();
        this.anydeskTask = new HashMap<UUID, AnydeskTask>();
        this.prefixSuffix = new HashMap<UUID, FreezeTag>();
    }
    
    public static Firefreeze getInstance() {
        return Firefreeze.instance;
    }
    
    public void onEnable() {
        (Firefreeze.instance = this).setupStorage();
        this.loadCommandsAndListeners();
        this.prefix = ColorUtil.colorize(this.getMessagesFile().getString("prefix"));
        this.mainTask = new FreezeMainTask(this);
        this.updater = new FireFreezeUpdater(this, 77105);
        if (this.getConfigFile().getBoolean("other_settings.enable_autoupdater")) {
            Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)this, () -> this.updater.update(), 80L, 144000L);
        }
        this.mainTask.runTaskTimerAsynchronously((Plugin)this, 5L, 60L);
    }
    
    public void onDisable() {
        for (final FreezeProfile profiles : this.getAllPlayers()) {
            if (profiles.isFrozen() && profiles.getWhoFroze() != null) {
                profiles.forceUnfreeze(profiles.getWhoFroze());
            }
        }
        this.closeAll();
    }
    
    private void setupStorage() {
        this.configFile = new FireFreezeConfiguration("config.yml");
        this.messagesFile = new FireFreezeConfiguration("messages.yml");
        this.locationFile = new FireFreezeConfiguration("locations.yml");
        this.scoreboardFile = new FireFreezeConfiguration("scoreboard.yml");
        final String lowerCase = this.configFile.getString("storage_type").toLowerCase();
        switch (lowerCase) {
            case "sqlite": {
                try {
                    this.connection = new SQLConnection();
                }
                catch (final SQLException | ClassNotFoundException ex) {
                    this.getServer().getConsoleSender().sendMessage("§c[FireFreeze] Could not connect to the sqlite database!");
                    ex.printStackTrace();
                }
                break;
            }
            case "mysql": {
                try {
                    this.connection = new SQLConnection(this.configFile.getString("mysql_configuration.host"), this.configFile.getString("mysql_configuration.port"), this.configFile.getString("mysql_configuration.user"), this.configFile.getString("mysql_configuration.password"), this.configFile.getString("mysql_configuration.database"));
                }
                catch (final ClassNotFoundException | SQLException e) {
                    this.getServer().getConsoleSender().sendMessage("§c[FireFreeze] Could not connect to the mysql database!");
                    e.printStackTrace();
                }
                break;
            }
            default: {
                this.getServer().getConsoleSender().sendMessage("§c[FireFreeze] Could not find correct database! Be sure to use sqlite or mysql in the config!");
                this.onDisable();
                break;
            }
        }
        this.getServer().getConsoleSender().sendMessage("§a[FireFreeze] Connection estabilished!");
    }
    
    private void loadCommandsAndListeners() {
        this.getCommand("freeze").setExecutor((CommandExecutor)new FreezeCommand(this));
        this.getCommand("freezehistory").setExecutor((CommandExecutor)new FreezeHistoryCommand(this));
        this.getCommand("unfreeze").setExecutor((CommandExecutor)new UnfreezeCommand(this));
        this.getCommand("firefreeze").setExecutor((CommandExecutor)new MainCommand(this));
        this.getServer().getPluginManager().registerEvents((Listener)new FreezeListener(this), (Plugin)this);
    }
    
    private void closeAll() {
        if (this.mainTask != null) {
            this.mainTask.cancel();
        }
        try {
            if (this.connection != null) {
                this.connection.close();
            }
        }
        catch (final SQLException ex) {
            this.getServer().getConsoleSender().sendMessage("§c[FireFreeze] Could not stop SQL process!");
            ex.printStackTrace();
        }
    }
    
    public List<FreezeProfile> getAllPlayers() {
        final List<FreezeProfile> list = new ArrayList<FreezeProfile>();
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final FreezeProfile profile = new FreezeProfile(player);
            list.add(profile);
        }
        return list;
    }
    
    public boolean newVersionCheck() {
        return !Bukkit.getVersion().equals("1.7") || !Bukkit.getVersion().equals("1.8");
    }
    
    @Generated
    public FireFreezeConfiguration getConfigFile() {
        return this.configFile;
    }
    
    @Generated
    public FireFreezeConfiguration getMessagesFile() {
        return this.messagesFile;
    }
    
    @Generated
    public FireFreezeConfiguration getLocationFile() {
        return this.locationFile;
    }
    
    @Generated
    public FireFreezeConfiguration getScoreboardFile() {
        return this.scoreboardFile;
    }
    
    @Generated
    public FireFreezeUpdater getUpdater() {
        return this.updater;
    }
    
    @Generated
    public SQLConnection getConnection() {
        return this.connection;
    }
    
    @Generated
    public Map<UUID, UUID> getFrozenPlayers() {
        return this.frozenPlayers;
    }
    
    @Generated
    public Map<UUID, FreezeBoard.ScoreBoardUpdater> getScoreboardPlayers() {
        return this.scoreboardPlayers;
    }
    
    @Generated
    public Map<UUID, AnydeskTask> getAnydeskTask() {
        return this.anydeskTask;
    }
    
    @Generated
    public Map<UUID, FreezeTag> getPrefixSuffix() {
        return this.prefixSuffix;
    }
    
    @Generated
    public FreezeMainTask getMainTask() {
        return this.mainTask;
    }
    
    @Generated
    public String getPrefix() {
        return this.prefix;
    }
}
