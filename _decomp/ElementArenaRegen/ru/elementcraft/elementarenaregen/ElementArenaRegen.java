// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen;

import lombok.Generated;
import org.bukkit.command.CommandExecutor;
import ru.elementcraft.elementarenaregen.commands.CommandElementArenaRegenExecutor;
import org.bukkit.event.Listener;
import ru.elementcraft.elementarenaregen.listeners.PlayerListener;
import java.time.Duration;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementarenaregen.region.Zone;
import ru.elementcraft.elementarenaregen.managers.ZoneManager;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementArenaRegen extends JavaPlugin
{
    private static ElementArenaRegen instance;
    private ConfigManager configManager;
    private ZoneManager zoneManager;
    private Zone zone;
    
    public static ElementArenaRegen getInstance() {
        return ElementArenaRegen.instance;
    }
    
    public void onEnable() {
        ElementArenaRegen.instance = this;
        (this.configManager = new ConfigManager()).load(this);
        (this.zoneManager = new ZoneManager((Plugin)this)).load();
        (this.zone = this.zoneManager.registerZone("arena").setRegenDelay(Duration.ofSeconds(this.configManager.getTime())).setBlocksPerTick(this.configManager.getBlockPerTick())).load();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configManager, this.zoneManager), (Plugin)this);
        this.getCommand("elementarenaregen").setExecutor((CommandExecutor)new CommandElementArenaRegenExecutor(this.configManager, this));
        this.getLogger().info("\u041f\u043b\u0430\u0433\u0438\u043d \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u043f\u0443\u0449\u0435\u043d.");
    }
    
    public void onDisable() {
        this.zoneManager.unload();
        this.getLogger().info("\u041f\u043b\u0430\u0433\u0438\u043d \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d.");
    }
    
    @Generated
    public ConfigManager getConfigManager() {
        return this.configManager;
    }
    
    @Generated
    public ZoneManager getZoneManager() {
        return this.zoneManager;
    }
    
    @Generated
    public Zone getZone() {
        return this.zone;
    }
}
