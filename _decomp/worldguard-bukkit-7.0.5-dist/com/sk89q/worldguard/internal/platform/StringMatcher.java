// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.platform;

import javax.annotation.Nullable;
import com.google.common.collect.Lists;
import java.util.Iterator;
import com.sk89q.worldguard.LocalPlayer;
import java.util.List;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;

public interface StringMatcher
{
    World matchWorld(final Actor p0, final String p1) throws CommandException;
    
    List<LocalPlayer> matchPlayerNames(final String p0);
    
    default Iterable<? extends LocalPlayer> checkPlayerMatch(final List<? extends LocalPlayer> players) throws CommandException {
        if (players.isEmpty()) {
            throw new CommandException("No players matched query.");
        }
        return players;
    }
    
    Iterable<? extends LocalPlayer> matchPlayers(final Actor p0, final String p1) throws CommandException;
    
    default LocalPlayer matchSinglePlayer(final Actor sender, final String filter) throws CommandException {
        final Iterator<? extends LocalPlayer> players = this.matchPlayers(sender, filter).iterator();
        final LocalPlayer match = (LocalPlayer)players.next();
        if (players.hasNext()) {
            throw new CommandException("More than one player found! Use @<name> for exact matching.");
        }
        return match;
    }
    
    Actor matchPlayerOrConsole(final Actor p0, final String p1) throws CommandException;
    
    default Iterable<LocalPlayer> matchPlayers(final LocalPlayer player) {
        return Lists.newArrayList((Object[])new LocalPlayer[] { player });
    }
    
    @Nullable
    World getWorldByName(final String p0);
    
    String replaceMacros(final Actor p0, final String p1);
}
