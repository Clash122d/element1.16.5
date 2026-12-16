// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.stax.ext.InboundSecurityContext;

public class KeyNameSecurityToken extends AbstractInboundSecurityToken
{
    private String keyName;
    
    public KeyNameSecurityToken(final String keyName, final InboundSecurityContext inboundSecurityContext) {
        super(inboundSecurityContext, IDGenerator.generateID(null), SecurityTokenConstants.KeyIdentifier_KeyName, false);
        this.keyName = keyName;
    }
    
    @Override
    public SecurityTokenConstants.TokenType getTokenType() {
        return SecurityTokenConstants.KeyNameToken;
    }
    
    public String getKeyName() {
        return this.keyName;
    }
}
