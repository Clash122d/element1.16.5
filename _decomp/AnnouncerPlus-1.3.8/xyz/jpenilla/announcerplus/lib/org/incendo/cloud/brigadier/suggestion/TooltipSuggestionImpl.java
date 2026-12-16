// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.Objects;
import com.mojang.brigadier.Message;
import org.immutables.value.Generated;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "TooltipSuggestion", generator = "Immutables")
final class TooltipSuggestionImpl implements TooltipSuggestion
{
    private final String suggestion;
    private final Message tooltip;
    
    private TooltipSuggestionImpl(final String suggestion, final Message tooltip) {
        this.suggestion = Objects.requireNonNull(suggestion, "suggestion");
        this.tooltip = tooltip;
    }
    
    private TooltipSuggestionImpl(final TooltipSuggestionImpl original, final String suggestion, final Message tooltip) {
        this.suggestion = suggestion;
        this.tooltip = tooltip;
    }
    
    @Override
    public String suggestion() {
        return this.suggestion;
    }
    
    @Override
    public Message tooltip() {
        return this.tooltip;
    }
    
    @Override
    public final TooltipSuggestionImpl withSuggestion(final String value) {
        final String newValue = Objects.requireNonNull(value, "suggestion");
        if (this.suggestion.equals(newValue)) {
            return this;
        }
        return new TooltipSuggestionImpl(this, newValue, this.tooltip);
    }
    
    public final TooltipSuggestionImpl withTooltip(final Message value) {
        if (this.tooltip == value) {
            return this;
        }
        return new TooltipSuggestionImpl(this, this.suggestion, value);
    }
    
    @Override
    public boolean equals(final Object another) {
        return this == another || (another instanceof TooltipSuggestionImpl && this.equalTo(0, (TooltipSuggestionImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final TooltipSuggestionImpl another) {
        return this.suggestion.equals(another.suggestion) && Objects.equals(this.tooltip, another.tooltip);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.suggestion.hashCode();
        h += (h << 5) + Objects.hashCode(this.tooltip);
        return h;
    }
    
    @Override
    public String toString() {
        return "TooltipSuggestion{suggestion=" + this.suggestion + ", tooltip=" + this.tooltip + "}";
    }
    
    public static TooltipSuggestionImpl of(final String suggestion, final Message tooltip) {
        return new TooltipSuggestionImpl(suggestion, tooltip);
    }
    
    public static TooltipSuggestionImpl copyOf(final TooltipSuggestion instance) {
        if (instance instanceof TooltipSuggestionImpl) {
            return (TooltipSuggestionImpl)instance;
        }
        return of(instance.suggestion(), instance.tooltip());
    }
}
