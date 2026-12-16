// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards;

import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import org.bukkit.command.CommandSender;
import lombok.Generated;
import ru.elementcraft.elementdailyrewards.commands.ElementDailyRewardsCommand;
import ru.elementcraft.commons.__libraries__.litecommands.bukkit.LiteBukkitFactory;
import org.bukkit.command.CommandExecutor;
import ru.elementcraft.elementdailyrewards.commands.RewardCommandExecutor;
import org.bukkit.event.Listener;
import ru.elementcraft.elementdailyrewards.listeners.PlayerListener;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.elementdailyrewards.config.ConfigurationWrapper;
import ru.elementcraft.elementdailyrewards.managers.MenuManager;
import ru.elementcraft.elementdailyrewards.managers.DailyRewardsManager;
import ru.elementcraft.elementdailyrewards.repository.DailyRewardsRepository;
import ru.elementcraft.elementdailyrewards.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class ElementDailyRewards extends JavaPlugin
{
    private static ElementDailyRewards instance;
    private ConfigurationProvider<Configuration> configurationProvider;
    private DailyRewardsRepository dailyRewardsRepository;
    private DailyRewardsManager dailyRewardsManager;
    private MenuManager menuManager;
    
    public void onEnable() {
        ElementDailyRewards.instance = this;
        this.configurationProvider = ConfigurationWrapper.create((Plugin)this);
        (this.dailyRewardsRepository = new DailyRewardsRepository(this.configurationProvider)).setup();
        (this.dailyRewardsManager = new DailyRewardsManager(this.dailyRewardsRepository, this.configurationProvider)).load(this);
        this.reloadMenu();
        this.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(this.configurationProvider, this.dailyRewardsRepository, this.dailyRewardsManager), (Plugin)this);
        final RewardCommandExecutor rewardCommandExecutor = new RewardCommandExecutor(this.dailyRewardsManager, this.dailyRewardsRepository);
        this.getCommand("reward").setExecutor((CommandExecutor)rewardCommandExecutor);
        this.getCommand("rewards").setExecutor((CommandExecutor)rewardCommandExecutor);
        this.getCommand("bonus").setExecutor((CommandExecutor)rewardCommandExecutor);
        LiteBukkitFactory.builder(this.getServer(), this.getName()).commandInstance(new Object[] { new ElementDailyRewardsCommand(this.configurationProvider, this) }).permissionHandler((player, invocation, requiredPermissions) -> player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getDoNotHavePermissions())).register();
        this.getLogger().info("Plugin successfully enabled.");
    }
    
    public void onDisable() {
        this.dailyRewardsRepository.destroy();
        this.dailyRewardsManager.unload();
        this.getLogger().info("Plugin successfully disabled.");
    }
    
    public void reloadMenu() {
        (this.menuManager = new MenuManager(this, this.dailyRewardsRepository, this.dailyRewardsManager, this.configurationProvider)).load();
    }
    
    @Generated
    public ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @Generated
    public DailyRewardsRepository getDailyRewardsRepository() {
        return this.dailyRewardsRepository;
    }
    
    @Generated
    public DailyRewardsManager getDailyRewardsManager() {
        return this.dailyRewardsManager;
    }
    
    @Generated
    public MenuManager getMenuManager() {
        return this.menuManager;
    }
    
    @Generated
    public static ElementDailyRewards getInstance() {
        return ElementDailyRewards.instance;
    }
}
