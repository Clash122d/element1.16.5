// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface CommandPreprocessingContext<C>
{
    default <C> CommandPreprocessingContext<C> of(final CommandContext<C> commandContext, final CommandInput commandInput) {
        return CommandPreprocessingContextImpl.of(commandContext, commandInput);
    }
    
    CommandContext<C> commandContext();
    
    CommandInput commandInput();
}
