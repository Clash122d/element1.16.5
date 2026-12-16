// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bossbar;

import java.util.Iterator;
import java.util.UUID;
import java.util.stream.Collector;
import me.lucko.helper.utils.ImmutableCollectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import me.lucko.helper.utils.Players;
import org.bukkit.entity.Player;
import java.util.List;
import me.lucko.helper.text.Text;
import us.myles.ViaVersion.api.boss.BossColor;
import us.myles.ViaVersion.api.boss.BossStyle;
import javax.annotation.Nonnull;
import us.myles.ViaVersion.api.Via;

public class ViaBossBarFactory implements BossBarFactory
{
    @Nonnull
    @Override
    public BossBar newBossBar() {
        return new ViaBossBar((us.myles.ViaVersion.api.boss.BossBar<?>)Via.getAPI().createBossBar("null", convertColor(BossBarColor.defaultColor()), convertStyle(BossBarStyle.defaultStyle())));
    }
    
    private static BossBarStyle convertStyle(final BossStyle style) {
        switch (style) {
            case SOLID: {
                return BossBarStyle.SOLID;
            }
            case SEGMENTED_6: {
                return BossBarStyle.SEGMENTED_6;
            }
            case SEGMENTED_10: {
                return BossBarStyle.SEGMENTED_10;
            }
            case SEGMENTED_12: {
                return BossBarStyle.SEGMENTED_12;
            }
            case SEGMENTED_20: {
                return BossBarStyle.SEGMENTED_20;
            }
            default: {
                return BossBarStyle.defaultStyle();
            }
        }
    }
    
    private static BossStyle convertStyle(final BossBarStyle style) {
        switch (style) {
            case SOLID: {
                return BossStyle.SOLID;
            }
            case SEGMENTED_6: {
                return BossStyle.SEGMENTED_6;
            }
            case SEGMENTED_10: {
                return BossStyle.SEGMENTED_10;
            }
            case SEGMENTED_12: {
                return BossStyle.SEGMENTED_12;
            }
            case SEGMENTED_20: {
                return BossStyle.SEGMENTED_20;
            }
            default: {
                return convertStyle(BossBarStyle.defaultStyle());
            }
        }
    }
    
    private static BossBarColor convertColor(final BossColor color) {
        switch (color) {
            case PINK: {
                return BossBarColor.PINK;
            }
            case BLUE: {
                return BossBarColor.BLUE;
            }
            case RED: {
                return BossBarColor.RED;
            }
            case GREEN: {
                return BossBarColor.GREEN;
            }
            case YELLOW: {
                return BossBarColor.YELLOW;
            }
            case PURPLE: {
                return BossBarColor.PURPLE;
            }
            case WHITE: {
                return BossBarColor.WHITE;
            }
            default: {
                return BossBarColor.defaultColor();
            }
        }
    }
    
    private static BossColor convertColor(final BossBarColor color) {
        switch (color) {
            case PINK: {
                return BossColor.PINK;
            }
            case BLUE: {
                return BossColor.BLUE;
            }
            case RED: {
                return BossColor.RED;
            }
            case GREEN: {
                return BossColor.GREEN;
            }
            case YELLOW: {
                return BossColor.YELLOW;
            }
            case PURPLE: {
                return BossColor.PURPLE;
            }
            case WHITE: {
                return BossColor.WHITE;
            }
            default: {
                return convertColor(BossBarColor.defaultColor());
            }
        }
    }
    
    private static class ViaBossBar implements BossBar
    {
        private final us.myles.ViaVersion.api.boss.BossBar<?> bar;
        
        ViaBossBar(final us.myles.ViaVersion.api.boss.BossBar<?> bar) {
            this.bar = bar;
        }
        
        @Nonnull
        @Override
        public String title() {
            return this.bar.getTitle();
        }
        
        @Nonnull
        @Override
        public BossBar title(@Nonnull final String title) {
            this.bar.setTitle(Text.colorize(title));
            return this;
        }
        
        @Override
        public double progress() {
            return this.bar.getHealth();
        }
        
        @Nonnull
        @Override
        public BossBar progress(final double progress) {
            this.bar.setHealth((float)progress);
            return this;
        }
        
        @Nonnull
        @Override
        public BossBarColor color() {
            return convertColor(this.bar.getColor());
        }
        
        @Nonnull
        @Override
        public BossBar color(@Nonnull final BossBarColor color) {
            this.bar.setColor(convertColor(color));
            return this;
        }
        
        @Nonnull
        @Override
        public BossBarStyle style() {
            return convertStyle(this.bar.getStyle());
        }
        
        @Nonnull
        @Override
        public BossBar style(@Nonnull final BossBarStyle style) {
            this.bar.setStyle(convertStyle(style));
            return this;
        }
        
        @Override
        public boolean visible() {
            return this.bar.isVisible();
        }
        
        @Nonnull
        @Override
        public BossBar visible(final boolean visible) {
            if (visible) {
                this.bar.show();
            }
            else {
                this.bar.hide();
            }
            return this;
        }
        
        @Nonnull
        @Override
        public List<Player> players() {
            return (List)this.bar.getPlayers().stream().map(Players::getNullable).filter(Objects::nonNull).collect(ImmutableCollectors.toList());
        }
        
        @Override
        public void addPlayer(@Nonnull final Player player) {
            this.bar.addPlayer(player.getUniqueId());
        }
        
        @Override
        public void removePlayer(@Nonnull final Player player) {
            this.bar.removePlayer(player.getUniqueId());
        }
        
        @Override
        public void removeAll() {
            for (final UUID player : this.bar.getPlayers()) {
                this.bar.removePlayer(player);
            }
        }
        
        @Override
        public void close() {
            this.removeAll();
        }
    }
}
