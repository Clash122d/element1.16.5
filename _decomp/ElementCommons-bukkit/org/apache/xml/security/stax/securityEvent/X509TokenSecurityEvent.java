// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.SecurityToken;

public class X509TokenSecurityEvent extends TokenSecurityEvent<SecurityToken>
{
    public X509TokenSecurityEvent() {
        super(SecurityEventConstants.X509Token);
    }
}
