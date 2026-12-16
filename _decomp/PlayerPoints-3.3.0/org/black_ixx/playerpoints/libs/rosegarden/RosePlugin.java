// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden;

import java.lang.reflect.Method;
import org.bukkit.plugin.ServicesManager;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.black_ixx.playerpoints.libs.rosegarden.objects.RosePluginData;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.RoseCommandWrapper;
import org.black_ixx.playerpoints.libs.rosegarden.command.rwd.RwdCommand;
import java.io.File;
import org.black_ixx.playerpoints.libs.rosegarden.scheduler.RoseScheduler;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Iterator;
import java.util.function.Consumer;
import org.black_ixx.playerpoints.libs.rosegarden.manager.PluginUpdateManager;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseSetting;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.lib.bstats.bukkit.Metrics;
import org.black_ixx.playerpoints.libs.rosegarden.utils.RoseGardenUtils;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Modifier;
import org.black_ixx.playerpoints.libs.rosegarden.config.RoseConfig;
import java.util.Deque;
import org.black_ixx.playerpoints.libs.rosegarden.manager.Manager;
import java.util.Map;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractCommandManager;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractLocaleManager;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractDataManager;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class RosePlugin extends JavaPlugin
{
    public static final String ROSEGARDEN_VERSION = "1.4.6";
    private final int spigotId;
    private final int bStatsId;
    private final Class<? extends AbstractDataManager> dataManagerClass;
    private final Class<? extends AbstractLocaleManager> localeManagerClass;
    private final Class<? extends AbstractCommandManager> commandManagerClass;
    private final Map<Class<? extends Manager>, Manager> managers;
    private final Deque<Class<? extends Manager>> managerInitializationStack;
    private RoseConfig roseConfig;
    private boolean firstInitialization;
    private boolean firstToRegister;
    
    public RosePlugin(final int spigotId, final int bStatsId, final Class<? extends AbstractDataManager> dataManagerClass, final Class<? extends AbstractLocaleManager> localeManagerClass, final Class<? extends AbstractCommandManager> commandManagerClass) {
        this.firstInitialization = true;
        this.firstToRegister = false;
        if (dataManagerClass != null && Modifier.isAbstract(dataManagerClass.getModifiers())) {
            throw new IllegalArgumentException("dataManagerClass cannot be abstract");
        }
        if (localeManagerClass != null && Modifier.isAbstract(localeManagerClass.getModifiers())) {
            throw new IllegalArgumentException("localeManagerClass cannot be abstract");
        }
        if (commandManagerClass != null && Modifier.isAbstract(commandManagerClass.getModifiers())) {
            throw new IllegalArgumentException("commandManagerClass cannot be abstract");
        }
        this.spigotId = spigotId;
        this.bStatsId = bStatsId;
        this.dataManagerClass = dataManagerClass;
        this.localeManagerClass = localeManagerClass;
        this.commandManagerClass = commandManagerClass;
        this.managers = new ConcurrentHashMap<Class<? extends Manager>, Manager>();
        this.managerInitializationStack = new ConcurrentLinkedDeque<Class<? extends Manager>>();
    }
    
    public void onLoad() {
        this.getLogger().info("Initializing using RoseGarden v1.4.6");
        if (!RoseGardenUtils.isRelocated()) {
            RoseGardenUtils.getLogger().severe("=====================================================");
            RoseGardenUtils.getLogger().severe("DEVELOPER ERROR!!! RoseGarden has not been relocated!");
            RoseGardenUtils.getLogger().severe("=====================================================");
        }
    }
    
    public void onEnable() {
        if (this.bStatsId != -1) {
            final Metrics metrics = new Metrics(this, this.bStatsId);
            this.addCustomMetricsCharts(metrics);
        }
        this.injectService();
        this.getRoseConfig();
        this.reload();
        this.enable();
    }
    
    public void onDisable() {
        this.disable();
        this.disableManagers();
    }
    
    protected abstract void enable();
    
    protected abstract void disable();
    
    @NotNull
    protected abstract List<Class<? extends Manager>> getManagerLoadPriority();
    
    public boolean isLocalDatabaseOnly() {
        return false;
    }
    
    @NotNull
    protected List<RoseSetting<?>> getRoseConfigSettings() {
        return Collections.emptyList();
    }
    
    @NotNull
    protected String[] getRoseConfigHeader() {
        return new String[0];
    }
    
    protected void addCustomMetricsCharts(final Metrics metrics) {
    }
    
    public void reload() {
        this.disableManagers();
        if (this.roseConfig != null) {
            this.roseConfig.reload();
        }
        if (this.firstInitialization) {
            final List<Class<? extends Manager>> managerLoadPriority = new ArrayList<Class<? extends Manager>>();
            if (this.hasDataManager()) {
                managerLoadPriority.add(this.dataManagerClass);
            }
            if (this.hasLocaleManager()) {
                managerLoadPriority.add(this.localeManagerClass);
            }
            if (this.hasCommandManager()) {
                managerLoadPriority.add(this.commandManagerClass);
            }
            managerLoadPriority.addAll(this.getManagerLoadPriority());
            if (this.spigotId != -1) {
                managerLoadPriority.add(PluginUpdateManager.class);
            }
            managerLoadPriority.forEach(this::getManager);
        }
        else {
            final List<Class<? extends Manager>> initStack = new ArrayList<Class<? extends Manager>>(this.managerInitializationStack);
            Collections.reverse(initStack);
            for (final Class<? extends Manager> managerClass : initStack) {
                final Manager manager = this.managers.get(managerClass);
                try {
                    manager.reload();
                }
                catch (final Exception e) {
                    throw new ManagerLoadException(managerClass, e);
                }
            }
        }
        this.firstInitialization = false;
    }
    
    private void disableManagers() {
        for (final Class<? extends Manager> managerClass : this.managerInitializationStack) {
            final Manager manager = this.managers.get(managerClass);
            try {
                manager.disable();
            }
            catch (final Exception e) {
                throw new ManagerUnloadException(managerClass, e);
            }
        }
    }
    
    @NotNull
    public <T extends Manager> T getManager(final Class<T> managerClass) {
        final Class<? extends Manager> lookupClass = this.remapAbstractManagerClasses(managerClass);
        final AtomicBoolean initialized = new AtomicBoolean();
        final T manager = (T)this.managers.computeIfAbsent(lookupClass, key -> {
            try {
                return (Manager)lookupClass.getConstructor(RosePlugin.class).newInstance(this);
            }
            catch (final Exception e2) {
                throw new ManagerInitializationException(lookupClass, e2);
            }
            finally {
                initialized.set(true);
            }
        });
        if (initialized.get()) {
            try {
                manager.reload();
            }
            catch (final Exception e) {
                throw new ManagerLoadException(lookupClass, e);
            }
            finally {
                this.managerInitializationStack.push(lookupClass);
            }
        }
        return manager;
    }
    
    protected <T extends Manager> Class<? extends Manager> remapAbstractManagerClasses(final Class<T> managerClass) {
        Class<? extends Manager> lookupClass;
        if (this.hasDataManager() && managerClass == AbstractDataManager.class) {
            lookupClass = this.dataManagerClass;
        }
        else if (this.hasLocaleManager() && managerClass == AbstractLocaleManager.class) {
            lookupClass = this.localeManagerClass;
        }
        else if (this.hasCommandManager() && managerClass == AbstractCommandManager.class) {
            lookupClass = this.commandManagerClass;
        }
        else {
            lookupClass = managerClass;
        }
        return lookupClass;
    }
    
    public final RoseScheduler getScheduler() {
        return RoseScheduler.getInstance(this);
    }
    
    public final RoseConfig getRoseConfig() {
        if (this.roseConfig == null) {
            final List<RoseSetting<?>> settings = new ArrayList<RoseSetting<?>>();
            if (this.hasLocaleManager()) {
                settings.addAll(AbstractLocaleManager.SettingKey.getKeys());
            }
            settings.addAll(this.getRoseConfigSettings());
            if (this.hasDataManager() && !this.isLocalDatabaseOnly()) {
                settings.addAll(AbstractDataManager.SettingKey.getKeys());
            }
            final File file = new File(this.getDataFolder(), "config.yml");
            this.roseConfig = RoseConfig.builder(file).header(this.getRoseConfigHeader()).settings(settings).writeDefaultValueComments().build();
        }
        return this.roseConfig;
    }
    
    public final int getSpigotId() {
        return this.spigotId;
    }
    
    public final int getBStatsId() {
        return this.bStatsId;
    }
    
    public final boolean isFirstToRegister() {
        return this.firstToRegister;
    }
    
    private void injectService() {
        if (this.getLoadedRosePluginsData().isEmpty()) {
            this.firstToRegister = true;
            new RoseCommandWrapper("rosegarden", this.getRoseGardenDataFolder(), this, new RwdCommand(this)).register();
        }
        Bukkit.getServicesManager().register((Class)RosePlugin.class, (Object)this, (Plugin)this, ServicePriority.Normal);
    }
    
    @NotNull
    public final List<RosePluginData> getLoadedRosePluginsData() {
        final List<RosePluginData> data = new ArrayList<RosePluginData>();
        final ServicesManager servicesManager = Bukkit.getServicesManager();
        for (final Class<?> service : servicesManager.getKnownServices()) {
            try {
                final String roseGardenVersion = (String)service.getField("ROSEGARDEN_VERSION").get(null);
                final Method updateVersionMethod = service.getMethod("getUpdateVersion", (Class<?>[])new Class[0]);
                for (final RegisteredServiceProvider<?> provider : servicesManager.getRegistrations((Class)service)) {
                    final Plugin plugin = provider.getPlugin();
                    final String pluginName = plugin.getName();
                    final String pluginVersion = plugin.getDescription().getVersion();
                    final String website = plugin.getDescription().getWebsite();
                    final String updateVersion = (String)updateVersionMethod.invoke(plugin, new Object[0]);
                    data.add(new RosePluginData(pluginName, pluginVersion, updateVersion, website, roseGardenVersion));
                }
            }
            catch (final ReflectiveOperationException | ClassCastException ex) {}
        }
        return data;
    }
    
    @NotNull
    public final File getRoseGardenDataFolder() {
        final File configDir = new File(this.getDataFolder().getParentFile(), "RoseGarden");
        if (!configDir.exists()) {
            configDir.mkdirs();
        }
        return configDir;
    }
    
    @NotNull
    public final String getUpdateVersion() {
        return this.getManager(PluginUpdateManager.class).getUpdateVersion();
    }
    
    public final boolean hasDataManager() {
        return this.dataManagerClass != null;
    }
    
    public final boolean hasLocaleManager() {
        return this.localeManagerClass != null;
    }
    
    public final boolean hasCommandManager() {
        return this.commandManagerClass != null;
    }
    
    private static class ManagerLoadException extends RuntimeException
    {
        public ManagerLoadException(final Class<? extends Manager> managerClass, final Throwable cause) {
            super("Failed to load " + managerClass.getSimpleName(), cause);
        }
    }
    
    private static class ManagerUnloadException extends RuntimeException
    {
        public ManagerUnloadException(final Class<? extends Manager> managerClass, final Throwable cause) {
            super("Failed to unload " + managerClass.getSimpleName(), cause);
        }
    }
    
    private static class ManagerInitializationException extends RuntimeException
    {
        public ManagerInitializationException(final Class<? extends Manager> managerClass, final Throwable cause) {
            super("Failed to initialize " + managerClass.getSimpleName(), cause);
        }
    }
}
