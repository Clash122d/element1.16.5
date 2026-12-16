// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

import java.io.IOException;
import io.netty.buffer.ByteBuf;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.Body;
import java.io.InputStream;
import org.slf4j.Logger;

public final class InputStreamBodyGenerator implements BodyGenerator
{
    private static final Logger LOGGER;
    private final InputStream inputStream;
    private final long contentLength;
    
    public InputStreamBodyGenerator(final InputStream inputStream) {
        this(inputStream, -1L);
    }
    
    public InputStreamBodyGenerator(final InputStream inputStream, final long contentLength) {
        this.inputStream = inputStream;
        this.contentLength = contentLength;
    }
    
    public InputStream getInputStream() {
        return this.inputStream;
    }
    
    public long getContentLength() {
        return this.contentLength;
    }
    
    @Override
    public Body createBody() {
        return new InputStreamBody(this.inputStream, this.contentLength);
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)InputStreamBody.class);
    }
    
    private class InputStreamBody implements Body
    {
        private final InputStream inputStream;
        private final long contentLength;
        private byte[] chunk;
        
        private InputStreamBody(final InputStream inputStream, final long contentLength) {
            this.inputStream = inputStream;
            this.contentLength = contentLength;
        }
        
        @Override
        public long getContentLength() {
            return this.contentLength;
        }
        
        @Override
        public BodyState transferTo(final ByteBuf target) {
            this.chunk = new byte[target.writableBytes() - 10];
            int read = -1;
            boolean write = false;
            try {
                read = this.inputStream.read(this.chunk);
            }
            catch (final IOException ex) {
                InputStreamBodyGenerator.LOGGER.warn("Unable to read", (Throwable)ex);
            }
            if (read > 0) {
                target.writeBytes(this.chunk, 0, read);
                write = true;
            }
            return write ? BodyState.CONTINUE : BodyState.STOP;
        }
        
        @Override
        public void close() throws IOException {
            this.inputStream.close();
        }
    }
}
