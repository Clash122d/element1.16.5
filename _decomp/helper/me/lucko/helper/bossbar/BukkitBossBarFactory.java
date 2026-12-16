// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bossbar;

import org.bukkit.entity.Player;
import java.util.List;
import me.lucko.helper.text.Text;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import javax.annotation.Nonnull;
import org.bukkit.boss.BarFlag;
import org.bukkit.Server;

public class BukkitBossBarFactory implements BossBarFactory
{
    private final Server server;
    
    public BukkitBossBarFactory(final Server server) {
        this.server = server;
    }
    
    @Nonnull
    @Override
    public BossBar newBossBar() {
        return new BukkitBossBar(this.server.createBossBar("null", convertColor(BossBarColor.defaultColor()), convertStyle(BossBarStyle.defaultStyle()), new BarFlag[0]));
    }
    
    private static BossBarStyle convertStyle(final BarStyle style) {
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
    
    private static BarStyle convertStyle(final BossBarStyle style) {
        switch (style) {
            case SOLID: {
                return BarStyle.SOLID;
            }
            case SEGMENTED_6: {
                return BarStyle.SEGMENTED_6;
            }
            case SEGMENTED_10: {
                return BarStyle.SEGMENTED_10;
            }
            case SEGMENTED_12: {
                return BarStyle.SEGMENTED_12;
            }
            case SEGMENTED_20: {
                return BarStyle.SEGMENTED_20;
            }
            default: {
                return convertStyle(BossBarStyle.defaultStyle());
            }
        }
    }
    
    private static BossBarColor convertColor(final BarColor color) {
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
    
    private static BarColor convertColor(final BossBarColor color) {
        switch (color) {
            case PINK: {
                return BarColor.PINK;
            }
            case BLUE: {
                return BarColor.BLUE;
            }
            case RED: {
                return BarColor.RED;
            }
            case GREEN: {
                return BarColor.GREEN;
            }
            case YELLOW: {
                return BarColor.YELLOW;
            }
            case PURPLE: {
                return BarColor.PURPLE;
            }
            case WHITE: {
                return BarColor.WHITE;
            }
            default: {
                return convertColor(BossBarColor.defaultColor());
            }
        }
    }
    
    private static class BukkitBossBar implements BossBar
    {
        private final org.bukkit.boss.BossBar bar;
        
        BukkitBossBar(final org.bukkit.boss.BossBar bar) {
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
            return this.bar.getProgress();
        }
        
        @Nonnull
        @Override
        public BossBar progress(final double progress) {
            this.bar.setProgress(progress);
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
            this.bar.setVisible(visible);
            return this;
        }
        
        @Nonnull
        @Override
        public List<Player> players() {
            return this.bar.getPlayers();
        }
        
        @Override
        public void addPlayer(@Nonnull final Player player) {
            this.bar.addPlayer(player);
        }
        
        @Override
        public void removePlayer(@Nonnull final Player player) {
            this.bar.removePlayer(player);
        }
        
        @Override
        public void removeAll() {
            this.bar.removeAll();
        }
        
        @Override
        public void close() {
            this.removeAll();
        }
    }
}
