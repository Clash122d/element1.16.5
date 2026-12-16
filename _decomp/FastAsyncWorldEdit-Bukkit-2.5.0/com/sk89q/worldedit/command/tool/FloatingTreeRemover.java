// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import java.util.Iterator;
import java.util.Set;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.world.World;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockCategories;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.math.BlockVector3;

public class FloatingTreeRemover implements BlockTool
{
    private final int rangeSq;
    private final BlockVector3[] recurseDirections;
    
    public FloatingTreeRemover() {
        this.recurseDirections = new BlockVector3[] { Direction.NORTH.toBlockVector(), Direction.EAST.toBlockVector(), Direction.SOUTH.toBlockVector(), Direction.WEST.toBlockVector(), Direction.UP.toBlockVector(), Direction.DOWN.toBlockVector() };
        this.rangeSq = 10000;
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.tool.deltree");
    }
    
    private boolean isTreeBlock(final BlockType type) {
        return BlockCategories.LEAVES.contains(type) || BlockCategories.LOGS.contains(type) || type == BlockTypes.RED_MUSHROOM_BLOCK || type == BlockTypes.BROWN_MUSHROOM_BLOCK || type == BlockTypes.MUSHROOM_STEM || type == BlockTypes.VINE;
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final World world = (World)clicked.getExtent();
        final BlockState state = world.getBlock(clicked.toVector().toBlockPoint());
        if (!this.isTreeBlock(state.getBlockType())) {
            player.print(Caption.of("worldedit.tool.deltree.not-tree", new Object[0]));
            return true;
        }
        try (final EditSession editSession = session.createEditSession(player, "FloatingTreeRemover")) {
            try {
                final Set<BlockVector3> blockSet = this.bfs(world, clicked.toVector().toBlockPoint());
                if (blockSet == null) {
                    player.print(Caption.of("worldedit.tool.deltree.not-floating", new Object[0]));
                    final boolean b = true;
                    session.remember(editSession);
                    if (editSession != null) {
                        editSession.close();
                    }
                    return b;
                }
                for (final BlockVector3 blockVector : blockSet) {
                    final BlockState otherState = editSession.getBlock(blockVector);
                    if (this.isTreeBlock(otherState.getBlockType())) {
                        editSession.setBlock(blockVector, BlockTypes.AIR.getDefaultState());
                    }
                }
            }
            catch (final MaxChangedBlocksException e) {
                player.print(Caption.of("worldedit.tool.max-block-changes", new Object[0]));
            }
            finally {
                session.remember(editSession);
            }
        }
        return true;
    }
    
    private Set<BlockVector3> bfs(final World world, final BlockVector3 origin) {
        final LocalBlockVectorSet visited = new LocalBlockVectorSet();
        final LocalBlockVectorSet queue = new LocalBlockVectorSet();
        queue.add(origin);
        visited.add(origin);
        while (!queue.isEmpty()) {
            final Iterator<BlockVector3> iter = queue.iterator();
            while (iter.hasNext()) {
                final BlockVector3 current = iter.next();
                iter.remove();
                for (final BlockVector3 recurseDirection : this.recurseDirections) {
                    final BlockVector3 next = current.add(recurseDirection);
                    if (origin.distanceSq(next) <= this.rangeSq) {
                        if (visited.add(next)) {
                            final BlockState state = world.getBlock(next);
                            if (!state.getBlockType().getMaterial().isAir()) {
                                if (state.getBlockType() != BlockTypes.SNOW) {
                                    if (this.isTreeBlock(state.getBlockType())) {
                                        queue.add(next);
                                    }
                                    else {
                                        final BlockType currentType = world.getBlock(current).getBlockType();
                                        if (!BlockCategories.LEAVES.contains(currentType) && currentType != BlockTypes.VINE) {
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return visited;
    }
}
