// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.util.TreeGenerator;

public class TreePlanter implements BlockTool
{
    private final TreeGenerator.TreeType treeType;
    
    public TreePlanter(final TreeGenerator.TreeType treeType) {
        this.treeType = treeType;
    }
    
    @Override
    public boolean canUse(final Actor player) {
        return player.hasPermission("worldedit.tool.tree");
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        try (final EditSession editSession = session.createEditSession(player)) {
            try {
                boolean successful = false;
                final BlockVector3 pos = clicked.toVector().add(0.0, 1.0, 0.0).toBlockPoint();
                for (int i = 0; i < 10; ++i) {
                    if (this.treeType.generate(editSession, pos)) {
                        successful = true;
                        break;
                    }
                }
                if (!successful) {
                    player.print(Caption.of("worldedit.tool.tree.obstructed", new Object[0]));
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
}
