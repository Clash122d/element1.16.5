// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.json.async;

import java.nio.channels.WritableByteChannel;
import java.nio.channels.Channels;
import java.io.OutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.async.NonBlockingInputFeeder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.IOContext;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.async.ByteBufferFeeder;

public class NonBlockingByteBufferJsonParser extends NonBlockingUtf8JsonParserBase implements ByteBufferFeeder
{
    private ByteBuffer _inputBuffer;
    
    public NonBlockingByteBufferJsonParser(final IOContext ctxt, final int parserFeatures, final ByteQuadsCanonicalizer sym) {
        super(ctxt, parserFeatures, sym);
        this._inputBuffer = ByteBuffer.wrap(NonBlockingByteBufferJsonParser.NO_BYTES);
    }
    
    @Override
    public NonBlockingInputFeeder getNonBlockingInputFeeder() {
        return this;
    }
    
    @Override
    public void feedInput(final ByteBuffer byteBuffer) throws IOException {
        if (this._inputPtr < this._inputEnd) {
            this._reportError("Still have %d undecoded bytes, should not call 'feedInput'", this._inputEnd - this._inputPtr);
        }
        final int start = byteBuffer.position();
        final int end = byteBuffer.limit();
        if (end < start) {
            this._reportError("Input end (%d) may not be before start (%d)", end, start);
        }
        if (this._endOfInput) {
            this._reportError("Already closed, can not feed more input");
        }
        this._currInputProcessed += this._origBufferLen;
        this._streamReadConstraints.validateDocumentLength(this._currInputProcessed);
        this._currInputRowStart = start - (this._inputEnd - this._currInputRowStart);
        this._currBufferStart = start;
        this._inputBuffer = byteBuffer;
        this._inputPtr = start;
        this._inputEnd = end;
        this._origBufferLen = end - start;
    }
    
    @Override
    public int releaseBuffered(final OutputStream out) throws IOException {
        final int avail = this._inputEnd - this._inputPtr;
        if (avail > 0) {
            final WritableByteChannel channel = Channels.newChannel(out);
            channel.write(this._inputBuffer);
        }
        return avail;
    }
    
    @Override
    protected byte getNextSignedByteFromBuffer() {
        return this._inputBuffer.get(this._inputPtr++);
    }
    
    @Override
    protected int getNextUnsignedByteFromBuffer() {
        return this._inputBuffer.get(this._inputPtr++) & 0xFF;
    }
    
    @Override
    protected byte getByteFromBuffer(final int ptr) {
        return this._inputBuffer.get(ptr);
    }
}
