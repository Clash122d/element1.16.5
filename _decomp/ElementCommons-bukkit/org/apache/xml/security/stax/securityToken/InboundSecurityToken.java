// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityToken;

import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import javax.xml.namespace.QName;
import java.util.List;
import java.security.PublicKey;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.Key;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;

public interface InboundSecurityToken extends SecurityToken
{
    Key getSecretKey(final String p0, final XMLSecurityConstants.AlgorithmUsage p1, final String p2) throws XMLSecurityException;
    
    PublicKey getPublicKey(final String p0, final XMLSecurityConstants.AlgorithmUsage p1, final String p2) throws XMLSecurityException;
    
    void addWrappedToken(final InboundSecurityToken p0);
    
    void verify() throws XMLSecurityException;
    
    List<QName> getElementPath();
    
    XMLSecEvent getXMLSecEvent();
    
    boolean isIncludedInMessage();
}
