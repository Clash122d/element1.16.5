// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import de.Keyle.MyPet.util.sentry.event.Event;
import java.io.Closeable;

public interface Connection extends Closeable
{
    void send(final Event p0) throws ConnectionException;
    
    void addEventSendCallback(final EventSendCallback p0);
}
