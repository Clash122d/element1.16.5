// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.RequestPayload;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.exc.StreamReadException;

public class JsonParseException extends StreamReadException
{
    private static final long serialVersionUID = 2L;
    
    public JsonParseException(final String msg) {
        this(null, msg, null, null);
    }
    
    public JsonParseException(final JsonParser p, final String msg) {
        this(p, msg, StreamReadException._currentLocation(p), null);
    }
    
    public JsonParseException(final JsonParser p, final String msg, final Throwable rootCause) {
        this(p, msg, StreamReadException._currentLocation(p), rootCause);
    }
    
    public JsonParseException(final JsonParser p, final String msg, final JsonLocation loc) {
        this(p, msg, loc, null);
    }
    
    public JsonParseException(final JsonParser p, final String msg, final JsonLocation loc, final Throwable rootCause) {
        super(p, msg, loc, rootCause);
    }
    
    @Deprecated
    public JsonParseException(final String msg, final JsonLocation loc) {
        this(null, msg, loc, null);
    }
    
    @Deprecated
    public JsonParseException(final String msg, final JsonLocation loc, final Throwable rootCause) {
        this(null, msg, loc, rootCause);
    }
    
    @Override
    public JsonParseException withParser(final JsonParser p) {
        this._processor = p;
        return this;
    }
    
    @Override
    public JsonParseException withRequestPayload(final RequestPayload payload) {
        this._requestPayload = payload;
        return this;
    }
    
    @Override
    public JsonParser getProcessor() {
        return super.getProcessor();
    }
    
    @Override
    public RequestPayload getRequestPayload() {
        return super.getRequestPayload();
    }
    
    @Override
    public String getRequestPayloadAsString() {
        return super.getRequestPayloadAsString();
    }
    
    @Override
    public String getMessage() {
        return super.getMessage();
    }
}
