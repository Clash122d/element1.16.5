// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.UserDataHandler;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.NamedNodeMap;
import java.io.PrintStream;
import javax.xml.namespace.QName;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Node;

abstract class CharNode implements DomImpl.Dom, Node, CharacterData
{
    private Locale _locale;
    CharNode _next;
    CharNode _prev;
    private Object _src;
    int _off;
    int _cch;
    
    public CharNode(final Locale l) {
        assert l != null;
        this._locale = l;
    }
    
    @Override
    public QName getQName() {
        return null;
    }
    
    @Override
    public Locale locale() {
        assert this.isValid();
        return (this._locale == null) ? ((DomImpl.Dom)this._src).locale() : this._locale;
    }
    
    public void setChars(final Object src, final int off, final int cch) {
        assert CharUtil.isValid(src, off, cch);
        assert !(!(this._src instanceof DomImpl.Dom));
        if (this._locale == null) {
            this._locale = ((DomImpl.Dom)this._src).locale();
        }
        this._src = src;
        this._off = off;
        this._cch = cch;
    }
    
    public DomImpl.Dom getDom() {
        assert this.isValid();
        if (this._src instanceof DomImpl.Dom) {
            return (DomImpl.Dom)this._src;
        }
        return null;
    }
    
    public void setDom(final DomImpl.Dom d) {
        assert d != null;
        this._src = d;
        this._locale = null;
    }
    
    @Override
    public Cur tempCur() {
        assert this.isValid();
        if (!(this._src instanceof DomImpl.Dom)) {
            return null;
        }
        final Cur c = this.locale().tempCur();
        c.moveToCharNode(this);
        return c;
    }
    
    private boolean isValid() {
        return this._src instanceof DomImpl.Dom == (this._locale == null);
    }
    
    public static boolean isOnList(final CharNode nodes, final CharNode node) {
        assert node != null;
        for (CharNode cn = nodes; cn != null; cn = cn._next) {
            if (cn == node) {
                return true;
            }
        }
        return false;
    }
    
    public static CharNode remove(CharNode nodes, final CharNode node) {
        assert isOnList(nodes, node);
        if (nodes == node) {
            nodes = node._next;
        }
        else {
            node._prev._next = node._next;
        }
        if (node._next != null) {
            node._next._prev = node._prev;
        }
        final CharNode charNode = null;
        node._next = charNode;
        node._prev = charNode;
        return nodes;
    }
    
    public static CharNode insertNode(CharNode nodes, final CharNode newNode, final CharNode before) {
        assert !isOnList(nodes, newNode);
        assert !(!isOnList(nodes, before));
        assert newNode != null;
        assert newNode._prev == null && newNode._next == null;
        if (nodes == null) {
            assert before == null;
            nodes = newNode;
        }
        else if (nodes == before) {
            nodes._prev = newNode;
            newNode._next = nodes;
            nodes = newNode;
        }
        else {
            CharNode n;
            for (n = nodes; n._next != before; n = n._next) {}
            if ((newNode._next = n._next) != null) {
                n._next._prev = newNode;
            }
            newNode._prev = n;
            n._next = newNode;
        }
        return nodes;
    }
    
    public static CharNode appendNode(final CharNode nodes, final CharNode newNode) {
        return insertNode(nodes, newNode, null);
    }
    
    public static CharNode appendNodes(final CharNode nodes, final CharNode newNodes) {
        assert newNodes != null;
        assert newNodes._prev == null;
        if (nodes == null) {
            return newNodes;
        }
        CharNode n;
        for (n = nodes; n._next != null; n = n._next) {}
        n._next = newNodes;
        newNodes._prev = n;
        return nodes;
    }
    
    public static CharNode copyNodes(CharNode nodes, final Object newSrc) {
        CharNode newNodes = null;
        CharNode n = null;
        while (nodes != null) {
            CharNode newNode;
            if (nodes instanceof TextNode) {
                newNode = nodes.locale().createTextNode();
            }
            else {
                newNode = nodes.locale().createCdataNode();
            }
            newNode.setChars(newSrc, nodes._off, nodes._cch);
            if (newNodes == null) {
                newNodes = newNode;
            }
            if (n != null) {
                n._next = newNode;
                newNode._prev = n;
            }
            n = newNode;
            nodes = nodes._next;
        }
        return newNodes;
    }
    
    @Override
    public boolean nodeCanHavePrefixUri() {
        return false;
    }
    
    public boolean isNodeAftertext() {
        assert this._src instanceof Xobj : "this method is to only be used for nodes backed up by Xobjs";
        final Xobj src = (Xobj)this._src;
        return src._charNodesValue == null || (src._charNodesAfter != null && isOnList(src._charNodesAfter, this));
    }
    
    @Override
    public void dump(final PrintStream o, final Object ref) {
        if (this._src instanceof DomImpl.Dom) {
            ((DomImpl.Dom)this._src).dump(o, ref);
        }
        else {
            o.println("Lonely CharNode: \"" + CharUtil.getString(this._src, this._off, this._cch) + "\"");
        }
    }
    
    @Override
    public void dump(final PrintStream o) {
        this.dump(o, this);
    }
    
    @Override
    public void dump() {
        this.dump(System.out);
    }
    
