// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.version;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import java.util.function.Function;
import org.bukkit.entity.Player;

public interface VersionWrapper
{
    int getNextContainerId(final Player p0, final AnvilContainerWrapper p1);
    
    void handleInventoryCloseEvent(final Player p0);
    
    void sendPacketOpenWindow(final Player p0, final int p1, final Object p2);
    
    void sendPacketCloseWindow(final Player p0, final int p1);
    
    void sendPacketExperienceChange(final Player p0, final int p1);
    
    void setActiveContainerDefault(final Player p0);
    
    void setActiveContainer(final Player p0, final AnvilContainerWrapper p1);
    
    void setActiveContainerId(final AnvilContainerWrapper p0, final int p1);
    
    void addActiveContainerSlotListener(final AnvilContainerWrapper p0, final Player p1);
    
    AnvilContainerWrapper newContainerAnvil(final Player p0, final Object p1);
    
    default boolean isCustomTitleSupported() {
        return true;
    }
    
    Object literalChatComponent(final String p0);
    
    Object jsonChatComponent(final String p0);
    
    public interface AnvilContainerWrapper
    {
        default String getRenameText() {
            return null;
        }
        
        default void setRenameText(final String text) {
        }
        
        default void setRenameVisitor(final Function<String, ItemStack> renameVisitor) {
        }
        
        default void setLeftItem(final ItemStack item) {
        }
        
        default void setMiddleItem(final ItemStack item) {
        }
        
        default void setRightItem(final ItemStack item) {
        }
        
        Inventory getBukkitInventory();
    }
}
