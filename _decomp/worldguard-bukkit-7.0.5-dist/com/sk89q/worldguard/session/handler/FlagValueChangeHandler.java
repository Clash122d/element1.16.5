// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldguard.protection.flags.Flag;

public abstract class FlagValueChangeHandler<T> extends Handler
{
    private final Flag<T> flag;
    private T lastValue;
    
    protected FlagValueChangeHandler(final Session session, final Flag<T> flag) {
        super(session);
        this.flag = flag;
    }
    
    @Override
    public final void initialize(final LocalPlayer player, final Location current, final ApplicableRegionSet set) {
        this.onInitialValue(player, set, this.lastValue = set.queryValue(player, this.flag));
    }
    
    @Override
    public boolean onCrossBoundary(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Set<ProtectedRegion> entered, final Set<ProtectedRegion> exited, final MoveType moveType) {
        if (entered.isEmpty() && exited.isEmpty() && from.getExtent().equals(to.getExtent())) {
            return true;
        }
        final T currentValue = toSet.queryValue(player, this.flag);
        boolean allowed = true;
        if (currentValue == null && this.lastValue != null) {
            allowed = this.onAbsentValue(player, from, to, toSet, this.lastValue, moveType);
        }
        else if (currentValue != null && currentValue != this.lastValue) {
            allowed = this.onSetValue(player, from, to, toSet, currentValue, this.lastValue, moveType);
        }
        if (allowed) {
            this.lastValue = currentValue;
        }
        return allowed;
    }
    
    protected abstract void onInitialValue(final LocalPlayer p0, final ApplicableRegionSet p1, final T p2);
    
    protected abstract boolean onSetValue(final LocalPlayer p0, final Location p1, final Location p2, final ApplicableRegionSet p3, final T p4, final T p5, final MoveType p6);
    
    protected abstract boolean onAbsentValue(final LocalPlayer p0, final Location p1, final Location p2, final ApplicableRegionSet p3, final T p4, final MoveType p5);
}
