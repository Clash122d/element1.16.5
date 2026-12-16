// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.exceptions;

import java.text.MessageFormat;
import org.apache.xml.security.utils.I18n;

public class XMLSecurityException extends Exception
{
    private static final long serialVersionUID = 1L;
    protected String msgID;
    
    public XMLSecurityException() {
        super("Missing message string");
        this.msgID = null;
    }
    
    public XMLSecurityException(final String msgID) {
        super(I18n.getExceptionMessage(msgID));
        this.msgID = msgID;
    }
    
    public XMLSecurityException(final String msgID, final Object[] exArgs) {
        super(MessageFormat.format(I18n.getExceptionMessage(msgID), exArgs));
        this.msgID = msgID;
    }
    
    public XMLSecurityException(final Exception originalException) {
        super(originalException.getMessage(), originalException);
    }
    
    public XMLSecurityException(final Exception originalException, final String msgID) {
        super(I18n.getExceptionMessage(msgID, originalException), originalException);
        this.msgID = msgID;
    }
    
    @Deprecated
    public XMLSecurityException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public XMLSecurityException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(MessageFormat.format(I18n.getExceptionMessage(msgID), exArgs), originalException);
        this.msgID = msgID;
    }
    
    @Deprecated
    public XMLSecurityException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
    
    public String getMsgID() {
        if (this.msgID == null) {
            return "Missing message ID";
        }
        return this.msgID;
    }
    
    @Override
    public String toString() {
        final String s = this.getClass().getName();
        String message = super.getLocalizedMessage();
        if (message != null) {
            message = s + ": " + message;
        }
        else {
            message = s;
        }
        if (super.getCause() != null) {
            message = message + "\nOriginal Exception was " + super.getCause().toString();
        }
        return message;
    }
    
    @Override
    public void printStackTrace() {
        synchronized (System.err) {
            super.printStackTrace(System.err);
        }
    }
    
    public Exception getOriginalException() {
        if (this.getCause() instanceof Exception) {
            return (Exception)this.getCause();
        }
        return null;
    }
}
