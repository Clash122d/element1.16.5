// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import me.ebonjaeger.perworldinventory.configuration.PluginSettings;
import me.ebonjaeger.perworldinventory.configuration.PlayerSettings;
import me.ebonjaeger.perworldinventory.permission.PlayerPermission;
import java.util.UUID;
import org.bukkit.entity.HumanEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.GameMode;
import me.ebonjaeger.perworldinventory.Group;
import java.util.concurrent.ExecutionException;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import java.io.File;
import org.bukkit.plugin.PluginManager;
import me.ebonjaeger.perworldinventory.service.EconomyService;
import me.ebonjaeger.perworldinventory.GroupManager;
import me.ebonjaeger.perworldinventory.data.PlayerProfile;
import me.ebonjaeger.perworldinventory.data.ProfileKey;
import com.google.common.cache.Cache;
import me.ebonjaeger.perworldinventory.data.ProfileFactory;
import me.ebonjaeger.perworldinventory.data.DataSource;
import me.ebonjaeger.perworldinventory.data.ProfileManager;
import me.ebonjaeger.perworldinventory.configuration.Settings;
import me.ebonjaeger.perworldinventory.api.PerWorldInventoryAPI;
import me.ebonjaeger.perworldinventory.PerWorldInventory;
import org.bukkit.plugin.Plugin;

public class PerWorldInventoryHook
{
    final Plugin plugin;
    private PerWorldInventory perWorldInventory;
    private PerWorldInventoryAPI api;
    private Settings settings;
    private ProfileManager profileManager;
    private DataSource dataSource;
    private ProfileFactory profileFactory;
    private Cache<ProfileKey, PlayerProfile> profileCache;
    private GroupManager groupManager;
    private EconomyService economyService;
    
