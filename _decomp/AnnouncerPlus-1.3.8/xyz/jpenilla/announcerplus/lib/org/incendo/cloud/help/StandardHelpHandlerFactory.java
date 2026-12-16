// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
final class StandardHelpHandlerFactory<C> implements HelpHandlerFactory<C>
{
    private final CommandManager<C> commandManager;
    
    StandardHelpHandlerFactory(final CommandManager<C> commandManager) {
        this.commandManager = commandManager;
    }
    
    @Override
    public HelpHandler<C> createHelpHandler(final CommandPredicate<C> filter) {
        return new StandardHelpHandler<C>(this.commandManager, filter);
    }
}
