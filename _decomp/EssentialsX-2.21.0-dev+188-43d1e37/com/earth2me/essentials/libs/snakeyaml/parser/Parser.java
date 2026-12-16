// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.snakeyaml.parser;

import com.earth2me.essentials.libs.snakeyaml.events.Event;

public interface Parser
{
    boolean checkEvent(final Event.ID p0);
    
    Event peekEvent();
    
    Event getEvent();
}
