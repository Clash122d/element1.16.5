// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver;

import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import kotlin.Metadata;
import org.bukkit.inventory.InventoryHolder;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0012
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006""" }, d2 = { "Lru/elementcraft/shopgiver/AnvilInventoryHolder;", "Lorg/bukkit/inventory/InventoryHolder;", "<init>", "()V", "getInventory", "Lorg/bukkit/inventory/Inventory;", "element-shop-giver" })
public final class AnvilInventoryHolder implements InventoryHolder
{
    @NotNull
    public Inventory getInventory() {
        final Inventory inventory = Bukkit.createInventory((InventoryHolder)null, InventoryType.ANVIL);
        Intrinsics.checkNotNullExpressionValue((Object)inventory, "createInventory(...)");
        return inventory;
    }
}
