// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.rwg;

import net.sourcewriters.spigot.rwg.legacy.api.block.impl.CustomBlockData;
import ia.m.G;
import net.sourcewriters.spigot.rwg.legacy.api.block.IBlockData;
import net.sourcewriters.spigot.rwg.legacy.shaded.synapi.nbt.NbtCompound;
import net.sourcewriters.spigot.rwg.legacy.api.block.IBlockAccess;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.CompatibilityAddon;
import net.sourcewriters.spigot.rwg.legacy.api.RealisticWorldGenerator;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.CompatibilityBlockParser;

public final class RwgParser extends CompatibilityBlockParser
{
    public RwgParser(final RealisticWorldGenerator realisticWorldGenerator, final RwgAddon rwgAddon) {
        super(realisticWorldGenerator, (CompatibilityAddon)rwgAddon, "ia");
    }
    
    public IBlockData parse(final IBlockAccess blockAccess, final NbtCompound nbtCompound) {
        final String string = nbtCompound.getString("id");
        if (G.k().r(string) == null) {
            return null;
        }
        return (IBlockData)new CustomBlockData("ia", string);
    }
}
