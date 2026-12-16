// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.KeyFactory;
import java.security.spec.DSAPublicKeySpec;
import java.math.BigInteger;
import java.security.PublicKey;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.binding.xmldsig.DSAKeyValueType;

public class DsaKeyValueSecurityToken extends AbstractInboundSecurityToken
{
    private DSAKeyValueType dsaKeyValueType;
    
    public DsaKeyValueSecurityToken(final DSAKeyValueType dsaKeyValueType, final InboundSecurityContext inboundSecurityContext) {
        super(inboundSecurityContext, IDGenerator.generateID(null), SecurityTokenConstants.KeyIdentifier_KeyValue, true);
        this.dsaKeyValueType = dsaKeyValueType;
    }
    
    private PublicKey buildPublicKey(final DSAKeyValueType dsaKeyValueType) throws InvalidKeySpecException, NoSuchAlgorithmException {
        final DSAPublicKeySpec dsaPublicKeySpec = new DSAPublicKeySpec(new BigInteger(1, dsaKeyValueType.getY()), new BigInteger(1, dsaKeyValueType.getP()), new BigInteger(1, dsaKeyValueType.getQ()), new BigInteger(1, dsaKeyValueType.getG()));
        final KeyFactory keyFactory = KeyFactory.getInstance("DSA");
        return keyFactory.generatePublic(dsaPublicKeySpec);
    }
    
    @Override
    public PublicKey getPublicKey() throws XMLSecurityException {
        if (super.getPublicKey() == null) {
            try {
                this.setPublicKey(this.buildPublicKey(this.dsaKeyValueType));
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
