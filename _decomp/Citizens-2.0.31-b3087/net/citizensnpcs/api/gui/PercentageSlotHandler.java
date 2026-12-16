// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import org.bukkit.event.Event;
import java.util.function.Function;
import java.util.function.Consumer;

public class PercentageSlotHandler implements Consumer<CitizensInventoryClickEvent>
{
    private int percentage;
    private final Function<Integer, String> transformer;
    
    public PercentageSlotHandler(final Function<Integer, String> transformer) {
        this(transformer, 100);
    }
    
    public PercentageSlotHandler(final Function<Integer, String> transformer, final int initialPercentage) {
        this.transformer = transformer;
        this.percentage = initialPercentage;
    }
    
    @Override
    public void accept(final CitizensInventoryClickEvent event) {
        int dx = event.isShiftClick() ? 1 : 10;
        if (event.isRightClick()) {
            dx *= -1;
        }
        this.percentage += dx;
        if (this.percentage < 0) {
            this.percentage = 0;
        }
        else if (this.percentage > 100) {
            this.percentage = 100;
        }
        event.setCurrentItemDescription(this.transformer.apply(this.percentage));
        event.setResult(Event.Result.DENY);
    }
}
