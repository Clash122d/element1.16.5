// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared;

import org.yaml.snakeyaml.error.YAMLException;
import me.neznamy.tab.shared.features.interfaces.Feature;
import java.util.Iterator;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import me.neznamy.tab.shared.features.PlaceholderManager;
import me.neznamy.tab.shared.config.Configs;
import me.neznamy.tab.shared.packets.PacketBuilder;
import me.neznamy.tab.shared.permission.PermissionPlugin;
import me.neznamy.tab.shared.cpu.CPUManager;
import me.neznamy.tab.shared.command.DisabledCommand;
import me.neznamy.tab.shared.command.TabCommand;
import me.neznamy.tab.api.TabPlayer;
import java.util.UUID;
import java.util.Map;

public class TAB
{
    private static TAB instance;
    public static final String pluginVersion = "2.8.11-pre3";
    public final Map<UUID, TabPlayer> data;
    public final TabCommand command;
    public final DisabledCommand disabledCommand;
    private Platform platform;
    private CPUManager cpu;
    private ErrorManager errorManager;
    private PermissionPlugin permissionPlugin;
    private FeatureManager featureManager;
    public String brokenFile;
    private PacketBuilder packetBuilder;
    private Configs configuration;
    public boolean debugMode;
    private boolean disabled;
    private PlaceholderManager placeholderManager;
    
    public TAB(final Platform platform, final PacketBuilder packetBuilder) {
        this.data = new ConcurrentHashMap<UUID, TabPlayer>();
        this.disabledCommand = new DisabledCommand();
        this.brokenFile = "-";
        this.platform = platform;
        this.packetBuilder = packetBuilder;
        this.command = new TabCommand(this);
    }
    
    public boolean isPremium() {
        return false;
    }
    
    public Collection<TabPlayer> getPlayers() {
        return this.data.values();
    }
    
    public TabPlayer getPlayer(final String name) {
        for (final TabPlayer p : this.data.values()) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }
    
    public TabPlayer getPlayer(final UUID uniqueId) {
        return this.data.get(uniqueId);
    }
    
    public TabPlayer getPlayerByTablistUUID(final UUID tablistId) {
        for (final TabPlayer p : this.data.values()) {
            if (p.getTablistUUID().toString().equals(tablistId.toString())) {
                return p;
            }
        }
        return null;
    }
    
    public void print(final char color, final String message) {
        this.platform.sendConsoleMessage("&" + color + "[TAB] " + message, true);
    }
    
    public void debug(final String message) {
        if (this.debugMode) {
            this.platform.sendConsoleMessage("&9[TAB DEBUG] " + message, true);
        }
    }
    
    public void load() {
        try {
            final long time = System.currentTimeMillis();
            this.errorManager = new ErrorManager(this);
            this.cpu = new CPUManager(this.errorManager);
            this.featureManager = new FeatureManager(this);
            (this.configuration = new Configs(this)).loadFiles();
            this.setPermissionPlugin(this.platform.detectPermissionPlugin());
            this.placeholderManager = new PlaceholderManager(this);
            this.featureManager.registerFeature("placeholders", this.placeholderManager);
            this.platform.loadFeatures();
            this.featureManager.load();
            this.getPlayers().forEach(p -> p.markAsLoaded());
            this.errorManager.printConsoleWarnCount();
            this.print('a', "Enabled in " + (System.currentTimeMillis() - time) + "ms");
            this.platform.callLoadEvent();
            this.disabled = false;
        }
        catch (final YAMLException e) {
            this.print('c', "Did not enable due to a broken configuration file.");
            this.disabled = true;
        }
        catch (final Throwable e2) {
            this.errorManager.criticalError("Failed to enable. Did you just invent a new way to break the plugin by misconfiguring it?", e2);
            this.disabled = true;
        }
    }
    
    public void unload() {
        if (this.disabled) {
            return;
        }
        try {
            final long time = System.currentTimeMillis();
            this.cpu.cancelAllTasks();
            this.featureManager.unload();
            this.data.clear();
            this.platform.sendConsoleMessage("&a[TAB] Disabled in " + (System.currentTimeMillis() - time) + "ms", true);
        }
        catch (final Throwable e) {
            this.errorManager.criticalError("Failed to disable", e);
        }
    }
    
    public void addPlayer(final TabPlayer player) {
        this.data.put(player.getUniqueId(), player);
    }
    
    public void removePlayer(final TabPlayer player) {
        this.data.remove(player.getUniqueId());
    }
    
    public static TAB getInstance() {
        return TAB.instance;
    }
    
    public static void setInstance(final TAB instance) {
        TAB.instance = instance;
    }
    
    public FeatureManager getFeatureManager() {
        return this.featureManager;
    }
    
    public Platform getPlatform() {
        return this.platform;
    }
    
    public CPUManager getCPUManager() {
        return this.cpu;
    }
    
    public PacketBuilder getPacketBuilder() {
        return this.packetBuilder;
    }
    
    public ErrorManager getErrorManager() {
        return this.errorManager;
    }
    
    public PermissionPlugin getPermissionPlugin() {
        return this.permissionPlugin;
    }
    
    public void setPermissionPlugin(final PermissionPlugin permissionPlugin) {
        this.permissionPlugin = permissionPlugin;
    }
    
    public String getPluginVersion() {
        return "2.8.11-pre3";
    }
    
    public Configs getConfiguration() {
        return this.configuration;
    }
    
    public boolean isDisabled() {
        return this.disabled;
    }
    
    public PlaceholderManager getPlaceholderManager() {
        return this.placeholderManager;
    }
}
