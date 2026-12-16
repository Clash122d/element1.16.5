// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface CommandResult<C>
{
    default <C> CommandResult<C> of(final CommandContext<C> context) {
        return CommandResultImpl.of(context);
    }
    
    CommandContext<C> commandContext();
}
