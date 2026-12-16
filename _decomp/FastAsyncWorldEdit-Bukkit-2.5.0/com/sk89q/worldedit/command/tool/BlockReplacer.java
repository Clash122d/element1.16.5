// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.MaxChangedBlocksException;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.function.pattern.Pattern;

public class BlockReplacer implements DoubleActionBlockTool
{
    private Pattern pattern;
    
    public BlockReplacer(final Pattern pattern) {
        this.pattern = pattern;
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.tool.replacer");
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final BlockBag bag = session.getBlockBag(player);
        try (final EditSession editSession = session.createEditSession(player)) {
            try {
                final BlockVector3 position = clicked.toVector().toBlockPoint();
                editSession.setBlock(position, this.pattern);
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
    public boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final BaseBlock targetBlock = player.getWorld().getFullBlock(clicked.toVector().toBlockPoint());
        if (targetBlock != null) {
            this.pattern = targetBlock;
            player.print(Caption.of("worldedit.tool.repl.switched", targetBlock.getBlockType().getRichName()));
        }
        return true;
    }
}
