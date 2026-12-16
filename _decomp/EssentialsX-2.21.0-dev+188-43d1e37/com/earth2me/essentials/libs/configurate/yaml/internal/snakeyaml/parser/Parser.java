// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.parser;

import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.events.Event;

public interface Parser
{
    boolean checkEvent(final Event.ID p0);
    
    Event peekEvent();
    
    Event getEvent();
}
