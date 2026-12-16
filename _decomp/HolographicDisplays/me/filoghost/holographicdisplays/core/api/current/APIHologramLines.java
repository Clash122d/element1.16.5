// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import me.filoghost.holographicdisplays.api.hologram.line.HologramLine;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import me.filoghost.holographicdisplays.api.hologram.line.ItemHologramLine;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import me.filoghost.holographicdisplays.api.hologram.line.TextHologramLine;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.base.BaseHologram;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.api.hologram.HologramLines;
import me.filoghost.holographicdisplays.core.base.BaseHologramLines;

class APIHologramLines extends BaseHologramLines<APIHologramLine> implements HologramLines
{
    private final APIHologram hologram;
    
    APIHologramLines(final APIHologram hologram, final LineTrackerManager lineTrackerManager) {
        super(hologram, lineTrackerManager);
        this.hologram = hologram;
    }
    
    @NotNull
    @Override
    public TextHologramLine appendText(@Nullable final String text) {
        this.checkNotDeleted();
        final APITextHologramLine line = new APITextHologramLine(this.hologram, text);
        super.add(line);
        return line;
    }
    
    @NotNull
    @Override
    public ItemHologramLine appendItem(@Nullable final ItemStack itemStack) {
        this.checkNotDeleted();
        final APIItemHologramLine line = new APIItemHologramLine(this.hologram, itemStack);
        super.add(line);
        return line;
    }
    
    @NotNull
    @Override
    public TextHologramLine insertText(final int beforeIndex, @Nullable final String text) {
        this.checkNotDeleted();
        final APITextHologramLine line = new APITextHologramLine(this.hologram, text);
        super.insert(beforeIndex, line);
        return line;
    }
    
    @NotNull
    @Override
    public ItemHologramLine insertItem(final int beforeIndex, @NotNull final ItemStack itemStack) {
        Preconditions.notNull(itemStack, "itemStack");
        this.checkNotDeleted();
        final APIItemHologramLine line = new APIItemHologramLine(this.hologram, itemStack);
        super.insert(beforeIndex, line);
        return line;
    }
    
    @Override
    public boolean remove(@NotNull final HologramLine line) {
        return line instanceof APIHologramLine && super.remove((APIHologramLine)line);
    }
}
