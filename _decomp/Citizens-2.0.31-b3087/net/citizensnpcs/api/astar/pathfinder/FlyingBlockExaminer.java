// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import net.citizensnpcs.api.util.SpigotUtil;
import org.bukkit.block.Block;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.util.Vector;

public class FlyingBlockExaminer implements NeighbourGeneratorBlockExaminer
{
    private static final Vector UP;
    private static Material WEB;
    
    @Override
    public float getCost(final BlockSource source, final PathPoint point) {
        final Vector pos = point.getVector();
        final Material above = source.getMaterialAt(pos.clone().add(FlyingBlockExaminer.UP));
        final Material in = source.getMaterialAt(pos);
        if (above == FlyingBlockExaminer.WEB || in == FlyingBlockExaminer.WEB) {
            return 0.5f;
        }
        return 0.0f;
    }
    
    @Override
    public List<PathPoint> getNeighbours(final BlockSource source, final PathPoint point) {
        final List<PathPoint> neighbours = Lists.newArrayList();
        for (int x = -1; x <= 1; ++x) {
            for (int y = -1; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    if (x != 0 || y != 0 || z != 0) {
                        final Vector mod = point.getVector().clone().add(new Vector(x, y, z));
                        if (mod.getY() >= 0.0 && mod.getY() <= 255.0) {
                            if (!mod.equals((Object)point.getVector())) {
                                neighbours.add(point.createAtOffset(mod));
                            }
                        }
                    }
                }
            }
        }
        return neighbours;
    }
    
    @Override
    public BlockExaminer.PassableState isPassable(final BlockSource source, final PathPoint point) {
        final Vector pos = point.getVector();
        final Block above = source.getBlockAt(pos.clone().add(FlyingBlockExaminer.UP));
        final Block in = source.getBlockAt(pos);
        if (MinecraftBlockExaminer.isLiquid(above.getType(), in.getType())) {
            return BlockExaminer.PassableState.UNPASSABLE;
        }
        return BlockExaminer.PassableState.fromBoolean(MinecraftBlockExaminer.canStandIn(above, in));
    }
    
    static {
        UP = new Vector(0, 1, 0);
        FlyingBlockExaminer.WEB = (SpigotUtil.isUsing1_13API() ? Material.COBWEB : Material.valueOf("WEB"));
    }
}
