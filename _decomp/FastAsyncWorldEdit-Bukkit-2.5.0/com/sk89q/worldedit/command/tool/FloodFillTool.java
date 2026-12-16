// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import java.util.Set;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.function.block.BlockReplace;
import com.sk89q.worldedit.extent.Extent;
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
import com.sk89q.worldedit.function.pattern.Pattern;

public class FloodFillTool implements BlockTool
{
    private final int range;
    private final Pattern pattern;
    
    public FloodFillTool(final int range, final Pattern pattern) {
        this.range = range;
        this.pattern = pattern;
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.tool.flood-fill");
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final World world = (World)clicked.getExtent();
        final BlockVector3 origin = clicked.toVector().toBlockPoint();
        final BlockType initialType = world.getBlock(origin).getBlockType();
        if (initialType.getMaterial().isAir()) {
            return true;
        }
        if (initialType == BlockTypes.BEDROCK && !player.canDestroyBedrock()) {
            return true;
        }
        try (final EditSession editSession = session.createEditSession(player, "FloodFillTool")) {
            try {
                final Mask mask = initialType.toMask(editSession);
                final BlockReplace function = new BlockReplace(editSession, this.pattern);
                final RecursiveVisitor visitor = new RecursiveVisitor(mask, function, this.range, editSession.getMinY(), editSession.getMaxY(), editSession);
                visitor.visit(origin);
                Operations.completeLegacy(visitor);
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
    
    private void recurse(final EditSession editSession, final BlockVector3 pos, final BlockVector3 origin, final int size, final BlockType initialType, final Set<BlockVector3> visited) throws MaxChangedBlocksException {
        if (origin.distance(pos) > size || visited.contains(pos)) {
            return;
        }
        visited.add(pos);
        if (editSession.getBlock(pos).getBlockType() == initialType) {
            editSession.setBlock(pos, this.pattern.applyBlock(pos));
            this.recurse(editSession, pos.add(1, 0, 0), origin, size, initialType, visited);
            this.recurse(editSession, pos.add(-1, 0, 0), origin, size, initialType, visited);
            this.recurse(editSession, pos.add(0, 0, 1), origin, size, initialType, visited);
            this.recurse(editSession, pos.add(0, 0, -1), origin, size, initialType, visited);
            this.recurse(editSession, pos.add(0, 1, 0), origin, size, initialType, visited);
            this.recurse(editSession, pos.add(0, -1, 0), origin, size, initialType, visited);
        }
    }
}
