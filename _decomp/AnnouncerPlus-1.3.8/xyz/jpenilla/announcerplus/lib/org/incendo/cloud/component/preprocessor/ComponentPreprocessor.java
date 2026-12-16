// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.preprocessor;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.function.BiFunction;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@FunctionalInterface
public interface ComponentPreprocessor<C>
{
    default <C> ComponentPreprocessor<C> wrap(final BiFunction<CommandContext<C>, CommandInput, ArgumentParseResult<Boolean>> function) {
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    ArgumentParseResult<Boolean> preprocess(final CommandContext<C> context, final CommandInput commandInput);
}
