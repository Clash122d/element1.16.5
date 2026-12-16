// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.suggestion;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import org.immutables.value.Generated;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "ComponentTooltipSuggestion", generator = "Immutables")
final class ComponentTooltipSuggestionImpl implements ComponentTooltipSuggestion
{
    private final String suggestion;
    private final Component tooltip;
    
    private ComponentTooltipSuggestionImpl(final String suggestion, final Component tooltip) {
        this.suggestion = Objects.requireNonNull(suggestion, "suggestion");
        this.tooltip = tooltip;
    }
    
    private ComponentTooltipSuggestionImpl(final ComponentTooltipSuggestionImpl original, final String suggestion, final Component tooltip) {
        this.suggestion = suggestion;
        this.tooltip = tooltip;
    }
    
    @Override
    public String suggestion() {
        return this.suggestion;
    }
    
    @Override
    public Component tooltip() {
        return this.tooltip;
    }
    
    @Override
    public final ComponentTooltipSuggestionImpl withSuggestion(final String value) {
        final String newValue = Objects.requireNonNull(value, "suggestion");
        if (this.suggestion.equals(newValue)) {
            return this;
        }
        return new ComponentTooltipSuggestionImpl(this, newValue, this.tooltip);
    }
    
    public final ComponentTooltipSuggestionImpl withTooltip(final Component value) {
        if (this.tooltip == value) {
            return this;
        }
        return new ComponentTooltipSuggestionImpl(this, this.suggestion, value);
    }
    
    @Override
    public boolean equals(final Object another) {
        return this == another || (another instanceof ComponentTooltipSuggestionImpl && this.equalTo(0, (ComponentTooltipSuggestionImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final ComponentTooltipSuggestionImpl another) {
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
        return "ComponentTooltipSuggestion{suggestion=" + this.suggestion + ", tooltip=" + this.tooltip + "}";
    }
    
    public static ComponentTooltipSuggestionImpl of(final String suggestion, final Component tooltip) {
        return new ComponentTooltipSuggestionImpl(suggestion, tooltip);
    }
    
    public static ComponentTooltipSuggestionImpl copyOf(final ComponentTooltipSuggestion instance) {
        if (instance instanceof ComponentTooltipSuggestionImpl) {
            return (ComponentTooltipSuggestionImpl)instance;
        }
        return of(instance.suggestion(), instance.tooltip());
    }
}
