// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import org.immutables.value.Generated;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "MinecraftHelp.HelpColors", generator = "Immutables")
final class HelpColorsImpl implements MinecraftHelp.HelpColors
{
    private final TextColor primary;
    private final TextColor highlight;
    private final TextColor alternateHighlight;
    private final TextColor text;
    private final TextColor accent;
    
    private HelpColorsImpl(final TextColor primary, final TextColor highlight, final TextColor alternateHighlight, final TextColor text, final TextColor accent) {
        this.primary = Objects.requireNonNull(primary, "primary");
        this.highlight = Objects.requireNonNull(highlight, "highlight");
        this.alternateHighlight = Objects.requireNonNull(alternateHighlight, "alternateHighlight");
        this.text = Objects.requireNonNull(text, "text");
        this.accent = Objects.requireNonNull(accent, "accent");
    }
    
    private HelpColorsImpl(final HelpColorsImpl original, final TextColor primary, final TextColor highlight, final TextColor alternateHighlight, final TextColor text, final TextColor accent) {
        this.primary = primary;
        this.highlight = highlight;
        this.alternateHighlight = alternateHighlight;
        this.text = text;
        this.accent = accent;
    }
    
    @Override
    public TextColor primary() {
        return this.primary;
    }
    
    @Override
    public TextColor highlight() {
        return this.highlight;
    }
    
    @Override
    public TextColor alternateHighlight() {
        return this.alternateHighlight;
    }
    
    @Override
    public TextColor text() {
        return this.text;
    }
    
    @Override
    public TextColor accent() {
        return this.accent;
    }
    
    public final HelpColorsImpl withPrimary(final TextColor value) {
        if (this.primary == value) {
            return this;
        }
        final TextColor newValue = Objects.requireNonNull(value, "primary");
        return new HelpColorsImpl(this, newValue, this.highlight, this.alternateHighlight, this.text, this.accent);
    }
    
    public final HelpColorsImpl withHighlight(final TextColor value) {
        if (this.highlight == value) {
            return this;
        }
        final TextColor newValue = Objects.requireNonNull(value, "highlight");
        return new HelpColorsImpl(this, this.primary, newValue, this.alternateHighlight, this.text, this.accent);
    }
    
    public final HelpColorsImpl withAlternateHighlight(final TextColor value) {
        if (this.alternateHighlight == value) {
            return this;
        }
        final TextColor newValue = Objects.requireNonNull(value, "alternateHighlight");
        return new HelpColorsImpl(this, this.primary, this.highlight, newValue, this.text, this.accent);
    }
    
    public final HelpColorsImpl withText(final TextColor value) {
        if (this.text == value) {
            return this;
        }
        final TextColor newValue = Objects.requireNonNull(value, "text");
        return new HelpColorsImpl(this, this.primary, this.highlight, this.alternateHighlight, newValue, this.accent);
    }
    
    public final HelpColorsImpl withAccent(final TextColor value) {
        if (this.accent == value) {
            return this;
        }
        final TextColor newValue = Objects.requireNonNull(value, "accent");
        return new HelpColorsImpl(this, this.primary, this.highlight, this.alternateHighlight, this.text, newValue);
    }
    
    @Override
    public boolean equals(final Object another) {
        return this == another || (another instanceof HelpColorsImpl && this.equalTo(0, (HelpColorsImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final HelpColorsImpl another) {
        return this.primary.equals(another.primary) && this.highlight.equals(another.highlight) && this.alternateHighlight.equals(another.alternateHighlight) && this.text.equals(another.text) && this.accent.equals(another.accent);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.primary.hashCode();
        h += (h << 5) + this.highlight.hashCode();
        h += (h << 5) + this.alternateHighlight.hashCode();
        h += (h << 5) + this.text.hashCode();
        h += (h << 5) + this.accent.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "HelpColors{primary=" + this.primary + ", highlight=" + this.highlight + ", alternateHighlight=" + this.alternateHighlight + ", text=" + this.text + ", accent=" + this.accent + "}";
    }
    
    public static HelpColorsImpl of(final TextColor primary, final TextColor highlight, final TextColor alternateHighlight, final TextColor text, final TextColor accent) {
        return new HelpColorsImpl(primary, highlight, alternateHighlight, text, accent);
    }
    
    public static HelpColorsImpl copyOf(final MinecraftHelp.HelpColors instance) {
        if (instance instanceof HelpColorsImpl) {
            return (HelpColorsImpl)instance;
        }
        return of(instance.primary(), instance.highlight(), instance.alternateHighlight(), instance.text(), instance.accent());
    }
}
