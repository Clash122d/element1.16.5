// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.RegionSelector;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.regions.selector.limit.SelectorLimits;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.extension.platform.permission.ActorSelectorLimits;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import org.apache.logging.log4j.Logger;

public enum SelectionWand implements DoubleActionBlockTool
{
    INSTANCE;
    
    private static final Logger LOGGER;
    
    @Override
    public boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final RegionSelector selector = session.getRegionSelector(player.getWorld());
        final BlockVector3 blockPoint = clicked.toVector().toBlockPoint();
        if (selector.selectPrimary(blockPoint, ActorSelectorLimits.forActor(player))) {
            if (Settings.settings().EXPERIMENTAL.OTHER) {
                SelectionWand.LOGGER.info("actSecondary Hit and about to explain with explainPrimarySelection");
            }
            selector.explainPrimarySelection(player, session, blockPoint);
        }
        return true;
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        final RegionSelector selector = session.getRegionSelector(player.getWorld());
        final BlockVector3 blockPoint = clicked.toVector().toBlockPoint();
        if (selector.selectSecondary(blockPoint, ActorSelectorLimits.forActor(player))) {
            if (Settings.settings().EXPERIMENTAL.OTHER) {
                SelectionWand.LOGGER.info("actPrimary Hit and about to explain with explainSecondarySelection");
            }
            selector.explainSecondarySelection(player, session, blockPoint);
        }
        return true;
    }
    
    @Override
    public boolean canUse(final Actor actor) {
        return actor.hasPermission("worldedit.selection.pos");
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
