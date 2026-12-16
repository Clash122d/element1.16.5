// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.UnsafeValues;
import org.bukkit.RegionAccessor;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.BiomeKeyProvider;

@ProviderData(description = "Paper Biome Key Provider")
public class PaperBiomeKeyProvider implements BiomeKeyProvider
{
    @Override
    public NamespacedKey getBiomeKey(final Block block) {
        return Bukkit.getUnsafe().getBiomeKey((RegionAccessor)block.getWorld(), block.getX(), block.getY(), block.getZ());
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            UnsafeValues.class.getDeclaredMethod("getBiomeKey", RegionAccessor.class, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            return true;
        }
        catch (final Throwable ignored) {
            return false;
        }
    }
}
