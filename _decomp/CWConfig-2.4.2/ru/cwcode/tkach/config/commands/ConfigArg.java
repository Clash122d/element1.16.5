// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.commands;

import java.util.Set;
import ru.cwcode.tkach.config.server.ServerPlatform;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.tkach.config.base.manager.ConfigManager;
import java.util.function.Predicate;
import ru.cwcode.commands.Argument;
import ru.cwcode.tkach.config.base.Config;

public class ConfigArg<C extends Config<C>> extends Argument
{
    private final Predicate<C> predicate;
    ConfigManager<C> configManager;
    
    public ConfigArg(final Predicate<C> predicate, final ConfigManager<C> configManager) {
        this.predicate = predicate;
        this.configManager = configManager;
    }
    
    public boolean valid(final String raw) {
        return this.getReloadableConfigNames().contains(raw);
    }
    
    public Collection<String> completions(final Sender sender) {
        return this.getReloadableConfigNames();
    }
    
    public String argumentName() {
        return ServerPlatform.l10n.get("config.argument.name", new Object[0]);
    }
    
    private Set<String> getReloadableConfigNames() {
        return this.configManager.getConfigNames(this.predicate);
    }
}
