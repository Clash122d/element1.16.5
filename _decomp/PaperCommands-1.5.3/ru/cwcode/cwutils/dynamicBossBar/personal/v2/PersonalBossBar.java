// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal.v2;

import ru.cwcode.cwutils.numbers.NumbersUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.Map;
import java.util.function.Supplier;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import java.util.function.Function;
import java.util.UUID;

public class PersonalBossBar
{
    protected final UUID uuid;
    protected final Function<Player, Component> title;
    protected final Function<Player, Float> progress;
    protected final Function<Player, Boolean> shouldDisplay;
    protected final Function<Player, BossBar.Color> color;
    protected final Function<Player, BossBar.Overlay> overlay;
    protected final Supplier<Boolean> shouldRemove;
    Map<Player, BossBar> bossBars;
    
    protected void delete() {
        this.bossBars.forEach(this::hide);
        this.bossBars = new ConcurrentHashMap<Player, BossBar>();
    }
    
    protected void remove(final Player player) {
        final BossBar bar = this.bossBars.remove(player);
        if (bar != null) {
            this.hide(player, bar);
        }
    }
    
    protected boolean shouldRemove() {
        return this.shouldRemove.get();
    }
    
    protected void update(final Player player) {
        if (!player.isOnline()) {
            return;
        }
        BossBar bossBar = this.bossBars.get(player);
        final Boolean shouldDisplay = this.shouldDisplay.apply(player);
        if (bossBar == null && shouldDisplay) {
            bossBar = this.createBossBar();
            this.bossBars.put(player, bossBar);
        }
        if (bossBar == null) {
            return;
        }
        if (!shouldDisplay) {
            this.hide(player, bossBar);
            return;
        }
        bossBar.name(this.title.apply(player));
        bossBar.progress((float)NumbersUtils.bound(this.progress.apply(player), 0.0, 1.0));
        bossBar.color(this.color.apply(player));
        bossBar.overlay(this.overlay.apply(player));
        this.show(player, bossBar);
    }
    
    protected BossBar createBossBar() {
        return BossBar.bossBar(Component.empty(), 1.0f, BossBar.Color.WHITE, BossBar.Overlay.NOTCHED_12);
    }
    
    protected void hide(final Player player, final BossBar bossBar) {
        player.hideBossBar(bossBar);
    }
    
    protected void show(final Player player, final BossBar bossBar) {
        player.showBossBar(bossBar);
    }
    
    public PersonalBossBar(final UUID uuid, final Function<Player, Component> title, final Function<Player, Float> progress, final Function<Player, Boolean> shouldDisplay, final Function<Player, BossBar.Color> color, final Function<Player, BossBar.Overlay> overlay, final Supplier<Boolean> shouldRemove) {
        this.bossBars = new ConcurrentHashMap<Player, BossBar>();
        this.uuid = uuid;
        this.title = title;
        this.progress = progress;
        this.shouldDisplay = shouldDisplay;
        this.color = color;
        this.overlay = overlay;
        this.shouldRemove = shouldRemove;
    }
}
