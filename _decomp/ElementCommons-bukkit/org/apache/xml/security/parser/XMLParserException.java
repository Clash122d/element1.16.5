// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.parser;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class XMLParserException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public XMLParserException() {
    }
    
    public XMLParserException(final String msgID) {
        super(msgID);
    }
    
    public XMLParserException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public XMLParserException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    public XMLParserException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
}
