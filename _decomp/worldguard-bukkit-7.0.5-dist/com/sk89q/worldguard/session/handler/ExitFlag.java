// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.commands.CommandUtils;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldguard.protection.flags.StateFlag;

public class ExitFlag extends FlagValueChangeHandler<StateFlag.State>
{
    public static final Factory FACTORY;
    private static final long MESSAGE_THRESHOLD = 2000L;
    private String storedMessage;
    private boolean exitViaTeleport;
    private long lastMessage;
    
    public ExitFlag(final Session session) {
        super(session, Flags.EXIT);
        this.exitViaTeleport = false;
    }
    
    private void update(final LocalPlayer localPlayer, final ApplicableRegionSet set, final boolean allowed) {
        if (!allowed) {
            this.storedMessage = set.queryValue(localPlayer, (Flag<String>)Flags.EXIT_DENY_MESSAGE);
            this.exitViaTeleport = set.testState(localPlayer, Flags.EXIT_VIA_TELEPORT);
        }
    }
    
    private void sendMessage(final LocalPlayer player) {
        final long now = System.currentTimeMillis();
        if (now - this.lastMessage > 2000L && this.storedMessage != null && !this.storedMessage.isEmpty()) {
            player.printRaw(CommandUtils.replaceColorMacros(this.storedMessage));
            this.lastMessage = now;
        }
    }
    
    @Override
    protected void onInitialValue(final LocalPlayer player, final ApplicableRegionSet set, final StateFlag.State value) {
        this.update(player, set, StateFlag.test(value));
    }
    
    @Override
    protected boolean onSetValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final StateFlag.State currentValue, final StateFlag.State lastValue, final MoveType moveType) {
        if (this.getSession().getManager().hasBypass(player, (World)from.getExtent())) {
            return true;
        }
        final boolean lastAllowed = StateFlag.test(lastValue);
        final boolean allowed = StateFlag.test(currentValue);
        if (allowed && !lastAllowed && (!moveType.isTeleport() || !this.exitViaTeleport) && moveType.isCancellable()) {
            final Boolean override = toSet.queryValue(player, (Flag<Boolean>)Flags.EXIT_OVERRIDE);
            if (override == null || !override) {
                this.sendMessage(player);
                return false;
            }
        }
        this.update(player, toSet, allowed);
        return true;
    }
    
    @Override
    protected boolean onAbsentValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final StateFlag.State lastValue, final MoveType moveType) {
        if (this.getSession().getManager().hasBypass(player, (World)from.getExtent())) {
            return true;
        }
        final boolean lastAllowed = StateFlag.test(lastValue);
        if (!lastAllowed && moveType.isCancellable()) {
            final Boolean override = toSet.queryValue(player, (Flag<Boolean>)Flags.EXIT_OVERRIDE);
            if (override == null || !override) {
                this.sendMessage(player);
                return false;
            }
        }
        return true;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<ExitFlag>
    {
        @Override
        public ExitFlag create(final Session session) {
            return new ExitFlag(session);
        }
    }
}
