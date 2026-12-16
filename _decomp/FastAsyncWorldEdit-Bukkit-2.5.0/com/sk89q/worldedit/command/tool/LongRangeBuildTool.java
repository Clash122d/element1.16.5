// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.function.pattern.Pattern;

public class LongRangeBuildTool extends BrushTool implements DoubleActionTraceTool
{
    private final Pattern primary;
    private final Pattern secondary;
    
    public LongRangeBuildTool(final Pattern secondary, final Pattern primary) {
        super("worldedit.tool.lrbuild");
        this.primary = primary;
        this.secondary = secondary;
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.tool.lrbuild");
    }
    
    @Override
    public boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session) {
        final Location pos = this.getTargetFace(player);
        if (pos == null) {
            return false;
        }
        final BlockBag bag = session.getBlockBag(player);
        try (final EditSession editSession = session.createEditSession(player, "LongRangeBuildTool")) {
            try {
                final BlockVector3 blockPoint = pos.toVector().toBlockPoint();
                final BaseBlock applied = this.secondary.applyBlock(blockPoint);
                if (applied.getBlockType().getMaterial().isAir()) {
                    editSession.setBlock(blockPoint, this.secondary);
                }
                else {
                    editSession.setBlock(pos.toVector().subtract(pos.getDirection()).toBlockPoint(), this.secondary);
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
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session) {
        final Location pos = this.getTargetFace(player);
        if (pos == null) {
            return false;
        }
        final BlockBag bag = session.getBlockBag(player);
        try (final EditSession editSession = session.createEditSession(player, "LongRangeBuildTool")) {
            try {
                final BlockVector3 blockPoint = pos.toVector().toBlockPoint();
                final BaseBlock applied = this.primary.applyBlock(blockPoint);
                if (applied.getBlockType().getMaterial().isAir()) {
                    editSession.setBlock(blockPoint, this.primary);
                }
                else {
                    editSession.setBlock(pos.toVector().subtract(pos.getDirection()).toBlockPoint(), this.primary);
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
    
    private Location getTargetFace(final Player player) {
        final Mask mask = this.getTraceMask();
        Location target;
        if (this.range > -1) {
            target = player.getBlockTrace(this.getRange(), true, mask);
        }
        else {
            target = player.getBlockTrace(LongRangeBuildTool.MAX_RANGE, false, mask);
        }
        if (target == null) {
            player.print(Caption.of("worldedit.tool.no-block", new Object[0]));
            return null;
        }
        return target;
    }
}
