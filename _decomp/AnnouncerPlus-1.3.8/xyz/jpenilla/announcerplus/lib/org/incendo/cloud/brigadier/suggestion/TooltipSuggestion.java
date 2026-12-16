// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion;

import com.mojang.brigadier.Message;
import org.immutables.value.Value;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;

@API(status = API.Status.STABLE, since = "2.0.0")
@Value.Immutable
public interface TooltipSuggestion extends Suggestion
{
    default TooltipSuggestion suggestion(final String suggestion, final Message tooltip) {
        return TooltipSuggestionImpl.of(suggestion, tooltip);
    }
    
    default TooltipSuggestion tooltipSuggestion(final Suggestion suggestion) {
        if (suggestion instanceof TooltipSuggestion) {
            return (TooltipSuggestion)suggestion;
        }
        return suggestion(suggestion.suggestion(), null);
    }
    
    String suggestion();
    
    Message tooltip();
    
    TooltipSuggestion withSuggestion(final String suggestion);
}
