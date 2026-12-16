// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import java.math.BigInteger;

public class X509IssuerSerialSecurityToken extends X509SecurityToken
{
    private String issuerName;
    private BigInteger serialNumber;
    
    protected X509IssuerSerialSecurityToken(final SecurityTokenConstants.TokenType tokenType, final InboundSecurityContext inboundSecurityContext, final String id) {
        super(tokenType, inboundSecurityContext, id, SecurityTokenConstants.KeyIdentifier_IssuerSerial, false);
    }
    
    public String getIssuerName() {
        return this.issuerName;
    }
    
    public void setIssuerName(final String issuerName) {
        this.issuerName = issuerName;
    }
    
    public BigInteger getSerialNumber() {
        return this.serialNumber;
    }
    
    public void setSerialNumber(final BigInteger serialNumber) {
        this.serialNumber = serialNumber;
    }
}
