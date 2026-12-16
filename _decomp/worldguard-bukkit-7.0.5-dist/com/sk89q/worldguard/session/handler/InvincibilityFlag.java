// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.session.Session;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.flags.StateFlag;

public class InvincibilityFlag extends FlagValueChangeHandler<StateFlag.State>
{
    public static final Factory FACTORY;
    @Nullable
    private StateFlag.State invincibility;
    
    public InvincibilityFlag(final Session session) {
        super(session, Flags.INVINCIBILITY);
    }
    
    @Override
    protected void onInitialValue(final LocalPlayer player, final ApplicableRegionSet set, final StateFlag.State value) {
        this.invincibility = value;
    }
    
    @Override
    protected boolean onSetValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final StateFlag.State currentValue, final StateFlag.State lastValue, final MoveType moveType) {
        this.invincibility = currentValue;
        return true;
    }
    
    @Override
    protected boolean onAbsentValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final StateFlag.State lastValue, final MoveType moveType) {
        this.invincibility = null;
        return true;
    }
    
    @Nullable
    @Override
    public StateFlag.State getInvincibility(final LocalPlayer player) {
        if (this.invincibility == StateFlag.State.DENY && player.hasPermission("worldguard.god.override-regions")) {
            return null;
        }
        return this.invincibility;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<InvincibilityFlag>
    {
        @Override
        public InvincibilityFlag create(final Session session) {
            return new InvincibilityFlag(session);
        }
    }
}
