// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holograms.api;

import org.bukkit.World;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

@Deprecated
public interface FloatingItem
{
    @Deprecated
    boolean update();
    
    @Deprecated
    void hide();
    
    @Deprecated
    void setItemStack(final ItemStack p0);
    
    @Deprecated
    ItemStack getItemStack();
    
    @Deprecated
    Location getLocation();
    
    @Deprecated
    double getX();
    
    @Deprecated
    double getY();
    
    @Deprecated
    double getZ();
    
    @Deprecated
    World getWorld();
    
    @Deprecated
    void teleport(final Location p0);
    
    @Deprecated
    void setTouchHandler(final ItemTouchHandler p0);
    
    @Deprecated
    ItemTouchHandler getTouchHandler();
    
    @Deprecated
    boolean hasTouchHandler();
    
    @Deprecated
    void setPickupHandler(final PickupHandler p0);
    
    @Deprecated
    PickupHandler getPickupHandler();
    
    @Deprecated
    boolean hasPickupHandler();
    
    @Deprecated
    long getCreationTimestamp();
    
    @Deprecated
    void delete();
    
    @Deprecated
    boolean isDeleted();
}
