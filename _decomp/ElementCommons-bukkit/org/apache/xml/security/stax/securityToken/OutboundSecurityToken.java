// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityToken;

import org.w3c.dom.Element;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.Key;

public interface OutboundSecurityToken extends SecurityToken
{
    Object getProcessor();
    
    Key getSecretKey(final String p0) throws XMLSecurityException;
    
    void addWrappedToken(final OutboundSecurityToken p0);
    
    Element getCustomTokenReference();
}
