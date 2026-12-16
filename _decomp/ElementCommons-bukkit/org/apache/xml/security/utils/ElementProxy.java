// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Attr;
import java.math.BigInteger;
import org.w3c.dom.Text;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.slf4j.Logger;

public abstract class ElementProxy
{
    protected static final Logger LOG;
    private Element wrappedElement;
    protected String baseURI;
    private Document wrappedDoc;
    private static Map<String, String> prefixMappings;
    
    public ElementProxy() {
    }
    
    public ElementProxy(final Document doc) {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }
        this.wrappedDoc = doc;
        this.wrappedElement = this.createElementForFamilyLocal(this.getBaseNamespace(), this.getBaseLocalName());
    }
    
    public ElementProxy(final Element element, final String baseURI) throws XMLSecurityException {
        if (element == null) {
            throw new XMLSecurityException("ElementProxy.nullElement");
        }
        ElementProxy.LOG.debug("setElement(\"{}\", \"{}\")", (Object)element.getTagName(), (Object)baseURI);
        this.setElement(element);
        this.baseURI = baseURI;
        this.guaranteeThatElementInCorrectSpace();
    }
    
    public abstract String getBaseNamespace();
    
    public abstract String getBaseLocalName();
    
    protected Element createElementForFamilyLocal(final String namespace, final String localName) {
        final Document doc = this.getDocument();
        Element result = null;
        if (namespace == null) {
            result = doc.createElementNS(null, localName);
        }
        else {
            final String baseName = this.getBaseNamespace();
            final String prefix = getDefaultPrefix(baseName);
            if (prefix == null || prefix.length() == 0) {
                result = doc.createElementNS(namespace, localName);
                result.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", namespace);
            }
            else {
                result = doc.createElementNS(namespace, prefix + ":" + localName);
                result.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + prefix, namespace);
            }
        }
        return result;
    }
    
    public static Element createElementForFamily(final Document doc, final String namespace, final String localName) {
        Element result = null;
        final String prefix = getDefaultPrefix(namespace);
        if (namespace == null) {
            result = doc.createElementNS(null, localName);
        }
        else if (prefix == null || prefix.length() == 0) {
            result = doc.createElementNS(namespace, localName);
            result.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", namespace);
        }
        else {
            result = doc.createElementNS(namespace, prefix + ":" + localName);
            result.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + prefix, namespace);
        }
        return result;
    }
    
    public void setElement(final Element element, final String baseURI) throws XMLSecurityException {
        if (element == null) {
            throw new XMLSecurityException("ElementProxy.nullElement");
        }
        ElementProxy.LOG.debug("setElement({}, \"{}\")", (Object)element.getTagName(), (Object)baseURI);
        this.setElement(element);
        this.baseURI = baseURI;
    }
    
    public final Element getElement() {
        return this.wrappedElement;
    }
    
    public final NodeList getElementPlusReturns() {
        final HelperNodeList nl = new HelperNodeList();
        nl.appendChild(this.createText("\n"));
        nl.appendChild(this.getElement());
        nl.appendChild(this.createText("\n"));
        return nl;
    }
    
    protected Text createText(final String text) {
        return this.getDocument().createTextNode(text);
    }
    
    public Document getDocument() {
        if (this.wrappedDoc == null) {
            this.wrappedDoc = XMLUtils.getOwnerDocument(this.wrappedElement);
        }
        return this.wrappedDoc;
    }
    
    public String getBaseURI() {
        return this.baseURI;
    }
    
    void guaranteeThatElementInCorrectSpace() throws XMLSecurityException {
        final String expectedLocalName = this.getBaseLocalName();
        final String expectedNamespaceUri = this.getBaseNamespace();
        final String actualLocalName = this.getElement().getLocalName();
        final String actualNamespaceUri = this.getElement().getNamespaceURI();
        if (!expectedNamespaceUri.equals(actualNamespaceUri) && !expectedLocalName.equals(actualLocalName)) {
            final Object[] exArgs = { actualNamespaceUri + ":" + actualLocalName, expectedNamespaceUri + ":" + expectedLocalName };
            throw new XMLSecurityException("xml.WrongElement", exArgs);
        }
    }
    
    public void addBigIntegerElement(final BigInteger bi, final String localname) {
        if (bi != null) {
            final Element e = XMLUtils.createElementInSignatureSpace(this.getDocument(), localname);
            final byte[] bytes = XMLUtils.getBytes(bi, bi.bitLength());
            final String encodedInt = XMLUtils.encodeToString(bytes);
            final Document doc = e.getOwnerDocument();
            final Text text = doc.createTextNode(encodedInt);
            e.appendChild(text);
            this.appendSelf(e);
            this.addReturnToSelf();
        }
    }
    
    protected void addReturnToSelf() {
        XMLUtils.addReturnToElement(this.getElement());
    }
    
    public void addBase64Element(final byte[] bytes, final String localname) {
        if (bytes != null) {
            this.addTextElement(XMLUtils.encodeToString(bytes), localname);
        }
    }
    
    public void addTextElement(final String text, final String localname) {
        final Element e = XMLUtils.createElementInSignatureSpace(this.getDocument(), localname);
        final Text t = this.createText(text);
        this.appendOther(e, t);
        this.appendSelf(e);
        this.addReturnToSelf();
    }
    
    public void addBase64Text(final byte[] bytes) {
        if (bytes != null) {
            final Text t = XMLUtils.ignoreLineBreaks() ? this.createText(XMLUtils.encodeToString(bytes)) : this.createText("\n" + XMLUtils.encodeToString(bytes) + "\n");
            this.appendSelf(t);
        }
    }
    
    protected void appendSelf(final ElementProxy toAppend) {
        this.getElement().appendChild(toAppend.getElement());
    }
    
    protected void appendSelf(final Node toAppend) {
        this.getElement().appendChild(toAppend);
    }
    
    protected void appendOther(final Element parent, final Node toAppend) {
        parent.appendChild(toAppend);
    }
    
    public void addText(final String text) {
        if (text != null) {
            final Text t = this.createText(text);
            this.appendSelf(t);
        }
    }
    
    public BigInteger getBigIntegerFromChildElement(final String localname, final String namespace) {
        final Node n = XMLUtils.selectNode(this.getFirstChild(), namespace, localname, 0);
        if (n != null) {
            return new BigInteger(1, XMLUtils.decode(XMLUtils.getFullTextChildrenFromNode(n)));
        }
        return null;
    }
    
    public String getTextFromChildElement(final String localname, final String namespace) {
        return XMLUtils.selectNode(this.getFirstChild(), namespace, localname, 0).getTextContent();
    }
    
    public byte[] getBytesFromTextChild() throws XMLSecurityException {
        return XMLUtils.decode(this.getTextFromTextChild());
    }
    
    public String getTextFromTextChild() {
        return XMLUtils.getFullTextChildrenFromNode(this.getElement());
    }
    
    public int length(final String namespace, final String localname) {
        int number = 0;
        for (Node sibling = this.getFirstChild(); sibling != null; sibling = sibling.getNextSibling()) {
            if (localname.equals(sibling.getLocalName()) && namespace.equals(sibling.getNamespaceURI())) {
                ++number;
            }
        }
        return number;
    }
    
    public void setXPathNamespaceContext(final String prefix, final String uri) throws XMLSecurityException {
        if (prefix == null || prefix.length() == 0) {
            throw new XMLSecurityException("defaultNamespaceCannotBeSetHere");
        }
        if ("xmlns".equals(prefix)) {
            throw new XMLSecurityException("defaultNamespaceCannotBeSetHere");
        }
        String ns;
        if (prefix.startsWith("xmlns:")) {
            ns = prefix;
        }
        else {
            ns = "xmlns:" + prefix;
        }
        final Attr a = this.getElement().getAttributeNodeNS("http://www.w3.org/2000/xmlns/", ns);
        if (a == null) {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", ns, uri);
            return;
        }
        if (!a.getNodeValue().equals(uri)) {
            final Object[] exArgs = { ns, this.getElement().getAttributeNS(null, ns) };
            throw new XMLSecurityException("namespacePrefixAlreadyUsedByOtherURI", exArgs);
        }
    }
    
    public static void setDefaultPrefix(final String namespace, final String prefix) throws XMLSecurityException {
        JavaUtils.checkRegisterPermission();
        setNamespacePrefix(namespace, prefix);
    }
    
    private static void setNamespacePrefix(final String namespace, final String prefix) throws XMLSecurityException {
        if (ElementProxy.prefixMappings.containsValue(prefix)) {
            final String storedPrefix = ElementProxy.prefixMappings.get(namespace);
            if (!storedPrefix.equals(prefix)) {
                final Object[] exArgs = { prefix, namespace, storedPrefix };
                throw new XMLSecurityException("prefix.AlreadyAssigned", exArgs);
            }
        }
        if ("http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
            XMLUtils.setDsPrefix(prefix);
        }
        else if ("http://www.w3.org/2009/xmldsig11#".equals(namespace)) {
            XMLUtils.setDs11Prefix(prefix);
        }
        else if ("http://www.w3.org/2001/04/xmlenc#".equals(namespace)) {
            XMLUtils.setXencPrefix(prefix);
        }
        ElementProxy.prefixMappings.put(namespace, prefix);
    }
    
    public static void registerDefaultPrefixes() throws XMLSecurityException {
        setNamespacePrefix("http://www.w3.org/2000/09/xmldsig#", "ds");
        setNamespacePrefix("http://www.w3.org/2001/04/xmlenc#", "xenc");
        setNamespacePrefix("http://www.w3.org/2009/xmlenc11#", "xenc11");
        setNamespacePrefix("http://www.xmlsecurity.org/experimental#", "experimental");
        setNamespacePrefix("http://www.w3.org/2002/04/xmldsig-filter2", "dsig-xpath-old");
        setNamespacePrefix("http://www.w3.org/2002/06/xmldsig-filter2", "dsig-xpath");
        setNamespacePrefix("http://www.w3.org/2001/10/xml-exc-c14n#", "ec");
        setNamespacePrefix("http://www.nue.et-inf.uni-siegen.de/~geuer-pollmann/#xpathFilter", "xx");
        setNamespacePrefix("http://www.w3.org/2009/xmldsig11#", "dsig11");
    }
    
    public static String getDefaultPrefix(final String namespace) {
        return ElementProxy.prefixMappings.get(namespace);
    }
    
    protected void setElement(final Element elem) {
        this.wrappedElement = elem;
    }
    
    protected void setDocument(final Document doc) {
        this.wrappedDoc = doc;
    }
    
    protected String getLocalAttribute(final String attrName) {
        return this.getElement().getAttributeNS(null, attrName);
    }
    
    protected void setLocalAttribute(final String attrName, final String value) {
        this.getElement().setAttributeNS(null, attrName, value);
    }
    
    protected void setLocalIdAttribute(final String attrName, final String value) {
        if (value != null) {
            final Attr attr = this.getDocument().createAttributeNS(null, attrName);
            attr.setValue(value);
            this.getElement().setAttributeNodeNS(attr);
            this.getElement().setIdAttributeNode(attr, true);
        }
        else {
            this.getElement().removeAttributeNS(null, attrName);
        }
    }
    
    protected Node getFirstChild() {
        return this.getElement().getFirstChild();
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)ElementProxy.class);
        ElementProxy.prefixMappings = new ConcurrentHashMap<String, String>();
    }
}
