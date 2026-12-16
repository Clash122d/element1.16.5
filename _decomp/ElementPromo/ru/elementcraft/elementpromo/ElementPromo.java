// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import ru.elementcraft.elementpromo.commands.ElementPromoCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementpromo.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementpromo.config.ConfigurationWrapper;
import ru.elementcraft.elementpromo.repository.PromoRepository;
import ru.elementcraft.elementpromo.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementPromo extends JavaPlugin
{
    private static ElementPromo instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private PromoRepository promoRepository;
    
    public void onEnable() {
        ElementPromo.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.promoRepository = new PromoRepository(this.configurationProvider)).setup();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this, this.configurationProvider, this.promoRepository), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementPromoCommand(this.configurationProvider) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.promoRepository.destroy();
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public PromoRepository getPromoRepository() {
        return this.promoRepository;
    }
    
    @Generated
    public static ElementPromo getInstance() {
        return ElementPromo.instance;
    }
}
