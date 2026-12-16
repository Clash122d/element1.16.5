// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;
import java.io.IOException;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.utils.resolver.ResourceResolver;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import javax.xml.namespace.QName;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.w3c.dom.Attr;
import org.apache.xml.security.keys.content.KeyInfoReference;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import org.apache.xml.security.keys.KeyInfo;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class KeyInfoReferenceResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignature11Space(element, "KeyInfoReference");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        try {
            final KeyInfo referent = this.resolveReferentKeyInfo(element, baseURI, storage, secureValidation);
            if (referent != null) {
                return referent.getPublicKey();
            }
        }
        catch (final XMLSecurityException e) {
            KeyInfoReferenceResolver.LOG.debug("XMLSecurityException", (Throwable)e);
        }
        return null;
    }
    
    @Override
    protected X509Certificate engineResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        try {
            final KeyInfo referent = this.resolveReferentKeyInfo(element, baseURI, storage, secureValidation);
            if (referent != null) {
                return referent.getX509Certificate();
            }
        }
        catch (final XMLSecurityException e) {
            KeyInfoReferenceResolver.LOG.debug("XMLSecurityException", (Throwable)e);
        }
        return null;
    }
    
    @Override
    protected SecretKey engineResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        try {
            final KeyInfo referent = this.resolveReferentKeyInfo(element, baseURI, storage, secureValidation);
            if (referent != null) {
                return referent.getSecretKey();
            }
        }
        catch (final XMLSecurityException e) {
            KeyInfoReferenceResolver.LOG.debug("XMLSecurityException", (Throwable)e);
        }
        return null;
    }
    
    public PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        try {
            final KeyInfo referent = this.resolveReferentKeyInfo(element, baseURI, storage, secureValidation);
            if (referent != null) {
                return referent.getPrivateKey();
            }
        }
        catch (final XMLSecurityException e) {
            KeyInfoReferenceResolver.LOG.debug("XMLSecurityException", (Throwable)e);
        }
        return null;
    }
    
    private KeyInfo resolveReferentKeyInfo(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws XMLSecurityException {
        final KeyInfoReference reference = new KeyInfoReference(element, baseURI);
        final Attr uriAttr = reference.getURIAttr();
        final XMLSignatureInput resource = this.resolveInput(uriAttr, baseURI, secureValidation);
        Element referentElement = null;
        try {
            referentElement = this.obtainReferenceElement(resource, secureValidation);
        }
        catch (final Exception e) {
            KeyInfoReferenceResolver.LOG.debug("XMLSecurityException", (Throwable)e);
            return null;
        }
        if (referentElement == null) {
            KeyInfoReferenceResolver.LOG.debug("De-reference of KeyInfoReference URI returned null: {}", (Object)uriAttr.getValue());
            return null;
        }
        this.validateReference(referentElement, secureValidation);
        final KeyInfo referent = new KeyInfo(referentElement, baseURI);
        referent.addStorageResolver(storage);
        return referent;
    }
    
    private void validateReference(final Element referentElement, final boolean secureValidation) throws XMLSecurityException {
        if (!XMLUtils.elementIsInSignatureSpace(referentElement, "KeyInfo")) {
            final Object[] exArgs = { new QName(referentElement.getNamespaceURI(), referentElement.getLocalName()) };
            throw new XMLSecurityException("KeyInfoReferenceResolver.InvalidReferentElement.WrongType", exArgs);
        }
        final KeyInfo referent = new KeyInfo(referentElement, "");
        if (!referent.containsKeyInfoReference()) {
            return;
        }
        if (secureValidation) {
            throw new XMLSecurityException("KeyInfoReferenceResolver.InvalidReferentElement.ReferenceWithSecure");
        }
        throw new XMLSecurityException("KeyInfoReferenceResolver.InvalidReferentElement.ReferenceWithoutSecure");
    }
    
    private XMLSignatureInput resolveInput(final Attr uri, final String baseURI, final boolean secureValidation) throws XMLSecurityException {
        final ResourceResolverContext resContext = new ResourceResolverContext(uri, baseURI, secureValidation);
        return ResourceResolver.resolve(resContext);
    }
    
    private Element obtainReferenceElement(final XMLSignatureInput resource, final boolean secureValidation) throws CanonicalizationException, ParserConfigurationException, IOException, SAXException, KeyResolverException {
        Element e;
        if (resource.isElement()) {
            e = (Element)resource.getSubNode();
        }
        else {
            if (resource.isNodeSet()) {
                KeyInfoReferenceResolver.LOG.debug("De-reference of KeyInfoReference returned an unsupported NodeSet");
                return null;
            }
            final byte[] inputBytes = resource.getBytes();
            e = KeyResolverSpi.getDocFromBytes(inputBytes, secureValidation);
        }
        return e;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)KeyInfoReferenceResolver.class);
    }
}
