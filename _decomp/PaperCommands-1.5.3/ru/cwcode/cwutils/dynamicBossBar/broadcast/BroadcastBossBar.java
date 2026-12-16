// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.broadcast;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.Objects;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import net.kyori.adventure.bossbar.BossBar;
import org.bukkit.entity.Player;
import java.util.function.Function;
import net.kyori.adventure.text.Component;
import java.util.function.Supplier;
import java.util.UUID;

public class BroadcastBossBar
{
    private final UUID uuid;
    private final Supplier<Component> title;
    private final Supplier<Float> progress;
    private final Supplier<Boolean> shouldRemove;
    private final Function<Player, Boolean> shouldDisplay;
    private final Supplier<BossBar.Color> color;
    private final Supplier<BossBar.Overlay> overlay;
    private final BossBar bossBar;
    private final Supplier<Collection<UUID>> viewers;
    private Collection<UUID> previousViewers;
    
    BroadcastBossBar(@NotNull final UUID uuid, @NotNull final Supplier<Component> title, @NotNull final Supplier<Float> progress, @NotNull final Supplier<Boolean> shouldRemove, @NotNull final Function<Player, Boolean> shouldDisplay, @NotNull final Supplier<BossBar.Color> color, @NotNull final Supplier<BossBar.Overlay> overlay, @NotNull final Supplier<Collection<UUID>> viewers) {
        this.previousViewers = new ArrayList<UUID>();
        this.uuid = uuid;
        this.title = title;
        this.progress = progress;
        this.shouldRemove = shouldRemove;
        this.shouldDisplay = shouldDisplay;
        this.color = color;
        this.overlay = overlay;
        this.viewers = viewers;
        this.bossBar = BossBar.bossBar(title.get(), progress.get(), color.get(), overlay.get());
    }
    
    public static BroadcastBossBarBuilder of(final Supplier<Component> title) {
        return new BroadcastBossBarBuilder().setTitle(title);
    }
    
    public UUID getUUID() {
        return this.uuid;
    }
    
    public float getProgress() {
        return (float)NumbersUtils.bound(this.progress.get(), 0.0, 1.0);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uuid);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BroadcastBossBar that = (BroadcastBossBar)o;
        return this.uuid.equals(that.uuid);
    }
    
    public void hide(final Player player) {
        player.hideBossBar(this.bossBar);
    }
    
    public void onRemove() {
        for (final Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            this.hide(onlinePlayer);
        }
    }
    
    public void update() {
        this.bossBar.name(this.title.get());
        this.bossBar.color(this.color.get());
        this.bossBar.overlay(this.overlay.get());
        this.bossBar.progress(this.getProgress());
        final Collection<UUID> newViewers = new ArrayList<UUID>(this.viewers.get());
        this.previousViewers.removeAll(newViewers);
        this.previousViewers.stream().map((Function<? super UUID, ?>)Bukkit::getPlayer).filter(Objects::nonNull).forEach((Consumer<? super Object>)this::hide);
        newViewers.stream().map((Function<? super UUID, ?>)Bukkit::getPlayer).filter(Objects::nonNull).forEach(player -> {
            if (this.shouldDisplay.apply(player)) {
                this.show(player);
            }
            else {
                this.hide(player);
            }
            return;
        });
        this.previousViewers = newViewers;
    }
    
    public void show(final Player player) {
        player.showBossBar(this.bossBar);
    }
    
    public Supplier<Component> getTitle() {
        return this.title;
    }
    
    public Supplier<Boolean> getShouldRemove() {
        return this.shouldRemove;
    }
    
    public Function<Player, Boolean> getShouldDisplay() {
        return this.shouldDisplay;
    }
    
    public Supplier<BossBar.Color> getColor() {
        return this.color;
    }
    
    public Supplier<BossBar.Overlay> getOverlay() {
        return this.overlay;
    }
    
    public BossBar getBossBar() {
        return this.bossBar;
    }
}
