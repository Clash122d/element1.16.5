// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.slf4j.LoggerFactory;
import java.security.AccessController;
import org.apache.xml.security.parser.XMLParserImpl;
import java.math.BigInteger;
import org.apache.xml.security.parser.XMLParserException;
import java.io.InputStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import org.w3c.dom.NodeList;
import java.util.Base64;
import java.util.Iterator;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Text;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.c14n.CanonicalizationException;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import java.io.IOException;
import org.apache.xml.security.c14n.Canonicalizer;
import java.nio.charset.StandardCharsets;
import java.io.OutputStream;
import org.w3c.dom.NamedNodeMap;
import java.util.Set;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.apache.xml.security.parser.XMLParser;
import org.slf4j.Logger;

public final class XMLUtils
{
    private static boolean ignoreLineBreaks;
    private static final Logger LOG;
    private static XMLParser xmlParserImpl;
    private static volatile String dsPrefix;
    private static volatile String ds11Prefix;
    private static volatile String xencPrefix;
    private static volatile String xenc11Prefix;
    
    private XMLUtils() {
    }
    
    public static void setDsPrefix(final String prefix) {
        JavaUtils.checkRegisterPermission();
        XMLUtils.dsPrefix = prefix;
    }
    
    public static void setDs11Prefix(final String prefix) {
        JavaUtils.checkRegisterPermission();
        XMLUtils.ds11Prefix = prefix;
    }
    
    public static void setXencPrefix(final String prefix) {
        JavaUtils.checkRegisterPermission();
        XMLUtils.xencPrefix = prefix;
    }
    
    public static void setXenc11Prefix(final String prefix) {
        JavaUtils.checkRegisterPermission();
        XMLUtils.xenc11Prefix = prefix;
    }
    
    public static Element getNextElement(final Node el) {
        Node node;
        for (node = el; node != null && node.getNodeType() != 1; node = node.getNextSibling()) {}
        return (Element)node;
    }
    
    public static void getSet(final Node rootNode, final Set<Node> result, final Node exclude, final boolean com) {
        if (exclude != null && isDescendantOrSelf(exclude, rootNode)) {
            return;
        }
        getSetRec(rootNode, result, exclude, com);
    }
    
    private static void getSetRec(final Node rootNode, final Set<Node> result, final Node exclude, final boolean com) {
        if (rootNode == exclude) {
            return;
        }
        switch (rootNode.getNodeType()) {
            case 1: {
                result.add(rootNode);
                final Element el = (Element)rootNode;
                if (el.hasAttributes()) {
                    final NamedNodeMap nl = el.getAttributes();
                    for (int length = nl.getLength(), i = 0; i < length; ++i) {
                        result.add(nl.item(i));
                    }
                }
            }
            case 9: {
                for (Node r = rootNode.getFirstChild(); r != null; r = r.getNextSibling()) {
                    if (r.getNodeType() == 3) {
                        result.add(r);
                        while (r != null && r.getNodeType() == 3) {
                            r = r.getNextSibling();
                        }
                        if (r == null) {
                            return;
                        }
                    }
                    getSetRec(r, result, exclude, com);
                }
                break;
            }
            case 8: {
                if (com) {
                    result.add(rootNode);
                    break;
                }
                break;
            }
            case 10: {
                break;
            }
            default: {
                result.add(rootNode);
                break;
            }
        }
    }
    
    public static void outputDOM(final Node contextNode, final OutputStream os) {
        outputDOM(contextNode, os, false);
    }
    
    public static void outputDOM(final Node contextNode, final OutputStream os, final boolean addPreamble) {
        try {
            if (addPreamble) {
                os.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n".getBytes(StandardCharsets.UTF_8));
            }
            Canonicalizer.getInstance("http://santuario.apache.org/c14n/physical").canonicalizeSubtree(contextNode, os);
        }
        catch (final IOException | InvalidCanonicalizerException | CanonicalizationException ex) {
            XMLUtils.LOG.debug(ex.getMessage(), (Throwable)ex);
        }
    }
    
    public static void outputDOMc14nWithComments(final Node contextNode, final OutputStream os) {
        try {
            Canonicalizer.getInstance("http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments").canonicalizeSubtree(contextNode, os);
        }
        catch (final InvalidCanonicalizerException | CanonicalizationException ex) {
            XMLUtils.LOG.debug(ex.getMessage(), (Throwable)ex);
        }
    }
    
