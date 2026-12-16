// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.node;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.SuggestionsType;
import com.mojang.brigadier.arguments.ArgumentType;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, since = "2.0.0")
@Value.Immutable
interface ArgumentMapping<S>
{
    ArgumentType<?> argumentType();
    
    default SuggestionsType suggestionsType() {
        return SuggestionsType.BRIGADIER_SUGGESTIONS;
    }
    
    SuggestionProvider<S> suggestionProvider();
}
