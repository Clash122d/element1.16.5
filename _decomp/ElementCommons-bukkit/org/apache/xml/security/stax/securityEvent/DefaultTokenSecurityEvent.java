// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.SecurityToken;

public class DefaultTokenSecurityEvent extends TokenSecurityEvent<SecurityToken>
{
    public DefaultTokenSecurityEvent() {
        super(SecurityEventConstants.DefaultToken);
    }
}
