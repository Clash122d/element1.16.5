// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

public class SignatureValueSecurityEvent extends SecurityEvent
{
    private byte[] signatureValue;
    
    public SignatureValueSecurityEvent() {
        super(SecurityEventConstants.SignatureValue);
    }
    
    public byte[] getSignatureValue() {
        return this.signatureValue;
    }
    
    public void setSignatureValue(final byte[] signatureValue) {
        this.signatureValue = signatureValue;
    }
}
