// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.inventory.meta.ItemMeta;

public interface ItemUnbreakableProvider extends Provider
{
    void setUnbreakable(final ItemMeta meta, final boolean unbreakable);
}
