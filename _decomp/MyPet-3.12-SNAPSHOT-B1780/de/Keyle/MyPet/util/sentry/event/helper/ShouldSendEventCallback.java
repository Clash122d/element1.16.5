// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.helper;

import de.Keyle.MyPet.util.sentry.event.Event;

public interface ShouldSendEventCallback
{
    boolean shouldSend(final Event p0);
}
