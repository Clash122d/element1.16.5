// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.util.ListIterator;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;
import org.w3c.dom.Node;
import java.util.Set;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import org.apache.xml.security.transforms.Transforms;
import org.w3c.dom.Attr;
import org.apache.xml.security.utils.resolver.ResourceResolver;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateFactory;
import org.apache.xml.security.parser.XMLParserException;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import org.apache.xml.security.keys.keyresolver.KeyResolver;
import java.security.cert.X509Certificate;
import org.apache.xml.security.signature.XMLSignatureInput;
import java.io.IOException;
import java.security.cert.CertificateException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.RetrievalMethod;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class RetrievalMethodResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignatureSpace(element, "RetrievalMethod");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        try {
            final RetrievalMethod rm = new RetrievalMethod(element, baseURI);
            final String type = rm.getType();
            final XMLSignatureInput resource = resolveInput(rm, baseURI, secureValidation);
            if (!"http://www.w3.org/2000/09/xmldsig#rawX509Certificate".equals(type)) {
                final Element e = obtainReferenceElement(resource, secureValidation);
                if (XMLUtils.elementIsInSignatureSpace(e, "RetrievalMethod")) {
                    if (secureValidation) {
                        if (RetrievalMethodResolver.LOG.isDebugEnabled()) {
                            final String error = "Error: It is forbidden to have one RetrievalMethod point to another with secure validation";
                            RetrievalMethodResolver.LOG.debug(error);
                        }
                        return null;
                    }
                    final RetrievalMethod rm2 = new RetrievalMethod(e, baseURI);
                    final XMLSignatureInput resource2 = resolveInput(rm2, baseURI, secureValidation);
                    final Element e2 = obtainReferenceElement(resource2, secureValidation);
                    if (e2 == element) {
                        RetrievalMethodResolver.LOG.debug("Error: Can't have RetrievalMethods pointing to each other");
                        return null;
                    }
                }
                return resolveKey(e, baseURI, storage, secureValidation);
            }
            final X509Certificate cert = getRawCertificate(resource);
            if (cert != null) {
                return cert.getPublicKey();
            }
            return null;
        }
        catch (final XMLSecurityException ex) {
            RetrievalMethodResolver.LOG.debug("XMLSecurityException", (Throwable)ex);
        }
        catch (final CertificateException ex2) {
            RetrievalMethodResolver.LOG.debug("CertificateException", (Throwable)ex2);
        }
        catch (final IOException ex3) {
            RetrievalMethodResolver.LOG.debug("IOException", (Throwable)ex3);
        }
        return null;
    }
    
    @Override
    protected X509Certificate engineResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        try {
            final RetrievalMethod rm = new RetrievalMethod(element, baseURI);
            final String type = rm.getType();
            final XMLSignatureInput resource = resolveInput(rm, baseURI, secureValidation);
            if ("http://www.w3.org/2000/09/xmldsig#rawX509Certificate".equals(type)) {
                return getRawCertificate(resource);
            }
            final Element e = obtainReferenceElement(resource, secureValidation);
            if (XMLUtils.elementIsInSignatureSpace(e, "RetrievalMethod")) {
                if (secureValidation) {
                    if (RetrievalMethodResolver.LOG.isDebugEnabled()) {
                        final String error = "Error: It is forbidden to have one RetrievalMethod point to another with secure validation";
                        RetrievalMethodResolver.LOG.debug(error);
                    }
                    return null;
                }
                final RetrievalMethod rm2 = new RetrievalMethod(e, baseURI);
                final XMLSignatureInput resource2 = resolveInput(rm2, baseURI, secureValidation);
                final Element e2 = obtainReferenceElement(resource2, secureValidation);
                if (e2 == element) {
                    RetrievalMethodResolver.LOG.debug("Error: Can't have RetrievalMethods pointing to each other");
                    return null;
                }
            }
            return resolveCertificate(e, baseURI, storage, secureValidation);
        }
        catch (final XMLSecurityException ex) {
            RetrievalMethodResolver.LOG.debug("XMLSecurityException", (Throwable)ex);
        }
        catch (final CertificateException ex2) {
            RetrievalMethodResolver.LOG.debug("CertificateException", (Throwable)ex2);
        }
        catch (final IOException ex3) {
            RetrievalMethodResolver.LOG.debug("IOException", (Throwable)ex3);
        }
        return null;
    }
    
    private static X509Certificate resolveCertificate(final Element e, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (e != null) {
            if (RetrievalMethodResolver.LOG.isDebugEnabled()) {
                RetrievalMethodResolver.LOG.debug("Now we have a {" + e.getNamespaceURI() + "}" + e.getLocalName() + " Element");
            }
            return KeyResolver.getX509Certificate(e, baseURI, storage, secureValidation);
        }
        return null;
    }
    
    private static PublicKey resolveKey(final Element e, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (e != null) {
            if (RetrievalMethodResolver.LOG.isDebugEnabled()) {
                RetrievalMethodResolver.LOG.debug("Now we have a {" + e.getNamespaceURI() + "}" + e.getLocalName() + " Element");
            }
            return KeyResolver.getPublicKey(e, baseURI, storage, secureValidation);
        }
        return null;
    }
    
    private static Element obtainReferenceElement(final XMLSignatureInput resource, final boolean secureValidation) throws CanonicalizationException, XMLParserException, IOException, KeyResolverException {
        Element e;
        if (resource.isElement()) {
            e = (Element)resource.getSubNode();
        }
        else if (resource.isNodeSet()) {
            e = getDocumentElement(resource.getNodeSet());
        }
        else {
            final byte[] inputBytes = resource.getBytes();
            e = KeyResolverSpi.getDocFromBytes(inputBytes, secureValidation);
            RetrievalMethodResolver.LOG.debug("we have to parse {} bytes", (Object)inputBytes.length);
        }
        return e;
    }
    
    private static X509Certificate getRawCertificate(final XMLSignatureInput resource) throws CanonicalizationException, IOException, CertificateException {
        final byte[] inputBytes = resource.getBytes();
        final CertificateFactory certFact = CertificateFactory.getInstance("X.509");
        final InputStream is = new ByteArrayInputStream(inputBytes);
        Throwable t = null;
        try {
            return (X509Certificate)certFact.generateCertificate(is);
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            if (t != null) {
                try {
                    is.close();
                }
                catch (final Throwable exception) {
                    t.addSuppressed(exception);
                }
            }
            else {
                is.close();
            }
        }
    }
    
    private static XMLSignatureInput resolveInput(final RetrievalMethod rm, final String baseURI, final boolean secureValidation) throws XMLSecurityException {
        final Attr uri = rm.getURIAttr();
        final Transforms transforms = rm.getTransforms();
        final ResourceResolverContext resContext = new ResourceResolverContext(uri, baseURI, secureValidation);
        XMLSignatureInput resource = ResourceResolver.resolve(resContext);
        if (transforms != null) {
            RetrievalMethodResolver.LOG.debug("We have Transforms");
            resource = transforms.performTransforms(resource);
        }
        return resource;
    }
    
    public SecretKey engineResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    @Override
    protected PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    private static Element getDocumentElement(final Set<Node> set) {
        final Iterator<Node> it = set.iterator();
        Element e = null;
        while (it.hasNext()) {
            final Node currentNode = it.next();
            if (currentNode != null && 1 == currentNode.getNodeType()) {
                e = (Element)currentNode;
                break;
            }
        }
        final List<Node> parents = new ArrayList<Node>();
        while (e != null) {
            parents.add(e);
            final Node n = e.getParentNode();
            if (n == null) {
                break;
            }
            if (1 != n.getNodeType()) {
                break;
            }
            e = (Element)n;
        }
        final ListIterator<Node> it2 = parents.listIterator(parents.size() - 1);
        Element ele = null;
        while (it2.hasPrevious()) {
            ele = it2.previous();
            if (set.contains(ele)) {
                return ele;
            }
        }
        return null;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)RetrievalMethodResolver.class);
    }
}
