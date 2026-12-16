// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.SecurityToken;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.List;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;

public class ContentEncryptedElementSecurityEvent extends AbstractSecuredElementSecurityEvent
{
    public ContentEncryptedElementSecurityEvent(final InboundSecurityToken inboundSecurityToken, final boolean encrypted, final List<XMLSecurityConstants.ContentType> protectionOrder) {
        super(SecurityEventConstants.ContentEncrypted, inboundSecurityToken, protectionOrder, false, encrypted);
    }
}
