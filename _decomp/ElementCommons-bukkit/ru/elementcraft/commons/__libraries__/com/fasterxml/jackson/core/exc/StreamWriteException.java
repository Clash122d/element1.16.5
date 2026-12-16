// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonLocation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;

public abstract class StreamWriteException extends JsonProcessingException
{
    private static final long serialVersionUID = 2L;
    protected transient JsonGenerator _processor;
    
    protected StreamWriteException(final Throwable rootCause, final JsonGenerator g) {
        super(rootCause);
        this._processor = g;
    }
    
    protected StreamWriteException(final String msg, final JsonGenerator g) {
        super(msg, (JsonLocation)null);
        this._processor = g;
    }
    
    protected StreamWriteException(final String msg, final Throwable rootCause, final JsonGenerator g) {
        super(msg, null, rootCause);
        this._processor = g;
    }
    
    public abstract StreamWriteException withGenerator(final JsonGenerator p0);
    
    @Override
    public JsonGenerator getProcessor() {
        return this._processor;
    }
}
