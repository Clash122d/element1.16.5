// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import org.w3c.dom.Document;
import org.w3c.dom.DOMException;
import java.util.ListIterator;
import java.util.ArrayList;
import org.w3c.dom.NamedNodeMap;
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Comment;
import java.util.HashMap;
import java.io.UnsupportedEncodingException;
import org.w3c.dom.Element;
import java.io.IOException;
import org.apache.xml.security.parser.XMLParserException;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.OutputStream;
import org.w3c.dom.Attr;
import org.w3c.dom.Node;
import java.util.Set;
import org.apache.xml.security.signature.NodeFilter;
import java.util.List;
import org.apache.xml.security.c14n.helper.AttrCompare;
import org.apache.xml.security.c14n.CanonicalizerSpi;

public abstract class CanonicalizerBase extends CanonicalizerSpi
{
    public static final String XML = "xml";
    public static final String XMLNS = "xmlns";
    public static final String XMLNS_URI = "http://www.w3.org/2000/xmlns/";
    public static final String XML_LANG_URI = "http://www.w3.org/XML/1998/namespace";
    protected static final AttrCompare COMPARE;
    protected static final int NODE_BEFORE_DOCUMENT_ELEMENT = -1;
    protected static final int NODE_NOT_BEFORE_OR_AFTER_DOCUMENT_ELEMENT = 0;
    protected static final int NODE_AFTER_DOCUMENT_ELEMENT = 1;
    private static final byte[] END_PI;
    private static final byte[] BEGIN_PI;
    private static final byte[] END_COMM;
    private static final byte[] BEGIN_COMM;
    private static final byte[] XA;
    private static final byte[] X9;
    private static final byte[] QUOT;
    private static final byte[] XD;
    private static final byte[] GT;
    private static final byte[] LT;
    private static final byte[] END_TAG;
    private static final byte[] AMP;
    private static final byte[] EQUALS_STR;
    private boolean includeComments;
    private List<NodeFilter> nodeFilter;
    private Set<Node> xpathNodeSet;
    private Attr nullNode;
    
    protected CanonicalizerBase(final boolean includeComments) {
        this.includeComments = includeComments;
    }
    
    @Override
    public void engineCanonicalizeSubTree(final Node rootNode, final OutputStream writer) throws CanonicalizationException {
        this.engineCanonicalizeSubTree(rootNode, (Node)null, writer);
    }
    
    @Override
    public void engineCanonicalizeXPathNodeSet(final Set<Node> xpathNodeSet, final OutputStream writer) throws CanonicalizationException {
        this.xpathNodeSet = xpathNodeSet;
        this.engineCanonicalizeXPathNodeSetInternal(XMLUtils.getOwnerDocument(this.xpathNodeSet), writer);
    }
    
    public void engineCanonicalize(final XMLSignatureInput input, final OutputStream writer, final boolean secureValidation) throws CanonicalizationException {
        try {
            if (input.isExcludeComments()) {
                this.includeComments = false;
            }
            if (input.isOctetStream()) {
                this.engineCanonicalize(input.getBytes(), writer, secureValidation);
            }
            else if (input.isElement()) {
                this.engineCanonicalizeSubTree(input.getSubNode(), input.getExcludeNode(), writer);
            }
            else if (input.isNodeSet()) {
                this.nodeFilter = input.getNodeFilters();
                this.circumventBugIfNeeded(input);
                if (input.getSubNode() != null) {
                    this.engineCanonicalizeXPathNodeSetInternal(input.getSubNode(), writer);
                }
                else {
                    this.engineCanonicalizeXPathNodeSet(input.getNodeSet(), writer);
                }
            }
        }
        catch (final XMLParserException | IOException ex) {
            throw new CanonicalizationException(ex);
        }
    }
    
    protected void engineCanonicalizeSubTree(final Node rootNode, final Node excludeNode, final OutputStream writer) throws CanonicalizationException {
        try {
            final NameSpaceSymbTable ns = new NameSpaceSymbTable();
            int nodeLevel = -1;
            if (rootNode != null && 1 == rootNode.getNodeType()) {
                this.getParentNameSpaces((Element)rootNode, ns);
                nodeLevel = 0;
            }
            this.canonicalizeSubTree(rootNode, ns, rootNode, nodeLevel, excludeNode, writer);
            writer.flush();
        }
        catch (final UnsupportedEncodingException ex) {
            throw new CanonicalizationException(ex);
        }
        catch (final IOException ex2) {
            throw new CanonicalizationException(ex2);
        }
    }
    
