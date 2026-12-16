// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonLocation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;

public abstract class DatabindException extends JsonProcessingException
{
    private static final long serialVersionUID = 3L;
    
    protected DatabindException(final String msg, final JsonLocation loc, final Throwable rootCause) {
        super(msg, loc, rootCause);
    }
    
    protected DatabindException(final String msg) {
        super(msg);
    }
    
    protected DatabindException(final String msg, final JsonLocation loc) {
        this(msg, loc, null);
    }
    
    protected DatabindException(final String msg, final Throwable rootCause) {
        this(msg, null, rootCause);
    }
    
    public abstract void prependPath(final Object p0, final String p1);
    
    public abstract void prependPath(final Object p0, final int p1);
}
