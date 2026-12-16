// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import javax.annotation.Nullable;
import org.bukkit.block.Biome;
import java.util.Objects;
import com.sk89q.worldedit.world.biome.BiomeData;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.translation.TranslationManager;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.registry.BiomeRegistry;

class BukkitBiomeRegistry implements BiomeRegistry
{
    @Override
    public Component getRichName(final BiomeType biomeType) {
        return TranslatableComponent.of(TranslationManager.makeTranslationKey("biome", biomeType.getId()));
    }
    
    @Deprecated
    @Nullable
    @Override
    public BiomeData getData(final BiomeType biome) {
        final Biome bukkitBiome = BukkitAdapter.adapt(biome);
        BiomeData biomeData;
        if (bukkitBiome == null) {
            biomeData = null;
        }
        else {
            final Biome obj = bukkitBiome;
            Objects.requireNonNull(obj);
            biomeData = obj::name;
        }
        return biomeData;
    }
}
