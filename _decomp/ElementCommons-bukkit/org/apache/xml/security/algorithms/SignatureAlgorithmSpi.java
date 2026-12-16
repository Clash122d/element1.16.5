// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms;

import java.security.PrivateKey;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.Signature;
import org.w3c.dom.Element;
import java.security.spec.AlgorithmParameterSpec;
import java.security.SecureRandom;
import java.security.Key;
import org.apache.xml.security.signature.XMLSignatureException;

public abstract class SignatureAlgorithmSpi
{
    protected abstract String engineGetURI();
    
    protected abstract String engineGetJCEAlgorithmString();
    
    protected abstract String engineGetJCEProviderName();
    
    protected abstract void engineUpdate(final byte[] p0) throws XMLSignatureException;
    
    protected abstract void engineUpdate(final byte p0) throws XMLSignatureException;
    
    protected abstract void engineUpdate(final byte[] p0, final int p1, final int p2) throws XMLSignatureException;
    
    protected abstract void engineInitSign(final Key p0) throws XMLSignatureException;
    
    protected abstract void engineInitSign(final Key p0, final SecureRandom p1) throws XMLSignatureException;
    
    protected abstract void engineInitSign(final Key p0, final AlgorithmParameterSpec p1) throws XMLSignatureException;
    
    protected abstract byte[] engineSign() throws XMLSignatureException;
    
    protected abstract void engineInitVerify(final Key p0) throws XMLSignatureException;
    
    protected abstract boolean engineVerify(final byte[] p0) throws XMLSignatureException;
    
    protected abstract void engineSetParameter(final AlgorithmParameterSpec p0) throws XMLSignatureException;
    
    protected void engineGetContextFromElement(final Element element) throws XMLSignatureException {
    }
    
    protected void engineAddContextToElement(final Element element) throws XMLSignatureException {
    }
    
    protected abstract void engineSetHMACOutputLength(final int p0) throws XMLSignatureException;
    
    protected static void engineInitVerify(final Key publicKey, final Signature signatureAlgorithm) throws XMLSignatureException {
        if (!(publicKey instanceof PublicKey)) {
            String supplied = null;
            if (publicKey != null) {
                supplied = publicKey.getClass().getName();
            }
            final String needed = PublicKey.class.getName();
            final Object[] exArgs = { supplied, needed };
            throw new XMLSignatureException("algorithms.WrongKeyForThisOperation", exArgs);
        }
        try {
            signatureAlgorithm.initVerify((PublicKey)publicKey);
        }
        catch (final InvalidKeyException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    protected static void engineInitSign(final Key privateKey, final SecureRandom secureRandom, final Signature signatureAlgorithm) throws XMLSignatureException {
        if (!(privateKey instanceof PrivateKey)) {
            String supplied = null;
            if (privateKey != null) {
                supplied = privateKey.getClass().getName();
            }
            final String needed = PrivateKey.class.getName();
            final Object[] exArgs = { supplied, needed };
            throw new XMLSignatureException("algorithms.WrongKeyForThisOperation", exArgs);
        }
        try {
            if (secureRandom == null) {
                signatureAlgorithm.initSign((PrivateKey)privateKey);
            }
            else {
                signatureAlgorithm.initSign((PrivateKey)privateKey, secureRandom);
            }
        }
        catch (final InvalidKeyException ex) {
            throw new XMLSignatureException(ex);
        }
    }
}
