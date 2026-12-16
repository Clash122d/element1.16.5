// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import dev.lone.itemsadder.api.CustomStack;
import org.bukkit.inventory.ItemStack;
import java.util.Optional;

public final class ItemsAdderUtils
{
    public static Optional<ItemStack> getItemStackById(final String namespaceID) {
        final CustomStack customStack = CustomStack.getInstance(namespaceID);
        if (customStack == null) {
            return Optional.empty();
        }
        return Optional.of(customStack.getItemStack());
    }
    
    @Generated
    private ItemsAdderUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
