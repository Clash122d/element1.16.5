// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal.v2;

import ru.cwcode.cwutils.server.PaperServerUtils;
import java.util.function.Supplier;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import java.util.function.Function;
import java.util.UUID;

public class PersonalBossBarBuilder
{
    protected UUID uuid;
    protected Function<Player, Component> title;
    protected Function<Player, Float> progress;
    protected Function<Player, Boolean> shouldDisplay;
    protected Function<Player, BossBar.Color> color;
    protected Function<Player, BossBar.Overlay> overlay;
    protected Supplier<Boolean> shouldRemove;
    
    public PersonalBossBarBuilder() {
        this.uuid = UUID.randomUUID();
        this.title = (Function<Player, Component>)(player -> Component.empty());
        this.progress = (Function<Player, Float>)(player -> 1.0f);
        this.shouldDisplay = (Function<Player, Boolean>)(player -> true);
        this.color = (Function<Player, BossBar.Color>)(player -> BossBar.Color.WHITE);
        this.overlay = (Function<Player, BossBar.Overlay>)(player -> BossBar.Overlay.NOTCHED_12);
        this.shouldRemove = (() -> false);
    }
    
    public PersonalBossBarBuilder setUuid(final UUID uuid) {
        this.uuid = uuid;
        return this;
    }
    
    public PersonalBossBarBuilder setTitle(final Function<Player, Component> title) {
        this.title = title;
        return this;
    }
    
    public PersonalBossBarBuilder setProgress(final Function<Player, Float> progress) {
        this.progress = progress;
        return this;
    }
    
    public PersonalBossBarBuilder setShouldDisplay(final Function<Player, Boolean> shouldDisplay) {
        this.shouldDisplay = shouldDisplay;
        return this;
    }
    
    public PersonalBossBarBuilder setColor(final Function<Player, BossBar.Color> color) {
        this.color = color;
        return this;
    }
    
    public PersonalBossBarBuilder setOverlay(final Function<Player, BossBar.Overlay> overlay) {
        this.overlay = overlay;
        return this;
    }
    
    public PersonalBossBarBuilder setShouldRemove(final Supplier<Boolean> shouldRemove) {
        this.shouldRemove = shouldRemove;
        return this;
    }
    
    public PersonalBossBar build() {
        return PaperServerUtils.isVersionGreater_1_16_5() ? new PersonalBossBar(this.uuid, this.title, this.progress, this.shouldDisplay, this.color, this.overlay, this.shouldRemove) : new PersonalBossBar_v1_16_5(this.uuid, this.title, this.progress, this.shouldDisplay, this.color, this.overlay, this.shouldRemove);
    }
}
