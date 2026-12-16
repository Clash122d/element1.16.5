// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import kotlin.Metadata;
import org.bukkit.inventory.InventoryHolder;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J	\u0010\b\u001a\u00020\u0003H\u00c2\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J	\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/clans/controller/ClanChestInventoryHolder;", "Lorg/bukkit/inventory/InventoryHolder;", "clanId", "", "<init>", "(I)V", "getInventory", "Lorg/bukkit/inventory/Inventory;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "element-clans" })
public final class ClanChestInventoryHolder implements InventoryHolder
{
    private final int clanId;
    
    public ClanChestInventoryHolder(final int clanId) {
        this.clanId = clanId;
    }
    
    @NotNull
    public Inventory getInventory() {
        final Inventory inventory = Bukkit.createInventory((InventoryHolder)null, InventoryType.CHEST);
        Intrinsics.checkNotNullExpressionValue((Object)inventory, "createInventory(...)");
        return inventory;
    }
    
    private final int component1() {
        return this.clanId;
    }
    
    @NotNull
    public final ClanChestInventoryHolder copy(final int clanId) {
        return new ClanChestInventoryHolder(clanId);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClanChestInventoryHolder(clanId=" + this.clanId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(this.clanId);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof ClanChestInventoryHolder && this.clanId == ((ClanChestInventoryHolder)other).clanId);
    }
}
