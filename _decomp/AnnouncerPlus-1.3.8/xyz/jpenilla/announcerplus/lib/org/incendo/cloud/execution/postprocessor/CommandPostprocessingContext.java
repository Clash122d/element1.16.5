// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.postprocessor;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface CommandPostprocessingContext<C>
{
    default <C> CommandPostprocessingContext<C> of(final CommandContext<C> commandContext, final Command<C> command) {
        return CommandPostprocessingContextImpl.of(commandContext, command);
    }
    
    CommandContext<C> commandContext();
    
    Command<C> command();
}
