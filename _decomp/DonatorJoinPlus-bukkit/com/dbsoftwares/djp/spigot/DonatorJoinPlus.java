// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot;

import org.bukkit.entity.Player;
import com.dbsoftwares.djp.spigot.utils.SpigotUtils;
import com.dbsoftwares.djp.user.User;
import java.util.UUID;
import be.dieterblancke.configuration.api.ISection;
import java.io.IOException;
import java.io.File;
import java.sql.SQLException;
import org.bukkit.plugin.RegisteredServiceProvider;
import com.dbsoftwares.djp.library.Library;
import java.util.logging.Level;
import com.dbsoftwares.djp.storage.managers.FileStorageManager;
import com.dbsoftwares.commandapi.command.SpigotCommand;
import com.dbsoftwares.djp.spigot.commands.DJCommand;
import com.dbsoftwares.commandapi.CommandManager;
import com.dbsoftwares.djp.spigot.listeners.SlotListener;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import com.dbsoftwares.djp.spigot.listeners.PlayerListener;
import org.bukkit.Bukkit;
import com.dbsoftwares.djp.library.StandardLibrary;
import com.dbsoftwares.djp.DonatorJoinCore;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import com.dbsoftwares.djp.spigot.slots.SlotResizer;
import be.dieterblancke.configuration.api.IConfiguration;
import com.dbsoftwares.djp.storage.AbstractStorageManager;
import net.milkbowl.vault.permission.Permission;
import com.dbsoftwares.djp.spigot.slots.SlotLimit;
import com.dbsoftwares.djp.spigot.data.RankData;
import java.util.List;
import com.dbsoftwares.djp.DonatorJoinBase;
import org.bukkit.plugin.java.JavaPlugin;

public class DonatorJoinPlus extends JavaPlugin implements DonatorJoinBase
{
    private final List<RankData> rankData;
    private final List<SlotLimit> slotLimits;
    private Permission permission;
    private boolean disableJoinMessage;
    private boolean disableQuitMessage;
    private boolean usePriorities;
    private boolean usePermissions;
    private AbstractStorageManager storage;
    private IConfiguration configuration;
    private SlotResizer slotResizer;
    private IConfiguration messages;
    
    public DonatorJoinPlus() {
        this.rankData = Lists.newArrayList();
        this.slotLimits = Lists.newArrayList();
    }
    
    public static DonatorJoinPlus i() {
        return (DonatorJoinPlus)getPlugin((Class)DonatorJoinPlus.class);
    }
    
