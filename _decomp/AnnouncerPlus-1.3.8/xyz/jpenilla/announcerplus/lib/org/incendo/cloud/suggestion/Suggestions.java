// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface Suggestions<C, S extends Suggestion>
{
    CommandContext<C> commandContext();
    
    List<S> list();
    
    CommandInput commandInput();
    
    @API(status = API.Status.INTERNAL)
    default <C, S extends Suggestion> Suggestions<C, S> create(final CommandContext<C> ctx, final List<S> list, final CommandInput commandInput) {
        return SuggestionsImpl.of(ctx, list, commandInput);
    }
}
