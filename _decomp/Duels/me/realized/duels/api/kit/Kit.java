// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.kit;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public interface Kit
{
    @NotNull
    String getName();
    
    @NotNull
    ItemStack getDisplayed();
    
    boolean isUsePermission();
    
    void setUsePermission(final boolean p0);
    
    boolean isArenaSpecific();
    
    void setArenaSpecific(final boolean p0);
    
    boolean equip(@NotNull final Player p0);
    
    boolean isRemoved();
}
