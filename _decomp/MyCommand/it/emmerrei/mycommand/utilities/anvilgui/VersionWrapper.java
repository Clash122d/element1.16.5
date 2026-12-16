// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities.anvilgui;

import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;

public interface VersionWrapper
{
    int getNextContainerId(final Player p0, final Object p1);
    
    void handleInventoryCloseEvent(final Player p0);
    
    void sendPacketOpenWindow(final Player p0, final int p1, final Object p2);
    
    void sendPacketCloseWindow(final Player p0, final int p1);
    
    void setActiveContainerDefault(final Player p0);
    
    void setActiveContainer(final Player p0, final Object p1);
    
    void setActiveContainerId(final Object p0, final int p1);
    
    void addActiveContainerSlotListener(final Object p0, final Player p1);
    
    Inventory toBukkitInventory(final Object p0);
    
    Object newContainerAnvil(final Player p0, final Object p1);
    
    Object literalChatComponent(final String p0);
    
    Object jsonChatComponent(final String p0);
}
