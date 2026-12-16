// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints;

import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSetting;
import java.util.Arrays;
import org.black_ixx.playerpoints.manager.LeaderboardManager;
import org.black_ixx.playerpoints.manager.ConversionManager;
import org.black_ixx.playerpoints.libs.rosegarden.manager.Manager;
import java.util.List;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.bukkit.event.Listener;
import org.black_ixx.playerpoints.listeners.VotifierListener;
import org.black_ixx.playerpoints.hook.PointsPlaceholderExpansion;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.black_ixx.playerpoints.listeners.PointsMessageListener;
import me.lokka30.treasury.api.economy.EconomyProvider;
import me.lokka30.treasury.api.common.service.ServiceRegistry;
import org.bukkit.plugin.Plugin;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.config.SettingKey;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractCommandManager;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractLocaleManager;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractDataManager;
import org.black_ixx.playerpoints.manager.CommandManager;
import org.black_ixx.playerpoints.manager.LocaleManager;
import org.black_ixx.playerpoints.manager.DataManager;
import org.black_ixx.playerpoints.treasury.PlayerPointsTreasuryLayer;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public class PlayerPoints extends RosePlugin
{
    private static PlayerPoints instance;
    private final PlayerPointsAPI api;
    private PlayerPointsVaultLayer vaultLayer;
    private PlayerPointsTreasuryLayer treasuryLayer;
    
    public PlayerPoints() {
        super(80745, 10234, DataManager.class, LocaleManager.class, CommandManager.class);
        PlayerPoints.instance = this;
        this.api = new PlayerPointsAPI(this);
    }
    
    public void enable() {
        if (SettingKey.VAULT.get() && Bukkit.getPluginManager().isPluginEnabled("Vault")) {
            this.vaultLayer = new PlayerPointsVaultLayer(this);
            ServicePriority priority = null;
            final String desiredPriority = SettingKey.VAULT_PRIORITY.get();
            for (final ServicePriority value : ServicePriority.values()) {
                if (value.name().equalsIgnoreCase(desiredPriority)) {
                    priority = value;
                    break;
                }
            }
            if (priority == null) {
                this.getLogger().warning("vault-priority value in the config.yml is invalid, defaulting to Low.");
                priority = ServicePriority.Low;
            }
            Bukkit.getServicesManager().register((Class)Economy.class, (Object)this.vaultLayer, (Plugin)this, priority);
        }
        if (SettingKey.TREASURY.get() && Bukkit.getPluginManager().isPluginEnabled("Treasury")) {
            this.treasuryLayer = new PlayerPointsTreasuryLayer(this);
            me.lokka30.treasury.api.common.service.ServicePriority priority2 = null;
            final String desiredPriority = SettingKey.TREASURY_PRIORITY.get();
            for (final me.lokka30.treasury.api.common.service.ServicePriority value2 : me.lokka30.treasury.api.common.service.ServicePriority.values()) {
                if (value2.name().equalsIgnoreCase(desiredPriority)) {
                    priority2 = value2;
                    break;
                }
            }
            if (priority2 == null) {
                this.getLogger().warning("treasury-priority value in the config.yml is invalid, defaulting to LOW.");
                priority2 = me.lokka30.treasury.api.common.service.ServicePriority.LOW;
            }
            ServiceRegistry.INSTANCE.registerService((Class)EconomyProvider.class, (Object)new PlayerPointsTreasuryLayer(this), this.getName(), priority2);
        }
        if (SettingKey.BUNGEECORD_SEND_UPDATES.get()) {
            Bukkit.getMessenger().registerOutgoingPluginChannel((Plugin)this, "BungeeCord");
            Bukkit.getMessenger().registerIncomingPluginChannel((Plugin)this, "BungeeCord", (PluginMessageListener)new PointsMessageListener(this));
        }
        this.getScheduler().runTask(() -> {
            if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                new PointsPlaceholderExpansion(this).register();
            }
            if (SettingKey.VOTE_ENABLED.get()) {
                final Plugin votifier = Bukkit.getPluginManager().getPlugin("Votifier");
                if (votifier != null) {
                    Bukkit.getPluginManager().registerEvents((Listener)new VotifierListener(this), (Plugin)this);
                }
                else {
                    this.getLogger().warning("The hook for Votifier was enabled, but it does not appear to be installed.");
                }
            }
        });
    }
    
    public void disable() {
        if (this.vaultLayer != null) {
            Bukkit.getServicesManager().unregister((Class)Economy.class, (Object)this.vaultLayer);
        }
        if (this.treasuryLayer != null) {
            ServiceRegistry.INSTANCE.unregister((Class)EconomyProvider.class, (Object)this.treasuryLayer);
        }
        if (SettingKey.BUNGEECORD_SEND_UPDATES.get()) {
            Bukkit.getMessenger().unregisterOutgoingPluginChannel((Plugin)this);
            Bukkit.getMessenger().unregisterIncomingPluginChannel((Plugin)this);
        }
    }
    
    @Override
    public void reload() {
        super.reload();
        PointsUtils.setCachedValues(this);
    }
    
    @Override
    protected List<Class<? extends Manager>> getManagerLoadPriority() {
        return (List<Class<? extends Manager>>)Arrays.asList(ConversionManager.class, LeaderboardManager.class);
    }
    
    @Override
    protected List<RoseSetting<?>> getRoseConfigSettings() {
        return SettingKey.getKeys();
    }
    
    @Override
    protected String[] getRoseConfigHeader() {
        return new String[] { "__________ __                           __________       __        __", "\\______   \\  | _____  ___ __  __________\\______   \\____ |__| _____/  |_  ______", " |     ___/  | \\__  \\<   |  |/ __ \\_  __ \\     ___/  _ \\|  |/    \\   __\\/  ___/", " |    |   |  |__/ __ \\\\___  \\  ___/|  | \\/    |  (  <_> )  |   |  \\  |  \\___ \\", " |____|   |____(____  / ____|\\___  >__|  |____|   \\____/|__|___|  /__| /____  >", "                    \\/\\/         \\/                             \\/          \\/" };
    }
    
    public static PlayerPoints getInstance() {
        return PlayerPoints.instance;
    }
    
    public PlayerPointsAPI getAPI() {
        return this.api;
    }
}
