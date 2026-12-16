// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.exceptions;

import java.text.MessageFormat;
import org.apache.xml.security.utils.I18n;

public class XMLSecurityRuntimeException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    protected String msgID;
    
    public XMLSecurityRuntimeException() {
        super("Missing message string");
        this.msgID = null;
    }
    
    public XMLSecurityRuntimeException(final String msgID) {
        super(I18n.getExceptionMessage(msgID));
        this.msgID = msgID;
    }
    
    public XMLSecurityRuntimeException(final String msgID, final Object[] exArgs) {
        super(MessageFormat.format(I18n.getExceptionMessage(msgID), exArgs));
        this.msgID = msgID;
    }
    
    public XMLSecurityRuntimeException(final Exception originalException) {
        super("Missing message ID to locate message string in resource bundle \"org/apache/xml/security/resource/xmlsecurity\". Original Exception was a " + originalException.getClass().getName() + " and message " + originalException.getMessage(), originalException);
    }
    
    public XMLSecurityRuntimeException(final String msgID, final Exception originalException) {
        super(I18n.getExceptionMessage(msgID, originalException), originalException);
        this.msgID = msgID;
    }
    
    public XMLSecurityRuntimeException(final String msgID, final Object[] exArgs, final Exception originalException) {
        super(MessageFormat.format(I18n.getExceptionMessage(msgID), exArgs), originalException);
        this.msgID = msgID;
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
        if (this.getCause() != null) {
            message = message + "\nOriginal Exception was " + this.getCause().toString();
        }
        return message;
    }
    
    public Exception getOriginalException() {
        if (this.getCause() instanceof Exception) {
            return (Exception)this.getCause();
        }
        return null;
    }
}
