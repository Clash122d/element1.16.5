// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityRuntimeException;
import org.apache.xml.security.utils.JavaUtils;
import org.apache.xml.security.c14n.implementations.CanonicalizerBase;
import org.apache.xml.security.c14n.implementations.Canonicalizer11_OmitComments;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.ByteArrayOutputStream;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315OmitComments;
import java.io.ByteArrayInputStream;
import java.util.LinkedHashSet;
import org.apache.xml.security.utils.XMLUtils;
import java.io.IOException;
import org.apache.xml.security.parser.XMLParserException;
import java.util.ArrayList;
import java.io.OutputStream;
import java.util.List;
import org.w3c.dom.Node;
import java.util.Set;
import java.io.InputStream;

public class XMLSignatureInput
{
    private InputStream inputOctetStreamProxy;
    private Set<Node> inputNodeSet;
    private Node subNode;
    private Node excludeNode;
    private boolean excludeComments;
    private boolean isNodeSet;
    private byte[] bytes;
    private boolean secureValidation;
    private String mimeType;
    private String sourceURI;
    private List<NodeFilter> nodeFilters;
    private boolean needsToBeExpanded;
    private OutputStream outputStream;
    private String preCalculatedDigest;
    
    public XMLSignatureInput(final byte[] inputOctets) {
        this.excludeComments = false;
        this.isNodeSet = false;
        this.nodeFilters = new ArrayList<NodeFilter>();
        this.needsToBeExpanded = false;
        this.bytes = inputOctets;
    }
    
    public XMLSignatureInput(final InputStream inputOctetStream) {
        this.excludeComments = false;
        this.isNodeSet = false;
        this.nodeFilters = new ArrayList<NodeFilter>();
        this.needsToBeExpanded = false;
        this.inputOctetStreamProxy = inputOctetStream;
    }
    
    public XMLSignatureInput(final Node rootNode) {
        this.excludeComments = false;
        this.isNodeSet = false;
        this.nodeFilters = new ArrayList<NodeFilter>();
        this.needsToBeExpanded = false;
        this.subNode = rootNode;
    }
    
    public XMLSignatureInput(final Set<Node> inputNodeSet) {
        this.excludeComments = false;
        this.isNodeSet = false;
        this.nodeFilters = new ArrayList<NodeFilter>();
        this.needsToBeExpanded = false;
        this.inputNodeSet = inputNodeSet;
    }
    
    public XMLSignatureInput(final String preCalculatedDigest) {
        this.excludeComments = false;
        this.isNodeSet = false;
        this.nodeFilters = new ArrayList<NodeFilter>();
        this.needsToBeExpanded = false;
        this.preCalculatedDigest = preCalculatedDigest;
    }
    
    public boolean isNeedsToBeExpanded() {
        return this.needsToBeExpanded;
    }
    
    public void setNeedsToBeExpanded(final boolean needsToBeExpanded) {
        this.needsToBeExpanded = needsToBeExpanded;
    }
    
    public Set<Node> getNodeSet() throws XMLParserException, IOException {
        return this.getNodeSet(false);
    }
    
    public Set<Node> getInputNodeSet() {
        return this.inputNodeSet;
    }
    
    public Set<Node> getNodeSet(final boolean circumvent) throws XMLParserException, IOException {
        if (this.inputNodeSet != null) {
            return this.inputNodeSet;
        }
        if (this.inputOctetStreamProxy == null && this.subNode != null) {
            if (circumvent) {
                XMLUtils.circumventBug2650(XMLUtils.getOwnerDocument(this.subNode));
            }
            this.inputNodeSet = new LinkedHashSet<Node>();
            XMLUtils.getSet(this.subNode, this.inputNodeSet, this.excludeNode, this.excludeComments);
            return this.inputNodeSet;
        }
        if (this.isOctetStream()) {
            this.convertToNodes();
            final Set<Node> result = new LinkedHashSet<Node>();
            XMLUtils.getSet(this.subNode, result, null, false);
            return result;
        }
        throw new RuntimeException("getNodeSet() called but no input data present");
    }
    
    public InputStream getOctetStream() throws IOException {
        if (this.inputOctetStreamProxy != null) {
            return this.inputOctetStreamProxy;
        }
        if (this.bytes != null) {
            return this.inputOctetStreamProxy = new ByteArrayInputStream(this.bytes);
        }
        return null;
    }
    
    public InputStream getOctetStreamReal() {
        return this.inputOctetStreamProxy;
    }
    
