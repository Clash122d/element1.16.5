// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.broadcast;

import ru.cwcode.cwutils.server.PaperServerUtils;
import org.jetbrains.annotations.NotNull;
import java.util.Collections;
import java.util.Collection;
import net.kyori.adventure.bossbar.BossBar;
import org.bukkit.entity.Player;
import java.util.function.Function;
import net.kyori.adventure.text.Component;
import java.util.function.Supplier;
import java.util.UUID;

public class BroadcastBossBarBuilder
{
    private UUID uuid;
    private Supplier<Component> title;
    private Supplier<Float> progress;
    private Supplier<Boolean> shouldRemove;
    private Function<Player, Boolean> shouldDisplay;
    private Supplier<BossBar.Color> color;
    private Supplier<BossBar.Overlay> overlay;
    private Supplier<Collection<UUID>> viewers;
    
    public BroadcastBossBarBuilder() {
        this.uuid = UUID.randomUUID();
        this.progress = (() -> 1.0f);
        this.shouldDisplay = (Function<Player, Boolean>)(player -> true);
        this.color = (() -> BossBar.Color.WHITE);
        this.overlay = (() -> BossBar.Overlay.PROGRESS);
        this.viewers = (Supplier<Collection<UUID>>)Collections::emptySet;
    }
    
    public BroadcastBossBarBuilder setUuid(@NotNull final UUID uuid) {
        this.uuid = uuid;
        return this;
    }
    
    public BroadcastBossBarBuilder setViewers(final Supplier<Collection<UUID>> viewers) {
        this.viewers = viewers;
        return this;
    }
    
    public BroadcastBossBarBuilder setTitle(@NotNull final Supplier<Component> title) {
        this.title = title;
        return this;
    }
    
    public BroadcastBossBarBuilder setProgress(@NotNull final Supplier<Float> progress) {
        this.progress = progress;
        return this;
    }
    
    public BroadcastBossBarBuilder setShouldRemove(@NotNull final Supplier<Boolean> shouldRemove) {
        this.shouldRemove = shouldRemove;
        return this;
    }
    
    public BroadcastBossBarBuilder setShouldDisplay(@NotNull final Function<Player, Boolean> shouldDisplay) {
        this.shouldDisplay = shouldDisplay;
        return this;
    }
    
    public BroadcastBossBarBuilder setColor(@NotNull final Supplier<BossBar.Color> color) {
        this.color = color;
        return this;
    }
    
    public BroadcastBossBarBuilder setOverlay(@NotNull final Supplier<BossBar.Overlay> overlay) {
        this.overlay = overlay;
        return this;
    }
    
    public BroadcastBossBar build() {
        return PaperServerUtils.isVersionGreater_1_16_5() ? new BroadcastBossBar(this.uuid, this.title, this.progress, this.shouldRemove, this.shouldDisplay, this.color, this.overlay, this.viewers) : new BroadcastBossBar_v1_16_5(this.uuid, this.title, this.progress, this.shouldRemove, this.shouldDisplay, this.color, this.overlay, this.viewers);
    }
}
