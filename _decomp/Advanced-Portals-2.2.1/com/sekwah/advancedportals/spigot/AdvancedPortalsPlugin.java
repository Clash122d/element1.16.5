// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot;

import com.sekwah.advancedportals.core.warphandler.Tag;
import com.sekwah.advancedportals.spigot.tags.ConditionsTag;
import com.sekwah.advancedportals.spigot.importer.LegacyImporter;
import java.io.File;
import org.bukkit.scheduler.BukkitScheduler;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import com.sekwah.advancedportals.core.module.AdvancedPortalsModule;
import java.util.regex.Matcher;
import com.sekwah.advancedportals.core.commands.SubCommand;
import com.sekwah.advancedportals.spigot.commands.subcommands.portal.ImportPortalSubCommand;
import com.sekwah.advancedportals.spigot.warpeffects.SpigotWarpEffects;
import java.util.Objects;
import com.sekwah.advancedportals.core.util.GameScheduler;
import org.bukkit.event.Listener;
import com.sekwah.advancedportals.spigot.connector.command.SpigotCommandRegister;
import com.sekwah.advancedportals.core.connector.commands.CommandRegister;
import com.sekwah.advancedportals.core.connector.containers.ServerContainer;
import com.sekwah.advancedportals.core.util.InfoLogger;
import com.sekwah.advancedportals.spigot.connector.container.SpigotServerContainer;
import java.util.regex.Pattern;
import com.sekwah.advancedportals.core.permissions.Permissions;
import org.bukkit.plugin.Plugin;
import com.sekwah.advancedportals.spigot.metrics.Metrics;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.services.PortalServices;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.DestinationServices;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import org.bukkit.plugin.java.JavaPlugin;

public class AdvancedPortalsPlugin extends JavaPlugin
{
    private AdvancedPortalsCore portalsCore;
    @Inject
    DestinationServices destinationServices;
    @Inject
    PortalServices portalServices;
    @Inject
    ConfigRepository configRepo;
    private static AdvancedPortalsPlugin instance;
    
    public static AdvancedPortalsPlugin getInstance() {
        return AdvancedPortalsPlugin.instance;
    }
    
    public AdvancedPortalsPlugin() {
        AdvancedPortalsPlugin.instance = this;
    }
    
    public void onEnable() {
        new Metrics((Plugin)this);
        Permissions.hasPermissionManager = true;
        final String mcVersion = this.getServer().getVersion();
        final Pattern pattern = Pattern.compile("\\(MC: ([\\d.]+)\\)");
        final Matcher matcher = pattern.matcher(mcVersion);
        final SpigotServerContainer serverContainer = new SpigotServerContainer(this.getServer());
        this.portalsCore = new AdvancedPortalsCore(matcher.find() ? matcher.group(1) : "0.0.0", this.getDataFolder(), new SpigotInfoLogger(this), serverContainer);
        final AdvancedPortalsModule module = this.portalsCore.getModule();
        module.addInstanceBinding((Class<SpigotCommandRegister>)CommandRegister.class, new SpigotCommandRegister(this));
        final Injector injector = module.getInjector();
        injector.injectMembers(this);
        injector.injectMembers(this.portalsCore);
        injector.injectMembers(serverContainer);
        final Listeners listeners = injector.getInstance(Listeners.class);
        injector.injectMembers(listeners);
        this.getServer().getPluginManager().registerEvents((Listener)listeners, (Plugin)this);
        final GameScheduler scheduler = injector.getInstance(GameScheduler.class);
        final BukkitScheduler scheduler2 = this.getServer().getScheduler();
        final GameScheduler obj = scheduler;
        Objects.requireNonNull(obj);
        scheduler2.scheduleSyncRepeatingTask((Plugin)this, obj::tick, 1L, 1L);
        final SpigotWarpEffects warpEffects = new SpigotWarpEffects();
        injector.injectMembers(warpEffects);
        warpEffects.registerEffects();
        this.portalsCore.onEnable();
        this.portalsCore.registerPortalCommand("import", new ImportPortalSubCommand(), new String[0]);
        this.checkAndCreateConfig();
        this.registerPlaceholderAPI();
    }
    
    private void checkAndCreateConfig() {
        if (!this.getDataFolder().exists()) {
            this.getDataFolder().mkdirs();
        }
        final File destiFile = new File(this.getDataFolder(), "destinations.yml");
        final File destiFolder = new File(this.getDataFolder(), "desti");
        if (destiFile.exists() && !destiFolder.exists()) {
            destiFolder.mkdirs();
            this.getLogger().info("Importing old destinations from destinations.yml");
            LegacyImporter.importDestinations(this.destinationServices);
        }
        final File portalFile = new File(this.getDataFolder(), "portals.yml");
        final File portalFolder = new File(this.getDataFolder(), "portals");
        if (portalFile.exists() && !portalFolder.exists()) {
            portalFolder.mkdirs();
            this.getLogger().info("Importing old portals from portals.yml");
            LegacyImporter.importPortals(this.portalServices);
        }
        final File configFile = new File(this.getDataFolder(), "config.yml");
        final File configYamlFile = new File(this.getDataFolder(), "config.yaml");
        if (configFile.exists() && !configYamlFile.exists()) {
            LegacyImporter.importConfig(this.configRepo);
        }
    }
    
    public void onDisable() {
        this.portalsCore.onDisable();
    }
    
    public void registerPlaceholderAPI() {
        if (this.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            AdvancedPortalsCore.getInstance().getTagRegistry().registerTag(new ConditionsTag());
        }
    }
}
