// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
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

public class SinglePickaxe implements BlockTool
{
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.superpickaxe");
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final World world = (World)clicked.getExtent();
        final BlockVector3 blockPoint = clicked.toBlockPoint();
        final BlockType blockType = world.getBlock(blockPoint).getBlockType();
        if (blockType == BlockTypes.BEDROCK && !player.canDestroyBedrock()) {
            return false;
        }
        try (final EditSession editSession = session.createEditSession(player)) {
            try {
                editSession.getSurvivalExtent().setToolUse(config.superPickaxeDrop);
                editSession.setBlock(blockPoint, BlockTypes.AIR.getDefaultState());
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