    public static String getFullTextChildrenFromNode(final Node node) {
        final StringBuilder sb = new StringBuilder();
        for (Node child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getNodeType() == 3) {
                sb.append(((Text)child).getData());
            }
        }
        return sb.toString();
    }
    
    public static Element createElementInSignatureSpace(final Document doc, final String elementName) {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }
        if (XMLUtils.dsPrefix == null || XMLUtils.dsPrefix.length() == 0) {
            return doc.createElementNS("http://www.w3.org/2000/09/xmldsig#", elementName);
        }
        return doc.createElementNS("http://www.w3.org/2000/09/xmldsig#", XMLUtils.dsPrefix + ":" + elementName);
    }
    
    public static Element createElementInSignature11Space(final Document doc, final String elementName) {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }
        if (XMLUtils.ds11Prefix == null || XMLUtils.ds11Prefix.length() == 0) {
            return doc.createElementNS("http://www.w3.org/2009/xmldsig11#", elementName);
        }
        return doc.createElementNS("http://www.w3.org/2009/xmldsig11#", XMLUtils.ds11Prefix + ":" + elementName);
    }
    
    public static Element createElementInEncryptionSpace(final Document doc, final String elementName) {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }
        if (XMLUtils.xencPrefix == null || XMLUtils.xencPrefix.length() == 0) {
            return doc.createElementNS("http://www.w3.org/2001/04/xmlenc#", elementName);
        }
        return doc.createElementNS("http://www.w3.org/2001/04/xmlenc#", XMLUtils.xencPrefix + ":" + elementName);
    }
    
    public static Element createElementInEncryption11Space(final Document doc, final String elementName) {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }
        if (XMLUtils.xenc11Prefix == null || XMLUtils.xenc11Prefix.length() == 0) {
            return doc.createElementNS("http://www.w3.org/2009/xmlenc11#", elementName);
        }
        return doc.createElementNS("http://www.w3.org/2009/xmlenc11#", XMLUtils.xenc11Prefix + ":" + elementName);
    }
    
    public static boolean elementIsInSignatureSpace(final Element element, final String localName) {
        return element != null && "http://www.w3.org/2000/09/xmldsig#".equals(element.getNamespaceURI()) && element.getLocalName().equals(localName);
    }
    
    public static boolean elementIsInSignature11Space(final Element element, final String localName) {
        return element != null && "http://www.w3.org/2009/xmldsig11#".equals(element.getNamespaceURI()) && element.getLocalName().equals(localName);
    }
    
    public static boolean elementIsInEncryptionSpace(final Element element, final String localName) {
        return element != null && "http://www.w3.org/2001/04/xmlenc#".equals(element.getNamespaceURI()) && element.getLocalName().equals(localName);
    }
    
    public static boolean elementIsInEncryption11Space(final Element element, final String localName) {
        return element != null && "http://www.w3.org/2009/xmlenc11#".equals(element.getNamespaceURI()) && element.getLocalName().equals(localName);
    }
    
    public static Document getOwnerDocument(final Node node) {
        if (node.getNodeType() == 9) {
            return (Document)node;
        }
        try {
            return node.getOwnerDocument();
        }
        catch (final NullPointerException npe) {
            throw new NullPointerException(I18n.translate("endorsed.jdk1.4.0") + " Original message was \"" + npe.getMessage() + "\"");
        }
    }
    
    public static Document getOwnerDocument(final Set<Node> xpathNodeSet) {
        NullPointerException npe = null;
        for (final Node node : xpathNodeSet) {
            final int nodeType = node.getNodeType();
            if (nodeType == 9) {
                return (Document)node;
            }
            try {
                if (nodeType == 2) {
                    return ((Attr)node).getOwnerElement().getOwnerDocument();
                }
                return node.getOwnerDocument();
            }
            catch (final NullPointerException e) {
                npe = e;
                continue;
            }
            break;
        }
        throw new NullPointerException(I18n.translate("endorsed.jdk1.4.0") + " Original message was \"" + ((npe == null) ? "" : npe.getMessage()) + "\"");
    }
    
    public static void addReturnToElement(final Element e) {
        if (!XMLUtils.ignoreLineBreaks) {
            final Document doc = e.getOwnerDocument();
            e.appendChild(doc.createTextNode("\n"));
        }
    }
    
    public static void addReturnToElement(final Document doc, final HelperNodeList nl) {
        if (!XMLUtils.ignoreLineBreaks) {
            nl.appendChild(doc.createTextNode("\n"));
        }
    }
    
    public static void addReturnBeforeChild(final Element e, final Node child) {
        if (!XMLUtils.ignoreLineBreaks) {
            final Document doc = e.getOwnerDocument();
            e.insertBefore(doc.createTextNode("\n"), child);
        }
    }
    
    public static String encodeToString(final byte[] bytes) {
        if (XMLUtils.ignoreLineBreaks) {
            return Base64.getEncoder().encodeToString(bytes);
        }
        return Base64.getMimeEncoder().encodeToString(bytes);
    }
    
    public static byte[] decode(final String encodedString) {
        return Base64.getMimeDecoder().decode(encodedString);
    }
    
    public static byte[] decode(final byte[] encodedBytes) {
        return Base64.getMimeDecoder().decode(encodedBytes);
    }
    
    public static boolean isIgnoreLineBreaks() {
        return XMLUtils.ignoreLineBreaks;
    }
    
    public static Set<Node> convertNodelistToSet(final NodeList xpathNodeSet) {
        if (xpathNodeSet == null) {
            return new HashSet<Node>();
        }
        final int length = xpathNodeSet.getLength();
        final Set<Node> set = new HashSet<Node>(length);
        for (int i = 0; i < length; ++i) {
            set.add(xpathNodeSet.item(i));
        }
        return set;
    }
    
    public static void circumventBug2650(final Document doc) {
        final Element documentElement = doc.getDocumentElement();
        final Attr xmlnsAttr = documentElement.getAttributeNodeNS("http://www.w3.org/2000/xmlns/", "xmlns");
        if (xmlnsAttr == null) {
            documentElement.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", "");
        }
        circumventBug2650internal(doc);
    }
    
    private static void circumventBug2650internal(Node node) {
        Node parent = null;
        Node sibling = null;
        final String namespaceNs = "http://www.w3.org/2000/xmlns/";
        while (true) {
            switch (node.getNodeType()) {
                case 1: {
                    final Element element = (Element)node;
                    if (!element.hasChildNodes()) {
                        break;
                    }
                    if (element.hasAttributes()) {
                        final NamedNodeMap attributes = element.getAttributes();
                        final int attributesLength = attributes.getLength();
                        for (Node child = element.getFirstChild(); child != null; child = child.getNextSibling()) {
                            if (child.getNodeType() == 1) {
                                final Element childElement = (Element)child;
                                for (int i = 0; i < attributesLength; ++i) {
                                    final Attr currentAttr = (Attr)attributes.item(i);
                                    if ("http://www.w3.org/2000/xmlns/".equals(currentAttr.getNamespaceURI())) {
                                        if (!childElement.hasAttributeNS("http://www.w3.org/2000/xmlns/", currentAttr.getLocalName())) {
                                            childElement.setAttributeNS("http://www.w3.org/2000/xmlns/", currentAttr.getName(), currentAttr.getNodeValue());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                case 5:
                case 9: {
                    parent = node;
                    sibling = node.getFirstChild();
                    break;
                }
            }
            while (sibling == null && parent != null) {
                sibling = parent.getNextSibling();
                parent = parent.getParentNode();
            }
            if (sibling == null) {
                break;
            }
            node = sibling;
            sibling = node.getNextSibling();
        }
    }
    
    public static Element selectDsNode(Node sibling, final String nodeName, int number) {
        while (sibling != null) {
            if ("http://www.w3.org/2000/09/xmldsig#".equals(sibling.getNamespaceURI()) && sibling.getLocalName().equals(nodeName)) {
                if (number == 0) {
                    return (Element)sibling;
                }
                --number;
            }
            sibling = sibling.getNextSibling();
        }
        return null;
    }
    
    public static Element selectDs11Node(Node sibling, final String nodeName, int number) {
        while (sibling != null) {
            if ("http://www.w3.org/2009/xmldsig11#".equals(sibling.getNamespaceURI()) && sibling.getLocalName().equals(nodeName)) {
                if (number == 0) {
                    return (Element)sibling;
                }
                --number;
            }
            sibling = sibling.getNextSibling();
        }
        return null;
    }
    
    public static Element selectXencNode(Node sibling, final String nodeName, int number) {
        while (sibling != null) {
            if ("http://www.w3.org/2001/04/xmlenc#".equals(sibling.getNamespaceURI()) && sibling.getLocalName().equals(nodeName)) {
                if (number == 0) {
                    return (Element)sibling;
                }
                --number;
            }
            sibling = sibling.getNextSibling();
        }
        return null;
    }
    
    public static Element selectNode(Node sibling, final String uri, final String nodeName, int number) {
        while (sibling != null) {
            if (sibling.getNamespaceURI() != null && sibling.getNamespaceURI().equals(uri) && sibling.getLocalName().equals(nodeName)) {
                if (number == 0) {
                    return (Element)sibling;
                }
                --number;
            }
            sibling = sibling.getNextSibling();
        }
        return null;
    }
    
    public static Element[] selectDsNodes(final Node sibling, final String nodeName) {
        return selectNodes(sibling, "http://www.w3.org/2000/09/xmldsig#", nodeName);
    }
    
    public static Element[] selectDs11Nodes(final Node sibling, final String nodeName) {
        return selectNodes(sibling, "http://www.w3.org/2009/xmldsig11#", nodeName);
    }
    
    public static Element[] selectNodes(Node sibling, final String uri, final String nodeName) {
        final List<Element> list = new ArrayList<Element>();
        while (sibling != null) {
            if (sibling.getNamespaceURI() != null && sibling.getNamespaceURI().equals(uri) && sibling.getLocalName().equals(nodeName)) {
                list.add((Element)sibling);
            }
            sibling = sibling.getNextSibling();
        }
        return list.toArray(new Element[list.size()]);
    }
    
    public static Set<Node> excludeNodeFromSet(final Node signatureElement, final Set<Node> inputSet) {
        return inputSet.stream().filter(inputNode -> !isDescendantOrSelf(signatureElement, inputNode)).collect((Collector<? super Object, ?, Set<Node>>)Collectors.toSet());
    }
    
    public static String getStrFromNode(final Node xpathnode) {
        if (xpathnode.getNodeType() == 3) {
            final StringBuilder sb = new StringBuilder();
            for (Node currentSibling = xpathnode.getParentNode().getFirstChild(); currentSibling != null; currentSibling = currentSibling.getNextSibling()) {
                if (currentSibling.getNodeType() == 3) {
                    sb.append(((Text)currentSibling).getData());
                }
            }
            return sb.toString();
        }
        if (xpathnode.getNodeType() == 2) {
            return xpathnode.getNodeValue();
        }
        if (xpathnode.getNodeType() == 7) {
            return xpathnode.getNodeValue();
        }
        return null;
    }
    
    public static boolean isDescendantOrSelf(final Node ctx, final Node descendantOrSelf) {
        if (ctx == descendantOrSelf) {
            return true;
        }
        Node parent = descendantOrSelf;
        while (parent != null) {
            if (parent == ctx) {
                return true;
            }
            if (parent.getNodeType() == 2) {
                parent = ((Attr)parent).getOwnerElement();
            }
            else {
                parent = parent.getParentNode();
            }
        }
        return false;
    }
    
    public static boolean ignoreLineBreaks() {
        return XMLUtils.ignoreLineBreaks;
    }
    
    public static boolean protectAgainstWrappingAttack(Node startNode, final String value) {
        String id = value.trim();
        if (!id.isEmpty() && id.charAt(0) == '#') {
            id = id.substring(1);
        }
        Node startParent = null;
        Node processedNode = null;
        Element foundElement = null;
        if (startNode != null) {
            startParent = startNode.getParentNode();
        }
        while (startNode != null) {
            if (startNode.getNodeType() == 1) {
                final Element se = (Element)startNode;
                final NamedNodeMap attributes = se.getAttributes();
                if (attributes != null) {
                    for (int length = attributes.getLength(), i = 0; i < length; ++i) {
                        final Attr attr = (Attr)attributes.item(i);
                        if (attr.isId() && id.equals(attr.getValue())) {
                            if (foundElement != null) {
                                XMLUtils.LOG.debug("Multiple elements with the same 'Id' attribute value!");
                                return false;
                            }
                            foundElement = attr.getOwnerElement();
                        }
                    }
                }
            }
            processedNode = startNode;
            startNode = startNode.getFirstChild();
            if (startNode == null) {
                startNode = processedNode.getNextSibling();
            }
            while (startNode == null) {
                processedNode = processedNode.getParentNode();
                if (processedNode == startParent) {
                    return true;
                }
                startNode = processedNode.getNextSibling();
            }
        }
        return true;
    }
    
    public static boolean protectAgainstWrappingAttack(Node startNode, final Element knownElement, final String value) {
        String id = value.trim();
        if (!id.isEmpty() && id.charAt(0) == '#') {
            id = id.substring(1);
        }
        Node startParent = null;
        Node processedNode = null;
        if (startNode != null) {
            startParent = startNode.getParentNode();
        }
        while (startNode != null) {
            if (startNode.getNodeType() == 1) {
                final Element se = (Element)startNode;
                final NamedNodeMap attributes = se.getAttributes();
                if (attributes != null) {
                    for (int length = attributes.getLength(), i = 0; i < length; ++i) {
                        final Attr attr = (Attr)attributes.item(i);
                        if (attr.isId() && id.equals(attr.getValue()) && se != knownElement) {
                            XMLUtils.LOG.debug("Multiple elements with the same 'Id' attribute value!");
                            return false;
                        }
                    }
                }
            }
            processedNode = startNode;
            startNode = startNode.getFirstChild();
            if (startNode == null) {
                startNode = processedNode.getNextSibling();
            }
            while (startNode == null) {
                processedNode = processedNode.getParentNode();
                if (processedNode == startParent) {
                    return true;
                }
                startNode = processedNode.getNextSibling();
            }
        }
        return true;
    }
    
    public static Document read(final InputStream inputStream, final boolean disallowDocTypeDeclarations) throws XMLParserException {
        return XMLUtils.xmlParserImpl.parse(inputStream, disallowDocTypeDeclarations);
    }
    
    public static byte[] getBytes(final BigInteger big, int bitlen) {
        bitlen = bitlen + 7 >> 3 << 3;
        if (bitlen < big.bitLength()) {
            throw new IllegalArgumentException(I18n.translate("utils.Base64.IllegalBitlength"));
        }
        final byte[] bigBytes = big.toByteArray();
        if (big.bitLength() % 8 != 0 && big.bitLength() / 8 + 1 == bitlen / 8) {
            return bigBytes;
        }
        int startSrc = 0;
        int bigLen = bigBytes.length;
        if (big.bitLength() % 8 == 0) {
            startSrc = 1;
            --bigLen;
        }
        final int startDst = bitlen / 8 - bigLen;
        final byte[] resizedBytes = new byte[bitlen / 8];
        System.arraycopy(bigBytes, startSrc, resizedBytes, startDst, bigLen);
        return resizedBytes;
    }
    
    static {
        XMLUtils.ignoreLineBreaks = AccessController.doPrivileged(() -> Boolean.getBoolean("org.apache.xml.security.ignoreLineBreaks"));
        LOG = LoggerFactory.getLogger((Class)XMLUtils.class);
        XMLUtils.xmlParserImpl = AccessController.doPrivileged(() -> {
            final String xmlParserClass = System.getProperty("org.apache.xml.security.XMLParser");
            if (xmlParserClass != null) {
                try {
                    return (XMLParser)ClassLoaderUtils.loadClass(xmlParserClass, XMLUtils.class).newInstance();
                }
                catch (final ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                    XMLUtils.LOG.error("Error instantiating XMLParser. Falling back to XMLParserImpl");
                }
            }
            return new XMLParserImpl();
        });
        XMLUtils.dsPrefix = "ds";
        XMLUtils.ds11Prefix = "dsig11";
        XMLUtils.xencPrefix = "xenc";
        XMLUtils.xenc11Prefix = "xenc11";
    }
}
