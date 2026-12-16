// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.algorithms;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.algorithms.JCEMapper;

public final class SignatureAlgorithmFactory
{
    private static SignatureAlgorithmFactory instance;
    
    private SignatureAlgorithmFactory() {
    }
    
    public static synchronized SignatureAlgorithmFactory getInstance() {
        if (SignatureAlgorithmFactory.instance == null) {
            SignatureAlgorithmFactory.instance = new SignatureAlgorithmFactory();
        }
        return SignatureAlgorithmFactory.instance;
    }
    
    public SignatureAlgorithm getSignatureAlgorithm(final String algoURI) throws XMLSecurityException, NoSuchProviderException, NoSuchAlgorithmException {
        final String algorithmClass = JCEMapper.getAlgorithmClassFromURI(algoURI);
        if (algorithmClass == null) {
            throw new XMLSecurityException("algorithms.NoSuchMap", new Object[] { algoURI });
        }
        final String jceName = JCEMapper.translateURItoJCEID(algoURI);
        final String jceProvider = JCEMapper.getJCEProviderFromURI(algoURI);
        if ("MAC".equalsIgnoreCase(algorithmClass)) {
            return new HMACSignatureAlgorithm(jceName, jceProvider);
        }
        if ("Signature".equalsIgnoreCase(algorithmClass)) {
            return new PKISignatureAlgorithm(jceName, jceProvider);
        }
        return null;
    }
}
