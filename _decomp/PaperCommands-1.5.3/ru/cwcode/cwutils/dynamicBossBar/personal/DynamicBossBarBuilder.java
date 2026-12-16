// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal;

import ru.cwcode.cwutils.server.PaperServerUtils;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import java.util.function.Supplier;
import java.util.UUID;

public class DynamicBossBarBuilder
{
    private UUID uuid;
    private Supplier<Component> title;
    private Supplier<Float> progress;
    private Supplier<Boolean> shouldRemove;
    private Supplier<Boolean> shouldDisplay;
    private Supplier<BossBar.Color> color;
    private Supplier<BossBar.Overlay> overlay;
    
    public DynamicBossBarBuilder() {
        this.uuid = UUID.randomUUID();
        this.progress = (() -> 1.0f);
        this.shouldDisplay = (() -> true);
        this.color = (() -> BossBar.Color.WHITE);
        this.overlay = (() -> BossBar.Overlay.PROGRESS);
    }
    
    public DynamicBossBarBuilder setUuid(@NotNull final UUID uuid) {
        this.uuid = uuid;
        return this;
    }
    
    public DynamicBossBarBuilder setTitle(@NotNull final Supplier<Component> title) {
        this.title = title;
        return this;
    }
    
    public DynamicBossBarBuilder setProgress(@NotNull final Supplier<Float> progress) {
        this.progress = progress;
        return this;
    }
    
    public DynamicBossBarBuilder setShouldRemove(@NotNull final Supplier<Boolean> shouldRemove) {
        this.shouldRemove = shouldRemove;
        return this;
    }
    
    public DynamicBossBarBuilder setShouldDisplay(@NotNull final Supplier<Boolean> shouldDisplay) {
        this.shouldDisplay = shouldDisplay;
        return this;
    }
    
    public DynamicBossBarBuilder setColor(@NotNull final Supplier<BossBar.Color> color) {
        this.color = color;
        return this;
    }
    
    public DynamicBossBarBuilder setOverlay(@NotNull final Supplier<BossBar.Overlay> overlay) {
        this.overlay = overlay;
        return this;
    }
    
    public DynamicBossBar build() {
        return PaperServerUtils.isVersionGreater_1_16_5() ? new DynamicBossBar(this.uuid, this.title, this.progress, this.shouldRemove, this.shouldDisplay, this.color, this.overlay) : new DynamicBossBar_v1_16_5(this.uuid, this.title, this.progress, this.shouldRemove, this.shouldDisplay, this.color, this.overlay);
    }
}
