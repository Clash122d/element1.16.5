// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.inventory.ItemStack;
import net.essentialsx.providers.NullableProvider;

@NullableProvider
public interface SerializationProvider extends Provider
{
    byte[] serializeItem(final ItemStack stack);
    
    ItemStack deserializeItem(final byte[] bytes);
}
