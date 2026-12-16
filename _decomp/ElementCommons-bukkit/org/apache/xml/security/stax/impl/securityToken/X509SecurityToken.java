// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;

public class X509SecurityToken extends AbstractInboundSecurityToken
{
    private final SecurityTokenConstants.TokenType tokenType;
    
    protected X509SecurityToken(final SecurityTokenConstants.TokenType tokenType, final InboundSecurityContext inboundSecurityContext, final String id, final SecurityTokenConstants.KeyIdentifier keyIdentifier, final boolean includedInMessage) {
        super(inboundSecurityContext, id, keyIdentifier, includedInMessage);
        this.tokenType = tokenType;
    }
    
    @Override
    public boolean isAsymmetric() throws XMLSecurityException {
        return true;
    }
    
    @Override
    public SecurityTokenConstants.TokenType getTokenType() {
        return this.tokenType;
    }
}