    public byte[] getBytes() throws IOException, CanonicalizationException {
        final byte[] inputBytes = this.getBytesFromInputStream();
        if (inputBytes != null) {
            return inputBytes;
        }
        if (this.isOctetStream() || this.isElement() || this.isNodeSet()) {
            final Canonicalizer20010315OmitComments c14nizer = new Canonicalizer20010315OmitComments();
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Throwable t = null;
            try {
                c14nizer.engineCanonicalize(this, baos, this.secureValidation);
                this.bytes = baos.toByteArray();
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                if (t != null) {
                    try {
                        baos.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                else {
                    baos.close();
                }
            }
        }
        return this.bytes;
    }
    
    public boolean isNodeSet() {
        return (this.inputOctetStreamProxy == null && this.inputNodeSet != null) || this.isNodeSet;
    }
    
    public boolean isElement() {
        return this.inputOctetStreamProxy == null && this.subNode != null && this.inputNodeSet == null && !this.isNodeSet;
    }
    
    public boolean isOctetStream() {
        return (this.inputOctetStreamProxy != null || this.bytes != null) && this.inputNodeSet == null && this.subNode == null;
    }
    
    public boolean isOutputStreamSet() {
        return this.outputStream != null;
    }
    
    public boolean isByteArray() {
        return this.bytes != null && this.inputNodeSet == null && this.subNode == null;
    }
    
    public boolean isPreCalculatedDigest() {
        return this.preCalculatedDigest != null;
    }
    
    public boolean isInitialized() {
        return this.isOctetStream() || this.isNodeSet();
    }
    
    public String getMIMEType() {
        return this.mimeType;
    }
    
    public void setMIMEType(final String mimeType) {
        this.mimeType = mimeType;
    }
    
    public String getSourceURI() {
        return this.sourceURI;
    }
    
    public void setSourceURI(final String sourceURI) {
        this.sourceURI = sourceURI;
    }
    
    @Override
    public String toString() {
        if (this.isNodeSet()) {
            return "XMLSignatureInput/NodeSet/" + this.inputNodeSet.size() + " nodes/" + this.getSourceURI();
        }
        if (this.isElement()) {
            return "XMLSignatureInput/Element/" + this.subNode + " exclude " + this.excludeNode + " comments:" + this.excludeComments + "/" + this.getSourceURI();
        }
        try {
            final byte[] bytes = this.getBytes();
            return "XMLSignatureInput/OctetStream/" + ((bytes != null) ? bytes.length : 0) + " octets/" + this.getSourceURI();
        }
        catch (final IOException | CanonicalizationException ex) {
            return "XMLSignatureInput/OctetStream//" + this.getSourceURI();
        }
    }
    
    public String getHTMLRepresentation() throws XMLSignatureException {
        final XMLSignatureInputDebugger db = new XMLSignatureInputDebugger(this);
        return db.getHTMLRepresentation();
    }
    
    public String getHTMLRepresentation(final Set<String> inclusiveNamespaces) throws XMLSignatureException {
        final XMLSignatureInputDebugger db = new XMLSignatureInputDebugger(this, inclusiveNamespaces);
        return db.getHTMLRepresentation();
    }
    
    public Node getExcludeNode() {
        return this.excludeNode;
    }
    
    public void setExcludeNode(final Node excludeNode) {
        this.excludeNode = excludeNode;
    }
    
    public Node getSubNode() {
        return this.subNode;
    }
    
    public boolean isExcludeComments() {
        return this.excludeComments;
    }
    
    public void setExcludeComments(final boolean excludeComments) {
        this.excludeComments = excludeComments;
    }
    
    public void updateOutputStream(final OutputStream diOs) throws CanonicalizationException, IOException {
        this.updateOutputStream(diOs, false);
    }
    
    public void updateOutputStream(final OutputStream diOs, final boolean c14n11) throws CanonicalizationException, IOException {
        if (diOs == this.outputStream) {
            return;
        }
        if (this.bytes != null) {
            diOs.write(this.bytes);
        }
        else if (this.inputOctetStreamProxy == null) {
            CanonicalizerBase c14nizer = null;
            if (c14n11) {
                c14nizer = new Canonicalizer11_OmitComments();
            }
            else {
                c14nizer = new Canonicalizer20010315OmitComments();
            }
            c14nizer.engineCanonicalize(this, diOs, this.secureValidation);
        }
        else {
            final byte[] buffer = new byte[4096];
            int bytesread = 0;
            try {
                while ((bytesread = this.inputOctetStreamProxy.read(buffer)) != -1) {
                    diOs.write(buffer, 0, bytesread);
                }
            }
            catch (final IOException ex) {
                this.inputOctetStreamProxy.close();
                throw ex;
            }
        }
    }
    
    public void setOutputStream(final OutputStream os) {
        this.outputStream = os;
    }
    
    private byte[] getBytesFromInputStream() throws IOException {
        if (this.bytes != null) {
            return this.bytes;
        }
        if (this.inputOctetStreamProxy == null) {
            return null;
        }
        try {
            this.bytes = JavaUtils.getBytesFromStream(this.inputOctetStreamProxy);
        }
        finally {
            this.inputOctetStreamProxy.close();
        }
        return this.bytes;
    }
    
    public void addNodeFilter(final NodeFilter filter) {
        if (this.isOctetStream()) {
            try {
                this.convertToNodes();
            }
            catch (final Exception e) {
                throw new XMLSecurityRuntimeException("signature.XMLSignatureInput.nodesetReference", e);
            }
        }
        this.nodeFilters.add(filter);
    }
    
    public List<NodeFilter> getNodeFilters() {
        return this.nodeFilters;
    }
    
    public void setNodeSet(final boolean b) {
        this.isNodeSet = b;
    }
    
    private void convertToNodes() throws XMLParserException, IOException {
        try {
            final Document doc = XMLUtils.read(this.getOctetStream(), this.secureValidation);
            this.subNode = doc;
        }
        finally {
            if (this.inputOctetStreamProxy != null) {
                this.inputOctetStreamProxy.close();
            }
            this.inputOctetStreamProxy = null;
            this.bytes = null;
        }
    }
    
    public boolean isSecureValidation() {
        return this.secureValidation;
    }
    
    public void setSecureValidation(final boolean secureValidation) {
        this.secureValidation = secureValidation;
    }
    
    public String getPreCalculatedDigest() {
        return this.preCalculatedDigest;
    }
}
