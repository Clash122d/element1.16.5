// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.hologram;

import me.filoghost.holographicdisplays.api.hologram.Hologram;
import org.bukkit.inventory.ItemStack;

public class ItemInternalHologramLine extends InternalHologramLine
{
    private final ItemStack itemStack;
    
    public ItemInternalHologramLine(final String serializedString, final ItemStack itemStack) {
        super(serializedString);
        this.itemStack = itemStack;
    }
    
    @Override
    public void appendTo(final Hologram hologram) {
        hologram.getLines().appendItem(this.itemStack);
    }
}
