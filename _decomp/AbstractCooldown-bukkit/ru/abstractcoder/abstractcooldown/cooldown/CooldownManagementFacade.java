// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import java.io.IOException;
import java.io.File;
import ru.abstractcoder.abstractcooldown.yml.LanguageConfig;
import ru.abstractcoder.abstractcooldown.yml.MainConfig;
import org.bukkit.plugin.Plugin;

public class CooldownManagementFacade
{
    private final CooldownFactory cooldownFactory;
    private final CooldownResolver cooldownResolver;
    private final CooldownCleaner cooldownCleaner;
    private final CooldownRepository cooldownRepository;
    private final CooldownExpireNotifier cooldownExpireNotifier;
    
    public CooldownManagementFacade(final Plugin plugin, final MainConfig mainConfig, final LanguageConfig languageConfig) {
        final File cdFile = new File(plugin.getDataFolder(), "data.json");
        if (!cdFile.exists()) {
            try {
                cdFile.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        final CooldownStorage cooldownStorage = new CooldownStorage();
        this.cooldownRepository = new CooldownRepository(cooldownStorage, mainConfig, cdFile);
        this.cooldownFactory = new CooldownFactoryImpl(cooldownStorage);
        this.cooldownResolver = new CooldownResolverImpl(cooldownStorage);
        this.cooldownCleaner = new CooldownCleanerImpl(cooldownStorage);
        this.cooldownExpireNotifier = new CooldownExpireNotifier(plugin, mainConfig, languageConfig, cooldownStorage);
    }
    
    public CooldownFactory getCooldownFactory() {
        return this.cooldownFactory;
    }
    
    public CooldownResolver getCooldownResolver() {
        return this.cooldownResolver;
    }
    
    public CooldownCleaner getCooldownCleaner() {
        return this.cooldownCleaner;
    }
    
    public CooldownRepository getCooldownRepository() {
        return this.cooldownRepository;
    }
    
    public CooldownExpireNotifier getCooldownExpireNotifier() {
        return this.cooldownExpireNotifier;
    }
}
