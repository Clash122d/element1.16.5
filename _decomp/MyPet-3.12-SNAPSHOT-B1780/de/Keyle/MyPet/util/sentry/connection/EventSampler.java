// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import de.Keyle.MyPet.util.sentry.event.Event;

public interface EventSampler
{
    boolean shouldSendEvent(final Event p0);
}
