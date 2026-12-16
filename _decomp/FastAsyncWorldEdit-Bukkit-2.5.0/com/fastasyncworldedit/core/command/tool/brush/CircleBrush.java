// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.command.tool.brush.Brush;

record CircleBrush(boolean filled) implements Brush {
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final Actor actor = editSession.getActor();
        if (actor instanceof final Player player) {
            final Vector3 normal = position.toVector3().subtract(player.getLocation());
            editSession.makeCircle(position, pattern, size, size, size, this.filled, normal);
            return;
        }
        throw FaweCache.PLAYER_ONLY;
    }
}
