// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.command;

import java.util.List;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import java.util.Collections;
import java.util.ArrayList;
import org.by1337.blib.command.CommandException;
import org.bukkit.Material;
import org.by1337.blib.block.replacer.BlockReplaceTask;
import org.by1337.blib.block.replacer.type.impl.MaterialBlock;
import org.by1337.blib.geom.IntAABB;
import org.by1337.blib.geom.Vec3i;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class SmoothCommand extends Command<CommandSender> implements CommandExecutor<CommandSender>
{
    public SmoothCommand(final String command) {
        super(command);
        this.executor(this);
    }
    
    @Override
    public void executes(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)sender;
        final Vec3i center = new Vec3i(player.getLocation().getBlockX(), player.getLocation().getBlockY(), player.getLocation().getBlockZ());
        final IntAABB aabb = new IntAABB(center.add(20, 20, 20), center.add(-20, -20, -20));
        final BlockSetAABB blockSetAABB = new BlockSetAABB(aabb, player.getWorld());
        blockSetAABB.replaceBlocks(block -> {
            final Material material = block.getType();
            if (!material.isSolid() || material.name().contains("LOG") || material.name().contains("LEAVES")) {
                return MaterialBlock.AIR;
            }
            else {
                return block;
            }
        });
        this.smoothSurface(blockSetAABB, aabb, center.getY());
        final BlockReplaceTask task = blockSetAABB.createApplyTask();
        task.setFlag(1042);
        task.start(player.getWorld());
    }
    
    private void smoothSurface(final BlockSetAABB blockSetAABB, final IntAABB aabb, final int targetY) {
        for (int x = aabb.getMinX(); x <= aabb.getMaxX(); ++x) {
            for (int z = aabb.getMinZ(); z <= aabb.getMaxZ(); ++z) {
                final List<Integer> heights = new ArrayList<Integer>();
                for (int y = aabb.getMinY(); y <= aabb.getMaxY(); ++y) {
                    final Vec3i vec3i = new Vec3i(x, y, z);
                    final ReplaceBlock block = blockSetAABB.getBlock(vec3i);
                    if (block != null && block.getType() != Material.AIR) {
                        heights.add(y);
                    }
                }
                if (!heights.isEmpty()) {
                    Collections.sort(heights);
                    final int medianHeight = heights.get(heights.size() / 2);
                    for (int y2 = aabb.getMinY(); y2 <= aabb.getMaxY(); ++y2) {
                        final Vec3i vec3i2 = new Vec3i(x, y2, z);
                        if (y2 < medianHeight) {
                            blockSetAABB.setBlock(vec3i2, new MaterialBlock(Material.DIRT));
                        }
                        else if (y2 == medianHeight) {
                            blockSetAABB.setBlock(vec3i2, new MaterialBlock(Material.GRASS_BLOCK));
                        }
                        else {
                            blockSetAABB.setBlock(vec3i2, MaterialBlock.AIR);
                        }
                    }
                }
            }
        }
    }
}
