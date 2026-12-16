// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;

public interface DoubleActionTraceTool extends TraceTool
{
    boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session);
}