    private void canonicalizeSubTree(Node currentNode, final NameSpaceSymbTable ns, final Node endnode, int documentLevel, final Node excludeNode, final OutputStream writer) throws CanonicalizationException, IOException {
        if (currentNode == null || this.isVisibleInt(currentNode) == -1) {
            return;
        }
        Node sibling = null;
        Node parentNode = null;
        final Map<String, byte[]> cache = new HashMap<String, byte[]>();
        while (true) {
            switch (currentNode.getNodeType()) {
                case 2:
                case 6:
                case 12: {
                    throw new CanonicalizationException("empty", new Object[] { "illegal node type during traversal" });
                }
                case 9:
                case 11: {
                    ns.outputNodePush();
                    sibling = currentNode.getFirstChild();
                    break;
                }
                case 8: {
                    if (this.includeComments) {
                        this.outputCommentToWriter((Comment)currentNode, writer, documentLevel);
                        break;
                    }
                    break;
                }
                case 7: {
                    this.outputPItoWriter((ProcessingInstruction)currentNode, writer, documentLevel);
                    break;
                }
                case 3:
                case 4: {
                    outputTextToWriter(currentNode.getNodeValue(), writer);
                    break;
                }
                case 1: {
                    documentLevel = 0;
                    if (currentNode == excludeNode) {
                        break;
                    }
                    final Element currentElement = (Element)currentNode;
                    ns.outputNodePush();
                    writer.write(60);
                    final String name = currentElement.getTagName();
                    UtfHelpper.writeByte(name, writer, cache);
                    this.outputAttributesSubtree(currentElement, ns, cache, writer);
                    writer.write(62);
                    sibling = currentNode.getFirstChild();
                    if (sibling != null) {
                        parentNode = currentElement;
                        break;
                    }
                    writer.write(CanonicalizerBase.END_TAG.clone());
                    UtfHelpper.writeStringToUtf8(name, writer);
                    writer.write(62);
                    ns.outputNodePop();
                    if (parentNode != null) {
                        sibling = currentNode.getNextSibling();
                        break;
                    }
                    break;
                }
            }
            while (sibling == null && parentNode != null) {
                writer.write(CanonicalizerBase.END_TAG.clone());
                UtfHelpper.writeByte(((Element)parentNode).getTagName(), writer, cache);
                writer.write(62);
                ns.outputNodePop();
                if (parentNode == endnode) {
                    return;
                }
                sibling = parentNode.getNextSibling();
                parentNode = parentNode.getParentNode();
                if (parentNode != null && 1 == parentNode.getNodeType()) {
                    continue;
                }
                documentLevel = 1;
                parentNode = null;
            }
            if (sibling == null) {
                return;
            }
            currentNode = sibling;
            sibling = currentNode.getNextSibling();
        }
    }
    
    private void engineCanonicalizeXPathNodeSetInternal(final Node doc, final OutputStream writer) throws CanonicalizationException {
        try {
            this.canonicalizeXPathNodeSet(doc, doc, writer);
            writer.flush();
        }
        catch (final IOException ex) {
            throw new CanonicalizationException(ex);
        }
    }
    
