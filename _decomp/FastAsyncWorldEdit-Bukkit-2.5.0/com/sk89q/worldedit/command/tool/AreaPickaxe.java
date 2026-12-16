// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.extension.platform.Actor;

public class AreaPickaxe implements BlockTool
{
    private final int range;
    
    public AreaPickaxe(final int range) {
        this.range = range;
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.superpickaxe.area");
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked) {
        final int ox = clicked.getBlockX();
        final int oy = clicked.getBlockY();
        final int oz = clicked.getBlockZ();
        final BlockType initialType = clicked.getExtent().getBlock(clicked.toVector().toBlockPoint()).getBlockType();
        if (initialType.getMaterial().isAir()) {
            return false;
        }
        if (initialType == BlockTypes.BEDROCK && !player.canDestroyBedrock()) {
            return false;
        }
        try (final EditSession editSession = session.createEditSession(player, "AreaPickaxe")) {
            editSession.getSurvivalExtent().setToolUse(config.superPickaxeManyDrop);
            final int maxY = editSession.getMaxY();
            try {
                for (int x = ox - this.range; x <= ox + this.range; ++x) {
                    for (int y = oy - this.range; y <= oy + this.range && y <= maxY; ++y) {
                        for (int z = oz - this.range; z <= oz + this.range; ++z) {
                            if (initialType.equals(editSession.getBlock(x, y, z).getBlockType())) {
                                if (editSession.setBlock(x, y, z, BlockTypes.AIR.getDefaultState())) {
                                    final BlockVector3 pos = BlockVector3.at(x, y, z);
                                    ((World)clicked.getExtent()).queueBlockBreakEffect(server, pos, initialType, clicked.toVector().toBlockPoint().distanceSq(pos));
                                }
                            }
                        }
                    }
                }
                editSession.flushQueue();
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
}
