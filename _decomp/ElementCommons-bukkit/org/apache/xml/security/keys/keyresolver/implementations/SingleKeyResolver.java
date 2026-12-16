// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import java.security.cert.X509Certificate;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import javax.crypto.SecretKey;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class SingleKeyResolver extends KeyResolverSpi
{
    private final String keyName;
    private final PublicKey publicKey;
    private final PrivateKey privateKey;
    private final SecretKey secretKey;
    
    public SingleKeyResolver(final String keyName, final PublicKey publicKey) {
        this.keyName = keyName;
        this.publicKey = publicKey;
        this.privateKey = null;
        this.secretKey = null;
    }
    
    public SingleKeyResolver(final String keyName, final PrivateKey privateKey) {
        this.keyName = keyName;
        this.privateKey = privateKey;
        this.publicKey = null;
        this.secretKey = null;
    }
    
    public SingleKeyResolver(final String keyName, final SecretKey secretKey) {
        this.keyName = keyName;
        this.secretKey = secretKey;
        this.publicKey = null;
        this.privateKey = null;
    }
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignatureSpace(element, "KeyName");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (this.publicKey != null) {
            final String name = element.getFirstChild().getNodeValue();
            if (this.keyName.equals(name)) {
                return this.publicKey;
            }
        }
        return null;
    }
    
    @Override
    protected X509Certificate engineResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        return null;
    }
    
    @Override
    protected SecretKey engineResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (this.secretKey != null) {
            final String name = element.getFirstChild().getNodeValue();
            if (this.keyName.equals(name)) {
                return this.secretKey;
            }
        }
        return null;
    }
    
    public PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (this.privateKey != null) {
            final String name = element.getFirstChild().getNodeValue();
            if (this.keyName.equals(name)) {
                return this.privateKey;
            }
        }
        return null;
    }
}
