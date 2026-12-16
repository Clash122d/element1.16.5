// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot;

import org.bukkit.inventory.InventoryHolder;

public class InventoryHolderSnapshotResult
{
    private final boolean isSnapshot;
    private final InventoryHolder holder;
    
    public InventoryHolderSnapshotResult(final boolean isSnapshot, final InventoryHolder holder) {
        this.isSnapshot = isSnapshot;
        this.holder = holder;
    }
    
    public boolean isSnapshot() {
        return this.isSnapshot;
    }
    
    public InventoryHolder getHolder() {
        return this.holder;
    }
}
