// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller;

import java.io.IOException;
import java.io.OutputStream;
import de.Keyle.MyPet.util.sentry.event.Event;

public interface Marshaller
{
    void marshall(final Event p0, final OutputStream p1) throws IOException;
    
    String getContentType();
    
    String getContentEncoding();
    
    public static final class UncloseableOutputStream extends OutputStream
    {
        private final OutputStream originalStream;
        
        public UncloseableOutputStream(final OutputStream originalStream) {
            this.originalStream = originalStream;
        }
        
        @Override
        public void write(final int b) throws IOException {
            this.originalStream.write(b);
        }
        
        @Override
        public void write(final byte[] b) throws IOException {
            this.originalStream.write(b);
        }
        
        @Override
        public void write(final byte[] b, final int off, final int len) throws IOException {
            this.originalStream.write(b, off, len);
        }
        
        @Override
        public void flush() throws IOException {
            this.originalStream.flush();
        }
        
        @Override
        public void close() throws IOException {
        }
    }
}
