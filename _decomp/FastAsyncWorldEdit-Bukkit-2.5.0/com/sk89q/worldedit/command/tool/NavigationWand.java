// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;

public enum NavigationWand implements DoubleActionTraceTool
{
    INSTANCE;
    
    private static final String PRIMARY_PERMISSION = "worldedit.navigation.thru.tool";
    private static final String SECONDARY_PERMISSION = "worldedit.navigation.jumpto.tool";
    
    @Override
    public boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session) {
        if (!player.hasPermission("worldedit.navigation.jumpto.tool")) {
            return false;
        }
        final int maxDist = config.navigationWandMaxDistance;
        if (maxDist <= 0) {
            return false;
        }
        final Location pos = player.getSolidBlockTrace(maxDist);
        if (pos != null) {
            player.findFreePosition(pos);
        }
        else {
            player.print(Caption.of("worldedit.jumpto.none", new Object[0]));
        }
        return true;
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session) {
        if (!player.hasPermission("worldedit.navigation.thru.tool")) {
            return false;
        }
        final int maxDist = config.navigationWandMaxDistance;
        if (maxDist <= 0) {
            return false;
        }
        if (!player.passThroughForwardWall(Math.max(1, maxDist - 10))) {
            player.print(Caption.of("worldedit.thru.obstructed", new Object[0]));
        }
        return true;
    }
    
    @Override
    public boolean canUse(final Actor actor) {
        return actor.hasPermission("worldedit.navigation.thru.tool") || actor.hasPermission("worldedit.navigation.jumpto.tool");
    }
}
