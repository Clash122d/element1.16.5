// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.algorithms;

import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.io.IOException;
import org.apache.xml.security.utils.JavaUtils;
import org.apache.xml.security.algorithms.implementations.ECDSAUtils;
import java.security.spec.AlgorithmParameterSpec;
import java.security.SecureRandom;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Key;
import java.security.SignatureException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;

public class PKISignatureAlgorithm implements SignatureAlgorithm
{
    private final String jceName;
    private final Signature signature;
    
    public PKISignatureAlgorithm(final String jceName, final String jceProvider) throws NoSuchProviderException, NoSuchAlgorithmException {
        this.jceName = jceName;
        if (jceProvider != null) {
            this.signature = Signature.getInstance(this.jceName, jceProvider);
        }
        else {
            this.signature = Signature.getInstance(this.jceName);
        }
    }
    
    @Override
    public void engineUpdate(final byte[] input) throws XMLSecurityException {
        try {
            this.signature.update(input);
        }
        catch (final SignatureException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public void engineUpdate(final byte input) throws XMLSecurityException {
        try {
            this.signature.update(input);
        }
        catch (final SignatureException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public void engineUpdate(final byte[] buf, final int offset, final int len) throws XMLSecurityException {
        try {
            this.signature.update(buf, offset, len);
        }
        catch (final SignatureException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public void engineInitSign(final Key signingKey) throws XMLSecurityException {
        try {
            this.signature.initSign((PrivateKey)signingKey);
        }
        catch (final InvalidKeyException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public void engineInitSign(final Key signingKey, final SecureRandom secureRandom) throws XMLSecurityException {
        try {
            this.signature.initSign((PrivateKey)signingKey, secureRandom);
        }
        catch (final InvalidKeyException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public void engineInitSign(final Key signingKey, final AlgorithmParameterSpec algorithmParameterSpec) throws XMLSecurityException {
        try {
            this.signature.initSign((PrivateKey)signingKey);
        }
        catch (final InvalidKeyException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public byte[] engineSign() throws XMLSecurityException {
        try {
            final byte[] jcebytes = this.signature.sign();
            if (this.jceName.contains("ECDSA")) {
                return ECDSAUtils.convertASN1toXMLDSIG(jcebytes);
            }
            if (this.jceName.contains("DSA")) {
                return JavaUtils.convertDsaASN1toXMLDSIG(jcebytes, 20);
            }
            return jcebytes;
        }
        catch (final SignatureException e) {
            throw new XMLSecurityException(e);
        }
        catch (final IOException e2) {
            throw new XMLSecurityException(e2);
        }
    }
    
    @Override
    public void engineInitVerify(final Key verificationKey) throws XMLSecurityException {
        try {
            this.signature.initVerify((PublicKey)verificationKey);
        }
        catch (final InvalidKeyException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    @Override
    public boolean engineVerify(final byte[] signature) throws XMLSecurityException {
        try {
            byte[] jcebytes = signature;
            if (this.jceName.contains("ECDSA")) {
                jcebytes = ECDSAUtils.convertXMLDSIGtoASN1(jcebytes);
            }
            else if (this.jceName.contains("DSA")) {
                jcebytes = JavaUtils.convertDsaXMLDSIGtoASN1(jcebytes, 20);
            }
            return this.signature.verify(jcebytes);
        }
        catch (final SignatureException e) {
            throw new XMLSecurityException(e);
        }
        catch (final IOException e2) {
            throw new XMLSecurityException(e2);
        }
    }
    
    @Override
    public void engineSetParameter(final AlgorithmParameterSpec params) throws XMLSecurityException {
        try {
            this.signature.setParameter(params);
        }
        catch (final InvalidAlgorithmParameterException e) {
            throw new XMLSecurityException(e);
        }
    }
}
