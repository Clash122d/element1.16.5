// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.eventtypes;

import ac.vulcan.anticheat.Vulcan_sl;
import ac.vulcan.anticheat.Vulcan_Qh;

public interface PostTaskEvent
{
    boolean Vulcan_F(final Object[] p0);
    
    @Vulcan_Qh
    Runnable Vulcan_J(final Object[] p0);
    
    void Vulcan_G(@Vulcan_sl final Runnable p0);
}
