// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.entity.FoodLevelChangeEvent;

public class sj extends FoodLevelChangeEvent
{
    public sj(final HumanEntity humanEntity, final int n) {
        super(humanEntity, n);
    }
    
    public sj(final HumanEntity humanEntity, final int n, final ItemStack itemStack) {
        super(humanEntity, n, itemStack);
    }
}
