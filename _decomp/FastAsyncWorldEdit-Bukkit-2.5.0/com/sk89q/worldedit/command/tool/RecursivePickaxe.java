// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Set;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.fastasyncworldedit.core.function.mask.IdMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.block.BlockReplace;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.World;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.extension.platform.Actor;

public class RecursivePickaxe implements BlockTool
{
    private final double range;
    
    public RecursivePickaxe(final double range) {
        this.range = range;
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.superpickaxe.recursive");
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final World world = (World)clicked.getExtent();
        final BlockVector3 pos = clicked.toBlockPoint();
        final BlockVector3 origin = clicked.toVector().toBlockPoint();
        final BlockType initialType = world.getBlock(origin).getBlockType();
        if (initialType.getMaterial().isAir()) {
            return false;
        }
        if (initialType == BlockTypes.BEDROCK && !player.canDestroyBedrock()) {
            return false;
        }
        try (final EditSession editSession = session.createEditSession(player, "RecursivePickaxe")) {
            editSession.getSurvivalExtent().setToolUse(config.superPickaxeManyDrop);
            final int radius = (int)this.range;
            final BlockReplace replace = new BlockReplace(editSession, BlockTypes.AIR.getDefaultState());
            editSession.setMask(null);
            final RecursiveVisitor visitor = new RecursiveVisitor(new IdMask(editSession), replace, radius, editSession.getMinY(), editSession.getMaxY(), editSession);
            recurse(server, editSession, world, pos, origin, radius, initialType, visitor.getVisited());
            editSession.flushQueue();
            session.remember(editSession);
        }
        return true;
    }
    
    private static void recurse(final Platform server, final EditSession editSession, final World world, final BlockVector3 pos, final BlockVector3 origin, final double size, final BlockType initialType, final Set<BlockVector3> visited) throws MaxChangedBlocksException {
        final double distanceSq = origin.distanceSq(pos);
        if (distanceSq > size * size || visited.contains(pos)) {
            return;
        }
        visited.add(pos);
        if (editSession.getBlock(pos).getBlockType() != initialType) {
            return;
        }
        editSession.setBlock(pos, BlockTypes.AIR.getDefaultState());
        world.queueBlockBreakEffect(server, pos, initialType, distanceSq);
        recurse(server, editSession, world, pos.add(1, 0, 0), origin, size, initialType, visited);
        recurse(server, editSession, world, pos.add(-1, 0, 0), origin, size, initialType, visited);
        recurse(server, editSession, world, pos.add(0, 0, 1), origin, size, initialType, visited);
        recurse(server, editSession, world, pos.add(0, 0, -1), origin, size, initialType, visited);
        recurse(server, editSession, world, pos.add(0, 1, 0), origin, size, initialType, visited);
        recurse(server, editSession, world, pos.add(0, -1, 0), origin, size, initialType, visited);
    }
}
