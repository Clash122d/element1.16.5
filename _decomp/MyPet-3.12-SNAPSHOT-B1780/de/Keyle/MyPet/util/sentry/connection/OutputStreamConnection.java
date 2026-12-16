// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import java.io.IOException;
import de.Keyle.MyPet.util.sentry.event.Event;
import de.Keyle.MyPet.util.sentry.marshaller.Marshaller;
import java.io.OutputStream;
import java.nio.charset.Charset;

public class OutputStreamConnection extends AbstractConnection
{
    private static final Charset UTF_8;
    private final OutputStream outputStream;
    private Marshaller marshaller;
    
    public OutputStreamConnection(final OutputStream outputStream) {
        super(null, null);
        this.outputStream = outputStream;
    }
    
    @Override
    protected synchronized void doSend(final Event event) throws ConnectionException {
        try {
            this.outputStream.write("Sentry event:\n".getBytes(OutputStreamConnection.UTF_8));
            this.marshaller.marshall(event, this.outputStream);
            this.outputStream.write("\n".getBytes(OutputStreamConnection.UTF_8));
            this.outputStream.flush();
        }
        catch (final IOException e) {
            throw new ConnectionException("Couldn't sent the event properly", e);
        }
    }
    
    @Override
    public void close() throws IOException {
        this.outputStream.close();
    }
    
    public void setMarshaller(final Marshaller marshaller) {
        this.marshaller = marshaller;
    }
    
    static {
        UTF_8 = Charset.forName("UTF-8");
    }
}
