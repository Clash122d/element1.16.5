// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.algorithms;

import java.security.MessageDigest;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.SecureRandom;
import java.security.InvalidKeyException;
import java.security.Key;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.Mac;

public class HMACSignatureAlgorithm implements SignatureAlgorithm
{
    private Mac mac;
    
    public HMACSignatureAlgorithm(final String jceName, final String jceProvider) throws NoSuchProviderException, NoSuchAlgorithmException {
        if (jceProvider != null) {
            this.mac = Mac.getInstance(jceName, jceProvider);
        }
        else {
            this.mac = Mac.getInstance(jceName);
        }
    }
    
    @Override
    public void engineUpdate(final byte[] input) throws XMLSecurityException {
        this.mac.update(input);
    }
    
    @Override
    public void engineUpdate(final byte input) throws XMLSecurityException {
        this.mac.update(input);
    }
    
    @Override
    public void engineUpdate(final byte[] buf, final int offset, final int len) throws XMLSecurityException {
        this.mac.update(buf, offset, len);
    }
    
    @Override
    public void engineInitSign(final Key signingKey) throws XMLSecurityException {
        try {
            this.mac.init(signingKey);
        }
        catch (final InvalidKeyException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public void engineInitSign(final Key signingKey, final SecureRandom secureRandom) throws XMLSecurityException {
        try {
            this.mac.init(signingKey);
        }
        catch (final InvalidKeyException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public void engineInitSign(final Key signingKey, final AlgorithmParameterSpec algorithmParameterSpec) throws XMLSecurityException {
        try {
            this.mac.init(signingKey, algorithmParameterSpec);
        }
        catch (final InvalidKeyException | InvalidAlgorithmParameterException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public byte[] engineSign() throws XMLSecurityException {
        return this.mac.doFinal();
    }
    
    @Override
    public void engineInitVerify(final Key verificationKey) throws XMLSecurityException {
        try {
            this.mac.init(verificationKey);
        }
        catch (final InvalidKeyException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public boolean engineVerify(final byte[] signature) throws XMLSecurityException {
        final byte[] completeResult = this.mac.doFinal();
        return MessageDigest.isEqual(completeResult, signature);
    }
    
    @Override
    public void engineSetParameter(final AlgorithmParameterSpec params) throws XMLSecurityException {
    }
}
