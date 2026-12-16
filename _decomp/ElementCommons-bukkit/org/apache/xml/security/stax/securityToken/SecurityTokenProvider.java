// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityToken;

import org.apache.xml.security.exceptions.XMLSecurityException;

public interface SecurityTokenProvider<T>
{
    T getSecurityToken() throws XMLSecurityException;
    
    String getId();
}
