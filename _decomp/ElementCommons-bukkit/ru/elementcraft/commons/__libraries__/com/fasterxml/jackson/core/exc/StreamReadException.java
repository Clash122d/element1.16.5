// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonLocation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.RequestPayload;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;

public abstract class StreamReadException extends JsonProcessingException
{
    static final long serialVersionUID = 2L;
    protected transient JsonParser _processor;
    protected RequestPayload _requestPayload;
    
    protected StreamReadException(final String msg) {
        this(null, msg, null, null);
    }
    
    protected StreamReadException(final JsonParser p, final String msg) {
        this(p, msg, _currentLocation(p), null);
    }
    
    protected StreamReadException(final JsonParser p, final String msg, final Throwable rootCause) {
        this(p, msg, _currentLocation(p), rootCause);
    }
    
    protected StreamReadException(final JsonParser p, final String msg, final JsonLocation loc) {
        this(p, msg, loc, null);
    }
    
    protected StreamReadException(final String msg, final JsonLocation loc, final Throwable rootCause) {
        this(null, msg, loc, rootCause);
    }
    
    protected StreamReadException(final JsonParser p, final String msg, final JsonLocation loc, final Throwable rootCause) {
        super(msg, loc, rootCause);
        this._processor = p;
    }
    
    public abstract StreamReadException withParser(final JsonParser p0);
    
    public abstract StreamReadException withRequestPayload(final RequestPayload p0);
    
    @Override
    public JsonParser getProcessor() {
        return this._processor;
    }
    
    public RequestPayload getRequestPayload() {
        return this._requestPayload;
    }
    
    public String getRequestPayloadAsString() {
        return (this._requestPayload != null) ? this._requestPayload.toString() : null;
    }
    
    @Override
    public String getMessage() {
        String msg = super.getMessage();
        if (this._requestPayload != null) {
            msg = msg + "\nRequest payload : " + this._requestPayload.toString();
        }
        return msg;
    }
    
    protected static JsonLocation _currentLocation(final JsonParser p) {
        return (p == null) ? null : p.currentLocation();
    }
}
