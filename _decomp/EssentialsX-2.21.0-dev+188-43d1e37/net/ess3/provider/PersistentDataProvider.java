// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.inventory.ItemStack;

public interface PersistentDataProvider extends Provider
{
    void set(final ItemStack itemStack, final String key, final String value);
    
    String getString(final ItemStack itemStack, final String key);
    
    void remove(final ItemStack itemStack, final String key);
}
