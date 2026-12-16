// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.KeyFactory;
import java.security.spec.RSAPublicKeySpec;
import java.math.BigInteger;
import java.security.PublicKey;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.binding.xmldsig.RSAKeyValueType;

public class RsaKeyValueSecurityToken extends AbstractInboundSecurityToken
{
    private RSAKeyValueType rsaKeyValueType;
    
    public RsaKeyValueSecurityToken(final RSAKeyValueType rsaKeyValueType, final InboundSecurityContext inboundSecurityContext) {
        super(inboundSecurityContext, IDGenerator.generateID(null), SecurityTokenConstants.KeyIdentifier_KeyValue, true);
        this.rsaKeyValueType = rsaKeyValueType;
    }
    
    private PublicKey buildPublicKey(final RSAKeyValueType rsaKeyValueType) throws InvalidKeySpecException, NoSuchAlgorithmException {
        final RSAPublicKeySpec rsaPublicKeySpec = new RSAPublicKeySpec(new BigInteger(1, rsaKeyValueType.getModulus()), new BigInteger(1, rsaKeyValueType.getExponent()));
        final KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePublic(rsaPublicKeySpec);
    }
    
    @Override
    public PublicKey getPublicKey() throws XMLSecurityException {
        if (super.getPublicKey() == null) {
            try {
                this.setPublicKey(this.buildPublicKey(this.rsaKeyValueType));
            }
            catch (final InvalidKeySpecException e) {
                throw new XMLSecurityException(e);
            }
            catch (final NoSuchAlgorithmException e2) {
                throw new XMLSecurityException(e2);
            }
        }
        return super.getPublicKey();
    }
    
    @Override
    public boolean isAsymmetric() {
        return true;
    }
    
    @Override
    public SecurityTokenConstants.TokenType getTokenType() {
        return SecurityTokenConstants.KeyValueToken;
    }
}
