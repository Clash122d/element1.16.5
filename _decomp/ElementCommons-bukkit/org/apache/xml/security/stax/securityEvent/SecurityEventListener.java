// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.exceptions.XMLSecurityException;

public interface SecurityEventListener
{
    void registerSecurityEvent(final SecurityEvent p0) throws XMLSecurityException;
}
