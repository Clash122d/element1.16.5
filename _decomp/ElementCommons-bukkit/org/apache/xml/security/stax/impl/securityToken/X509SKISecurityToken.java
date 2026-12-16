// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;

public class X509SKISecurityToken extends X509SecurityToken
{
    private byte[] skiBytes;
    
    protected X509SKISecurityToken(final SecurityTokenConstants.TokenType tokenType, final InboundSecurityContext inboundSecurityContext, final String id) {
        super(tokenType, inboundSecurityContext, id, SecurityTokenConstants.KeyIdentifier_SkiKeyIdentifier, false);
    }
    
    public byte[] getSkiBytes() {
        return this.skiBytes;
    }
    
    public void setSkiBytes(final byte[] skiBytes) {
        this.skiBytes = skiBytes;
    }
}