    public PerWorldInventoryHook(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    public boolean trySetup() {
        final PluginManager pluginManager = this.plugin.getServer().getPluginManager();
        final Plugin pwi = pluginManager.getPlugin("PerWorldInventory");
        final boolean success = pwi != null && pwi.isEnabled();
        if (success) {
            this.perWorldInventory = (PerWorldInventory)pwi;
            this.api = this.perWorldInventory.getApi();
            this.getGroupManager().loadGroups();
        }
        return success;
    }
    
    public boolean managesEitherInventory() {
        return this.pwiManagedInventories() || this.pwiManagedEnderChests();
    }
    
    protected PerWorldInventoryAPI getPerWorldInventoryAPI() {
        return this.api;
    }
    
    protected Settings getSettings() {
        if (this.settings != null) {
            return this.settings;
        }
        try {
            final Field field = PerWorldInventoryAPI.class.getDeclaredField("settings");
            field.setAccessible(true);
            return this.settings = (Settings)field.get(this.getPerWorldInventoryAPI());
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            return this.settings = Settings.Companion.create(new File(this.perWorldInventory.getDataFolder(), "config.yml"));
        }
    }
    
    protected GroupManager getGroupManager() {
        if (this.groupManager != null) {
            return this.groupManager;
        }
        try {
            final Field field = PerWorldInventoryAPI.class.getDeclaredField("groupManager");
            field.setAccessible(true);
            return this.groupManager = (GroupManager)field.get(this.getPerWorldInventoryAPI());
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected ProfileManager getProfileManager() {
        if (this.profileManager != null) {
            return this.profileManager;
        }
        try {
            final Field field = PerWorldInventoryAPI.class.getDeclaredField("profileManager");
            field.setAccessible(true);
            return this.profileManager = (ProfileManager)field.get(this.api);
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected DataSource getDataSource() {
        if (this.dataSource != null) {
            return this.dataSource;
        }
        try {
            final Field field = ProfileManager.class.getDeclaredField("dataSource");
            field.setAccessible(true);
            return this.dataSource = (DataSource)field.get(this.getProfileManager());
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected EconomyService getEconomyService() {
        if (this.economyService != null) {
            return this.economyService;
        }
        try {
            final Field field = ProfileManager.class.getDeclaredField("economyService");
            field.setAccessible(true);
            return this.economyService = (EconomyService)field.get(this.getProfileManager());
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected ProfileFactory getProfileFactory() {
        if (this.profileFactory != null) {
            return this.profileFactory;
        }
        try {
            final Field field = ProfileManager.class.getDeclaredField("profileFactory");
            field.setAccessible(true);
            return this.profileFactory = (ProfileFactory)field.get(this.getProfileManager());
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected Cache<ProfileKey, PlayerProfile> getProfileCache() {
        if (this.profileCache != null) {
            return this.profileCache;
        }
        try {
            final Field field = ProfileManager.class.getDeclaredField("profileCache");
            field.setAccessible(true);
            return this.profileCache = (Cache<ProfileKey, PlayerProfile>)field.get(this.getProfileManager());
        }
        catch (final IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public PlayerProfile getOrCreateProfile(final Player player, final ProfileKey profileKey) {
        final Cache<ProfileKey, PlayerProfile> cache = this.getProfileCache();
        try {
            return (PlayerProfile)cache.get((Object)profileKey, () -> {
                final PlayerProfile loaded = this.getDataSource().getPlayer(profileKey, player);
                if (loaded != null) {
                    return loaded;
                }
                else {
                    return this.getProfileFactory().create(player);
                }
            });
        }
        catch (final ExecutionException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public PlayerProfile getOrCreateProfile(final Player player, final Group group, GameMode gameMode) {
        if (!this.pwiInventoriesPerGameMode()) {
            gameMode = GameMode.SURVIVAL;
        }
        final ProfileKey profileKey = new ProfileKey(player.getUniqueId(), group, gameMode);
        return this.getOrCreateProfile(player, profileKey);
    }
    
    @Nullable
    public Group getGroupByName(final String group) {
        return this.getPerWorldInventoryAPI().getGroup(group);
    }
    
    @NotNull
    public Group getGroupForWorld(final String world) {
        return this.getPerWorldInventoryAPI().getGroupFromWorld(world);
    }
    
    public boolean worldsShareInventory(final String world1, final String world2) {
        return this.getPerWorldInventoryAPI().canWorldsShare(world1, world2);
    }
    
    public ProfileKey getActiveProfileKey(final HumanEntity player) {
        final GameMode gameMode = this.pwiInventoriesPerGameMode() ? player.getGameMode() : GameMode.SURVIVAL;
        final Group group = this.getGroupForWorld(player.getWorld().getName());
        final UUID uuid = player.getUniqueId();
        return new ProfileKey(uuid, group, gameMode);
    }
    
    public boolean isMatchedByProfile(final HumanEntity player, final ProfileKey profileKey) {
        return this.isMatchedByProfile(player.getUniqueId(), player.getWorld().getName(), player.getGameMode(), profileKey);
    }
    
    public boolean isMatchedByProfile(final UUID playerId, final Group group, final GameMode gameMode, final ProfileKey profileKey) {
        return profileKey.getUuid().equals(playerId) && profileKey.getGroup().getWorlds().equals(group.getWorlds()) && (!this.pwiInventoriesPerGameMode() || profileKey.getGameMode() == gameMode);
    }
    
    public boolean isMatchedByProfile(final UUID playerId, final String world, final GameMode gameMode, final ProfileKey profileKey) {
        return profileKey.getUuid().equals(playerId) && profileKey.getGroup().getWorlds().contains(world) && (!this.pwiInventoriesPerGameMode() || profileKey.getGameMode() == gameMode);
    }
    
    public boolean isWorldManagedByPWI(final String world) {
        return this.pwiUnmanagedWorldsSameGroup() || this.getGroupManager().getGroups().values().stream().anyMatch(g -> g.getWorlds().contains(world));
    }
    
    public boolean isGroupManagedByPWI(final String group) {
        final Group g = this.getGroupByName(group);
        return g != null && this.isGroupManagedByPWI(g);
    }
    
    public boolean isGroupManagedByPWI(final Group group) {
        return group.getConfigured();
    }
    
    public boolean bypassesGameModeChange(final Player player) {
        return !this.pwiBypassDisabled() && player.hasPermission(PlayerPermission.BYPASS_GAMEMODE.getNode());
    }
    
    public boolean bypassesWorldChange(final Player player) {
        return !this.pwiBypassDisabled() && player.hasPermission(PlayerPermission.BYPASS_WORLDS.getNode());
    }
    
    public boolean pwiManagedInventories() {
        return (boolean)this.getSettings().getProperty(PlayerSettings.LOAD_INVENTORY);
    }
    
    public boolean pwiManagedEnderChests() {
        return (boolean)this.getSettings().getProperty(PlayerSettings.LOAD_ENDER_CHEST);
    }
    
    public boolean pwiBypassDisabled() {
        return (boolean)this.getSettings().getProperty(PluginSettings.DISABLE_BYPASS);
    }
    
    public boolean pwiInventoriesPerGameMode() {
        return (boolean)this.getSettings().getProperty(PluginSettings.SEPARATE_GM_INVENTORIES);
    }
    
    public boolean pwiUnmanagedWorldsSameGroup() {
        return (boolean)this.getSettings().getProperty(PluginSettings.SHARE_IF_UNCONFIGURED);
    }
    
    public boolean pwiLoadDataOnJoin() {
        return (boolean)this.getSettings().getProperty(PluginSettings.LOAD_DATA_ON_JOIN);
    }
}
