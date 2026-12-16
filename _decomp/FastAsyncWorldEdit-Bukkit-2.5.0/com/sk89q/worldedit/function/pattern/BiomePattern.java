// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.math.BlockVector2;

public interface BiomePattern
{
    @Deprecated
    default BiomeType apply(final BlockVector2 position) {
        return this.applyBiome(position.toBlockVector3());
    }
    
    @NonAbstractForCompatibility(delegateName = "apply", delegateParams = { BlockVector2.class })
    default BiomeType applyBiome(final BlockVector3 position) {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        return this.apply(position.toBlockVector2());
    }
}
