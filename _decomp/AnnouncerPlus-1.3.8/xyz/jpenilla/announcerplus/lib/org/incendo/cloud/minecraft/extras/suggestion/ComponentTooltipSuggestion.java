// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.suggestion;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import org.immutables.value.Value;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;

@Value.Immutable
public interface ComponentTooltipSuggestion extends Suggestion
{
    String suggestion();
    
    Component tooltip();
    
    ComponentTooltipSuggestion withSuggestion(final String suggestion);
    
    default ComponentTooltipSuggestion suggestion(final String suggestion) {
        return ComponentTooltipSuggestionImpl.of(suggestion, null);
    }
    
    default ComponentTooltipSuggestion suggestion(final String suggestion, final Component tooltip) {
        return ComponentTooltipSuggestionImpl.of(suggestion, tooltip);
    }
}