    private void canonicalizeXPathNodeSet(Node currentNode, final Node endnode, final OutputStream writer) throws CanonicalizationException, IOException {
        if (this.isVisibleInt(currentNode) == -1) {
            return;
        }
        boolean currentNodeIsVisible = false;
        final NameSpaceSymbTable ns = new NameSpaceSymbTable();
        if (currentNode != null && 1 == currentNode.getNodeType()) {
            this.getParentNameSpaces((Element)currentNode, ns);
        }
        if (currentNode == null) {
            return;
        }
        Node sibling = null;
        Node parentNode = null;
        int documentLevel = -1;
        final Map<String, byte[]> cache = new HashMap<String, byte[]>();
        while (true) {
            switch (currentNode.getNodeType()) {
                case 2:
                case 6:
                case 12: {
                    throw new CanonicalizationException("empty", new Object[] { "illegal node type during traversal" });
                }
                case 9:
                case 11: {
                    ns.outputNodePush();
                    sibling = currentNode.getFirstChild();
                    break;
                }
                case 8: {
                    if (this.includeComments && this.isVisibleDO(currentNode, ns.getLevel()) == 1) {
                        this.outputCommentToWriter((Comment)currentNode, writer, documentLevel);
                        break;
                    }
                    break;
                }
                case 7: {
                    if (this.isVisible(currentNode)) {
                        this.outputPItoWriter((ProcessingInstruction)currentNode, writer, documentLevel);
                        break;
                    }
                    break;
                }
                case 3:
                case 4: {
                    if (this.isVisible(currentNode)) {
                        outputTextToWriter(currentNode.getNodeValue(), writer);
                        for (Node nextSibling = currentNode.getNextSibling(); nextSibling != null && (nextSibling.getNodeType() == 3 || nextSibling.getNodeType() == 4); nextSibling = nextSibling.getNextSibling()) {
                            outputTextToWriter(nextSibling.getNodeValue(), writer);
                            currentNode = nextSibling;
                            sibling = currentNode.getNextSibling();
                        }
                        break;
                    }
                    break;
                }
                case 1: {
                    documentLevel = 0;
                    final Element currentElement = (Element)currentNode;
                    String name = null;
                    final int i = this.isVisibleDO(currentNode, ns.getLevel());
                    if (i == -1) {
                        sibling = currentNode.getNextSibling();
                        break;
                    }
                    currentNodeIsVisible = (i == 1);
                    if (currentNodeIsVisible) {
                        ns.outputNodePush();
                        writer.write(60);
                        name = currentElement.getTagName();
                        UtfHelpper.writeByte(name, writer, cache);
                    }
                    else {
                        ns.push();
                    }
                    this.outputAttributes(currentElement, ns, cache, writer);
                    if (currentNodeIsVisible) {
                        writer.write(62);
                    }
                    sibling = currentNode.getFirstChild();
                    if (sibling != null) {
                        parentNode = currentElement;
                        break;
                    }
                    if (currentNodeIsVisible) {
                        writer.write(CanonicalizerBase.END_TAG.clone());
                        UtfHelpper.writeByte(name, writer, cache);
                        writer.write(62);
                        ns.outputNodePop();
                    }
                    else {
                        ns.pop();
                    }
                    if (parentNode != null) {
                        sibling = currentNode.getNextSibling();
                        break;
                    }
                    break;
                }
            }
            while (sibling == null && parentNode != null) {
                if (this.isVisible(parentNode)) {
                    writer.write(CanonicalizerBase.END_TAG.clone());
                    UtfHelpper.writeByte(((Element)parentNode).getTagName(), writer, cache);
                    writer.write(62);
                    ns.outputNodePop();
                }
                else {
                    ns.pop();
                }
                if (parentNode == endnode) {
                    return;
                }
                sibling = parentNode.getNextSibling();
                parentNode = parentNode.getParentNode();
                if (parentNode != null && 1 == parentNode.getNodeType()) {
                    continue;
                }
                parentNode = null;
                documentLevel = 1;
            }
            if (sibling == null) {
                return;
            }
            currentNode = sibling;
            sibling = currentNode.getNextSibling();
        }
    }
    
    protected int isVisibleDO(final Node currentNode, final int level) {
        if (this.nodeFilter != null) {
            final Iterator<NodeFilter> it = this.nodeFilter.iterator();
            while (it.hasNext()) {
                final int i = it.next().isNodeIncludeDO(currentNode, level);
                if (i != 1) {
                    return i;
                }
            }
        }
        if (this.xpathNodeSet != null && !this.xpathNodeSet.contains(currentNode)) {
            return 0;
        }
        return 1;
    }
    
    protected int isVisibleInt(final Node currentNode) {
        if (this.nodeFilter != null) {
            final Iterator<NodeFilter> it = this.nodeFilter.iterator();
            while (it.hasNext()) {
                final int i = it.next().isNodeInclude(currentNode);
                if (i != 1) {
                    return i;
                }
            }
        }
        if (this.xpathNodeSet != null && !this.xpathNodeSet.contains(currentNode)) {
            return 0;
        }
        return 1;
    }
    
