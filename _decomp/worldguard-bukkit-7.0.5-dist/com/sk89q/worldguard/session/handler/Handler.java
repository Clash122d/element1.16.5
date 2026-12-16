// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.session.Session;

public abstract class Handler
{
    private final Session session;
    
    protected Handler(final Session session) {
        Preconditions.checkNotNull((Object)session, (Object)"session");
        this.session = session;
    }
    
    public Session getSession() {
        return this.session;
    }
    
    public void initialize(final LocalPlayer player, final Location current, final ApplicableRegionSet set) {
    }
    
    public boolean testMoveTo(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final MoveType moveType) {
        return true;
    }
    
    public boolean onCrossBoundary(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Set<ProtectedRegion> entered, final Set<ProtectedRegion> exited, final MoveType moveType) {
        return true;
    }
    
    public void tick(final LocalPlayer player, final ApplicableRegionSet set) {
    }
    
    @Nullable
    public StateFlag.State getInvincibility(final LocalPlayer player) {
        return null;
    }
    
    public Handler getWrappedHandler() {
        return this;
    }
    
    public abstract static class Factory<T extends Handler>
    {
        public abstract T create(final Session p0);
    }
}
