// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.hologram.individual;

import java.util.List;
import com.google.common.collect.ImmutableList;
import java.util.Objects;
import org.bukkit.entity.Player;
import java.util.function.Function;
import javax.annotation.Nonnull;

public interface HologramLine
{
    default Builder builder() {
        return new Builder();
    }
    
    @Nonnull
    default HologramLine fixed(@Nonnull final String text) {
        return viewer -> text;
    }
    
    @Nonnull
    default HologramLine fromFunction(@Nonnull final Function<Player, String> function) {
        Objects.requireNonNull(function);
        return function::apply;
    }
    
    @Nonnull
    String resolve(final Player p0);
    
    public static final class Builder
    {
        private final ImmutableList.Builder<HologramLine> lines;
        
        private Builder() {
            this.lines = (ImmutableList.Builder<HologramLine>)ImmutableList.builder();
        }
        
        public Builder line(final HologramLine line) {
            this.lines.add((Object)line);
            return this;
        }
        
        public Builder lines(final Iterable<? extends HologramLine> lines) {
            this.lines.addAll((Iterable)lines);
            return this;
        }
        
        public Builder line(final String line) {
            return this.line(HologramLine.fixed(line));
        }
        
        public Builder fromFunction(@Nonnull final Function<Player, String> function) {
            return this.line(HologramLine.fromFunction(function));
        }
        
        public List<HologramLine> build() {
            return (List<HologramLine>)this.lines.build();
        }
    }
}
