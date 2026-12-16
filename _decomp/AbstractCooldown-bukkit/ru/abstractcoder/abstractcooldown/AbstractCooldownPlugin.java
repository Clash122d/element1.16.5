// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown;

import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.PluginManager;
import org.bukkit.event.Listener;
import ru.abstractcoder.abstractcooldown.listener.PlayerListener;
import org.bukkit.command.CommandExecutor;
import ru.abstractcoder.abstractcooldown.command.AbstractCooldownCommand;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.plugin.Plugin;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.yml.MainConfig;
import ru.abstractcoder.abstractcooldown.handle.ProcessableCommandFactory;
import ru.abstractcoder.abstractcooldown.cooldown.CooldownManagementFacade;
import org.bukkit.plugin.java.JavaPlugin;

public class AbstractCooldownPlugin extends JavaPlugin
{
    private CooldownManagementFacade cmf;
    
    public void onEnable() {
        final PluginManager pluginManager = this.getServer().getPluginManager();
        final ProcessableCommandFactory processableCommandFactory = new ProcessableCommandFactory();
        final MainConfig mainConfig = new MainConfig(this, processableCommandFactory);
        final LanguageConfig languageConfig = new LanguageConfig(this);
        this.cmf = new CooldownManagementFacade((Plugin)this, mainConfig, languageConfig);
        Permission permission = null;
        if (mainConfig.isUsingVault() && pluginManager.isPluginEnabled("Vault")) {
            final RegisteredServiceProvider<Permission> permissionProvider = (RegisteredServiceProvider<Permission>)this.getServer().getServicesManager().getRegistration((Class)Permission.class);
            if (permissionProvider != null) {
                permission = (Permission)permissionProvider.getProvider();
            }
        }
        this.getCommand("abstractcooldown").setExecutor((CommandExecutor)new AbstractCooldownCommand(languageConfig, mainConfig, this.cmf));
        pluginManager.registerEvents((Listener)new PlayerListener(mainConfig, languageConfig, this.cmf.getCooldownResolver(), this.cmf.getCooldownFactory(), permission), (Plugin)this);
    }
    
    public void onDisable() {
        this.cmf.getCooldownExpireNotifier().cancel();
        this.cmf.getCooldownRepository().saveRequiredCooldowns();
        this.cmf.getCooldownCleaner().clearAll();
    }
}
