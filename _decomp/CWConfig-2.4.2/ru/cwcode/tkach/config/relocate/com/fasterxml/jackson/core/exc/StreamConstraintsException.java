// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.exc;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonLocation;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonProcessingException;

public class StreamConstraintsException extends JsonProcessingException
{
    private static final long serialVersionUID = 2L;
    
    public StreamConstraintsException(final String msg) {
        super(msg);
    }
    
    public StreamConstraintsException(final String msg, final JsonLocation loc) {
        super(msg, loc);
    }
}