    @Override
    public Node appendChild(final Node newChild) {
        return DomImpl._node_appendChild(this, newChild);
    }
    
    @Override
    public Node cloneNode(final boolean deep) {
        return DomImpl._node_cloneNode(this, deep);
    }
    
    @Override
    public NamedNodeMap getAttributes() {
        return null;
    }
    
    @Override
    public NodeList getChildNodes() {
        return DomImpl._emptyNodeList;
    }
    
    @Override
    public Node getParentNode() {
        return DomImpl._node_getParentNode(this);
    }
    
    @Override
    public Node removeChild(final Node oldChild) {
        return DomImpl._node_removeChild(this, oldChild);
    }
    
    @Override
    public Node getFirstChild() {
        return null;
    }
    
    @Override
    public Node getLastChild() {
        return null;
    }
    
    @Override
    public String getLocalName() {
        return DomImpl._node_getLocalName(this);
    }
    
    @Override
    public String getNamespaceURI() {
        return DomImpl._node_getNamespaceURI(this);
    }
    
    @Override
    public Node getNextSibling() {
        return DomImpl._node_getNextSibling(this);
    }
    
    @Override
    public String getNodeName() {
        return DomImpl._node_getNodeName(this);
    }
    
    @Override
    public short getNodeType() {
        return DomImpl._node_getNodeType(this);
    }
    
    @Override
    public String getNodeValue() {
        return DomImpl._node_getNodeValue(this);
    }
    
    @Override
    public Document getOwnerDocument() {
        return DomImpl._node_getOwnerDocument(this);
    }
    
    @Override
    public String getPrefix() {
        return DomImpl._node_getPrefix(this);
    }
    
    @Override
    public Node getPreviousSibling() {
        return DomImpl._node_getPreviousSibling(this);
    }
    
    @Override
    public boolean hasAttributes() {
        return false;
    }
    
    @Override
    public boolean hasChildNodes() {
        return false;
    }
    
    @Override
    public Node insertBefore(final Node newChild, final Node refChild) {
        return DomImpl._node_insertBefore(this, newChild, refChild);
    }
    
    @Override
    public boolean isSupported(final String feature, final String version) {
        return DomImpl._node_isSupported(this, feature, version);
    }
    
    @Override
    public void normalize() {
        DomImpl._node_normalize(this);
    }
    
    @Override
    public Node replaceChild(final Node newChild, final Node oldChild) {
        return DomImpl._node_replaceChild(this, newChild, oldChild);
    }
    
    @Override
    public void setNodeValue(final String nodeValue) {
        DomImpl._node_setNodeValue(this, nodeValue);
    }
    
    @Override
    public void setPrefix(final String prefix) {
        DomImpl._node_setPrefix(this, prefix);
    }
    
    @Override
    public Object getUserData(final String key) {
        return DomImpl._node_getUserData(this, key);
    }
    
    @Override
    public Object setUserData(final String key, final Object data, final UserDataHandler handler) {
        return DomImpl._node_setUserData(this, key, data, handler);
    }
    
    @Override
    public Object getFeature(final String feature, final String version) {
        return DomImpl._node_getFeature(this, feature, version);
    }
    
    @Override
    public boolean isEqualNode(final Node arg) {
        return DomImpl._node_isEqualNode(this, arg);
    }
    
    @Override
    public boolean isSameNode(final Node arg) {
        return DomImpl._node_isSameNode(this, arg);
    }
    
    @Override
    public String lookupNamespaceURI(final String prefix) {
        return DomImpl._node_lookupNamespaceURI(this, prefix);
    }
    
    @Override
    public String lookupPrefix(final String namespaceURI) {
        return DomImpl._node_lookupPrefix(this, namespaceURI);
    }
    
    @Override
    public boolean isDefaultNamespace(final String namespaceURI) {
        return DomImpl._node_isDefaultNamespace(this, namespaceURI);
    }
    
    @Override
    public void setTextContent(final String textContent) {
        DomImpl._node_setTextContent(this, textContent);
    }
    
    @Override
    public String getTextContent() {
        return DomImpl._node_getTextContent(this);
    }
    
    @Override
    public short compareDocumentPosition(final Node other) {
        return DomImpl._node_compareDocumentPosition(this, other);
    }
    
    @Override
    public String getBaseURI() {
        return DomImpl._node_getBaseURI(this);
    }
    
    @Override
    public void appendData(final String arg) {
        DomImpl._characterData_appendData(this, arg);
    }
    
    @Override
    public void deleteData(final int offset, final int count) {
        DomImpl._characterData_deleteData(this, offset, count);
    }
    
    @Override
    public String getData() {
        return DomImpl._characterData_getData(this);
    }
    
    @Override
    public int getLength() {
        return DomImpl._characterData_getLength(this);
    }
    
    @Override
    public void insertData(final int offset, final String arg) {
        DomImpl._characterData_insertData(this, offset, arg);
    }
    
    @Override
    public void replaceData(final int offset, final int count, final String arg) {
        DomImpl._characterData_replaceData(this, offset, count, arg);
    }
    
    @Override
    public void setData(final String data) {
        DomImpl._characterData_setData(this, data);
    }
    
    @Override
    public String substringData(final int offset, final int count) {
        return DomImpl._characterData_substringData(this, offset, count);
    }
    
    Object getObject() {
        return this._src;
    }
}
