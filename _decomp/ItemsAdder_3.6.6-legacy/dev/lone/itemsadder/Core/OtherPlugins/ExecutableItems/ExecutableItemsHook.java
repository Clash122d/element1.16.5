// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.ExecutableItems;

import com.ssomar.score.api.ExecutableItemsAPI;
import org.bukkit.inventory.ItemStack;

public class ExecutableItemsHook
{
    public static ItemStack getExecutableItem(final String s) {
        return ExecutableItemsAPI.getExecutableItem(s);
    }
}