    protected boolean isVisible(final Node currentNode) {
        if (this.nodeFilter != null) {
            final Iterator<NodeFilter> it = this.nodeFilter.iterator();
            while (it.hasNext()) {
                if (it.next().isNodeInclude(currentNode) != 1) {
                    return false;
                }
            }
        }
        return this.xpathNodeSet == null || this.xpathNodeSet.contains(currentNode);
    }
    
    protected void handleParent(final Element e, final NameSpaceSymbTable ns) {
        if (!e.hasAttributes() && e.getNamespaceURI() == null) {
            return;
        }
        final NamedNodeMap attrs = e.getAttributes();
        for (int attrsLength = attrs.getLength(), i = 0; i < attrsLength; ++i) {
            final Attr attribute = (Attr)attrs.item(i);
            final String NName = attribute.getLocalName();
            final String NValue = attribute.getNodeValue();
            if ("http://www.w3.org/2000/xmlns/".equals(attribute.getNamespaceURI()) && (!"xml".equals(NName) || !"http://www.w3.org/XML/1998/namespace".equals(NValue))) {
                ns.addMapping(NName, NValue, attribute);
            }
        }
        if (e.getNamespaceURI() != null) {
            String NName2 = e.getPrefix();
            final String NValue2 = e.getNamespaceURI();
            String Name;
            if (NName2 == null || NName2.isEmpty()) {
                NName2 = "xmlns";
                Name = "xmlns";
            }
            else {
                Name = "xmlns:" + NName2;
            }
            final Attr n = e.getOwnerDocument().createAttributeNS("http://www.w3.org/2000/xmlns/", Name);
            n.setValue(NValue2);
            ns.addMapping(NName2, NValue2, n);
        }
    }
    
    private void getParentNameSpaces(final Element el, final NameSpaceSymbTable ns) {
        final Node n1 = el.getParentNode();
        if (n1 == null || 1 != n1.getNodeType()) {
            return;
        }
        final List<Element> parents = new ArrayList<Element>();
        for (Node parent = n1; parent != null && 1 == parent.getNodeType(); parent = parent.getParentNode()) {
            parents.add((Element)parent);
        }
        final ListIterator<Element> it = parents.listIterator(parents.size());
        while (it.hasPrevious()) {
            final Element ele = it.previous();
            this.handleParent(ele, ns);
        }
        parents.clear();
        final Attr nsprefix = ns.getMappingWithoutRendered("xmlns");
        if (nsprefix != null && "".equals(nsprefix.getValue())) {
            ns.addMappingAndRender("xmlns", "", this.getNullNode(nsprefix.getOwnerDocument()));
        }
    }
    
    abstract void outputAttributes(final Element p0, final NameSpaceSymbTable p1, final Map<String, byte[]> p2, final OutputStream p3) throws CanonicalizationException, DOMException, IOException;
    
    abstract void outputAttributesSubtree(final Element p0, final NameSpaceSymbTable p1, final Map<String, byte[]> p2, final OutputStream p3) throws CanonicalizationException, DOMException, IOException;
    
    abstract void circumventBugIfNeeded(final XMLSignatureInput p0) throws XMLParserException, IOException;
    
    protected static final void outputAttrToWriter(final String name, final String value, final OutputStream writer, final Map<String, byte[]> cache) throws IOException {
        writer.write(32);
        UtfHelpper.writeByte(name, writer, cache);
        writer.write(CanonicalizerBase.EQUALS_STR.clone());
        final int length = value.length();
        int i = 0;
        while (i < length) {
            final int c = value.codePointAt(i);
            i += Character.charCount(c);
            byte[] toWrite = null;
            switch (c) {
                case 38: {
                    toWrite = CanonicalizerBase.AMP.clone();
                    break;
                }
                case 60: {
                    toWrite = CanonicalizerBase.LT.clone();
                    break;
                }
                case 34: {
                    toWrite = CanonicalizerBase.QUOT.clone();
                    break;
                }
                case 9: {
                    toWrite = CanonicalizerBase.X9.clone();
                    break;
                }
                case 10: {
                    toWrite = CanonicalizerBase.XA.clone();
                    break;
                }
                case 13: {
                    toWrite = CanonicalizerBase.XD.clone();
                    break;
                }
                default: {
                    if (c < 128) {
                        writer.write(c);
                        continue;
                    }
                    UtfHelpper.writeCodePointToUtf8(c, writer);
                    continue;
                }
            }
            writer.write(toWrite);
        }
        writer.write(34);
    }
    
