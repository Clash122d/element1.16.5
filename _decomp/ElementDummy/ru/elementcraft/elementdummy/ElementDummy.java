// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy;

import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.tools.BukkitPlayerArgument;
import org.bukkit.entity.Player;
import ru.elementcraft.elementdummy.commands.ElementDummyCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import ru.elementcraft.elementdummy.listeners.PlayerListener;
import org.bukkit.event.Listener;
import ru.elementcraft.elementdummy.listeners.NPCListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementdummy.config.ConfigurationWrapper;
import ru.elementcraft.elementdummy.managers.DummyManager;
import ru.elementcraft.elementdummy.repository.DummyRepository;
import ru.elementcraft.elementdummy.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementDummy extends JavaPlugin
{
    private static ElementDummy instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private DummyRepository dummyRepository;
    private DummyManager dummyManager;
    
    public void onEnable() {
        ElementDummy.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.dummyRepository = new DummyRepository((Plugin)this)).setup();
        (this.dummyManager = new DummyManager((Plugin)this, this.configurationProvider, this.dummyRepository)).load();
        this.getServer().getPluginManager().registerEvents((Listener)new NPCListener((Plugin)this, this.configurationProvider, this.dummyManager), (Plugin)this);
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configurationProvider, this.dummyManager), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementDummyCommand(this.configurationProvider, this.dummyManager) }).argument((Class)Player.class, (OneArgument)new BukkitPlayerArgument(this.getServer(), (Object)((Configuration)this.configurationProvider.get()).getMessages().getPlayerNotFound())).resultHandler((Class)ComponentLike.class, (sender, invocation, value) -> sender.sendMessage(value)).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        if (this.dummyRepository != null) {
            this.dummyRepository.destroy();
        }
        if (this.dummyManager != null) {
            this.dummyManager.unload();
        }
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public DummyRepository getDummyRepository() {
        return this.dummyRepository;
    }
    
    @Generated
    public DummyManager getDummyManager() {
        return this.dummyManager;
    }
    
    @Generated
    public static ElementDummy getInstance() {
        return ElementDummy.instance;
    }
}
