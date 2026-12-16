// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import net.essentialsx.providers.NullableProvider;

@NullableProvider
public interface BiomeKeyProvider extends Provider
{
    NamespacedKey getBiomeKey(final Block block);
}
