// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.Session;

public class GodMode extends Handler
{
    public static final Factory FACTORY;
    private boolean godMode;
    
    public GodMode(final Session session) {
        super(session);
    }
    
    public boolean hasGodMode(final LocalPlayer player) {
        return this.godMode;
    }
    
    public void setGodMode(final LocalPlayer player, final boolean godMode) {
        this.godMode = godMode;
    }
    
    @Nullable
    @Override
    public StateFlag.State getInvincibility(final LocalPlayer player) {
        return this.hasGodMode(player) ? StateFlag.State.ALLOW : null;
    }
    
    public static boolean set(final LocalPlayer player, final Session session, final boolean value) {
        final GodMode godMode = session.getHandler(GodMode.class);
        if (godMode != null) {
            godMode.setGodMode(player, value);
            return true;
        }
        return false;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<GodMode>
    {
        @Override
        public GodMode create(final Session session) {
            return new GodMode(session);
        }
    }
}
