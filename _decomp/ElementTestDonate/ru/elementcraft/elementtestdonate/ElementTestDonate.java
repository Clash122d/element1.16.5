// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import ru.elementcraft.elementtestdonate.commands.TestDonateCommand;
import ru.elementcraft.elementtestdonate.commands.TestCommand;
import ru.elementcraft.elementtestdonate.commands.ElementTestDonateCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.event.Listener;
import ru.elementcraft.elementtestdonate.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementtestdonate.config.ConfigurationWrapper;
import ru.elementcraft.elementtestdonate.managers.MenuManager;
import ru.elementcraft.elementtestdonate.managers.DonateManager;
import ru.elementcraft.elementtestdonate.repository.TestDonateRepository;
import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementTestDonate extends JavaPlugin
{
    private static ElementTestDonate instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private TestDonateRepository testDonateRepository;
    private DonateManager donateManager;
    private MenuManager menuManager;
    
    public void onEnable() {
        ElementTestDonate.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.testDonateRepository = new TestDonateRepository(this.configurationProvider)).setup();
        (this.donateManager = new DonateManager(this, this.testDonateRepository, this.configurationProvider)).load();
        (this.menuManager = new MenuManager(this, this.testDonateRepository, this.configurationProvider)).load();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configurationProvider, this.donateManager, this.testDonateRepository), (Plugin)this);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementTestDonateCommand(this, this.configurationProvider, this.testDonateRepository, this.menuManager, this.donateManager), new TestCommand(this.configurationProvider), new TestDonateCommand(this.configurationProvider) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        if (this.testDonateRepository != null) {
            this.testDonateRepository.destroy();
        }
        if (this.donateManager != null) {
            this.donateManager.unload();
        }
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public TestDonateRepository getTestDonateRepository() {
        return this.testDonateRepository;
    }
    
    @Generated
    public DonateManager getDonateManager() {
        return this.donateManager;
    }
    
    @Generated
    public MenuManager getMenuManager() {
        return this.menuManager;
    }
    
    @Generated
    public static ElementTestDonate getInstance() {
        return ElementTestDonate.instance;
    }
}
