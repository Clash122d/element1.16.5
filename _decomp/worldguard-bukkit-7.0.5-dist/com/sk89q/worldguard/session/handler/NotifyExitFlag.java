// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.util.formatting.component.Notify;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.session.Session;

public class NotifyExitFlag extends FlagValueChangeHandler<Boolean>
{
    public static final Factory FACTORY;
    private Boolean notifiedForLeave;
    
    public NotifyExitFlag(final Session session) {
        super(session, Flags.NOTIFY_LEAVE);
        this.notifiedForLeave = false;
    }
    
    @Override
    protected void onInitialValue(final LocalPlayer player, final ApplicableRegionSet set, final Boolean value) {
    }
    
    @Override
    protected boolean onSetValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Boolean currentValue, final Boolean lastValue, final MoveType moveType) {
        return true;
    }
    
    @Override
    protected boolean onAbsentValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Boolean lastValue, final MoveType moveType) {
        WorldGuard.getInstance().getPlatform().broadcastNotification(new Notify(player.getName(), " left NOTIFY region").create());
        return true;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<NotifyExitFlag>
    {
        @Override
        public NotifyExitFlag create(final Session session) {
            return new NotifyExitFlag(session);
        }
    }
}
