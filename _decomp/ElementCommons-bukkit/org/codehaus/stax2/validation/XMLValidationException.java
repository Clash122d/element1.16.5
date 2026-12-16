// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.validation;

import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;

public class XMLValidationException extends XMLStreamException
{
    private static final long serialVersionUID = 1L;
    protected XMLValidationProblem mCause;
    
    protected XMLValidationException(final XMLValidationProblem cause) {
        if (cause == null) {
            throwMissing();
        }
        this.mCause = cause;
    }
    
    protected XMLValidationException(final XMLValidationProblem cause, final String msg) {
        super(msg);
        if (cause == null) {
            throwMissing();
        }
        this.mCause = cause;
    }
    
    protected XMLValidationException(final XMLValidationProblem cause, final String msg, final Location loc) {
        super(msg, loc);
        if (cause == null) {
            throwMissing();
        }
        this.mCause = cause;
    }
    
    public static XMLValidationException createException(final XMLValidationProblem cause) {
        final String msg = cause.getMessage();
        if (msg == null) {
            return new XMLValidationException(cause);
        }
        final Location loc = cause.getLocation();
        if (loc == null) {
            return new XMLValidationException(cause, msg);
        }
        return new XMLValidationException(cause, msg, loc);
    }
    
    public XMLValidationProblem getValidationProblem() {
        return this.mCause;
    }
    
    protected static void throwMissing() throws RuntimeException {
        throw new IllegalArgumentException("Validation problem argument can not be null");
    }
}
