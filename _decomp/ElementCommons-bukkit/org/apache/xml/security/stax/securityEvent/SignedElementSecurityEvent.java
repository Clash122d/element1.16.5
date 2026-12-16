// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.SecurityToken;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.List;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;

public class SignedElementSecurityEvent extends AbstractSecuredElementSecurityEvent
{
    public SignedElementSecurityEvent(final InboundSecurityToken inboundSecurityToken, final boolean signed, final List<XMLSecurityConstants.ContentType> protectionOrder) {
        super(SecurityEventConstants.SignedElement, inboundSecurityToken, protectionOrder, signed, false);
    }
}
