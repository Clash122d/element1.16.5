// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.yaml.snakeyaml.parser;

import com.loohp.imageframe.libs.org.yaml.snakeyaml.events.Event;

public interface Parser
{
    boolean checkEvent(final Event.ID p0);
    
    Event peekEvent();
    
    Event getEvent();
}
