// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import java.util.Iterator;
import java.util.Collection;
import java.util.function.BiConsumer;
import com.sk89q.worldguard.util.MessagingUtil;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.util.Location;
import com.google.common.collect.Sets;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import java.util.Collections;
import com.sk89q.worldguard.session.Session;
import java.util.Set;

public class GreetingFlag extends Handler
{
    public static final Factory FACTORY;
    private Set<String> lastMessageStack;
    private Set<String> lastTitleStack;
    
    public GreetingFlag(final Session session) {
        super(session);
        this.lastMessageStack = Collections.emptySet();
        this.lastTitleStack = Collections.emptySet();
    }
    
    private Set<String> getMessages(final LocalPlayer player, final ApplicableRegionSet set, final Flag<String> flag) {
        return Sets.newLinkedHashSet((Iterable)set.queryAllValues(player, flag));
    }
    
    @Override
    public boolean onCrossBoundary(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Set<ProtectedRegion> entered, final Set<ProtectedRegion> exited, final MoveType moveType) {
        this.lastMessageStack = this.sendAndCollect(player, toSet, Flags.GREET_MESSAGE, this.lastMessageStack, MessagingUtil::sendStringToChat);
        this.lastTitleStack = this.sendAndCollect(player, toSet, Flags.GREET_TITLE, this.lastTitleStack, MessagingUtil::sendStringToTitle);
        return true;
    }
    
    private Set<String> sendAndCollect(final LocalPlayer player, final ApplicableRegionSet toSet, final Flag<String> flag, Set<String> stack, final BiConsumer<LocalPlayer, String> msgFunc) {
        final Collection<String> messages = this.getMessages(player, toSet, flag);
        for (final String message : messages) {
            if (!stack.contains(message)) {
                msgFunc.accept(player, message);
                break;
            }
        }
        stack = Sets.newHashSet((Iterable)messages);
        if (!stack.isEmpty()) {
            for (final ProtectedRegion region : toSet) {
                final String message2 = region.getFlag(flag);
                if (message2 != null) {
                    stack.add(message2);
                }
            }
        }
        return stack;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<GreetingFlag>
    {
        @Override
        public GreetingFlag create(final Session session) {
            return new GreetingFlag(session);
        }
    }
}
