// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.io.OutputStream;

public class OutputChunked extends Output
{
    public OutputChunked() {
    }
    
    public OutputChunked(final int bufferSize) {
        super(bufferSize);
    }
    
    public OutputChunked(final OutputStream outputStream) {
        super(outputStream);
    }
    
    public OutputChunked(final OutputStream outputStream, final int bufferSize) {
        super(outputStream, bufferSize);
    }
    
    @Override
    public void flush() throws KryoException {
        if (this.position() > 0) {
            try {
                this.writeChunkSize();
                super.flush();
                return;
            }
            catch (final IOException ex) {
                throw new KryoException(ex);
            }
        }
        super.flush();
    }
    
    private void writeChunkSize() throws IOException {
        int size = this.position();
        if (Log.TRACE) {
            Log.trace("kryo", "Write chunk: " + size + Util.pos(size));
        }
        final OutputStream outputStream = this.getOutputStream();
        if ((size & 0xFFFFFF80) == 0x0) {
            outputStream.write(size);
            return;
        }
        outputStream.write((size & 0x7F) | 0x80);
        size >>>= 7;
        if ((size & 0xFFFFFF80) == 0x0) {
            outputStream.write(size);
            return;
        }
        outputStream.write((size & 0x7F) | 0x80);
        size >>>= 7;
        if ((size & 0xFFFFFF80) == 0x0) {
            outputStream.write(size);
            return;
        }
        outputStream.write((size & 0x7F) | 0x80);
        size >>>= 7;
        if ((size & 0xFFFFFF80) == 0x0) {
            outputStream.write(size);
            return;
        }
        outputStream.write((size & 0x7F) | 0x80);
        size >>>= 7;
        outputStream.write(size);
    }
    
    public void endChunk() {
        this.flush();
        if (Log.TRACE) {
            Log.trace("kryo", "End chunk.");
        }
        try {
            this.getOutputStream().write(0);
        }
        catch (final IOException ex) {
            throw new KryoException(ex);
        }
    }
}
