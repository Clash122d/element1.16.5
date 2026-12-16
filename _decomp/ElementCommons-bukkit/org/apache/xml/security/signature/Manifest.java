// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import java.security.AccessController;
import org.slf4j.LoggerFactory;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.apache.xml.security.parser.XMLParserException;
import java.io.IOException;
import org.w3c.dom.Node;
import java.io.OutputStream;
import java.util.Collections;
import org.apache.xml.security.utils.ElementProxy;
import org.apache.xml.security.transforms.Transforms;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.apache.xml.security.utils.I18n;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;
import java.util.Map;
import org.w3c.dom.Element;
import java.util.List;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public class Manifest extends SignatureElementProxy
{
    public static final int MAXIMUM_REFERENCE_COUNT = 30;
    private static final Logger LOG;
    private static Integer referenceCount;
    private List<Reference> references;
    private Element[] referencesEl;
    private List<VerifiedReference> verificationResults;
    private Map<String, String> resolverProperties;
    private List<ResourceResolverSpi> perManifestResolvers;
    private boolean secureValidation;
    
    public Manifest(final Document doc) {
        super(doc);
        this.addReturnToSelf();
        this.references = new ArrayList<Reference>();
    }
    
    public Manifest(final Element element, final String baseURI) throws XMLSecurityException {
        this(element, baseURI, true);
    }
    
    public Manifest(final Element element, final String baseURI, final boolean secureValidation) throws XMLSecurityException {
        super(element, baseURI);
        final Attr attr = element.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            element.setIdAttributeNode(attr, true);
        }
        this.secureValidation = secureValidation;
        this.referencesEl = XMLUtils.selectDsNodes(this.getFirstChild(), "Reference");
        final int le = this.referencesEl.length;
        if (le == 0) {
            final Object[] exArgs = { "Reference", "Manifest" };
            throw new DOMException((short)4, I18n.translate("xml.WrongContent", exArgs));
        }
        if (secureValidation && le > Manifest.referenceCount) {
            final Object[] exArgs = { le, Manifest.referenceCount };
            throw new XMLSecurityException("signature.tooManyReferences", exArgs);
        }
        this.references = new ArrayList<Reference>(le);
        for (int i = 0; i < le; ++i) {
            final Element refElem = this.referencesEl[i];
            final Attr refAttr = refElem.getAttributeNodeNS(null, "Id");
            if (refAttr != null) {
                refElem.setIdAttributeNode(refAttr, true);
            }
            this.references.add(null);
        }
    }
    
    public void addDocument(final String baseURI, final String referenceURI, final Transforms transforms, final String digestURI, final String referenceId, final String referenceType) throws XMLSignatureException {
        final Reference ref = new Reference(this.getDocument(), baseURI, referenceURI, this, transforms, digestURI);
        if (referenceId != null) {
            ref.setId(referenceId);
        }
        if (referenceType != null) {
            ref.setType(referenceType);
        }
        this.references.add(ref);
        this.appendSelf(ref);
        this.addReturnToSelf();
    }
    
    public void generateDigestValues() throws XMLSignatureException, ReferenceNotInitializedException {
        for (int i = 0; i < this.getLength(); ++i) {
            final Reference currentRef = this.references.get(i);
            currentRef.generateDigestValue();
        }
    }
    
    public int getLength() {
        return this.references.size();
    }
    
    public Reference item(final int i) throws XMLSecurityException {
        if (this.references.get(i) == null) {
            final Reference ref = new Reference(this.referencesEl[i], this.baseURI, this, this.secureValidation);
            this.references.set(i, ref);
        }
        return this.references.get(i);
    }
    
    public void setId(final String Id) {
        if (Id != null) {
            this.setLocalIdAttribute("Id", Id);
        }
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    public boolean verifyReferences() throws MissingResourceFailureException, XMLSecurityException {
        return this.verifyReferences(false);
    }
    
    public boolean verifyReferences(final boolean followManifests) throws MissingResourceFailureException, XMLSecurityException {
        if (this.referencesEl == null) {
            this.referencesEl = XMLUtils.selectDsNodes(this.getFirstChild(), "Reference");
        }
        Manifest.LOG.debug("verify {} References", (Object)this.referencesEl.length);
        Manifest.LOG.debug("I am {} requested to follow nested Manifests", (Object)(followManifests ? "" : "not"));
        if (this.referencesEl.length == 0) {
            throw new XMLSecurityException("empty", new Object[] { "References are empty" });
        }
        if (this.secureValidation && this.referencesEl.length > Manifest.referenceCount) {
            final Object[] exArgs = { this.referencesEl.length, Manifest.referenceCount };
            throw new XMLSecurityException("signature.tooManyReferences", exArgs);
        }
        this.verificationResults = new ArrayList<VerifiedReference>(this.referencesEl.length);
        boolean verify = true;
        for (int i = 0; i < this.referencesEl.length; ++i) {
            final Reference currentRef = new Reference(this.referencesEl[i], this.baseURI, this, this.secureValidation);
            this.references.set(i, currentRef);
            try {
                final boolean currentRefVerified = currentRef.verify();
                if (!currentRefVerified) {
                    verify = false;
                }
                Manifest.LOG.debug("The Reference has Type {}", (Object)currentRef.getType());
                List<VerifiedReference> manifestReferences = Collections.emptyList();
                if (verify && followManifests && currentRef.typeIsReferenceToManifest()) {
                    Manifest.LOG.debug("We have to follow a nested Manifest");
                    try {
                        final XMLSignatureInput signedManifestNodes = currentRef.dereferenceURIandPerformTransforms(null);
                        final Set<Node> nl = signedManifestNodes.getNodeSet();
                        Manifest referencedManifest = null;
                        for (final Node n : nl) {
                            if (n.getNodeType() == 1 && n.getNamespaceURI().equals("http://www.w3.org/2000/09/xmldsig#") && n.getLocalName().equals("Manifest")) {
                                try {
                                    referencedManifest = new Manifest((Element)n, signedManifestNodes.getSourceURI(), this.secureValidation);
                                    break;
                                }
                                catch (final XMLSecurityException ex) {
                                    Manifest.LOG.debug(ex.getMessage(), (Throwable)ex);
                                }
                            }
                        }
                        if (referencedManifest == null) {
                            throw new MissingResourceFailureException(currentRef, "empty", new Object[] { "No Manifest found" });
                        }
                        referencedManifest.perManifestResolvers = this.perManifestResolvers;
                        referencedManifest.resolverProperties = this.resolverProperties;
                        final boolean referencedManifestValid = referencedManifest.verifyReferences(followManifests);
                        if (!referencedManifestValid) {
                            verify = false;
                            Manifest.LOG.warn("The nested Manifest was invalid (bad)");
                        }
                        else {
                            Manifest.LOG.debug("The nested Manifest was valid (good)");
                        }
                        manifestReferences = referencedManifest.getVerificationResults();
                    }
                    catch (final IOException ex2) {
                        throw new ReferenceNotInitializedException(ex2);
                    }
                    catch (final XMLParserException ex3) {
                        throw new ReferenceNotInitializedException(ex3);
                    }
                }
                this.verificationResults.add(new VerifiedReference(currentRefVerified, currentRef.getURI(), manifestReferences));
            }
            catch (final ReferenceNotInitializedException ex4) {
                final Object[] exArgs2 = { currentRef.getURI() };
                throw new MissingResourceFailureException(ex4, currentRef, "signature.Verification.Reference.NoInput", exArgs2);
            }
        }
        return verify;
    }
    
    public boolean getVerificationResult(final int index) throws XMLSecurityException {
        if (index < 0 || index > this.getLength() - 1) {
            final Object[] exArgs = { Integer.toString(index), Integer.toString(this.getLength()) };
            final Exception e = new IndexOutOfBoundsException(I18n.translate("signature.Verification.IndexOutOfBounds", exArgs));
            throw new XMLSecurityException(e);
        }
        if (this.verificationResults == null) {
            try {
                this.verifyReferences();
            }
            catch (final Exception ex) {
                throw new XMLSecurityException(ex);
            }
        }
        return this.verificationResults.get(index).isValid();
    }
    
    public List<VerifiedReference> getVerificationResults() {
        if (this.verificationResults == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList((List<? extends VerifiedReference>)this.verificationResults);
    }
    
    public void addResourceResolver(final ResourceResolverSpi resolver) {
        if (resolver == null) {
            return;
        }
        if (this.perManifestResolvers == null) {
            this.perManifestResolvers = new ArrayList<ResourceResolverSpi>();
        }
        this.perManifestResolvers.add(resolver);
    }
    
    public List<ResourceResolverSpi> getPerManifestResolvers() {
        return this.perManifestResolvers;
    }
    
    public Map<String, String> getResolverProperties() {
        return this.resolverProperties;
    }
    
    public void setResolverProperty(final String key, final String value) {
        if (this.resolverProperties == null) {
            this.resolverProperties = new HashMap<String, String>(10);
        }
        this.resolverProperties.put(key, value);
    }
    
    public String getResolverProperty(final String key) {
        return this.resolverProperties.get(key);
    }
    
    public byte[] getSignedContentItem(final int i) throws XMLSignatureException {
        try {
            return this.getReferencedContentAfterTransformsItem(i).getBytes();
        }
        catch (final IOException ex) {
            throw new XMLSignatureException(ex);
        }
        catch (final CanonicalizationException ex2) {
            throw new XMLSignatureException(ex2);
        }
        catch (final InvalidCanonicalizerException ex3) {
            throw new XMLSignatureException(ex3);
        }
        catch (final XMLSecurityException ex4) {
            throw new XMLSignatureException(ex4);
        }
    }
    
    public XMLSignatureInput getReferencedContentBeforeTransformsItem(final int i) throws XMLSecurityException {
        return this.item(i).getContentsBeforeTransformation();
    }
    
    public XMLSignatureInput getReferencedContentAfterTransformsItem(final int i) throws XMLSecurityException {
        return this.item(i).getContentsAfterTransformation();
    }
    
    public int getSignedContentLength() {
        return this.getLength();
    }
    
    @Override
    public String getBaseLocalName() {
        return "Manifest";
    }
    
    public boolean isSecureValidation() {
        return this.secureValidation;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)Manifest.class);
        Manifest.referenceCount = AccessController.doPrivileged(() -> Integer.parseInt(System.getProperty("org.apache.xml.security.maxReferences", Integer.toString(30))));
    }
}
