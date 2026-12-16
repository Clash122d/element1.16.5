// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.DyeColor;
import org.bukkit.inventory.ItemStack;

public interface BannerDataProvider extends Provider
{
    DyeColor getBaseColor(final ItemStack stack);
    
    void setBaseColor(final ItemStack stack, final DyeColor color);
}
