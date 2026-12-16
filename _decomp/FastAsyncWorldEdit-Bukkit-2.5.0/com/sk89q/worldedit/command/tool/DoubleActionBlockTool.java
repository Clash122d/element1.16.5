// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.internal.util.NonAbstractForCompatibility;
import com.sk89q.worldedit.internal.util.DeprecationUtil;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;

public interface DoubleActionBlockTool extends BlockTool
{
    @Deprecated
    default boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked) {
        return this.actSecondary(server, config, player, session, clicked, null);
    }
    
    @NonAbstractForCompatibility(delegateName = "actSecondary", delegateParams = { Platform.class, LocalConfiguration.class, Player.class, LocalSession.class, Location.class })
    default boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session, final Location clicked, @Nullable final Direction face) {
        DeprecationUtil.checkDelegatingOverride(this.getClass());
        return this.actSecondary(server, config, player, session, clicked);
    }
}
