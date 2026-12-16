// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.extension.platform.Actor;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.function.mask.Mask;

public class StackTool implements BlockTool
{
    private final int range;
    private final Mask mask;
    
    public StackTool(final int range, final Mask mask) {
        this.range = range;
        this.mask = mask;
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        if (face == null) {
            return false;
        }
        final BlockBag bag = session.getBlockBag(player);
        try (final EditSession editSession = session.createEditSession(player)) {
            final BlockStateHolder<?> block = editSession.getFullBlock(clicked.toVector().toBlockPoint());
            try {
                BlockVector3 position = clicked.toVector().toBlockPoint();
                for (int i = 0; i < this.range; ++i) {
                    position = position.add(face.toBlockVector());
                    if (!this.mask.test(position)) {
                        break;
                    }
                    editSession.setBlock(position, (Pattern)block);
                }
            }
            catch (final MaxChangedBlocksException ex) {}
            finally {
                session.remember(editSession);
            }
        }
        finally {
            if (bag != null) {
                bag.flushChanges();
            }
        }
        return true;
    }
    
    @Override
    public boolean canUse(final Actor actor) {
        return actor.hasPermission("worldedit.tool.stack");
    }
}
