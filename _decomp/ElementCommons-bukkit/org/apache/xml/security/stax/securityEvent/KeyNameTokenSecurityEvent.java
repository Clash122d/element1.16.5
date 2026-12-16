// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.SecurityToken;

public class KeyNameTokenSecurityEvent extends TokenSecurityEvent<SecurityToken>
{
    public KeyNameTokenSecurityEvent() {
        super(SecurityEventConstants.KeyNameToken);
    }
}