    public void onEnable() {
        DonatorJoinCore.setInstance(this);
        this.loadConfig();
        this.loadMessages();
        for (final StandardLibrary standardLibrary : StandardLibrary.values()) {
            final Library library = standardLibrary.getLibrary();
            if (library.isToLoad()) {
                library.load();
            }
        }
        this.slotResizer = new SlotResizer();
        this.loadConfig();
        final RegisteredServiceProvider<Permission> permissionProvider = (RegisteredServiceProvider<Permission>)Bukkit.getServicesManager().getRegistration((Class)Permission.class);
        if (permissionProvider != null) {
            this.permission = (Permission)permissionProvider.getProvider();
        }
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new SlotListener(), (Plugin)this);
        CommandManager.getInstance().registerCommand(new DJCommand());
        final String typeString = this.configuration.getString("storage.type").toUpperCase();
        AbstractStorageManager.StorageType type;
        try {
            if (typeString.contains(":")) {
                type = AbstractStorageManager.StorageType.valueOf(typeString.split(":")[0]);
            }
            else {
                type = AbstractStorageManager.StorageType.valueOf(typeString);
            }
        }
        catch (final IllegalArgumentException e) {
            type = AbstractStorageManager.StorageType.MYSQL;
        }
        try {
            (this.storage = (typeString.contains(":") ? type.getManager().getConstructor(String.class).newInstance(typeString.split(":")[1]) : ((AbstractStorageManager)type.getManager().getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0])))).initializeStorage();
            if (this.storage instanceof final FileStorageManager fileStorageManager) {
                fileStorageManager.convert();
            }
        }
        catch (final Exception e2) {
            this.getLogger().log(Level.SEVERE, "An error occured", e2);
        }
    }
    
    public void onDisable() {
        try {
            this.storage.close();
        }
        catch (final SQLException e) {
            this.getLogger().log(Level.SEVERE, "An error occured", e);
        }
    }
    
    public void loadConfig() {
        if (this.configuration == null) {
            final File configFile = new File(this.getDataFolder(), "config.yml");
            if (!configFile.exists()) {
                IConfiguration.createDefaultFile(this.getResource("config.yml"), configFile);
            }
            this.configuration = IConfiguration.loadYamlConfiguration(configFile);
        }
        else {
            try {
                this.configuration.reload();
            }
            catch (final IOException e) {
                this.getLogger().log(Level.SEVERE, "An error occured", e);
                return;
            }
        }
        this.rankData.clear();
        this.slotLimits.clear();
        if (this.configuration.exists("ranks")) {
            final List<ISection> ranks = this.configuration.getSectionList("ranks");
            ranks.forEach(section -> {
                final RankData data = new RankData();
                data.fromSection(section);
                this.rankData.add(data);
                return;
            });
            this.rankData.sort((o1, o2) -> Integer.compare(o2.getPriority(), o1.getPriority()));
        }
        if (this.configuration.getBoolean("slotforcer.enabled")) {
            SlotLimit.resetCounter();
            this.configuration.getSectionList("slotforcer.limits").forEach(section -> this.slotLimits.add(new SlotLimit(section)));
            this.slotLimits.sort((o1, o2) -> Integer.compare(o2.getLimit(), o1.getLimit()));
        }
        this.disableJoinMessage = this.configuration.getBoolean("joinmessage");
        this.disableQuitMessage = this.configuration.getBoolean("quitmessage");
        this.usePriorities = this.configuration.getBoolean("usepriorities");
        this.usePermissions = this.configuration.getBoolean("usepermissions");
    }
    
    public void loadMessages() {
        if (this.messages == null) {
            final File messagesFile = new File(this.getDataFolder(), "messages.yml");
            if (!messagesFile.exists()) {
                IConfiguration.createDefaultFile(this.getResource("messages.yml"), messagesFile);
                this.messages = IConfiguration.loadYamlConfiguration(messagesFile);
            }
            else {
                this.messages = IConfiguration.loadYamlConfiguration(messagesFile);
                final IConfiguration defaultMessages = IConfiguration.loadYamlConfiguration(this.getResource("messages.yml"));
                try {
                    this.messages.copyDefaults(defaultMessages);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
        else {
            try {
                this.messages.reload();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public boolean isDebugMode() {
        return this.configuration.exists("debug") && this.configuration.getBoolean("debug");
    }
    
    public void debug(final String message) {
        if (this.isDebugMode()) {
            this.getLogger().info(message);
        }
    }
    
    public User getUser(final UUID uuid) {
        final Player player = Bukkit.getPlayer(uuid);
        if (player == null) {
            return null;
        }
        return (User)SpigotUtils.getMetaData(player, "DJP_USER");
    }
    
    public String color(final String s) {
        return SpigotUtils.c(s);
    }
    
    public List<RankData> getRankData() {
        return this.rankData;
    }
    
    public List<SlotLimit> getSlotLimits() {
        return this.slotLimits;
    }
    
    public Permission getPermission() {
        return this.permission;
    }
    
    public boolean isDisableJoinMessage() {
        return this.disableJoinMessage;
    }
    
    public boolean isDisableQuitMessage() {
        return this.disableQuitMessage;
    }
    
    public boolean isUsePriorities() {
        return this.usePriorities;
    }
    
    public boolean isUsePermissions() {
        return this.usePermissions;
    }
    
    public AbstractStorageManager getStorage() {
        return this.storage;
    }
    
    public IConfiguration getConfiguration() {
        return this.configuration;
    }
    
    public SlotResizer getSlotResizer() {
        return this.slotResizer;
    }
    
    public IConfiguration getMessages() {
        return this.messages;
    }
}
