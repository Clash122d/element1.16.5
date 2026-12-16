// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.bossbar;

import net.kyori.adventure.util.Index;
import org.jetbrains.annotations.Contract;
import java.util.Set;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.ApiStatus;
import net.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface BossBar extends Examinable
{
    public static final float MIN_PROGRESS = 0.0f;
    public static final float MAX_PROGRESS = 1.0f;
    @Deprecated
    public static final float MIN_PERCENT = 0.0f;
    @Deprecated
    public static final float MAX_PERCENT = 1.0f;
    
    default BossBar bossBar(final ComponentLike name, final float progress, final Color color, final Overlay overlay) {
        BossBarImpl.checkProgress(progress);
        return bossBar(name.asComponent(), progress, color, overlay);
    }
    
    default BossBar bossBar(final Component name, final float progress, final Color color, final Overlay overlay) {
        BossBarImpl.checkProgress(progress);
        return new BossBarImpl(name, progress, color, overlay);
    }
    
    default BossBar bossBar(final ComponentLike name, final float progress, final Color color, final Overlay overlay, final Set<Flag> flags) {
        BossBarImpl.checkProgress(progress);
        return bossBar(name.asComponent(), progress, color, overlay, flags);
    }
    
    default BossBar bossBar(final Component name, final float progress, final Color color, final Overlay overlay, final Set<Flag> flags) {
        BossBarImpl.checkProgress(progress);
        return new BossBarImpl(name, progress, color, overlay, flags);
    }
    
    Component name();
    
    @Contract("_ -> this")
    default BossBar name(final ComponentLike name) {
        return this.name(name.asComponent());
    }
    
    @Contract("_ -> this")
    BossBar name(final Component name);
    
    float progress();
    
    @Contract("_ -> this")
    BossBar progress(final float progress);
    
    @Deprecated
    default float percent() {
        return this.progress();
    }
    
    @Deprecated
    @Contract("_ -> this")
    default BossBar percent(final float progress) {
        return this.progress(progress);
    }
    
    Color color();
    
    @Contract("_ -> this")
    BossBar color(final Color color);
    
    Overlay overlay();
    
    @Contract("_ -> this")
    BossBar overlay(final Overlay overlay);
    
    Set<Flag> flags();
    
    @Contract("_ -> this")
    BossBar flags(final Set<Flag> flags);
    
    boolean hasFlag(final Flag flag);
    
    @Contract("_ -> this")
    BossBar addFlag(final Flag flag);
    
    @Contract("_ -> this")
    BossBar removeFlag(final Flag flag);
    
    @Contract("_ -> this")
    BossBar addFlags(final Flag... flags);
    
    @Contract("_ -> this")
    BossBar removeFlags(final Flag... flags);
    
    @Contract("_ -> this")
    BossBar addFlags(final Iterable<Flag> flags);
    
    @Contract("_ -> this")
    BossBar removeFlags(final Iterable<Flag> flags);
    
    @Contract("_ -> this")
    BossBar addListener(final Listener listener);
    
    @Contract("_ -> this")
    BossBar removeListener(final Listener listener);
    
    @ApiStatus.OverrideOnly
    public interface Listener
    {
        default void bossBarNameChanged(final BossBar bar, final Component oldName, final Component newName) {
        }
        
        default void bossBarProgressChanged(final BossBar bar, final float oldProgress, final float newProgress) {
            this.bossBarPercentChanged(bar, oldProgress, newProgress);
        }
        
        @Deprecated
        default void bossBarPercentChanged(final BossBar bar, final float oldProgress, final float newProgress) {
        }
        
        default void bossBarColorChanged(final BossBar bar, final Color oldColor, final Color newColor) {
        }
        
        default void bossBarOverlayChanged(final BossBar bar, final Overlay oldOverlay, final Overlay newOverlay) {
        }
        
        default void bossBarFlagsChanged(final BossBar bar, final Set<Flag> flagsAdded, final Set<Flag> flagsRemoved) {
        }
    }
    
    public enum Color
    {
        PINK("pink"), 
        BLUE("blue"), 
        RED("red"), 
        GREEN("green"), 
        YELLOW("yellow"), 
        PURPLE("purple"), 
        WHITE("white");
        
        public static final Index<String, Color> NAMES;
        private final String name;
        
        private Color(final String name) {
            this.name = name;
        }
        
        static {
            NAMES = Index.create(Color.class, color -> color.name);
        }
    }
    
    public enum Flag
    {
        DARKEN_SCREEN("darken_screen"), 
        PLAY_BOSS_MUSIC("play_boss_music"), 
        CREATE_WORLD_FOG("create_world_fog");
        
        public static final Index<String, Flag> NAMES;
        private final String name;
        
        private Flag(final String name) {
            this.name = name;
        }
        
        static {
            NAMES = Index.create(Flag.class, flag -> flag.name);
        }
    }
    
    public enum Overlay
    {
        PROGRESS("progress"), 
        NOTCHED_6("notched_6"), 
        NOTCHED_10("notched_10"), 
        NOTCHED_12("notched_12"), 
        NOTCHED_20("notched_20");
        
        public static final Index<String, Overlay> NAMES;
        private final String name;
        
        private Overlay(final String name) {
            this.name = name;
        }
        
        static {
            NAMES = Index.create(Overlay.class, overlay -> overlay.name);
        }
    }
}
