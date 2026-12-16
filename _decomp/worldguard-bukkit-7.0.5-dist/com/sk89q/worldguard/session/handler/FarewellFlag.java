// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import java.util.Iterator;
import java.util.function.BiConsumer;
import com.sk89q.worldguard.util.MessagingUtil;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldedit.util.Location;
import com.google.common.collect.Sets;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Collections;
import com.sk89q.worldguard.session.Session;
import java.util.Set;

public class FarewellFlag extends Handler
{
    public static final Factory FACTORY;
    private Set<String> lastMessageStack;
    private Set<String> lastTitleStack;
    
    public FarewellFlag(final Session session) {
        super(session);
        this.lastMessageStack = Collections.emptySet();
        this.lastTitleStack = Collections.emptySet();
    }
    
    private Set<String> getMessages(final LocalPlayer player, final ApplicableRegionSet set, final Flag<String> flag) {
        return Sets.newLinkedHashSet((Iterable)set.queryAllValues(player, flag));
    }
    
    @Override
    public void initialize(final LocalPlayer player, final Location current, final ApplicableRegionSet set) {
        this.lastMessageStack = this.getMessages(player, set, Flags.FAREWELL_MESSAGE);
        this.lastTitleStack = this.getMessages(player, set, Flags.FAREWELL_TITLE);
    }
    
    @Override
    public boolean onCrossBoundary(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Set<ProtectedRegion> entered, final Set<ProtectedRegion> exited, final MoveType moveType) {
        this.lastMessageStack = this.collectAndSend(player, toSet, Flags.FAREWELL_MESSAGE, this.lastMessageStack, MessagingUtil::sendStringToChat);
        this.lastTitleStack = this.collectAndSend(player, toSet, Flags.FAREWELL_TITLE, this.lastTitleStack, MessagingUtil::sendStringToTitle);
        return true;
    }
    
    private Set<String> collectAndSend(final LocalPlayer player, final ApplicableRegionSet toSet, final Flag<String> flag, final Set<String> stack, final BiConsumer<LocalPlayer, String> msgFunc) {
        final Set<String> messages = this.getMessages(player, toSet, flag);
        if (!messages.isEmpty()) {
            for (final ProtectedRegion region : toSet) {
                final String message = region.getFlag(flag);
                if (message != null) {
                    messages.add(message);
                }
            }
        }
        for (final String message2 : stack) {
            if (!messages.contains(message2)) {
                msgFunc.accept(player, message2);
                break;
            }
        }
        return messages;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<FarewellFlag>
    {
        @Override
        public FarewellFlag create(final Session session) {
            return new FarewellFlag(session);
        }
    }
}
