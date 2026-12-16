// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot;

import org.bukkit.inventory.Inventory;

public class InventoryHolderSnapshotOptionalSnapshots implements InventoryHolderSnapshot
{
    @Override
    public InventoryHolderSnapshotResult getHolder(final Inventory inventory, final boolean useSnapshot) {
        return new InventoryHolderSnapshotResult(useSnapshot, inventory.getHolder(useSnapshot));
    }
}
