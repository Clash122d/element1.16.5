// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.snakeyaml.parser;

import us.ajg0702.leaderboards.libs.snakeyaml.events.Event;

public interface Parser
{
    boolean checkEvent(final Event.ID p0);
    
    Event peekEvent();
    
    Event getEvent();
}
