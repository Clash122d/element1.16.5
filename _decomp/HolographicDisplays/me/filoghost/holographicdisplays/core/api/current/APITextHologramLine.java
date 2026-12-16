// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import me.filoghost.holographicdisplays.api.hologram.line.HologramLineClickEvent;
import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.core.CorePreconditions;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.api.hologram.PlaceholderSetting;
import me.filoghost.holographicdisplays.core.base.BaseHologram;
import me.filoghost.holographicdisplays.api.hologram.line.HologramLineClickListener;
import me.filoghost.holographicdisplays.api.hologram.line.TextHologramLine;
import me.filoghost.holographicdisplays.core.base.BaseTextHologramLine;

class APITextHologramLine extends BaseTextHologramLine implements TextHologramLine, APIHologramLine
{
    private final APIHologram hologram;
    private HologramLineClickListener clickListener;
    
    APITextHologramLine(final APIHologram hologram, final String text) {
        super(hologram, text);
        this.hologram = hologram;
    }
    
    @Override
    public boolean isAllowPlaceholders() {
        return this.hologram.getPlaceholderSetting() == PlaceholderSetting.ENABLE_ALL;
    }
    
    @Override
    public void setClickListener(@Nullable final HologramLineClickListener clickListener) {
        CorePreconditions.checkMainThread();
        this.checkNotDeleted();
        this.clickListener = clickListener;
        this.setChanged();
    }
    
    @Nullable
    @Override
    public HologramLineClickListener getClickListener() {
        return this.clickListener;
    }
    
    @Override
    public boolean hasClickCallback() {
        return this.clickListener != null;
    }
    
    @Override
    protected void invokeExternalClickCallback(final Player player) {
        if (this.clickListener != null) {
            this.clickListener.onClick(new SimpleHologramLineClickEvent(player));
        }
    }
}
