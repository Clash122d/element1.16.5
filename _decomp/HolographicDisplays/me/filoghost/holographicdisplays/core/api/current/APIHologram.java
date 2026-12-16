// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import me.filoghost.holographicdisplays.api.hologram.HologramLines;
import me.filoghost.holographicdisplays.api.hologram.VisibilitySettings;
import me.filoghost.holographicdisplays.core.base.BaseHologramLines;
import java.util.Iterator;
import me.filoghost.holographicdisplays.core.CorePreconditions;
import me.filoghost.holographicdisplays.api.Position;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.core.base.ImmutablePosition;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.api.hologram.PlaceholderSetting;
import org.bukkit.plugin.Plugin;
import me.filoghost.holographicdisplays.api.hologram.Hologram;
import me.filoghost.holographicdisplays.core.base.BaseHologram;

class APIHologram extends BaseHologram implements Hologram
{
    private final APIHologramLines lines;
    private final Plugin plugin;
    private final APIHologramManager hologramManager;
    @NotNull
    private PlaceholderSetting placeholderSetting;
    
    APIHologram(final ImmutablePosition position, final Plugin plugin, final APIHologramManager hologramManager, final LineTrackerManager lineTrackerManager) {
        super(position, lineTrackerManager);
        Preconditions.notNull(plugin, "plugin");
        this.lines = new APIHologramLines(this, lineTrackerManager);
        this.plugin = plugin;
        this.hologramManager = hologramManager;
        this.placeholderSetting = PlaceholderSetting.DEFAULT;
    }
    
    @NotNull
    @Override
    public APIHologramLines getLines() {
        return this.lines;
    }
    
    @Override
    public void setPosition(@NotNull final Position position) {
        super.setPosition(ImmutablePosition.of(position));
    }
    
    @NotNull
    @Override
    public PlaceholderSetting getPlaceholderSetting() {
        return this.placeholderSetting;
    }
    
    @Override
    public void setPlaceholderSetting(@NotNull final PlaceholderSetting placeholderSetting) {
        CorePreconditions.checkMainThread();
        Preconditions.notNull(placeholderSetting, "placeholderSetting");
        this.checkNotDeleted();
        if (this.placeholderSetting == placeholderSetting) {
            return;
        }
        this.placeholderSetting = placeholderSetting;
        for (final APIHologramLine line : this.lines) {
            line.setChanged();
        }
    }
    
    @Override
    public Plugin getCreatorPlugin() {
        return this.plugin;
    }
    
    @Override
    public void delete() {
        this.hologramManager.deleteHologram(this);
    }
}
