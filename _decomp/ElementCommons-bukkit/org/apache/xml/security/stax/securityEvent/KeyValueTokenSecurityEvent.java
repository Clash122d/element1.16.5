// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityEvent;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.securityToken.SecurityToken;

public class KeyValueTokenSecurityEvent extends TokenSecurityEvent<SecurityToken>
{
    public KeyValueTokenSecurityEvent() {
        super(SecurityEventConstants.KeyValueToken);
    }
    
    public KeyValueTokenType getKeyValueTokenType() {
        try {
            final String algo = this.getSecurityToken().getPublicKey().getAlgorithm();
            return KeyValueTokenType.valueOf(algo);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
        catch (final XMLSecurityException e2) {
            return null;
        }
    }
    
    public enum KeyValueTokenType
    {
        RSA, 
        DSA, 
        EC;
    }
}
