// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import java.util.Collections;
import org.slf4j.LoggerFactory;
import java.security.AccessController;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import org.apache.xml.security.utils.DigesterOutputStream;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.transforms.InvalidTransformException;
import org.apache.xml.security.signature.reference.ReferenceOctetStreamData;
import org.apache.xml.security.signature.reference.ReferenceSubTreeData;
import java.util.Iterator;
import org.apache.xml.security.signature.reference.ReferenceNodeSetData;
import org.apache.xml.security.transforms.params.InclusiveNamespaces;
import java.util.HashSet;
import org.apache.xml.security.transforms.Transform;
import java.io.IOException;
import java.io.OutputStream;
import org.w3c.dom.Attr;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import org.apache.xml.security.utils.resolver.ResourceResolver;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import org.w3c.dom.Text;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Node;
import org.apache.xml.security.algorithms.Algorithm;
import org.apache.xml.security.utils.ElementProxy;
import org.w3c.dom.Document;
import java.util.Set;
import org.apache.xml.security.signature.reference.ReferenceData;
import org.w3c.dom.Element;
import org.apache.xml.security.transforms.Transforms;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public class Reference extends SignatureElementProxy
{
    public static final String OBJECT_URI = "http://www.w3.org/2000/09/xmldsig#Object";
    public static final String MANIFEST_URI = "http://www.w3.org/2000/09/xmldsig#Manifest";
    public static final int MAXIMUM_TRANSFORM_COUNT = 5;
    private boolean secureValidation;
    private static boolean useC14N11;
    private static final Logger LOG;
    private Manifest manifest;
    private XMLSignatureInput transformsOutput;
    private Transforms transforms;
    private Element digestMethodElem;
    private Element digestValueElement;
    private ReferenceData referenceData;
    private static final Set<String> TRANSFORM_ALGORITHMS;
    
    protected Reference(final Document doc, final String baseURI, final String referenceURI, final Manifest manifest, final Transforms transforms, final String messageDigestAlgorithm) throws XMLSignatureException {
        super(doc);
        this.addReturnToSelf();
        this.baseURI = baseURI;
        this.manifest = manifest;
        this.setURI(referenceURI);
        if (transforms != null) {
            this.appendSelf(this.transforms = transforms);
            this.addReturnToSelf();
        }
        final Algorithm digestAlgorithm = new Algorithm(this.getDocument(), messageDigestAlgorithm) {
            @Override
            public String getBaseNamespace() {
                return "http://www.w3.org/2000/09/xmldsig#";
            }
            
            @Override
            public String getBaseLocalName() {
                return "DigestMethod";
            }
        };
        this.appendSelf(this.digestMethodElem = digestAlgorithm.getElement());
        this.addReturnToSelf();
        this.appendSelf(this.digestValueElement = XMLUtils.createElementInSignatureSpace(this.getDocument(), "DigestValue"));
        this.addReturnToSelf();
    }
    
    protected Reference(final Element element, final String baseURI, final Manifest manifest) throws XMLSecurityException {
        this(element, baseURI, manifest, true);
    }
    
    protected Reference(final Element element, final String baseURI, final Manifest manifest, final boolean secureValidation) throws XMLSecurityException {
        super(element, baseURI);
        this.secureValidation = secureValidation;
        this.baseURI = baseURI;
        Element el = XMLUtils.getNextElement(element.getFirstChild());
        if (el != null && "Transforms".equals(el.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(el.getNamespaceURI())) {
            (this.transforms = new Transforms(el, this.baseURI)).setSecureValidation(secureValidation);
            if (secureValidation && this.transforms.getLength() > 5) {
                final Object[] exArgs = { this.transforms.getLength(), 5 };
                throw new XMLSecurityException("signature.tooManyTransforms", exArgs);
            }
            el = XMLUtils.getNextElement(el.getNextSibling());
        }
        this.digestMethodElem = el;
        if (this.digestMethodElem == null || !"http://www.w3.org/2000/09/xmldsig#".equals(this.digestMethodElem.getNamespaceURI()) || !"DigestMethod".equals(this.digestMethodElem.getLocalName())) {
            throw new XMLSecurityException("signature.Reference.NoDigestMethod");
        }
        this.digestValueElement = XMLUtils.getNextElement(this.digestMethodElem.getNextSibling());
        if (this.digestValueElement == null || !"http://www.w3.org/2000/09/xmldsig#".equals(this.digestValueElement.getNamespaceURI()) || !"DigestValue".equals(this.digestValueElement.getLocalName())) {
            throw new XMLSecurityException("signature.Reference.NoDigestValue");
        }
        this.manifest = manifest;
    }
    
    public MessageDigestAlgorithm getMessageDigestAlgorithm() throws XMLSignatureException {
        if (this.digestMethodElem == null) {
            return null;
        }
        final String uri = this.digestMethodElem.getAttributeNS(null, "Algorithm");
        if (uri.isEmpty()) {
            return null;
        }
        if (this.secureValidation && "http://www.w3.org/2001/04/xmldsig-more#md5".equals(uri)) {
            final Object[] exArgs = { uri };
            throw new XMLSignatureException("signature.signatureAlgorithm", exArgs);
        }
        return MessageDigestAlgorithm.getInstance(this.getDocument(), uri);
    }
    
    public void setURI(final String uri) {
        if (uri != null) {
            this.setLocalAttribute("URI", uri);
        }
    }
    
    public String getURI() {
        return this.getLocalAttribute("URI");
    }
    
    public void setId(final String id) {
        if (id != null) {
            this.setLocalIdAttribute("Id", id);
        }
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    public void setType(final String type) {
        if (type != null) {
            this.setLocalAttribute("Type", type);
        }
    }
    
    public String getType() {
        return this.getLocalAttribute("Type");
    }
    
    public boolean typeIsReferenceToObject() {
        return "http://www.w3.org/2000/09/xmldsig#Object".equals(this.getType());
    }
    
    public boolean typeIsReferenceToManifest() {
        return "http://www.w3.org/2000/09/xmldsig#Manifest".equals(this.getType());
    }
    
    private void setDigestValueElement(final byte[] digestValue) {
        for (Node n = this.digestValueElement.getFirstChild(); n != null; n = n.getNextSibling()) {
            this.digestValueElement.removeChild(n);
        }
        final String base64codedValue = XMLUtils.encodeToString(digestValue);
        final Text t = this.createText(base64codedValue);
        this.digestValueElement.appendChild(t);
    }
    
    public void generateDigestValue() throws XMLSignatureException, ReferenceNotInitializedException {
        this.setDigestValueElement(this.calculateDigest(false));
    }
    
    public XMLSignatureInput getContentsBeforeTransformation() throws ReferenceNotInitializedException {
        try {
            final Attr uriAttr = this.getElement().getAttributeNodeNS(null, "URI");
            final ResourceResolverContext resolverContext = new ResourceResolverContext(uriAttr, this.baseURI, this.secureValidation, this.manifest.getResolverProperties());
            return ResourceResolver.resolve(this.manifest.getPerManifestResolvers(), resolverContext);
        }
        catch (final ResourceResolverException ex) {
            throw new ReferenceNotInitializedException(ex);
        }
    }
    
    private XMLSignatureInput getContentsAfterTransformation(final XMLSignatureInput input, final OutputStream os) throws XMLSignatureException {
        try {
            final Transforms transforms = this.getTransforms();
            XMLSignatureInput output = null;
            if (transforms != null) {
                output = transforms.performTransforms(input, os);
                this.transformsOutput = output;
            }
            else {
                output = input;
            }
            return output;
        }
        catch (final XMLSecurityException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    public XMLSignatureInput getContentsAfterTransformation() throws XMLSignatureException {
        final XMLSignatureInput input = this.getContentsBeforeTransformation();
        this.cacheDereferencedElement(input);
        return this.getContentsAfterTransformation(input, null);
    }
    
    public XMLSignatureInput getNodesetBeforeFirstCanonicalization() throws XMLSignatureException {
        try {
            final XMLSignatureInput input = this.getContentsBeforeTransformation();
            this.cacheDereferencedElement(input);
            XMLSignatureInput output = input;
            final Transforms transforms = this.getTransforms();
            if (transforms != null) {
                for (int i = 0; i < transforms.getLength(); ++i) {
                    final Transform t = transforms.item(i);
                    final String uri = t.getURI();
                    if (Reference.TRANSFORM_ALGORITHMS.contains(uri)) {
                        break;
                    }
                    output = t.performTransform(output, null, this.secureValidation);
                }
                output.setSourceURI(input.getSourceURI());
            }
            return output;
        }
        catch (final IOException | XMLSecurityException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    public String getHTMLRepresentation() throws XMLSignatureException {
        try {
            final XMLSignatureInput nodes = this.getNodesetBeforeFirstCanonicalization();
            final Transforms transforms = this.getTransforms();
            Transform c14nTransform = null;
            if (transforms != null) {
                for (int i = 0; i < transforms.getLength(); ++i) {
                    final Transform t = transforms.item(i);
                    final String uri = t.getURI();
                    if (uri.equals("http://www.w3.org/2001/10/xml-exc-c14n#") || uri.equals("http://www.w3.org/2001/10/xml-exc-c14n#WithComments")) {
                        c14nTransform = t;
                        break;
                    }
                }
            }
            Set<String> inclusiveNamespaces = new HashSet<String>();
            if (c14nTransform != null && c14nTransform.length("http://www.w3.org/2001/10/xml-exc-c14n#", "InclusiveNamespaces") == 1) {
                final InclusiveNamespaces in = new InclusiveNamespaces(XMLUtils.selectNode(c14nTransform.getElement().getFirstChild(), "http://www.w3.org/2001/10/xml-exc-c14n#", "InclusiveNamespaces", 0), this.getBaseURI());
                inclusiveNamespaces = InclusiveNamespaces.prefixStr2Set(in.getInclusiveNamespaces());
            }
            return nodes.getHTMLRepresentation(inclusiveNamespaces);
        }
        catch (final XMLSecurityException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    public XMLSignatureInput getTransformsOutput() {
        return this.transformsOutput;
    }
    
    public ReferenceData getReferenceData() {
        return this.referenceData;
    }
    
    protected XMLSignatureInput dereferenceURIandPerformTransforms(final OutputStream os) throws XMLSignatureException {
        try {
            final XMLSignatureInput input = this.getContentsBeforeTransformation();
            this.cacheDereferencedElement(input);
            final XMLSignatureInput output = this.getContentsAfterTransformation(input, os);
            return this.transformsOutput = output;
        }
        catch (final XMLSecurityException ex) {
            throw new ReferenceNotInitializedException(ex);
        }
    }
    
    private void cacheDereferencedElement(final XMLSignatureInput input) {
        if (input.isNodeSet()) {
            try {
                final Set<Node> s = input.getNodeSet();
                this.referenceData = new ReferenceNodeSetData() {
                    @Override
                    public Iterator<Node> iterator() {
                        return new Iterator<Node>() {
                            final Iterator<Node> sIterator = s.iterator();
                            
                            @Override
                            public boolean hasNext() {
                                return this.sIterator.hasNext();
                            }
                            
                            @Override
                            public Node next() {
                                return this.sIterator.next();
                            }
                            
                            @Override
                            public void remove() {
                                throw new UnsupportedOperationException();
                            }
                        };
                    }
                };
            }
            catch (final Exception e) {
                Reference.LOG.warn("cannot cache dereferenced data: " + e);
            }
        }
        else if (input.isElement()) {
            this.referenceData = new ReferenceSubTreeData(input.getSubNode(), input.isExcludeComments());
        }
        else {
            if (!input.isOctetStream()) {
                if (!input.isByteArray()) {
                    return;
                }
            }
            try {
                this.referenceData = new ReferenceOctetStreamData(input.getOctetStream(), input.getSourceURI(), input.getMIMEType());
            }
            catch (final IOException ioe) {
                Reference.LOG.warn("cannot cache dereferenced data: " + ioe);
            }
        }
    }
    
    public Transforms getTransforms() throws XMLSignatureException, InvalidTransformException, TransformationException, XMLSecurityException {
        return this.transforms;
    }
    
    public byte[] getReferencedBytes() throws ReferenceNotInitializedException, XMLSignatureException {
        try {
            final XMLSignatureInput output = this.dereferenceURIandPerformTransforms(null);
            return output.getBytes();
        }
        catch (final IOException | CanonicalizationException ex) {
            throw new ReferenceNotInitializedException(ex);
        }
    }
    
    private byte[] calculateDigest(final boolean validating) throws ReferenceNotInitializedException, XMLSignatureException {
        final XMLSignatureInput input = this.getContentsBeforeTransformation();
        if (input.isPreCalculatedDigest()) {
            return this.getPreCalculatedDigest(input);
        }
        this.cacheDereferencedElement(input);
        final MessageDigestAlgorithm mda = this.getMessageDigestAlgorithm();
        mda.reset();
        XMLSignatureInput output = null;
        try {
            final DigesterOutputStream diOs = new DigesterOutputStream(mda);
            Throwable x0 = null;
            try {
                final OutputStream os = new UnsyncBufferedOutputStream(diOs);
                Throwable x2 = null;
                try {
                    output = this.getContentsAfterTransformation(input, os);
                    this.transformsOutput = output;
                    if (Reference.useC14N11 && !validating && !output.isOutputStreamSet() && !output.isOctetStream()) {
                        if (this.transforms == null) {
                            (this.transforms = new Transforms(this.getDocument())).setSecureValidation(this.secureValidation);
                            this.getElement().insertBefore(this.transforms.getElement(), this.digestMethodElem);
                        }
                        this.transforms.addTransform("http://www.w3.org/2006/12/xml-c14n11");
                        output.updateOutputStream(os, true);
                    }
                    else {
                        output.updateOutputStream(os);
                    }
                    os.flush();
                    return diOs.getDigestValue();
                }
                catch (final Throwable t) {
                    x2 = t;
                    throw t;
                }
                finally {
                    $closeResource(x2, os);
                }
            }
            catch (final Throwable t2) {
                x0 = t2;
                throw t2;
            }
            finally {
                $closeResource(x0, diOs);
            }
        }
        catch (final XMLSecurityException | IOException ex) {
            throw new ReferenceNotInitializedException(ex);
        }
        finally {
            try {
                if (output != null && output.getOctetStreamReal() != null) {
                    output.getOctetStreamReal().close();
                }
            }
            catch (final IOException ex2) {
                throw new ReferenceNotInitializedException(ex2);
            }
        }
    }
    
    private byte[] getPreCalculatedDigest(final XMLSignatureInput input) throws ReferenceNotInitializedException {
        Reference.LOG.debug("Verifying element with pre-calculated digest");
        final String preCalculatedDigest = input.getPreCalculatedDigest();
        return XMLUtils.decode(preCalculatedDigest);
    }
    
    public byte[] getDigestValue() throws XMLSecurityException {
        if (this.digestValueElement == null) {
            final Object[] exArgs = { "DigestValue", "http://www.w3.org/2000/09/xmldsig#" };
            throw new XMLSecurityException("signature.Verification.NoSignatureElement", exArgs);
        }
        final String content = XMLUtils.getFullTextChildrenFromNode(this.digestValueElement);
        return XMLUtils.decode(content);
    }
    
    public boolean verify() throws ReferenceNotInitializedException, XMLSecurityException {
        final byte[] elemDig = this.getDigestValue();
        final byte[] calcDig = this.calculateDigest(true);
        final boolean equal = MessageDigestAlgorithm.isEqual(elemDig, calcDig);
        if (!equal) {
            Reference.LOG.warn("Verification failed for URI \"" + this.getURI() + "\"");
            Reference.LOG.warn("Expected Digest: " + XMLUtils.encodeToString(elemDig));
            Reference.LOG.warn("Actual Digest: " + XMLUtils.encodeToString(calcDig));
        }
        else {
            Reference.LOG.debug("Verification successful for URI \"{}\"", (Object)this.getURI());
        }
        return equal;
    }
    
    @Override
    public String getBaseLocalName() {
        return "Reference";
    }
    
    private static /* synthetic */ void $closeResource(final Throwable x0, final AutoCloseable x1) {
        if (x0 != null) {
            try {
                x1.close();
            }
            catch (final Throwable exception) {
                x0.addSuppressed(exception);
            }
        }
        else {
            x1.close();
        }
    }
    
    static {
        Reference.useC14N11 = AccessController.doPrivileged(() -> Boolean.getBoolean("org.apache.xml.security.useC14N11"));
        LOG = LoggerFactory.getLogger((Class)Reference.class);
        final Set<String> algorithms = new HashSet<String>();
        algorithms.add("http://www.w3.org/2001/10/xml-exc-c14n#");
        algorithms.add("http://www.w3.org/2001/10/xml-exc-c14n#WithComments");
        algorithms.add("http://www.w3.org/TR/2001/REC-xml-c14n-20010315");
        algorithms.add("http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments");
        algorithms.add("http://www.w3.org/2006/12/xml-c14n11");
        algorithms.add("http://www.w3.org/2006/12/xml-c14n11#WithComments");
        TRANSFORM_ALGORITHMS = Collections.unmodifiableSet((Set<? extends String>)algorithms);
    }
}
