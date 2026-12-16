// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import de.Keyle.MyPet.util.sentry.event.Event;

public interface EventSendCallback
{
    void onFailure(final Event p0, final Exception p1);
    
    void onSuccess(final Event p0);
}
