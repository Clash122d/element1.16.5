// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import java.io.IOException;
import de.Keyle.MyPet.util.sentry.event.Event;

public class NoopConnection extends AbstractConnection
{
    public NoopConnection() {
        super(null, null);
    }
    
    @Override
    protected void doSend(final Event event) throws ConnectionException {
    }
    
    @Override
    public void close() throws IOException {
    }
}
