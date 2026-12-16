// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.buffer;

import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.event.Event;

public interface Buffer
{
    void add(final Event p0);
    
    void discard(final Event p0);
    
    Iterator<Event> getEvents();
}
