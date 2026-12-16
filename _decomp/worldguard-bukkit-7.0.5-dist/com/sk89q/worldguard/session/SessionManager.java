// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session;

import javax.annotation.Nullable;
import com.sk89q.worldguard.session.handler.Handler;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.LocalPlayer;

public interface SessionManager
{
    boolean hasBypass(final LocalPlayer p0, final World p1);
    
    void resetAllStates();
    
    void resetState(final LocalPlayer p0);
    
    boolean customHandlersRegistered();
    
    boolean registerHandler(final Handler.Factory<? extends Handler> p0, @Nullable final Handler.Factory<? extends Handler> p1);
    
    boolean unregisterHandler(final Handler.Factory<? extends Handler> p0);
    
    Session createSession(final LocalPlayer p0);
    
    @Nullable
    Session getIfPresent(final LocalPlayer p0);
    
    Session get(final LocalPlayer p0);
}
