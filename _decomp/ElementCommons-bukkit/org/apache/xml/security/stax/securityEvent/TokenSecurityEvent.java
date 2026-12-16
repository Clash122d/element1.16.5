// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.stax.securityToken.SecurityToken;

public abstract class TokenSecurityEvent<T extends SecurityToken> extends SecurityEvent
{
    private T securityToken;
    
    public TokenSecurityEvent(final SecurityEventConstants.Event securityEventType) {
        super(securityEventType);
    }
    
    public T getSecurityToken() {
        return this.securityToken;
    }
    
    public void setSecurityToken(final T securityToken) {
        this.securityToken = securityToken;
    }
}
