// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.Session;

public class WaterBreathing extends Handler
{
    public static final Factory FACTORY;
    public boolean waterBreathing;
    
    public WaterBreathing(final Session session) {
        super(session);
    }
    
    public boolean hasWaterBreathing() {
        return this.waterBreathing;
    }
    
    public void setWaterBreathing(final boolean waterBreathing) {
        this.waterBreathing = waterBreathing;
    }
    
    public static boolean set(final LocalPlayer player, final Session session, final boolean value) {
        final WaterBreathing waterBreathing = session.getHandler(WaterBreathing.class);
        if (waterBreathing != null) {
            waterBreathing.setWaterBreathing(value);
            return true;
        }
        return false;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<WaterBreathing>
    {
        @Override
        public WaterBreathing create(final Session session) {
            return new WaterBreathing(session);
        }
    }
}
