// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.Iterator;
import java.util.List;
import com.fastasyncworldedit.core.wrappers.AsyncPlayer;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.extension.platform.PlatformCommandManager;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.event.platform.CommandEvent;
import com.fastasyncworldedit.core.util.StringMan;
import com.fastasyncworldedit.core.wrappers.SilentPlayerWrapper;
import com.fastasyncworldedit.core.wrappers.LocationMaskedPlayerWrapper;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class CommandBrush implements Brush
{
    private final String command;
    
    public CommandBrush(final String command) {
        this.command = ((command.charAt(0) == '/') ? ("/" + command) : command);
    }
    
    @Override
    public void build(final EditSession editSession, BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final int radius = (int)size;
        final CuboidRegionSelector selector = new CuboidRegionSelector(editSession.getWorld(), position.subtract(radius, radius, radius), position.add(radius, radius, radius));
        final String replaced = this.command.replace((CharSequence)"{x}", "" + position.getBlockX()).replace("{y}", Integer.toString(position.getBlockY())).replace("{z}", Integer.toString(position.getBlockZ())).replace("{world}", editSession.getWorld().getName()).replace("{size}", Integer.toString(radius));
        final Actor actor = editSession.getActor();
        if (actor instanceof final Player player) {
            final Location face = player.getBlockTraceFace(editSession.getWorld().getMaxY(), true);
            if (face == null) {
                position = position.add(0, 1, 1);
            }
            else {
                position = position.add(face.getDirection().toBlockPoint());
            }
            player.setSelection(selector);
            final AsyncPlayer wePlayer = new SilentPlayerWrapper(new LocationMaskedPlayerWrapper(player, new Location(player.getExtent(), position.toVector3())));
            final List<String> cmds = StringMan.split(replaced, ';');
            for (final String cmd : cmds) {
                final CommandEvent event = new CommandEvent(wePlayer, cmd);
                PlatformCommandManager.getInstance().handleCommandOnCurrentThread(event);
            }
            return;
        }
        throw FaweCache.PLAYER_ONLY;
    }
}
