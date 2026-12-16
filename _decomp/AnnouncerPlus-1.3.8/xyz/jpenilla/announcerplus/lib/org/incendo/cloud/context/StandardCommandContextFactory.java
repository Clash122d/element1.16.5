// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class StandardCommandContextFactory<C> implements CommandContextFactory<C>
{
    private final CommandManager<C> commandManager;
    
    public StandardCommandContextFactory(final CommandManager<C> commandManager) {
        this.commandManager = commandManager;
    }
    
    @Override
    public CommandContext<C> create(final boolean suggestions, final C sender) {
        return new CommandContext<C>(suggestions, sender, this.commandManager);
    }
}
