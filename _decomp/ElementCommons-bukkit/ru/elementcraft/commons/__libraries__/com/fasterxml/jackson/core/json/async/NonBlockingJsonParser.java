// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.json.async;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.async.NonBlockingInputFeeder;
import java.io.OutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.IOContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.async.ByteArrayFeeder;

public class NonBlockingJsonParser extends NonBlockingUtf8JsonParserBase implements ByteArrayFeeder
{
    private byte[] _inputBuffer;
    
    public NonBlockingJsonParser(final IOContext ctxt, final int parserFeatures, final ByteQuadsCanonicalizer sym) {
        super(ctxt, parserFeatures, sym);
        this._inputBuffer = NonBlockingJsonParser.NO_BYTES;
    }
    
    @Override
    public ByteArrayFeeder getNonBlockingInputFeeder() {
        return this;
    }
    
    @Override
    public void feedInput(final byte[] buf, final int start, final int end) throws IOException {
        if (this._inputPtr < this._inputEnd) {
            this._reportError("Still have %d undecoded bytes, should not call 'feedInput'", this._inputEnd - this._inputPtr);
        }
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
        this._inputBuffer = buf;
        this._inputPtr = start;
        this._inputEnd = end;
        this._origBufferLen = end - start;
    }
    
    @Override
    public int releaseBuffered(final OutputStream out) throws IOException {
        final int avail = this._inputEnd - this._inputPtr;
        if (avail > 0) {
            out.write(this._inputBuffer, this._inputPtr, avail);
        }
        return avail;
    }
    
    @Override
    protected byte getNextSignedByteFromBuffer() {
        return this._inputBuffer[this._inputPtr++];
    }
    
    @Override
    protected int getNextUnsignedByteFromBuffer() {
        return this._inputBuffer[this._inputPtr++] & 0xFF;
    }
    
    @Override
    protected byte getByteFromBuffer(final int ptr) {
        return this._inputBuffer[ptr];
    }
}
