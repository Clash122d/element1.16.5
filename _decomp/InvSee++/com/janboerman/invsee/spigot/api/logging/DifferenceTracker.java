// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.logging;

import org.bukkit.inventory.ItemStack;
import java.util.List;

public class DifferenceTracker
{
    private final LogOutput output;
    private final LogGranularity granularity;
    private Difference difference;
    
    public DifferenceTracker(final LogOutput output, final LogGranularity granularity) {
        assert granularity != LogGranularity.LOG_NEVER : "Should not be instantiated with " + LogGranularity.class.getSimpleName() + "." + LogGranularity.LOG_NEVER.name();
        this.output = output;
        this.granularity = granularity;
    }
    
    public void onOpen() {
        this.difference = new Difference();
    }
    
    public void onClick(final List<ItemStack> oldItems, final List<ItemStack> newItems) {
        final Difference diff = Difference.calculate(oldItems, newItems);
        if (this.granularity == LogGranularity.LOG_EVERY_CHANGE && !diff.isEmpty()) {
            this.output.log(diff);
        }
        this.difference.merge(diff);
    }
    
    public void onClose() {
        if (this.granularity == LogGranularity.LOG_ON_CLOSE && !this.difference.isEmpty()) {
            this.output.log(this.difference);
        }
        this.output.close();
    }
    
    public Difference getDifference() {
        return this.difference;
    }
}
