// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.commands.CommandUtils;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.Session;

public class EntryFlag extends Handler
{
    public static final Factory FACTORY;
    private static final long MESSAGE_THRESHOLD = 2000L;
    private long lastMessage;
    
    public EntryFlag(final Session session) {
        super(session);
    }
    
    @Override
    public boolean onCrossBoundary(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Set<ProtectedRegion> entered, final Set<ProtectedRegion> exited, final MoveType moveType) {
        final boolean allowed = toSet.testState(player, Flags.ENTRY);
        if (!this.getSession().getManager().hasBypass(player, (World)to.getExtent()) && !allowed && moveType.isCancellable()) {
            final String message = toSet.queryValue(player, (Flag<String>)Flags.ENTRY_DENY_MESSAGE);
            final long now = System.currentTimeMillis();
            if (now - this.lastMessage > 2000L && message != null && !message.isEmpty()) {
                player.printRaw(CommandUtils.replaceColorMacros(message));
                this.lastMessage = now;
            }
            return false;
        }
        return true;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<EntryFlag>
    {
        @Override
        public EntryFlag create(final Session session) {
            return new EntryFlag(session);
        }
    }
}
