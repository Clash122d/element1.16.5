// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.rwg;

import ia.m.eJ;
import ia.m.G;
import net.sourcewriters.spigot.rwg.legacy.api.version.util.ServerVersion;
import net.sourcewriters.spigot.rwg.legacy.api.version.util.MinecraftVersion;
import net.sourcewriters.spigot.rwg.legacy.shaded.synapi.random.RandomNumberGenerator;
import net.sourcewriters.spigot.rwg.legacy.api.block.IBlockData;
import org.bukkit.block.Block;
import org.bukkit.Location;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.CompatibilityAddon;
import net.sourcewriters.spigot.rwg.legacy.api.RealisticWorldGenerator;
import net.sourcewriters.spigot.rwg.legacy.api.compatibility.CompatibilityBlockPlacer;

public class RwgPlacer extends CompatibilityBlockPlacer
{
    public RwgPlacer(final RealisticWorldGenerator realisticWorldGenerator, final CompatibilityAddon compatibilityAddon) {
        super(realisticWorldGenerator, compatibilityAddon, "ia");
    }
    
    public boolean placeBlock(final Location location, final Block block, final IBlockData blockData, final RandomNumberGenerator randomNumberGenerator, final MinecraftVersion minecraftVersion, final ServerVersion serverVersion) {
        final eJ r = G.k().r(blockData.getId());
        if (r == null) {
            return false;
        }
        r.ax(block);
        return true;
    }
}
