// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.facet;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.function.Function;

class FacetBossBarListener<V> implements Facet.BossBar<V>
{
    private final Facet.BossBar<V> facet;
    private final Function<Component, Component> translator;
    
    FacetBossBarListener(final Facet.BossBar<V> facet, @NotNull final Function<Component, Component> translator) {
        this.facet = facet;
        this.translator = translator;
    }
    
    @Override
    public void bossBarInitialized(@NotNull final xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar bar) {
        this.facet.bossBarInitialized(bar);
        this.bossBarNameChanged(bar, bar.name(), bar.name());
    }
    
    @Override
    public void bossBarNameChanged(@NotNull final xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar bar, @NotNull final Component oldName, @NotNull final Component newName) {
        this.facet.bossBarNameChanged(bar, oldName, this.translator.apply(newName));
    }
    
    @Override
    public void bossBarProgressChanged(@NotNull final xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar bar, final float oldPercent, final float newPercent) {
        this.facet.bossBarProgressChanged(bar, oldPercent, newPercent);
    }
    
    @Override
    public void bossBarColorChanged(@NotNull final xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar bar, final Color oldColor, final Color newColor) {
        this.facet.bossBarColorChanged(bar, oldColor, newColor);
    }
    
    @Override
    public void bossBarOverlayChanged(@NotNull final xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar bar, final Overlay oldOverlay, final Overlay newOverlay) {
        this.facet.bossBarOverlayChanged(bar, oldOverlay, newOverlay);
    }
    
    @Override
    public void bossBarFlagsChanged(@NotNull final xyz.jpenilla.announcerplus.lib.net.kyori.adventure.bossbar.BossBar bar, @NotNull final Set<Flag> flagsAdded, @NotNull final Set<Flag> flagsRemoved) {
        this.facet.bossBarFlagsChanged(bar, flagsAdded, flagsRemoved);
    }
    
    @Override
    public void addViewer(@NotNull final V viewer) {
        this.facet.addViewer(viewer);
    }
    
    @Override
    public void removeViewer(@NotNull final V viewer) {
        this.facet.removeViewer(viewer);
    }
    
    @Override
    public boolean isEmpty() {
        return this.facet.isEmpty();
    }
    
    @Override
    public void close() {
        this.facet.close();
    }
}
