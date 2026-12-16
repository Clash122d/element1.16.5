// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.rwg;

import net.sourcewriters.spigot.rwg.legacy.api.block.impl.CustomBlockData;
import ia.m.G;
import ia.m.eJ;
import net.sourcewriters.spigot.rwg.legacy.api.block.IBlockData;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.BlockState;
import net.sourcewriters.spigot.rwg.legacy.api.block.IBlockAccess;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.CompatibilityAddon;
import net.sourcewriters.spigot.rwg.legacy.api.RealisticWorldGenerator;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.CompatibilityBlockLoader;

public class RwgBlockSaver extends CompatibilityBlockLoader
{
    public RwgBlockSaver(final RealisticWorldGenerator realisticWorldGenerator, final CompatibilityAddon compatibilityAddon) {
        super(realisticWorldGenerator, compatibilityAddon, "ia");
    }
    
    public IBlockData load(final IBlockAccess blockAccess, final BlockState blockState, final BlockData blockData) {
        if (!eJ.h(blockData.getMaterial())) {
            return null;
        }
        final eJ r = G.k().r(G.k().b(blockState.getBlock()).W(blockState.getBlock()));
        if (r == null) {
            return null;
        }
        return (IBlockData)new CustomBlockData("ia", r.getNamespacedID());
    }
}