    protected void outputPItoWriter(final ProcessingInstruction currentPI, final OutputStream writer, final int position) throws IOException {
        if (position == 1) {
            writer.write(10);
        }
        writer.write(CanonicalizerBase.BEGIN_PI.clone());
        final String target = currentPI.getTarget();
        int length = target.length();
        int i = 0;
        while (i < length) {
            final int c = target.codePointAt(i);
            i += Character.charCount(c);
            if (c == 13) {
                writer.write(CanonicalizerBase.XD.clone());
            }
            else if (c < 128) {
                writer.write(c);
            }
            else {
                UtfHelpper.writeCodePointToUtf8(c, writer);
            }
        }
        final String data = currentPI.getData();
        length = data.length();
        if (length > 0) {
            writer.write(32);
            int j = 0;
            while (j < length) {
                final int c2 = data.codePointAt(j);
                j += Character.charCount(c2);
                if (c2 == 13) {
                    writer.write(CanonicalizerBase.XD.clone());
                }
                else {
                    UtfHelpper.writeCodePointToUtf8(c2, writer);
                }
            }
        }
        writer.write(CanonicalizerBase.END_PI.clone());
        if (position == -1) {
            writer.write(10);
        }
    }
    
    protected void outputCommentToWriter(final Comment currentComment, final OutputStream writer, final int position) throws IOException {
        if (position == 1) {
            writer.write(10);
        }
        writer.write(CanonicalizerBase.BEGIN_COMM.clone());
        final String data = currentComment.getData();
        final int length = data.length();
        int i = 0;
        while (i < length) {
            final int c = data.codePointAt(i);
            i += Character.charCount(c);
            if (c == 13) {
                writer.write(CanonicalizerBase.XD.clone());
            }
            else if (c < 128) {
                writer.write(c);
            }
            else {
                UtfHelpper.writeCodePointToUtf8(c, writer);
            }
        }
        writer.write(CanonicalizerBase.END_COMM.clone());
        if (position == -1) {
            writer.write(10);
        }
    }
    
    private static final void outputTextToWriter(final String text, final OutputStream writer) throws IOException {
        final int length = text.length();
        int i = 0;
        while (i < length) {
            final int c = text.codePointAt(i);
            i += Character.charCount(c);
            byte[] toWrite = null;
            switch (c) {
                case 38: {
                    toWrite = CanonicalizerBase.AMP.clone();
                    break;
                }
                case 60: {
                    toWrite = CanonicalizerBase.LT.clone();
                    break;
                }
                case 62: {
                    toWrite = CanonicalizerBase.GT.clone();
                    break;
                }
                case 13: {
                    toWrite = CanonicalizerBase.XD.clone();
                    break;
                }
                default: {
                    if (c < 128) {
                        writer.write(c);
                        continue;
                    }
                    UtfHelpper.writeCodePointToUtf8(c, writer);
                    continue;
                }
            }
            writer.write(toWrite);
        }
    }
    
    protected Attr getNullNode(final Document ownerDocument) {
        if (this.nullNode == null) {
            try {
                (this.nullNode = ownerDocument.createAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns")).setValue("");
            }
            catch (final Exception e) {
                throw new RuntimeException("Unable to create nullNode: " + e);
            }
        }
        return this.nullNode;
    }
    
    static {
        COMPARE = new AttrCompare();
        END_PI = new byte[] { 63, 62 };
        BEGIN_PI = new byte[] { 60, 63 };
        END_COMM = new byte[] { 45, 45, 62 };
        BEGIN_COMM = new byte[] { 60, 33, 45, 45 };
        XA = new byte[] { 38, 35, 120, 65, 59 };
        X9 = new byte[] { 38, 35, 120, 57, 59 };
        QUOT = new byte[] { 38, 113, 117, 111, 116, 59 };
        XD = new byte[] { 38, 35, 120, 68, 59 };
        GT = new byte[] { 38, 103, 116, 59 };
        LT = new byte[] { 38, 108, 116, 59 };
        END_TAG = new byte[] { 60, 47 };
        AMP = new byte[] { 38, 97, 109, 112, 59 };
        EQUALS_STR = new byte[] { 61, 34 };
    }
}
