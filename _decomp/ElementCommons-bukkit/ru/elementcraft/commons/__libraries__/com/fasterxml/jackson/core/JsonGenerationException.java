// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc.StreamWriteException;

public class JsonGenerationException extends StreamWriteException
{
    private static final long serialVersionUID = 123L;
    
    @Deprecated
    public JsonGenerationException(final Throwable rootCause) {
        super(rootCause, null);
    }
    
    @Deprecated
    public JsonGenerationException(final String msg) {
        super(msg, (JsonGenerator)null);
    }
    
    @Deprecated
    public JsonGenerationException(final String msg, final Throwable rootCause) {
        super(msg, rootCause, null);
    }
    
    public JsonGenerationException(final Throwable rootCause, final JsonGenerator g) {
        super(rootCause, g);
    }
    
    public JsonGenerationException(final String msg, final JsonGenerator g) {
        super(msg, g);
        this._processor = g;
    }
    
    public JsonGenerationException(final String msg, final Throwable rootCause, final JsonGenerator g) {
        super(msg, rootCause, g);
        this._processor = g;
    }
    
    @Override
    public JsonGenerationException withGenerator(final JsonGenerator g) {
        this._processor = g;
        return this;
    }
    
    @Override
    public JsonGenerator getProcessor() {
        return this._processor;
    }
}
