// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpluginstats;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.elementpluginstats.commands.argument.PluginStatsTypeArgument;
import net.kyori.adventure.text.Component;
import ru.elementcraft.elementpluginstats.commands.ElementPluginStatsCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementpluginstats.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementpluginstats.config.ConfigurationWrapper;
import com.earth2me.essentials.Essentials;
import ru.elementcraft.elementpluginstats.repository.StatisticsRepository;
import ru.elementcraft.elementpluginstats.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementPluginStats extends JavaPlugin
{
    private static ElementPluginStats instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private StatisticsRepository statisticsRepository;
    private Essentials essentials;
    
    public void onEnable() {
        ElementPluginStats.instance = this;
        this.essentials = (Essentials)this.getServer().getPluginManager().getPlugin("Essentials");
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.statisticsRepository = new StatisticsRepository((Plugin)this)).setup();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.statisticsRepository), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementPluginStatsCommand((Plugin)this, this.configurationProvider, this.statisticsRepository) }).argument((Class)PluginStatsType.class, (OneArgument)new PluginStatsTypeArgument(Component.text("\u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 \u0442\u0438\u043f \u043f\u043b\u0430\u0433\u0438\u043d\u0430!"))).resultHandler((Class)ComponentLike.class, (sender, invocation, value) -> sender.sendMessage(value)).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.statisticsRepository.destroy();
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public StatisticsRepository getStatisticsRepository() {
        return this.statisticsRepository;
    }
    
    @Generated
    public Essentials getEssentials() {
        return this.essentials;
    }
    
    @Generated
    public static ElementPluginStats getInstance() {
        return ElementPluginStats.instance;
    }
}
