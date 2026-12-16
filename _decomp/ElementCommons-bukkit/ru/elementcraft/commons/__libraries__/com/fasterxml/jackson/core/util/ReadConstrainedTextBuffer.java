// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc.StreamConstraintsException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.StreamReadConstraints;

public final class ReadConstrainedTextBuffer extends TextBuffer
{
    private final StreamReadConstraints _streamReadConstraints;
    
    public ReadConstrainedTextBuffer(final StreamReadConstraints streamReadConstraints, final BufferRecycler bufferRecycler) {
        super(bufferRecycler);
        this._streamReadConstraints = streamReadConstraints;
    }
    
    @Override
    protected void validateStringLength(final int length) throws StreamConstraintsException {
        this._streamReadConstraints.validateStringLength(length);
    }
}
