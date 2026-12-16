// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper;

import ru.cwcode.tkach.config.base.ConfigPersistOptions;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;
import ru.cwcode.tkach.config.commands.ReloadCommands;
import ru.cwcode.tkach.config.base.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ConfigReloadEvent;
import ru.cwcode.commands.Command;
import ru.cwcode.tkach.config.paper.PaperPluginConfigPlatform;
import ru.cwcode.tkach.minedi.extension.paper.event.PluginEnableEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import ru.cwcode.cwutils.ReloadCatcher;
import org.bukkit.Bukkit;
import ru.cwcode.tkach.minedi.extension.paper.event.PluginDisableEvent;
import ru.cwcode.cwutils.scheduler.Tasks;
import ru.cwcode.tkach.config.repository.RepositoryManager;
import ru.cwcode.tkach.minedi.common.cwcode.config.RepositoryConstructor;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import ru.cwcode.tkach.minedi.common.cwcode.config.ConfigConstructor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.Module;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import ru.cwcode.tkach.minedi.common.cwcode.config.InjectFieldExclusionModifier;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.module.SimpleModule;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.InjectableValues;
import ru.cwcode.tkach.minedi.common.cwcode.config.DiInjectableValues;
import ru.cwcode.tkach.config.base.ConfigPlatform;
import ru.cwcode.tkach.minedi.common.cwcode.config.ConfigCreator;
import ru.cwcode.tkach.minedi.extension.Extension;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.minedi.extension.paper.logger.PaperLogger;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import ru.cwcode.tkach.minedi.logging.Log;
import ru.cwcode.tkach.config.repository.yml.YmlRepositoryManager;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfigManager;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.cwutils.bootstrap.Bootstrap;

public class PaperPlatform extends Bootstrap
{
    protected DiApplication diApplication;
    protected YmlConfigManager ymlConfigManager;
    protected YmlRepositoryManager ymlRepositoryManager;
    protected PaperExtension paperExtension;
    protected Log logger;
    protected List<Runnable> preEnableHooks;
    
    public PaperPlatform() {
        this.preEnableHooks = new LinkedList<Runnable>();
    }
    
    public void addPreEnableHook(final Runnable runnable) {
        this.preEnableHooks.add(runnable);
    }
    
    @NotNull
    public File getFile() {
        return super.getFile();
    }
    
    public void onLoad() {
        (this.logger = new PaperLogger(this)).debug("PreLoad");
        (this.diApplication = new DiApplication(this.logger, this.getFile(), this.getClass().getPackageName())).load();
        this.diApplication.registerExtension(this.paperExtension = new PaperExtension((JavaPlugin)this));
        this.ymlConfigManager = new YmlConfigManager((ConfigPlatform)this.getConfigPlatform(), (ru.cwcode.tkach.config.base.manager.ConfigCreator)new ConfigCreator(this.diApplication));
        this.ymlRepositoryManager = new YmlRepositoryManager(this.ymlConfigManager);
        this.ymlConfigManager.mapper().getMapper().setInjectableValues((InjectableValues)new DiInjectableValues(this.diApplication));
        final SimpleModule injectableExclusion = new SimpleModule();
        injectableExclusion.setSerializerModifier((BeanSerializerModifier)new InjectFieldExclusionModifier());
        this.ymlConfigManager.mapper().module((Module)injectableExclusion);
        this.diApplication.getBeanConstructors().getConstructors().addFirst(new ConfigConstructor((ConfigManager)this.ymlConfigManager));
        this.diApplication.getBeanConstructors().getConstructors().addFirst(new RepositoryConstructor((RepositoryManager)this.ymlRepositoryManager));
        this.diApplication.register(this.diApplication);
        this.diApplication.register(this.logger, Log.class);
        this.diApplication.register(this.ymlConfigManager, YmlConfigManager.class);
        this.diApplication.register(this.ymlRepositoryManager, YmlRepositoryManager.class);
        this.diApplication.register(this, (Class<Object>)JavaPlugin.class);
        this.diApplication.register(this);
        this.logger.debug("PostLoad");
        this.initialize();
        this.logger.debug("PreAsyncTask");
        super.onLoad();
        this.logger.debug("PostAsyncTask");
    }
    
    protected void initialize() {
    }
    
    public void onDisable() {
        this.logger.debug("PreDisable");
        this.ymlConfigManager.saveAll(options -> options.async(false).silent(false));
        Tasks.cancelTasks((JavaPlugin)this);
        this.diApplication.getEventHandler().handleEvent(new PluginDisableEvent());
        this.logger.debug("PostDisable");
    }
    
    public void onEnable() {
        this.preEnableHooks.removeIf(runnable -> {
            runnable.run();
            return true;
        });
        Bukkit.getPluginManager().registerEvents((Listener)new ReloadCatcher(), (Plugin)this);
        this.logger.debug("Pre start");
        this.diApplication.start();
        this.diApplication.getContainer().populateBeanFields(this);
        this.logger.debug("Pre extension enable");
        this.paperExtension.onPluginEnable();
        this.logger.debug("Pre async task waiting");
        super.onEnable();
        this.logger.debug("Pre plugin enabled event");
        this.diApplication.getEventHandler().handleEvent(new PluginEnableEvent());
    }
    
    @NotNull
    protected PaperPluginConfigPlatform getConfigPlatform() {
        return new PaperPluginConfigPlatform((JavaPlugin)this);
    }
    
    protected Command paperReload() {
        return ReloadCommands.get((ConfigManager)this.ymlConfigManager, ymlConfig -> {
            this.diApplication.getContainer().recreate(ymlConfig.getClass(), ymlConfig);
            this.diApplication.getEventHandler().handleEvent(new ConfigReloadEvent((Config)ymlConfig));
        });
    }
    
    public DiApplication getDiApplication() {
        return this.diApplication;
    }
    
    public YmlConfigManager getYmlConfigManager() {
        return this.ymlConfigManager;
    }
    
    public YmlRepositoryManager getYmlRepositoryManager() {
        return this.ymlRepositoryManager;
    }
}
