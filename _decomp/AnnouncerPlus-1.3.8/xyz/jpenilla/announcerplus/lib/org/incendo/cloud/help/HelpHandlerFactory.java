// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface HelpHandlerFactory<C>
{
    default <C> HelpHandlerFactory<C> standard(final CommandManager<C> commandManager) {
        return new StandardHelpHandlerFactory<C>(commandManager);
    }
    
    HelpHandler<C> createHelpHandler(final CommandPredicate<C> filter);
}
