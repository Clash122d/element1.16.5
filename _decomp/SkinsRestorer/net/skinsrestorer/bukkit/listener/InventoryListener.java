// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.listener;

import net.skinsrestorer.shadow.javax.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.Inventory;
import net.skinsrestorer.bukkit.gui.SkinsGUIHolder;
import org.bukkit.event.inventory.InventoryClickEvent;
import net.skinsrestorer.shared.log.SRLogger;
import org.bukkit.event.Listener;

public class InventoryListener implements Listener
{
    private final SRLogger logger;
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryClick(final InventoryClickEvent event) {
        final Inventory topInventory = event.getView().getTopInventory();
        final InventoryHolder holder = topInventory.getHolder();
        if (holder instanceof SkinsGUIHolder) {
            final SkinsGUIHolder guiHolder = (SkinsGUIHolder)holder;
            if (this.isInTop(topInventory, event.getRawSlot())) {
                try {
                    guiHolder.onClick(event);
                }
                catch (final Throwable e) {
                    this.logger.severe("Failed to handle inventory click event", e);
                }
            }
            event.setCancelled(true);
        }
    }
    
    public boolean isInTop(final Inventory topInventory, final int rawSlot) {
        return rawSlot < topInventory.getSize();
    }
    
    @Inject
    public InventoryListener(final SRLogger logger) {
        this.logger = logger;
    }
}
