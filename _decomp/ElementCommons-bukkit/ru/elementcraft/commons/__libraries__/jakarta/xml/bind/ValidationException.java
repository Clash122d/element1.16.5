// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.xml.bind;

public class ValidationException extends JAXBException
{
    private static final long serialVersionUID = 2206436657505193108L;
    
    public ValidationException(final String message) {
        this(message, null, null);
    }
    
    public ValidationException(final String message, final String errorCode) {
        this(message, errorCode, null);
    }
    
    public ValidationException(final Throwable exception) {
        this(null, null, exception);
    }
    
    public ValidationException(final String message, final Throwable exception) {
        this(message, null, exception);
    }
    
    public ValidationException(final String message, final String errorCode, final Throwable exception) {
        super(message, errorCode, exception);
    }
}
