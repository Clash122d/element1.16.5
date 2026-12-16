// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api;

import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;

public interface NMSHelper
{
    OfflinePlayer getPlayer(final BlockCommandSender p0);
    
    String getTexture(final SkullMeta p0);
    
    InventoryView openAnvilInventory(final Player p0, final Inventory p1, final String p2);
    
    void setTexture(final String p0, final SkullMeta p1);
    
    void updateInventoryTitle(final Player p0, final InventoryView p1, final String p2);
}
