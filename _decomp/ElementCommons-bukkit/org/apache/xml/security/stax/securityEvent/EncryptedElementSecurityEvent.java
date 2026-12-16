// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.SecurityToken;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.List;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;

public class EncryptedElementSecurityEvent extends AbstractSecuredElementSecurityEvent
{
    public EncryptedElementSecurityEvent(final InboundSecurityToken inboundSecurityToken, final boolean encrypted, final List<XMLSecurityConstants.ContentType> protectionOrder) {
        super(SecurityEventConstants.EncryptedElement, inboundSecurityToken, protectionOrder, false, encrypted);
    }
}
