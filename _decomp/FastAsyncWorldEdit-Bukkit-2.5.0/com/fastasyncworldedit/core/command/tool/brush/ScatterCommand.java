// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.Iterator;
import java.util.List;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.extension.platform.PlatformCommandManager;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.event.platform.CommandEvent;
import com.fastasyncworldedit.core.wrappers.LocationMaskedPlayerWrapper;
import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.sk89q.worldedit.EditSession;

public class ScatterCommand extends ScatterBrush
{
    private final String command;
    private final boolean print;
    
    public ScatterCommand(final int count, final int distance, final String command, final boolean print) {
        super(count, distance);
        this.command = command;
        this.print = print;
    }
    
    @Override
    public void apply(final EditSession editSession, final LocalBlockVectorSet placed, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final int radius = this.getDistance();
        final CuboidRegionSelector selector = new CuboidRegionSelector(editSession.getWorld(), position.subtract(radius, radius, radius), position.add(radius, radius, radius));
        final String replaced = this.command.replace((CharSequence)"{x}", "" + position.getBlockX()).replace("{y}", Integer.toString(position.getBlockY())).replace("{z}", Integer.toString(position.getBlockZ())).replace("{world}", editSession.getWorld().getName()).replace("{size}", Integer.toString(radius));
        final Actor actor = editSession.getActor();
        if (actor instanceof final Player player) {
            player.setSelection(selector);
            final List<String> cmds = StringMan.split(replaced, ';');
            for (final String cmd : cmds) {
                final Player p = this.print ? new LocationMaskedPlayerWrapper(player, player.getLocation().setPosition(position.toVector3()), false) : new ScatterCommandPlayerWrapper(player, position);
                final CommandEvent event = new CommandEvent(p, cmd, editSession);
                PlatformCommandManager.getInstance().handleCommandOnCurrentThread(event);
            }
            return;
        }
        throw FaweCache.PLAYER_ONLY;
    }
    
    private static final class ScatterCommandPlayerWrapper extends LocationMaskedPlayerWrapper
    {
        ScatterCommandPlayerWrapper(final Player player, final BlockVector3 position) {
            super(player, player.getLocation().setPosition(position.toVector3()), false);
        }
        
        @Override
        public void print(final String msg) {
        }
        
        @Override
        public void print(final Component component) {
        }
        
        @Override
        public void printDebug(final String msg) {
        }
        
        @Override
        public void printError(final String msg) {
        }
        
        @Override
        public void printRaw(final String msg) {
        }
    }
}
