// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.dtm.ref.dom2dtm;

import org.w3c.dom.DOMException;
import org.w3c.dom.UserDataHandler;
import org.w3c.dom.Document;
import org.apache.xml.dtm.DTMException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import org.w3c.dom.TypeInfo;
import org.w3c.dom.Attr;

public class DOM2DTMdefaultNamespaceDeclarationNode implements Attr, TypeInfo
{
    static final String NOT_SUPPORTED_ERR = "Unsupported operation on pseudonode";
    Element pseudoparent;
    String prefix;
    String uri;
    String nodename;
    int handle;
    
    DOM2DTMdefaultNamespaceDeclarationNode(final Element pseudoparent, final String prefix, final String uri, final int handle) {
        this.pseudoparent = pseudoparent;
        this.prefix = prefix;
        this.uri = uri;
        this.handle = handle;
        this.nodename = "xmlns:" + prefix;
    }
    
    public String getNodeName() {
        return this.nodename;
    }
    
    public String getName() {
        return this.nodename;
    }
    
    public String getNamespaceURI() {
        return "http://www.w3.org/2000/xmlns/";
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public String getLocalName() {
        return this.prefix;
    }
    
    public String getNodeValue() {
        return this.uri;
    }
    
    public String getValue() {
        return this.uri;
    }
    
    public Element getOwnerElement() {
        return this.pseudoparent;
    }
    
    public boolean isSupported(final String feature, final String version) {
        return false;
    }
    
    public boolean hasChildNodes() {
        return false;
    }
    
    public boolean hasAttributes() {
        return false;
    }
    
    public Node getParentNode() {
        return null;
    }
    
    public Node getFirstChild() {
        return null;
    }
    
    public Node getLastChild() {
        return null;
    }
    
    public Node getPreviousSibling() {
        return null;
    }
    
    public Node getNextSibling() {
        return null;
    }
    
    public boolean getSpecified() {
        return false;
    }
    
    public void normalize() {
    }
    
    public NodeList getChildNodes() {
        return null;
    }
    
    public NamedNodeMap getAttributes() {
        return null;
    }
    
    public short getNodeType() {
        return 2;
    }
    
    public void setNodeValue(final String value) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public void setValue(final String value) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public void setPrefix(final String value) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public Node insertBefore(final Node a, final Node b) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public Node replaceChild(final Node a, final Node b) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public Node appendChild(final Node a) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public Node removeChild(final Node a) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public Document getOwnerDocument() {
        return this.pseudoparent.getOwnerDocument();
    }
    
    public Node cloneNode(final boolean deep) {
        throw new DTMException("Unsupported operation on pseudonode");
    }
    
    public int getHandleOfNode() {
        return this.handle;
    }
    
    public String getTypeName() {
        return null;
    }
    
    public String getTypeNamespace() {
        return null;
    }
    
    public boolean isDerivedFrom(final String ns, final String localName, final int derivationMethod) {
        return false;
    }
    
    public TypeInfo getSchemaTypeInfo() {
        return this;
    }
    
    public boolean isId() {
        return false;
    }
    
    public Object setUserData(final String key, final Object data, final UserDataHandler handler) {
        return this.getOwnerDocument().setUserData(key, data, handler);
    }
    
    public Object getUserData(final String key) {
        return this.getOwnerDocument().getUserData(key);
    }
    
    public Object getFeature(final String feature, final String version) {
        return this.isSupported(feature, version) ? this : null;
    }
    
    public boolean isEqualNode(final Node arg) {
        if (arg == this) {
            return true;
        }
        if (arg.getNodeType() != this.getNodeType()) {
            return false;
        }
        if (this.getNodeName() == null) {
            if (arg.getNodeName() != null) {
                return false;
            }
        }
        else if (!this.getNodeName().equals(arg.getNodeName())) {
            return false;
        }
        if (this.getLocalName() == null) {
            if (arg.getLocalName() != null) {
                return false;
            }
        }
        else if (!this.getLocalName().equals(arg.getLocalName())) {
            return false;
        }
        if (this.getNamespaceURI() == null) {
            if (arg.getNamespaceURI() != null) {
                return false;
            }
        }
        else if (!this.getNamespaceURI().equals(arg.getNamespaceURI())) {
            return false;
        }
        if (this.getPrefix() == null) {
            if (arg.getPrefix() != null) {
                return false;
            }
        }
        else if (!this.getPrefix().equals(arg.getPrefix())) {
            return false;
        }
        if (this.getNodeValue() == null) {
            if (arg.getNodeValue() != null) {
                return false;
            }
        }
        else if (!this.getNodeValue().equals(arg.getNodeValue())) {
            return false;
        }
        return true;
    }
    
    public String lookupNamespaceURI(final String specifiedPrefix) {
        final short type = this.getNodeType();
        switch (type) {
            case 1: {
                String namespace = this.getNamespaceURI();
                final String prefix = this.getPrefix();
                if (namespace != null) {
                    if (specifiedPrefix == null && prefix == specifiedPrefix) {
                        return namespace;
                    }
                    if (prefix != null && prefix.equals(specifiedPrefix)) {
                        return namespace;
                    }
                }
                if (this.hasAttributes()) {
                    final NamedNodeMap map = this.getAttributes();
                    for (int length = map.getLength(), i = 0; i < length; ++i) {
                        final Node attr = map.item(i);
                        final String attrPrefix = attr.getPrefix();
                        final String value = attr.getNodeValue();
                        namespace = attr.getNamespaceURI();
                        if (namespace != null && namespace.equals("http://www.w3.org/2000/xmlns/")) {
                            if (specifiedPrefix == null && attr.getNodeName().equals("xmlns")) {
                                return value;
                            }
                            if (attrPrefix != null && attrPrefix.equals("xmlns") && attr.getLocalName().equals(specifiedPrefix)) {
                                return value;
                            }
                        }
                    }
                }
                return null;
            }
            case 6:
            case 10:
            case 11:
            case 12: {
                return null;
            }
            case 2: {
                if (this.getOwnerElement().getNodeType() == 1) {
                    return this.getOwnerElement().lookupNamespaceURI(specifiedPrefix);
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
    
    public boolean isDefaultNamespace(final String namespaceURI) {
        return false;
    }
    
    public String lookupPrefix(final String namespaceURI) {
        if (namespaceURI == null) {
            return null;
        }
        final short type = this.getNodeType();
        switch (type) {
            case 6:
            case 10:
            case 11:
            case 12: {
                return null;
            }
            case 2: {
                if (this.getOwnerElement().getNodeType() == 1) {
                    return this.getOwnerElement().lookupPrefix(namespaceURI);
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
    
    public boolean isSameNode(final Node other) {
        return this == other;
    }
    
    public void setTextContent(final String textContent) throws DOMException {
        this.setNodeValue(textContent);
    }
    
    public String getTextContent() throws DOMException {
        return this.getNodeValue();
    }
    
    public short compareDocumentPosition(final Node other) throws DOMException {
        return 0;
    }
    
    public String getBaseURI() {
        return null;
    }
}
