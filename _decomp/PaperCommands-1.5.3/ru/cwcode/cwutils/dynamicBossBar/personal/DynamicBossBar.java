// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal;

import ru.cwcode.cwutils.numbers.NumbersUtils;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import java.util.function.Supplier;
import java.util.UUID;

public class DynamicBossBar
{
    private final UUID uuid;
    private final Supplier<Component> title;
    private final Supplier<Float> progress;
    private final Supplier<Boolean> shouldRemove;
    private final Supplier<Boolean> shouldDisplay;
    private final Supplier<BossBar.Color> color;
    private final Supplier<BossBar.Overlay> overlay;
    private final BossBar bossBar;
    
    DynamicBossBar(@NotNull final UUID uuid, @NotNull final Supplier<Component> title, @NotNull final Supplier<Float> progress, @NotNull final Supplier<Boolean> shouldRemove, @NotNull final Supplier<Boolean> shouldDisplay, @NotNull final Supplier<BossBar.Color> color, @NotNull final Supplier<BossBar.Overlay> overlay) {
        this.uuid = uuid;
        this.title = title;
        this.progress = progress;
        this.shouldRemove = shouldRemove;
        this.shouldDisplay = shouldDisplay;
        this.color = color;
        this.overlay = overlay;
        this.bossBar = BossBar.bossBar(title.get(), progress.get(), color.get(), overlay.get());
    }
    
    public static DynamicBossBarBuilder of(final Supplier<Component> title) {
        return new DynamicBossBarBuilder().setTitle(title);
    }
    
    public UUID getUUID() {
        return this.uuid;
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
        final DynamicBossBar that = (DynamicBossBar)o;
        return this.uuid.equals(that.uuid);
    }
    
    public void hide(final Player player) {
        player.hideBossBar(this.bossBar);
    }
    
    public void show(final Player player) {
        player.showBossBar(this.bossBar);
    }
    
    public void onRemove() {
        for (final Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            this.hide(onlinePlayer);
        }
    }
    
    public void update(final Player onlinePlayer) {
        this.bossBar.name(this.title.get());
        this.bossBar.color(this.color.get());
        this.bossBar.overlay(this.overlay.get());
        this.bossBar.progress((float)NumbersUtils.bound(this.progress.get(), 0.0, 1.0));
        if (this.shouldDisplay.get()) {
            this.show(onlinePlayer);
        }
        else {
            this.hide(onlinePlayer);
        }
    }
    
    public Supplier<Component> getTitle() {
        return this.title;
    }
    
    public Supplier<Float> getProgress() {
        return this.progress;
    }
    
    public Supplier<Boolean> getShouldRemove() {
        return this.shouldRemove;
    }
    
    public Supplier<Boolean> getShouldDisplay() {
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
