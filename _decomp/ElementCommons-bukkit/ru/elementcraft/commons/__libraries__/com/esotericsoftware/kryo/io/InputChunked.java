// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.InputStream;

public class InputChunked extends Input
{
    private int chunkSize;
    
    public InputChunked() {
        this.chunkSize = -1;
    }
    
    public InputChunked(final int bufferSize) {
        super(bufferSize);
        this.chunkSize = -1;
    }
    
    public InputChunked(final InputStream inputStream) {
        super(inputStream);
        this.chunkSize = -1;
    }
    
    public InputChunked(final InputStream inputStream, final int bufferSize) {
        super(inputStream, bufferSize);
        this.chunkSize = -1;
    }
    
    @Override
    public void setInputStream(final InputStream inputStream) {
        super.setInputStream(inputStream);
        this.chunkSize = -1;
    }
    
    @Override
    public void setBuffer(final byte[] bytes, final int offset, final int count) {
        super.setBuffer(bytes, offset, count);
        this.chunkSize = -1;
    }
    
    @Override
    public void reset() {
        super.reset();
        this.chunkSize = -1;
    }
    
    @Override
    protected int fill(final byte[] buffer, final int offset, final int count) throws KryoException {
        if (this.chunkSize == -1) {
            if (!this.readChunkSize()) {
                return -1;
            }
        }
        else if (this.chunkSize == 0) {
            return -1;
        }
        final int actual = super.fill(buffer, offset, Math.min(this.chunkSize, count));
        this.chunkSize -= actual;
        if (this.chunkSize == 0 && !this.readChunkSize()) {
            return -1;
        }
        return actual;
    }
    
    private boolean readChunkSize() {
        try {
            final InputStream inputStream = this.getInputStream();
            int offset = 0;
            int result = 0;
            while (offset < 32) {
                final int b = inputStream.read();
                if (b == -1) {
                    return false;
                }
                result |= (b & 0x7F) << offset;
                if ((b & 0x80) == 0x0) {
                    this.chunkSize = result;
                    if (Log.TRACE && this.chunkSize > 0) {
                        Log.trace("kryo", "Read chunk: " + this.chunkSize);
                    }
                    return true;
                }
                offset += 7;
            }
        }
        catch (final IOException ex) {
            throw new KryoException("Unable to read chunk size.", ex);
        }
        throw new KryoException("Unable to read chunk size: malformed integer");
    }
    
    public void nextChunk() {
        this.position = this.limit;
        if (this.chunkSize == -1) {
            this.readChunkSize();
        }
        while (this.chunkSize > 0) {
            this.skip(this.chunkSize);
        }
        this.chunkSize = -1;
        if (Log.TRACE) {
            Log.trace("kryo", "Next chunk.");
        }
    }
}
