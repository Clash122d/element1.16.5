// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import org.bukkit.inventory.Inventory;
import com.google.common.base.Preconditions;
import com.google.gson.JsonElement;
import me.lucko.helper.gson.JsonBuilder;
import com.google.gson.JsonPrimitive;
import org.bukkit.inventory.ItemStack;

public final class Serializers
{
    public static JsonPrimitive serializeItemstack(final ItemStack item) {
        return JsonBuilder.primitiveNonNull(InventorySerialization.encodeItemStackToString(item));
    }
    
    public static ItemStack deserializeItemstack(final JsonElement data) {
        Preconditions.checkArgument(data.isJsonPrimitive());
        return InventorySerialization.decodeItemStack(data.getAsString());
    }
    
    public static JsonPrimitive serializeItemstacks(final ItemStack[] items) {
        return JsonBuilder.primitiveNonNull(InventorySerialization.encodeItemStacksToString(items));
    }
    
    public static JsonPrimitive serializeInventory(final Inventory inventory) {
        return JsonBuilder.primitiveNonNull(InventorySerialization.encodeInventoryToString(inventory));
    }
    
    public static ItemStack[] deserializeItemstacks(final JsonElement data) {
        Preconditions.checkArgument(data.isJsonPrimitive());
        return InventorySerialization.decodeItemStacks(data.getAsString());
    }
    
    public static Inventory deserializeInventory(final JsonElement data, final String title) {
        Preconditions.checkArgument(data.isJsonPrimitive());
        return InventorySerialization.decodeInventory(data.getAsString(), title);
    }
    
    private Serializers() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
