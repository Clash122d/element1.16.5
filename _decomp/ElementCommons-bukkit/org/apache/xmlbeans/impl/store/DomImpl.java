// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import java.io.PrintStream;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.xml.transform.Source;
import org.apache.xmlbeans.impl.soap.SOAPPart;
import org.apache.xmlbeans.impl.soap.DetailEntry;
import org.apache.xmlbeans.impl.soap.Detail;
import org.apache.xmlbeans.impl.soap.SOAPBodyElement;
import org.apache.xmlbeans.impl.soap.SOAPFault;
import org.apache.xmlbeans.impl.soap.SOAPHeaderElement;
import org.apache.xmlbeans.impl.soap.SOAPHeader;
import org.apache.xmlbeans.impl.soap.SOAPEnvelope;
import org.apache.xmlbeans.impl.soap.SOAPBody;
import org.apache.xmlbeans.impl.soap.SOAPException;
import org.apache.xmlbeans.impl.soap.Name;
import org.apache.xmlbeans.impl.soap.SOAPElement;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlCursor;
import javax.xml.stream.XMLStreamReader;
import java.util.LinkedList;
import java.util.Objects;
import org.w3c.dom.UserDataHandler;
import javax.xml.namespace.QName;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import org.w3c.dom.DOMException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.EntityReference;
import org.w3c.dom.Text;
import org.w3c.dom.CDATASection;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Comment;
import org.w3c.dom.Attr;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.Element;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlRuntimeException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.SchemaType;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.apache.xmlbeans.impl.common.XMLChar;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public final class DomImpl
{
    static final int ELEMENT = 1;
    static final int ATTR = 2;
    static final int TEXT = 3;
    static final int CDATA = 4;
    static final int ENTITYREF = 5;
    static final int ENTITY = 6;
    static final int PROCINST = 7;
    static final int COMMENT = 8;
    static final int DOCUMENT = 9;
    static final int DOCTYPE = 10;
    static final int DOCFRAG = 11;
    static final int NOTATION = 12;
    public static final NodeList _emptyNodeList;
    
    static Node parent(final Dom d) {
        return node_getParentNode(d);
    }
    
    static Node firstChild(final Dom d) {
        return node_getFirstChild(d);
    }
    
    static Node nextSibling(final Dom d) {
        return node_getNextSibling(d);
    }
    
    static Node prevSibling(final Dom d) {
        return node_getPreviousSibling(d);
    }
    
    public static Node append(final Dom n, final Dom p) {
        return node_insertBefore(p, n, null);
    }
    
    public static Node insert(final Dom n, final Dom b) {
        assert b != null;
        return node_insertBefore((Dom)parent(b), n, b);
    }
    
    public static Node remove(final Dom n) {
        final Node p = parent(n);
        if (p != null) {
            node_removeChild((Dom)p, n);
        }
        return (Node)n;
    }
    
    static String nodeKindName(final int t) {
        switch (t) {
            case 2: {
                return "attribute";
            }
            case 4: {
                return "cdata section";
            }
            case 8: {
                return "comment";
            }
            case 11: {
                return "document fragment";
            }
            case 9: {
                return "document";
            }
            case 10: {
                return "document type";
            }
            case 1: {
                return "element";
            }
            case 6: {
                return "entity";
            }
            case 5: {
                return "entity reference";
            }
            case 12: {
                return "notation";
            }
            case 7: {
                return "processing instruction";
            }
            case 3: {
                return "text";
            }
            default: {
                throw new RuntimeException("Unknown node type");
            }
        }
    }
    
    private static String isValidChild(final Dom parent, final Dom child) {
        final int pk = parent.nodeType();
        final int ck = child.nodeType();
        Label_0248: {
            switch (pk) {
                case 9: {
                    switch (ck) {
                        case 1: {
                            if (document_getDocumentElement(parent) != null) {
                                return "Documents may only have a maximum of one document element";
                            }
                            return null;
                        }
                        case 10: {
                            if (document_getDoctype(parent) != null) {
                                return "Documents may only have a maximum of one document type node";
                            }
                            return null;
                        }
                        case 7:
                        case 8: {
                            return null;
                        }
                        default: {
                            break Label_0248;
                        }
                    }
                    break;
                }
                case 2: {
                    if (ck == 3 || ck == 5) {
                        return null;
                    }
                    break;
                }
                case 1:
                case 5:
                case 6:
                case 11: {
                    switch (ck) {
                        case 1:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8: {
                            return null;
                        }
                        default: {
                            break Label_0248;
                        }
                    }
                    break;
                }
                case 3:
                case 4:
                case 7:
                case 8:
                case 10:
                case 12: {
                    return nodeKindName(pk) + " nodes may not have any children";
                }
            }
        }
        return nodeKindName(pk) + " nodes may not have " + nodeKindName(ck) + " nodes as children";
    }
    
    private static void validateNewChild(final Dom parent, final Dom child) {
        final String msg = isValidChild(parent, child);
        if (msg != null) {
            throw new HierarchyRequestErr(msg);
        }
        if (parent == child) {
            throw new HierarchyRequestErr("New child and parent are the same node");
        }
        Node p = (Node)parent;
        while ((p = parent((Dom)p)) != null) {
            if (child.nodeType() == 5) {
                throw new NoModificationAllowedErr("Entity reference trees may not be modified");
            }
            if (child == p) {
                throw new HierarchyRequestErr("New child is an ancestor node of the parent node");
            }
        }
    }
    
    private static String validatePrefix(String prefix, String uri, final String local, final boolean isAttr) {
        validateNcName(prefix);
        if (prefix == null) {
            prefix = "";
        }
        if (uri == null) {
            uri = "";
        }
        if (prefix.length() > 0 && uri.length() == 0) {
            throw new NamespaceErr("Attempt to give a prefix for no namespace");
        }
        if (prefix.equals("xml") && !uri.equals("http://www.w3.org/XML/1998/namespace")) {
            throw new NamespaceErr("Invalid prefix - begins with 'xml'");
        }
        if (isAttr) {
            if (prefix.length() > 0) {
                if (local.equals("xmlns")) {
                    throw new NamespaceErr("Invalid namespace - attr is default namespace already");
                }
                if (Locale.beginsWithXml(local)) {
                    throw new NamespaceErr("Invalid namespace - attr prefix begins with 'xml'");
                }
                if (prefix.equals("xmlns") && !uri.equals("http://www.w3.org/2000/xmlns/")) {
                    throw new NamespaceErr("Invalid namespace - uri is not 'http://www.w3.org/2000/xmlns/;");
                }
            }
            else if (local.equals("xmlns") && !uri.equals("http://www.w3.org/2000/xmlns/")) {
                throw new NamespaceErr("Invalid namespace - uri is not 'http://www.w3.org/2000/xmlns/;");
            }
        }
        else if (Locale.beginsWithXml(prefix)) {
            throw new NamespaceErr("Invalid prefix - begins with 'xml'");
        }
        return prefix;
    }
    
    private static void validateName(final String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name is null");
        }
        if (name.length() == 0) {
            throw new IllegalArgumentException("Name is empty");
        }
        if (!XMLChar.isValidName(name)) {
            throw new InvalidCharacterError("Name has an invalid character");
        }
    }
    
    private static void validateNcName(final String name) {
        if (name != null && name.length() > 0 && !XMLChar.isValidNCName(name)) {
            throw new InvalidCharacterError();
        }
    }
    
    private static void validateQualifiedName(final String name, String uri, final boolean isAttr) {
        assert name != null;
        if (uri == null) {
            uri = "";
        }
        final int i = name.indexOf(58);
        String local;
        if (i < 0) {
            local = name;
            validateNcName(name);
            if (isAttr && local.equals("xmlns") && !uri.equals("http://www.w3.org/2000/xmlns/")) {
                throw new NamespaceErr("Default xmlns attribute does not have namespace: http://www.w3.org/2000/xmlns/");
            }
        }
        else {
            if (i == 0) {
                throw new NamespaceErr("Invalid qualified name, no prefix specified");
            }
            final String prefix = name.substring(0, i);
            validateNcName(prefix);
            if (uri.length() == 0) {
                throw new NamespaceErr("Attempt to give a prefix for no namespace");
            }
            local = name.substring(i + 1);
            if (local.indexOf(58) >= 0) {
                throw new NamespaceErr("Invalid qualified name, more than one colon");
            }
            validateNcName(local);
            if (prefix.equals("xml") && !uri.equals("http://www.w3.org/XML/1998/namespace")) {
                throw new NamespaceErr("Invalid prefix - begins with 'xml'");
            }
        }
        if (local.length() == 0) {
            throw new NamespaceErr("Invalid qualified name, no local part specified");
        }
    }
    
    private static void removeNode(final Dom n) {
        assert n.nodeType() != 3 && n.nodeType() != 4;
        final Cur cFrom = n.tempCur();
        cFrom.toEnd();
        if (cFrom.next()) {
            final CharNode fromNodes = cFrom.getCharNodes();
            if (fromNodes != null) {
                cFrom.setCharNodes(null);
                final Cur cTo = n.tempCur();
                cTo.setCharNodes(CharNode.appendNodes(cTo.getCharNodes(), fromNodes));
                cTo.release();
            }
        }
        cFrom.release();
        Cur.moveNode((Xobj)n, null);
    }
    
    public static Document _domImplementation_createDocument(final Locale l, final String u, final String n, final DocumentType t) {
        return syncWrapHelper(l, true, () -> domImplementation_createDocument(l, u, n, t));
    }
    
    public static Document domImplementation_createDocument(final Locale l, final String namespaceURI, final String qualifiedName, final DocumentType doctype) {
        validateQualifiedName(qualifiedName, namespaceURI, false);
        final Cur c = l.tempCur();
        c.createDomDocumentRoot();
        final Document doc = (Document)c.getDom();
        c.next();
        c.createElement(l.makeQualifiedQName(namespaceURI, qualifiedName));
        if (doctype != null) {
            throw new RuntimeException("Not impl");
        }
        c.toParent();
        try {
            Locale.autoTypeDocument(c, null, null);
        }
        catch (final XmlException e) {
            throw new XmlRuntimeException(e);
        }
        c.release();
        return doc;
    }
    
    public static boolean _domImplementation_hasFeature(final Locale l, final String feature, final String version) {
        return feature != null && (version == null || version.length() <= 0 || version.equals("1.0") || version.equals("2.0")) && (feature.equalsIgnoreCase("core") || feature.equalsIgnoreCase("xml"));
    }
    
    public static Element _document_getDocumentElement(final Dom d) {
        return syncWrap(d, DomImpl::document_getDocumentElement);
    }
    
    public static Element document_getDocumentElement(final Dom d) {
        for (Node n = firstChild(d); n != null; n = nextSibling((Dom)n)) {
            if (((Dom)n).nodeType() == 1) {
                return (Element)n;
            }
        }
        return null;
    }
    
    public static DocumentFragment _document_createDocumentFragment(final Dom d) {
        return syncWrap(d, DomImpl::document_createDocumentFragment);
    }
    
    public static DocumentFragment document_createDocumentFragment(final Dom d) {
        final Cur c = d.locale().tempCur();
        c.createDomDocFragRoot();
        final Dom f = c.getDom();
        c.release();
        return (DocumentFragment)f;
    }
    
    public static Element _document_createElement(final Dom d, final String name) {
        return syncWrap(d, p -> document_createElement(p, name));
    }
    
    public static Element document_createElement(final Dom d, final String name) {
        validateName(name);
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.createElement(l.makeQualifiedQName("", name));
        final ElementXobj e = (ElementXobj)c.getDom();
        c.release();
        e._canHavePrefixUri = false;
        return e;
    }
    
    public static Element _document_createElementNS(final Dom d, final String uri, final String qname) {
        return syncWrap(d, p -> document_createElementNS(p, uri, qname));
    }
    
    public static Element document_createElementNS(final Dom d, final String uri, final String qname) {
        validateQualifiedName(qname, uri, false);
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.createElement(l.makeQualifiedQName(uri, qname));
        final Dom e = c.getDom();
        c.release();
        return (Element)e;
    }
    
    public static Attr _document_createAttribute(final Dom d, final String name) {
        return syncWrap(d, p -> document_createAttribute(p, name));
    }
    
    public static Attr document_createAttribute(final Dom d, final String name) {
        validateName(name);
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.createAttr(l.makeQualifiedQName("", name));
        final AttrXobj e = (AttrXobj)c.getDom();
        c.release();
        e._canHavePrefixUri = false;
        return e;
    }
    
    public static Attr _document_createAttributeNS(final Dom d, final String uri, final String qname) {
        return syncWrap(d, p -> document_createAttributeNS(p, uri, qname));
    }
    
    public static Attr document_createAttributeNS(final Dom d, final String uri, final String qname) {
        validateQualifiedName(qname, uri, true);
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.createAttr(l.makeQualifiedQName(uri, qname));
        final Dom e = c.getDom();
        c.release();
        return (Attr)e;
    }
    
    public static Comment _document_createComment(final Dom d, final String data) {
        return syncWrap(d, p -> document_createComment(p, data));
    }
    
    public static Comment document_createComment(final Dom d, final String data) {
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.createComment();
        final Dom comment = c.getDom();
        if (data != null) {
            c.next();
            c.insertString(data);
        }
        c.release();
        return (Comment)comment;
    }
    
    public static ProcessingInstruction _document_createProcessingInstruction(final Dom d, final String target, final String data) {
        return syncWrap(d, p -> document_createProcessingInstruction(p, target, data));
    }
    
    public static ProcessingInstruction document_createProcessingInstruction(final Dom d, final String target, final String data) {
        if (target == null) {
            throw new IllegalArgumentException("Target is null");
        }
        if (target.length() == 0) {
            throw new IllegalArgumentException("Target is empty");
        }
        if (!XMLChar.isValidName(target)) {
            throw new InvalidCharacterError("Target has an invalid character");
        }
        if (Locale.beginsWithXml(target) && target.length() == 3) {
            throw new InvalidCharacterError("Invalid target - is 'xml'");
        }
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.createProcinst(target);
        final Dom pi = c.getDom();
        if (data != null) {
            c.next();
            c.insertString(data);
        }
        c.release();
        return (ProcessingInstruction)pi;
    }
    
    public static CDATASection _document_createCDATASection(final Dom d, final String data) {
        return document_createCDATASection(d, data);
    }
    
    public static CDATASection document_createCDATASection(final Dom d, String data) {
        final TextNode t = d.locale().createCdataNode();
        if (data == null) {
            data = "";
        }
        t.setChars(data, 0, data.length());
        return (CDATASection)t;
    }
    
    public static Text _document_createTextNode(final Dom d, final String data) {
        return document_createTextNode(d, data);
    }
    
    public static Text document_createTextNode(final Dom d, String data) {
        final TextNode t = d.locale().createTextNode();
        if (data == null) {
            data = "";
        }
        t.setChars(data, 0, data.length());
        return t;
    }
    
    public static EntityReference _document_createEntityReference(final Dom d, final String name) {
        throw new RuntimeException("Not implemented");
    }
    
    public static Element _document_getElementById(final Dom d, final String elementId) {
        throw new RuntimeException("Not implemented");
    }
    
    public static NodeList _document_getElementsByTagName(final Dom d, final String name) {
        return syncWrap(d, p -> document_getElementsByTagName(p, name));
    }
    
    public static NodeList document_getElementsByTagName(final Dom d, final String name) {
        return new ElementsByTagNameNodeList(d, name);
    }
    
    public static NodeList _document_getElementsByTagNameNS(final Dom d, final String uri, final String local) {
        return syncWrap(d, p -> document_getElementsByTagNameNS(p, uri, local));
    }
    
    public static NodeList document_getElementsByTagNameNS(final Dom d, final String uri, final String local) {
        return new ElementsByTagNameNSNodeList(d, uri, local);
    }
    
    public static DOMImplementation _document_getImplementation(final Dom d) {
        return d.locale();
    }
    
    public static Node _document_importNode(final Dom d, final Node n, final boolean deep) {
        return syncWrap(d, p -> document_importNode(p, n, deep));
    }
    
    public static Node document_importNode(final Dom d, final Node n, final boolean deep) {
        if (n == null) {
            return null;
        }
        boolean copyChildren = false;
        Node i = null;
        switch (n.getNodeType()) {
            case 9: {
                throw new NotSupportedError("Document nodes may not be imported");
            }
            case 10: {
                throw new NotSupportedError("Document type nodes may not be imported");
            }
            case 1: {
                final String local = n.getLocalName();
                if (local == null || local.length() == 0) {
                    i = document_createElement(d, n.getNodeName());
                }
                else {
                    final String prefix = n.getPrefix();
                    final String name = (prefix == null || prefix.length() == 0) ? local : (prefix + ":" + local);
                    final String uri = n.getNamespaceURI();
                    if (uri == null || uri.length() == 0) {
                        i = document_createElement(d, name);
                    }
                    else {
                        i = document_createElementNS(d, uri, name);
                    }
                }
                final NamedNodeMap attrs = n.getAttributes();
                for (int a = 0; a < attrs.getLength(); ++a) {
                    attributes_setNamedItem((Dom)i, (Dom)document_importNode(d, attrs.item(a), true));
                }
                copyChildren = deep;
                break;
            }
            case 2: {
                final String local = n.getLocalName();
                if (local == null || local.length() == 0) {
                    i = document_createAttribute(d, n.getNodeName());
                }
                else {
                    final String prefix = n.getPrefix();
                    final String name = (prefix == null || prefix.length() == 0) ? local : (prefix + ":" + local);
                    final String uri = n.getNamespaceURI();
                    if (uri == null || uri.length() == 0) {
                        i = document_createAttribute(d, name);
                    }
                    else {
                        i = document_createAttributeNS(d, uri, name);
                    }
                }
                copyChildren = true;
                break;
            }
            case 11: {
                i = document_createDocumentFragment(d);
                copyChildren = deep;
                break;
            }
            case 7: {
                i = document_createProcessingInstruction(d, n.getNodeName(), n.getNodeValue());
                break;
            }
            case 8: {
                i = document_createComment(d, n.getNodeValue());
                break;
            }
            case 3: {
                i = document_createTextNode(d, n.getNodeValue());
                break;
            }
            case 4: {
                i = document_createCDATASection(d, n.getNodeValue());
                break;
            }
            case 5:
            case 6:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                throw new RuntimeException("Unknown kind");
            }
        }
        if (copyChildren) {
            final NodeList children = n.getChildNodes();
            for (int c = 0; c < children.getLength(); ++c) {
                node_insertBefore((Dom)i, (Dom)document_importNode(d, children.item(c), true), null);
            }
        }
        return i;
    }
    
    public static DocumentType _document_getDoctype(final Dom d) {
        return syncWrap(d, DomImpl::document_getDoctype);
    }
    
    public static DocumentType document_getDoctype(final Dom d) {
        return null;
    }
    
    public static Document _node_getOwnerDocument(final Dom d) {
        return syncWrap(d, DomImpl::node_getOwnerDocument);
    }
    
    public static Document node_getOwnerDocument(final Dom n) {
        if (n.nodeType() == 9) {
            return null;
        }
        final Locale l = n.locale();
        if (l._ownerDoc == null) {
            final Cur c = l.tempCur();
            c.createDomDocumentRoot();
            l._ownerDoc = c.getDom();
            c.release();
        }
        return (Document)l._ownerDoc;
    }
    
    public static Node _node_getParentNode(final Dom d) {
        return syncWrap(d, DomImpl::node_getParentNode);
    }
    
    public static Node node_getParentNode(final Dom n) {
        Cur c = null;
        switch (n.nodeType()) {
            case 2:
            case 9:
            case 11: {
                break;
            }
            case 1:
            case 7:
            case 8: {
                if (!(c = n.tempCur()).toParentRaw()) {
                    c.release();
                    c = null;
                    break;
                }
                break;
            }
            case 3:
            case 4: {
                if ((c = n.tempCur()) != null) {
                    c.toParent();
                    break;
                }
                break;
            }
            case 5: {
                throw new RuntimeException("Not impl");
            }
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                throw new RuntimeException("Unknown kind");
            }
        }
        if (c == null) {
            return null;
        }
        final Dom d = c.getDom();
        c.release();
        return (Node)d;
    }
    
    public static Node _node_getFirstChild(final Dom n) {
        assert n instanceof Xobj;
        final Xobj node = (Xobj)n;
        if (!node.isVacant()) {
            if (node.isFirstChildPtrDomUsable()) {
                return (Node)node._firstChild;
            }
            final Xobj lastAttr = node.lastAttr();
            if (lastAttr != null && lastAttr.isNextSiblingPtrDomUsable()) {
                return (NodeXobj)lastAttr._nextSibling;
            }
            if (node.isExistingCharNodesValueUsable()) {
                return node._charNodesValue;
            }
        }
        return syncWrapNoEnter(n, DomImpl::node_getFirstChild);
    }
    
    public static Node node_getFirstChild(final Dom n) {
        final Dom fc = null;
        switch (n.nodeType()) {
            case 5: {
                throw new RuntimeException("Not impl");
            }
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            case 1:
            case 2:
            case 9:
            case 11: {
                final Xobj node = (Xobj)n;
                node.ensureOccupancy();
                if (node.isFirstChildPtrDomUsable()) {
                    return (NodeXobj)node._firstChild;
                }
                final Xobj lastAttr = node.lastAttr();
                if (lastAttr != null) {
                    if (lastAttr.isNextSiblingPtrDomUsable()) {
                        return (NodeXobj)lastAttr._nextSibling;
                    }
                    if (lastAttr.isCharNodesAfterUsable()) {
                        return lastAttr._charNodesAfter;
                    }
                }
                if (node.isCharNodesValueUsable()) {
                    return node._charNodesValue;
                }
                break;
            }
        }
        return (Node)fc;
    }
    
    public static Node _node_getLastChild(final Dom n) {
        return syncWrap(n, DomImpl::node_getLastChild);
    }
    
    public static Node node_getLastChild(final Dom n) {
        switch (n.nodeType()) {
            case 3:
            case 4:
            case 7:
            case 8: {
                return null;
            }
            case 5: {
                throw new RuntimeException("Not impl");
            }
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                Dom lc = null;
                final Cur c = n.tempCur();
                CharNode nodes;
                if (c.toLastChild()) {
                    lc = c.getDom();
                    c.skip();
                    if ((nodes = c.getCharNodes()) != null) {
                        lc = null;
                    }
                }
                else {
                    c.next();
                    nodes = c.getCharNodes();
                }
                if (lc == null && nodes != null) {
                    while (nodes._next != null) {
                        nodes = nodes._next;
                    }
                    lc = nodes;
                }
                c.release();
                return (Node)lc;
            }
        }
    }
    
    public static Node _node_getNextSibling(final Dom n) {
        return syncWrapNoEnter(n, DomImpl::node_getNextSibling);
    }
    
    public static Node node_getNextSibling(final Dom n) {
        Dom ns = null;
        switch (n.nodeType()) {
            case 3:
            case 4: {
                final CharNode cn = (CharNode)n;
                if (!(cn.getObject() instanceof Xobj)) {
                    return null;
                }
                final Xobj src = (Xobj)cn.getObject();
                src._charNodesAfter = Cur.updateCharNodes(src._locale, src, src._charNodesAfter, src._cchAfter);
                src._charNodesValue = Cur.updateCharNodes(src._locale, src, src._charNodesValue, src._cchValue);
                if (cn._next != null) {
                    ns = cn._next;
                    break;
                }
                final boolean isThisNodeAfterText = cn.isNodeAftertext();
                if (isThisNodeAfterText) {
                    ns = (NodeXobj)src._nextSibling;
                    break;
                }
                ns = (NodeXobj)src._firstChild;
                break;
            }
            case 1:
            case 7:
            case 8: {
                assert n instanceof Xobj : "PI, Comments and Elements always backed up by Xobj";
                final Xobj node = (Xobj)n;
                node.ensureOccupancy();
                if (node.isNextSiblingPtrDomUsable()) {
                    return (NodeXobj)node._nextSibling;
                }
                if (node.isCharNodesAfterUsable()) {
                    return node._charNodesAfter;
                }
                break;
            }
            case 5:
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not implemented");
            }
        }
        return (Node)ns;
    }
    
    public static Node _node_getPreviousSibling(final Dom n) {
        return syncWrapNoEnter(n, DomImpl::node_getPreviousSibling);
    }
    
    public static Node node_getPreviousSibling(final Dom n) {
        Node prev = null;
        switch (n.nodeType()) {
            case 3:
            case 4: {
                assert n instanceof CharNode : "Text/CData should be a CharNode";
                final CharNode node = (CharNode)n;
                if (!(node.getObject() instanceof Xobj)) {
                    return null;
                }
                final NodeXobj src = (NodeXobj)node.getObject();
                src.ensureOccupancy();
                final boolean isThisNodeAfterText = node.isNodeAftertext();
                prev = node._prev;
                if (prev == null) {
                    prev = (Node)(isThisNodeAfterText ? src : src._charNodesValue);
                    break;
                }
                break;
            }
            default: {
                assert n instanceof NodeXobj;
                final NodeXobj node2 = (NodeXobj)n;
                prev = (NodeXobj)node2._prevSibling;
                if ((prev == null || (!(node2 instanceof AttrXobj) && prev instanceof AttrXobj)) && node2._parent != null) {
                    prev = node_getFirstChild((Dom)node2._parent);
                    break;
                }
                break;
            }
        }
        Node temp = prev;
        while (temp != null && (temp = node_getNextSibling((Dom)temp)) != n) {
            prev = temp;
        }
        return prev;
    }
    
    public static boolean _node_hasAttributes(final Dom n) {
        return syncWrap(n, DomImpl::node_hasAttributes);
    }
    
    public static boolean node_hasAttributes(final Dom n) {
        boolean hasAttrs = false;
        if (n.nodeType() == 1) {
            final Cur c = n.tempCur();
            hasAttrs = c.hasAttrs();
            c.release();
        }
        return hasAttrs;
    }
    
    public static boolean _node_isSupported(final Dom n, final String feature, final String version) {
        return _domImplementation_hasFeature(n.locale(), feature, version);
    }
    
    public static void _node_normalize(final Dom n) {
        syncWrapVoid(n, DomImpl::node_normalize);
    }
    
    public static void node_normalize(final Dom n) {
        switch (n.nodeType()) {
            case 3:
            case 4:
            case 7:
            case 8: {
                return;
            }
            case 5: {
                throw new RuntimeException("Not impl");
            }
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                final Cur c = n.tempCur();
                c.push();
                do {
                    c.nextWithAttrs();
                    CharNode cn = c.getCharNodes();
                    if (cn != null) {
                        if (!c.isText()) {
                            while (cn != null) {
                                cn.setChars(null, 0, 0);
                                cn = CharNode.remove(cn, cn);
                            }
                        }
                        else if (cn._next != null) {
                            while (cn._next != null) {
                                cn.setChars(null, 0, 0);
                                cn = CharNode.remove(cn, cn._next);
                            }
                            cn._cch = Integer.MAX_VALUE;
                        }
                        c.setCharNodes(cn);
                    }
                } while (!c.isAtEndOfLastPush());
                c.release();
                n.locale().invalidateDomCaches(n);
            }
        }
    }
    
    public static boolean _node_hasChildNodes(final Dom n) {
        return n instanceof Xobj && _node_getFirstChild(n) != null;
    }
    
    public static Node _node_appendChild(final Dom p, final Node newChild) {
        return _node_insertBefore(p, newChild, null);
    }
    
    public static Node _node_replaceChild(final Dom p, final Node newChild, final Node oldChild) {
        final Locale l = p.locale();
        if (newChild == null) {
            throw new IllegalArgumentException("Child to add is null");
        }
        if (oldChild == null) {
            throw new NotFoundErr("Child to replace is null");
        }
        final Dom nc;
        if (!(newChild instanceof Dom) || (nc = (Dom)newChild).locale() != l) {
            throw new WrongDocumentErr("Child to add is from another document");
        }
        final Dom oc;
        if (!(oldChild instanceof Dom) || (oc = (Dom)oldChild).locale() != l) {
            throw new WrongDocumentErr("Child to replace is from another document");
        }
        final Dom oc2 = oc;
        return syncWrap(p, x -> node_replaceChild(x, nc, oc2));
    }
    
    public static Node node_replaceChild(final Dom p, final Dom newChild, final Dom oldChild) {
        final Node nextNode = node_getNextSibling(oldChild);
        node_removeChild(p, oldChild);
        try {
            node_insertBefore(p, newChild, (Dom)nextNode);
        }
        catch (final DOMException e) {
            node_insertBefore(p, oldChild, (Dom)nextNode);
            throw e;
        }
        return (Node)oldChild;
    }
    
    public static Node _node_insertBefore(final Dom p, final Node newChild, final Node refChild) {
        final Locale l = p.locale();
        if (newChild == null) {
            throw new IllegalArgumentException("Child to add is null");
        }
        final Dom nc;
        if (!(newChild instanceof Dom) || (nc = (Dom)newChild).locale() != l) {
            throw new WrongDocumentErr("Child to add is from another document");
        }
        Dom rc = null;
        if (refChild != null && (!(refChild instanceof Dom) || (rc = (Dom)refChild).locale() != l)) {
            throw new WrongDocumentErr("Reference child is from another document");
        }
        final Dom rc2 = rc;
        return syncWrap(p, x -> node_insertBefore(x, nc, rc2));
    }
    
    public static Node node_insertBefore(final Dom p, final Dom nc, final Dom rc) {
        assert nc != null;
        if (nc == rc) {
            return (Node)nc;
        }
        if (rc != null && parent(rc) != p) {
            throw new NotFoundErr("RefChild is not a child of this node");
        }
        final int nck = nc.nodeType();
        if (nck == 11) {
            for (Node c = firstChild(nc); c != null; c = nextSibling((Dom)c)) {
                validateNewChild(p, (Dom)c);
            }
            Node n;
            for (Node c = firstChild(nc); c != null; c = n) {
                n = nextSibling((Dom)c);
                if (rc == null) {
                    append((Dom)c, p);
                }
                else {
                    insert((Dom)c, rc);
                }
            }
            return (Node)nc;
        }
        validateNewChild(p, nc);
        remove(nc);
        final int pk = p.nodeType();
        assert pk == 1;
        switch (nck) {
            case 1:
            case 7:
            case 8: {
                if (rc == null) {
                    final Cur cTo = p.tempCur();
                    cTo.toEnd();
                    Cur.moveNode((Xobj)nc, cTo);
                    cTo.release();
                    break;
                }
                final int rck = rc.nodeType();
                if (rck == 3 || rck == 4) {
                    final List<Dom> charNodes = new ArrayList<Dom>();
                    Dom rc2;
                    Node next;
                    for (rc2 = rc; rc2 != null && (rc2.nodeType() == 3 || rc2.nodeType() == 4); rc2 = (Dom)next) {
                        next = nextSibling(rc2);
                        charNodes.add((Dom)remove(rc2));
                    }
                    if (rc2 == null) {
                        append(nc, p);
                    }
                    else {
                        insert(nc, rc2);
                    }
                    rc2 = (Dom)nextSibling(nc);
                    for (final Object charNode : charNodes) {
                        final Dom n2 = (Dom)charNode;
                        if (rc2 == null) {
                            append(n2, p);
                        }
                        else {
                            insert(n2, rc2);
                        }
                    }
                }
                else {
                    if (rck == 5) {
                        throw new RuntimeException("Not implemented");
                    }
                    assert rck == 8;
                    final Cur cTo2 = rc.tempCur();
                    Cur.moveNode((Xobj)nc, cTo2);
                    cTo2.release();
                }
                break;
            }
            case 3:
            case 4: {
                final CharNode n3 = (CharNode)nc;
                assert n3._prev == null && n3._next == null;
                CharNode refCharNode = null;
                final Cur c2 = p.tempCur();
                if (rc == null) {
                    c2.toEnd();
                }
                else {
                    final int rck2 = rc.nodeType();
                    if (rck2 == 3 || rck2 == 4) {
                        c2.moveToCharNode(refCharNode = (CharNode)rc);
                    }
                    else {
                        if (rck2 == 5) {
                            throw new RuntimeException("Not implemented");
                        }
                        c2.moveToDom(rc);
                    }
                }
                CharNode nodes = c2.getCharNodes();
                nodes = CharNode.insertNode(nodes, n3, refCharNode);
                c2.insertChars(n3.getObject(), n3._off, n3._cch);
                c2.setCharNodes(nodes);
                c2.release();
                break;
            }
            case 5: {
                throw new RuntimeException("Not implemented");
            }
            case 10: {
                throw new RuntimeException("Not implemented");
            }
            default: {
                throw new RuntimeException("Unexpected child node type");
            }
        }
        return (Node)nc;
    }
    
    public static Node _node_removeChild(final Dom p, final Node child) {
        final Locale l = p.locale();
        if (child == null) {
            throw new NotFoundErr("Child to remove is null");
        }
        final Dom c;
        if (!(child instanceof Dom) || (c = (Dom)child).locale() != l) {
            throw new WrongDocumentErr("Child to remove is from another document");
        }
        return syncWrap(p, x -> node_removeChild(x, c));
    }
    
    public static Node node_removeChild(final Dom parent, final Dom child) {
        if (parent(child) != parent) {
            throw new NotFoundErr("Child to remove is not a child of given parent");
        }
        switch (child.nodeType()) {
            case 2:
            case 9:
            case 11: {
                throw new IllegalStateException();
            }
            case 1:
            case 7:
            case 8: {
                removeNode(child);
                break;
            }
            case 3:
            case 4: {
                final Cur c = child.tempCur();
                final CharNode nodes = c.getCharNodes();
                final CharNode cn = (CharNode)child;
                assert cn.getDom() != null;
                cn.setChars(c.moveChars(null, cn._cch), c._offSrc, c._cchSrc);
                c.setCharNodes(CharNode.remove(nodes, cn));
                c.release();
                break;
            }
            case 5: {
                throw new RuntimeException("Not impl");
            }
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                throw new RuntimeException("Unknown kind");
            }
        }
        return (Node)child;
    }
    
    public static Node _node_cloneNode(final Dom n, final boolean deep) {
        return syncWrap(n, p -> node_cloneNode(p, deep));
    }
    
    public static Node node_cloneNode(final Dom n, final boolean deep) {
        final Locale l = n.locale();
        Dom clone = null;
        if (!deep) {
            Cur shallow = null;
            switch (n.nodeType()) {
                case 9: {
                    shallow = l.tempCur();
                    shallow.createDomDocumentRoot();
                    break;
                }
                case 11: {
                    shallow = l.tempCur();
                    shallow.createDomDocFragRoot();
                    break;
                }
                case 1: {
                    shallow = l.tempCur();
                    shallow.createElement(n.getQName());
                    final Element elem = (Element)shallow.getDom();
                    final NamedNodeMap attrs = ((Element)n).getAttributes();
                    for (int i = 0; i < attrs.getLength(); ++i) {
                        elem.setAttributeNodeNS((Attr)attrs.item(i).cloneNode(true));
                    }
                    break;
                }
                case 2: {
                    shallow = l.tempCur();
                    shallow.createAttr(n.getQName());
                    break;
                }
            }
            if (shallow != null) {
                clone = shallow.getDom();
                shallow.release();
            }
        }
        if (clone == null) {
            switch (n.nodeType()) {
                case 1:
                case 2:
                case 7:
                case 8:
                case 9:
                case 11: {
                    final Cur cClone = l.tempCur();
                    final Cur cSrc = n.tempCur();
                    cSrc.copyNode(cClone);
                    clone = cClone.getDom();
                    cClone.release();
                    cSrc.release();
                    break;
                }
                case 3:
                case 4: {
                    final Cur c = n.tempCur();
                    final CharNode cn = (n.nodeType() == 3) ? l.createTextNode() : l.createCdataNode();
                    cn.setChars(c.getChars(((CharNode)n)._cch), c._offSrc, c._cchSrc);
                    clone = cn;
                    c.release();
                    break;
                }
                case 5:
                case 6:
                case 10:
                case 12: {
                    throw new RuntimeException("Not impl");
                }
                default: {
                    throw new RuntimeException("Unknown kind");
                }
            }
        }
        return (Node)clone;
    }
    
    public static String _node_getLocalName(final Dom n) {
        if (!n.nodeCanHavePrefixUri()) {
            return null;
        }
        final QName name = n.getQName();
        return (name == null) ? "" : name.getLocalPart();
    }
    
    public static String _node_getNamespaceURI(final Dom n) {
        if (!n.nodeCanHavePrefixUri()) {
            return null;
        }
        final QName name = n.getQName();
        return (name == null) ? "" : name.getNamespaceURI();
    }
    
    public static void _node_setPrefix(final Dom n, final String prefix) {
        syncWrapVoid(n, p -> node_setPrefix(p, prefix));
    }
    
    public static void node_setPrefix(final Dom n, String prefix) {
        if (n.nodeType() == 1 || n.nodeType() == 2) {
            final Cur c = n.tempCur();
            final QName name = c.getName();
            final String uri = name.getNamespaceURI();
            final String local = name.getLocalPart();
            prefix = validatePrefix(prefix, uri, local, n.nodeType() == 2);
            c.setName(n.locale().makeQName(uri, local, prefix));
            c.release();
        }
        else {
            validatePrefix(prefix, "", "", false);
        }
    }
    
    public static String _node_getPrefix(final Dom n) {
        if (!n.nodeCanHavePrefixUri()) {
            return null;
        }
        final QName name = n.getQName();
        return (name == null) ? "" : name.getPrefix();
    }
    
    public static String _node_getNodeName(final Dom n) {
        switch (n.nodeType()) {
            case 4: {
                return "#cdata-section";
            }
            case 8: {
                return "#comment";
            }
            case 11: {
                return "#document-fragment";
            }
            case 9: {
                return "#document";
            }
            case 7: {
                return n.getQName().getLocalPart();
            }
            case 3: {
                return "#text";
            }
            case 1:
            case 2: {
                final QName name = n.getQName();
                final String prefix = name.getPrefix();
                return (prefix.length() == 0) ? name.getLocalPart() : (prefix + ":" + name.getLocalPart());
            }
            case 5:
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                throw new RuntimeException("Unknown node type");
            }
        }
    }
    
    public static short _node_getNodeType(final Dom n) {
        return (short)n.nodeType();
    }
    
    public static void _node_setNodeValue(final Dom n, final String nodeValue) {
        syncWrapVoid(n, p -> node_setNodeValue(p, nodeValue));
    }
    
    public static void node_setNodeValue(final Dom n, String nodeValue) {
        if (nodeValue == null) {
            nodeValue = "";
        }
        switch (n.nodeType()) {
            case 3:
            case 4: {
                final CharNode cn = (CharNode)n;
                final Cur c;
                if ((c = cn.tempCur()) != null) {
                    c.moveChars(null, cn._cch);
                    cn._cch = nodeValue.length();
                    c.insertString(nodeValue);
                    c.release();
                    break;
                }
                cn.setChars(nodeValue, 0, nodeValue.length());
                break;
            }
            case 2: {
                final NodeList children = ((Node)n).getChildNodes();
                while (children.getLength() > 1) {
                    node_removeChild(n, (Dom)children.item(1));
                }
                if (children.getLength() == 0) {
                    final TextNode tn = n.locale().createTextNode();
                    tn.setChars(nodeValue, 0, nodeValue.length());
                    node_insertBefore(n, tn, null);
                }
                else {
                    assert children.getLength() == 1;
                    children.item(0).setNodeValue(nodeValue);
                }
                if (((AttrXobj)n).isId()) {
                    final Document d = node_getOwnerDocument(n);
                    final String val = node_getNodeValue(n);
                    if (d instanceof DocumentXobj) {
                        final DocumentXobj dox = (DocumentXobj)d;
                        dox.removeIdElement(val);
                        dox.addIdElement(nodeValue, (Dom)attr_getOwnerElement(n));
                    }
                    break;
                }
                break;
            }
            case 7:
            case 8: {
                final Cur c2 = n.tempCur();
                c2.next();
                c2.getChars(-1);
                c2.moveChars(null, c2._cchSrc);
                c2.insertString(nodeValue);
                c2.release();
                break;
            }
        }
    }
    
    public static String _node_getNodeValue(final Dom n) {
        return syncWrapNoEnter(n, DomImpl::node_getNodeValue);
    }
    
    public static String node_getNodeValue(final Dom n) {
        String s = null;
        switch (n.nodeType()) {
            case 2:
            case 7:
            case 8: {
                s = ((Xobj)n).getValueAsString();
                break;
            }
            case 3:
            case 4: {
                assert n instanceof CharNode : "Text/CData should be a CharNode";
                final CharNode node = (CharNode)n;
                if (!(node.getObject() instanceof Xobj)) {
                    s = CharUtil.getString(node.getObject(), node._off, node._cch);
                    break;
                }
                final Xobj src = (Xobj)node.getObject();
                src.ensureOccupancy();
                final boolean isThisNodeAfterText = node.isNodeAftertext();
                if (isThisNodeAfterText) {
                    src._charNodesAfter = Cur.updateCharNodes(src._locale, src, src._charNodesAfter, src._cchAfter);
                    s = src.getCharsAfterAsString(node._off, node._cch);
                }
                else {
                    src._charNodesValue = Cur.updateCharNodes(src._locale, src, src._charNodesValue, src._cchValue);
                    s = src.getCharsValueAsString(node._off, node._cch);
                }
                break;
            }
        }
        return s;
    }
    
    public static Object _node_getUserData(final Dom n, final String key) {
        throw new DomLevel3NotImplemented();
    }
    
    public static Object _node_setUserData(final Dom n, final String key, final Object data, final UserDataHandler handler) {
        throw new DomLevel3NotImplemented();
    }
    
    public static Object _node_getFeature(final Dom n, final String feature, final String version) {
        throw new DomLevel3NotImplemented();
    }
    
    public static boolean _node_isEqualNode(final Dom n, final Node arg) {
        throw new DomLevel3NotImplemented();
    }
    
    public static boolean _node_isSameNode(final Dom n, final Node arg) {
        boolean ret;
        if (n instanceof CharNode) {
            ret = n.equals(arg);
        }
        else {
            if (!(n instanceof NodeXobj)) {
                throw new DomLevel3NotImplemented();
            }
            ret = ((NodeXobj)n).getDom().equals(arg);
        }
        return ret;
    }
    
    public static String _node_lookupNamespaceURI(final Dom n, final String prefix) {
        throw new DomLevel3NotImplemented();
    }
    
    public static boolean _node_isDefaultNamespace(final Dom n, final String namespaceURI) {
        throw new DomLevel3NotImplemented();
    }
    
    public static String _node_lookupPrefix(final Dom n, final String namespaceURI) {
        throw new DomLevel3NotImplemented();
    }
    
    public static void _node_setTextContent(final Dom n, final String textContent) {
        throw new DomLevel3NotImplemented();
    }
    
    public static String _node_getTextContent(final Dom n) {
        throw new DomLevel3NotImplemented();
    }
    
    public static short _node_compareDocumentPosition(final Dom n, final Node other) {
        if (!(n instanceof Node)) {
            return 32;
        }
        final Iterator<Node> nAncIter = ancestorAndSelf((Node)n).iterator();
        final Iterator<Node> oAncIter = ancestorAndSelf(other).iterator();
        boolean isFirst = true;
        boolean isEqual;
        Node nAnc;
        Node oAnc;
        do {
            nAnc = nAncIter.next();
            oAnc = oAncIter.next();
            isEqual = Objects.equals(nAnc, oAnc);
            if (isFirst && !isEqual) {
                return 1;
            }
            isFirst = false;
        } while (isEqual && nAncIter.hasNext() && oAncIter.hasNext());
        if (isEqual) {
            return (short)(nAncIter.hasNext() ? 10 : (oAncIter.hasNext() ? 20 : 32));
        }
        Node prevSib = nAnc;
        while ((prevSib = prevSib.getPreviousSibling()) != null) {
            if (Objects.equals(prevSib, oAnc)) {
                return 2;
            }
        }
        return 4;
    }
    
    private static List<Node> ancestorAndSelf(final Node node) {
        final LinkedList<Node> nodes = new LinkedList<Node>();
        Node n = node;
        do {
            nodes.addFirst(n);
            n = n.getParentNode();
        } while (n != null);
        return nodes;
    }
    
    public static String _node_getBaseURI(final Dom n) {
        throw new DomLevel3NotImplemented();
    }
    
    public static Node _childNodes_item(final Dom n, final int i) {
        return (i == 0) ? _node_getFirstChild(n) : syncWrapNoEnter(n, p -> childNodes_item(p, i));
    }
    
    public static Node childNodes_item(final Dom n, final int i) {
        if (i < 0) {
            return null;
        }
        switch (n.nodeType()) {
            case 3:
            case 4:
            case 7:
            case 8: {
                return null;
            }
            case 5: {
                throw new RuntimeException("Not impl");
            }
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                if (i == 0) {
                    return node_getFirstChild(n);
                }
                return (Node)n.locale().findDomNthChild(n, i);
            }
        }
    }
    
    public static int _childNodes_getLength(final Dom n) {
        assert n instanceof Xobj;
        final Xobj node = (Xobj)n;
        final int count;
        if (!node.isVacant() && (count = node.getDomZeroOneChildren()) < 2) {
            return count;
        }
        return syncWrapNoEnter(n, DomImpl::childNodes_getLength);
    }
    
    public static int childNodes_getLength(final Dom n) {
        switch (n.nodeType()) {
            case 3:
            case 4:
            case 7:
            case 8: {
                return 0;
            }
            case 5: {
                throw new RuntimeException("Not impl");
            }
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                assert n instanceof Xobj;
                final Xobj node = (Xobj)n;
                node.ensureOccupancy();
                final int count;
                if ((count = node.getDomZeroOneChildren()) < 2) {
                    return count;
                }
                return n.locale().domLength(n);
            }
        }
    }
    
    public static String _element_getTagName(final Dom e) {
        return _node_getNodeName(e);
    }
    
    public static Attr _element_getAttributeNode(final Dom e, final String name) {
        return (Attr)_attributes_getNamedItem(e, name);
    }
    
    public static Attr _element_getAttributeNodeNS(final Dom e, final String uri, final String local) {
        return (Attr)_attributes_getNamedItemNS(e, uri, local);
    }
    
    public static Attr _element_setAttributeNode(final Dom e, final Attr newAttr) {
        return (Attr)_attributes_setNamedItem(e, newAttr);
    }
    
    public static Attr _element_setAttributeNodeNS(final Dom e, final Attr newAttr) {
        return (Attr)_attributes_setNamedItemNS(e, newAttr);
    }
    
    public static String _element_getAttribute(final Dom e, final String name) {
        final Node a = _attributes_getNamedItem(e, name);
        return (a == null) ? "" : a.getNodeValue();
    }
    
    public static String _element_getAttributeNS(final Dom e, final String uri, final String local) {
        final Node a = _attributes_getNamedItemNS(e, uri, local);
        return (a == null) ? "" : a.getNodeValue();
    }
    
    public static boolean _element_hasAttribute(final Dom e, final String name) {
        return _attributes_getNamedItem(e, name) != null;
    }
    
    public static boolean _element_hasAttributeNS(final Dom e, final String uri, final String local) {
        return _attributes_getNamedItemNS(e, uri, local) != null;
    }
    
    public static void _element_removeAttribute(final Dom e, final String name) {
        try {
            _attributes_removeNamedItem(e, name);
        }
        catch (final NotFoundErr notFoundErr) {}
    }
    
    public static void _element_removeAttributeNS(final Dom e, final String uri, final String local) {
        try {
            _attributes_removeNamedItemNS(e, uri, local);
        }
        catch (final NotFoundErr notFoundErr) {}
    }
    
    public static Attr _element_removeAttributeNode(final Dom e, final Attr oldAttr) {
        if (oldAttr == null) {
            throw new NotFoundErr("Attribute to remove is null");
        }
        if (oldAttr.getOwnerElement() != e) {
            throw new NotFoundErr("Attribute to remove does not belong to this element");
        }
        return (Attr)_attributes_removeNamedItem(e, oldAttr.getNodeName());
    }
    
    public static void _element_setAttribute(final Dom e, final String name, final String value) {
        syncWrapVoid(e, p -> element_setAttribute(p, name, value));
    }
    
    public static void element_setAttribute(final Dom e, final String name, final String value) {
        Node a = attributes_getNamedItem(e, name);
        if (a == null) {
            final Dom e2 = (Dom)node_getOwnerDocument(e);
            if (e2 == null) {
                throw new NotFoundErr("Document element can't be determined.");
            }
            a = document_createAttribute(e2, name);
            attributes_setNamedItem(e, (Dom)a);
        }
        node_setNodeValue((Dom)a, value);
    }
    
    public static void _element_setAttributeNS(final Dom e, final String uri, final String qname, final String value) {
        syncWrapVoid(e, p -> element_setAttributeNS(p, uri, qname, value));
    }
    
    public static void element_setAttributeNS(final Dom e, final String uri, final String qname, final String value) {
        validateQualifiedName(qname, uri, true);
        final QName name = e.locale().makeQualifiedQName(uri, qname);
        final String local = name.getLocalPart();
        final String prefix = validatePrefix(name.getPrefix(), uri, local, true);
        Node a = attributes_getNamedItemNS(e, uri, local);
        if (a == null) {
            a = document_createAttributeNS((Dom)node_getOwnerDocument(e), uri, local);
            attributes_setNamedItemNS(e, (Dom)a);
        }
        node_setPrefix((Dom)a, prefix);
        node_setNodeValue((Dom)a, value);
    }
    
    public static NodeList _element_getElementsByTagName(final Dom e, final String name) {
        return syncWrap(e, p -> element_getElementsByTagName(p, name));
    }
    
    public static NodeList element_getElementsByTagName(final Dom e, final String name) {
        return new ElementsByTagNameNodeList(e, name);
    }
    
    public static NodeList _element_getElementsByTagNameNS(final Dom e, final String uri, final String local) {
        return syncWrap(e, p -> element_getElementsByTagNameNS(p, uri, local));
    }
    
    public static NodeList element_getElementsByTagNameNS(final Dom e, final String uri, final String local) {
        return new ElementsByTagNameNSNodeList(e, uri, local);
    }
    
    public static int _attributes_getLength(final Dom e) {
        return syncWrap(e, DomImpl::attributes_getLength);
    }
    
    public static int attributes_getLength(final Dom e) {
        int n = 0;
        final Cur c = e.tempCur();
        while (c.toNextAttr()) {
            ++n;
        }
        c.release();
        return n;
    }
    
    public static Node _attributes_setNamedItem(final Dom e, final Node attr) {
        final Locale l = e.locale();
        if (attr == null) {
            throw new IllegalArgumentException("Attr to set is null");
        }
        final Dom a;
        if (!(attr instanceof Dom) || (a = (Dom)attr).locale() != l) {
            throw new WrongDocumentErr("Attr to set is from another document");
        }
        return syncWrap(e, p -> attributes_setNamedItem(p, a));
    }
    
    public static Node attributes_setNamedItem(final Dom e, final Dom a) {
        if (attr_getOwnerElement(a) != null) {
            throw new InuseAttributeError();
        }
        if (a.nodeType() != 2) {
            throw new HierarchyRequestErr("Node is not an attribute");
        }
        final String name = _node_getNodeName(a);
        Dom oldAttr = null;
        final Cur c = e.tempCur();
        while (c.toNextAttr()) {
            final Dom aa = c.getDom();
            if (_node_getNodeName(aa).equals(name)) {
                if (oldAttr == null) {
                    oldAttr = aa;
                }
                else {
                    removeNode(aa);
                    c.toPrevAttr();
                }
            }
        }
        if (oldAttr == null) {
            c.moveToDom(e);
            c.next();
            Cur.moveNode((Xobj)a, c);
        }
        else {
            c.moveToDom(oldAttr);
            Cur.moveNode((Xobj)a, c);
            removeNode(oldAttr);
        }
        c.release();
        return (Node)oldAttr;
    }
    
    public static Node _attributes_getNamedItem(final Dom e, final String name) {
        return syncWrap(e, p -> attributes_getNamedItem(e, name));
    }
    
    public static Node attributes_getNamedItem(final Dom e, final String name) {
        Dom a = null;
        final Cur c = e.tempCur();
        while (c.toNextAttr()) {
            final Dom d = c.getDom();
            if (_node_getNodeName(d).equals(name)) {
                a = d;
                break;
            }
        }
        c.release();
        return (Node)a;
    }
    
    public static Node _attributes_getNamedItemNS(final Dom e, final String uri, final String local) {
        return syncWrap(e, p -> attributes_getNamedItemNS(p, uri, local));
    }
    
    public static Node attributes_getNamedItemNS(final Dom e, String uri, final String local) {
        if (uri == null) {
            uri = "";
        }
        Dom a = null;
        final Cur c = e.tempCur();
        while (c.toNextAttr()) {
            final Dom d = c.getDom();
            final QName n = d.getQName();
            if (n.getNamespaceURI().equals(uri) && n.getLocalPart().equals(local)) {
                a = d;
                break;
            }
        }
        c.release();
        return (Node)a;
    }
    
    public static Node _attributes_removeNamedItem(final Dom e, final String name) {
        return syncWrap(e, p -> attributes_removeNamedItem(p, name));
    }
    
    public static Node attributes_removeNamedItem(final Dom e, final String name) {
        Dom oldAttr = null;
        final Cur c = e.tempCur();
        while (c.toNextAttr()) {
            final Dom aa = c.getDom();
            if (_node_getNodeName(aa).equals(name)) {
                if (oldAttr == null) {
                    oldAttr = aa;
                }
                if (((AttrXobj)aa).isId()) {
                    final Node d = node_getOwnerDocument(aa);
                    final String val = node_getNodeValue(aa);
                    if (d instanceof DocumentXobj) {
                        ((DocumentXobj)d).removeIdElement(val);
                    }
                }
                removeNode(aa);
                c.toPrevAttr();
            }
        }
        c.release();
        if (oldAttr == null) {
            throw new NotFoundErr("Named item not found: " + name);
        }
        return (Node)oldAttr;
    }
    
    public static Node _attributes_removeNamedItemNS(final Dom e, final String uri, final String local) {
        return syncWrap(e, p -> attributes_removeNamedItemNS(p, uri, local));
    }
    
    public static Node attributes_removeNamedItemNS(final Dom e, String uri, final String local) {
        if (uri == null) {
            uri = "";
        }
        Dom oldAttr = null;
        final Cur c = e.tempCur();
        while (c.toNextAttr()) {
            final Dom aa = c.getDom();
            final QName qn = aa.getQName();
            if (qn.getNamespaceURI().equals(uri) && qn.getLocalPart().equals(local)) {
                if (oldAttr == null) {
                    oldAttr = aa;
                }
                if (((AttrXobj)aa).isId()) {
                    final Node d = node_getOwnerDocument(aa);
                    final String val = node_getNodeValue(aa);
                    if (d instanceof DocumentXobj) {
                        ((DocumentXobj)d).removeIdElement(val);
                    }
                }
                removeNode(aa);
                c.toPrevAttr();
            }
        }
        c.release();
        if (oldAttr == null) {
            throw new NotFoundErr("Named item not found: uri=" + uri + ", local=" + local);
        }
        return (Node)oldAttr;
    }
    
    public static Node _attributes_setNamedItemNS(final Dom e, final Node attr) {
        final Locale l = e.locale();
        if (attr == null) {
            throw new IllegalArgumentException("Attr to set is null");
        }
        final Dom a;
        if (!(attr instanceof Dom) || (a = (Dom)attr).locale() != l) {
            throw new WrongDocumentErr("Attr to set is from another document");
        }
        return syncWrap(e, p -> attributes_setNamedItemNS(p, a));
    }
    
    public static Node attributes_setNamedItemNS(final Dom e, final Dom a) {
        final Node owner = attr_getOwnerElement(a);
        if (owner == e) {
            return (Node)a;
        }
        if (owner != null) {
            throw new InuseAttributeError();
        }
        if (a.nodeType() != 2) {
            throw new HierarchyRequestErr("Node is not an attribute");
        }
        final QName name = a.getQName();
        Dom oldAttr = null;
        final Cur c = e.tempCur();
        while (c.toNextAttr()) {
            final Dom aa = c.getDom();
            if (aa.getQName().equals(name)) {
                if (oldAttr == null) {
                    oldAttr = aa;
                }
                else {
                    removeNode(aa);
                    c.toPrevAttr();
                }
            }
        }
        if (oldAttr == null) {
            c.moveToDom(e);
            c.next();
            Cur.moveNode((Xobj)a, c);
        }
        else {
            c.moveToDom(oldAttr);
            Cur.moveNode((Xobj)a, c);
            removeNode(oldAttr);
        }
        c.release();
        return (Node)oldAttr;
    }
    
    public static Node _attributes_item(final Dom e, final int index) {
        return syncWrap(e, p -> attributes_item(p, index));
    }
    
    public static Node attributes_item(final Dom e, int index) {
        if (index < 0) {
            return null;
        }
        final Cur c = e.tempCur();
        Dom a = null;
        while (c.toNextAttr()) {
            if (index-- == 0) {
                a = c.getDom();
                break;
            }
        }
        c.release();
        return (Node)a;
    }
    
    public static String _processingInstruction_getData(final Dom p) {
        return _node_getNodeValue(p);
    }
    
    public static String _processingInstruction_getTarget(final Dom p) {
        return _node_getNodeName(p);
    }
    
    public static void _processingInstruction_setData(final Dom p, final String data) {
        _node_setNodeValue(p, data);
    }
    
    public static boolean _attr_getSpecified(final Dom a) {
        return true;
    }
    
    public static Element _attr_getOwnerElement(final Dom a) {
        return syncWrap(a, DomImpl::attr_getOwnerElement);
    }
    
    public static Element attr_getOwnerElement(final Dom n) {
        final Cur c = n.tempCur();
        if (!c.toParentRaw()) {
            c.release();
            return null;
        }
        final Dom p = c.getDom();
        c.release();
        return (Element)p;
    }
    
    public static void _characterData_appendData(final Dom cd, final String arg) {
        if (arg != null && arg.length() != 0) {
            _node_setNodeValue(cd, _node_getNodeValue(cd) + arg);
        }
    }
    
    public static void _characterData_deleteData(final Dom c, final int offset, int count) {
        final String s = _characterData_getData(c);
        if (offset < 0 || offset > s.length() || count < 0) {
            throw new IndexSizeError();
        }
        if (offset + count > s.length()) {
            count = s.length() - offset;
        }
        if (count > 0) {
            _characterData_setData(c, s.substring(0, offset) + s.substring(offset + count));
        }
    }
    
    public static String _characterData_getData(final Dom c) {
        return _node_getNodeValue(c);
    }
    
    public static int _characterData_getLength(final Dom c) {
        return _characterData_getData(c).length();
    }
    
    public static void _characterData_insertData(final Dom c, final int offset, final String arg) {
        final String s = _characterData_getData(c);
        if (offset < 0 || offset > s.length()) {
            throw new IndexSizeError();
        }
        if (arg != null && arg.length() > 0) {
            _characterData_setData(c, s.substring(0, offset) + arg + s.substring(offset));
        }
    }
    
    public static void _characterData_replaceData(final Dom c, final int offset, int count, final String arg) {
        final String s = _characterData_getData(c);
        if (offset < 0 || offset > s.length() || count < 0) {
            throw new IndexSizeError();
        }
        if (offset + count > s.length()) {
            count = s.length() - offset;
        }
        if (count > 0) {
            _characterData_setData(c, s.substring(0, offset) + ((arg == null) ? "" : arg) + s.substring(offset + count));
        }
    }
    
    public static void _characterData_setData(final Dom c, final String data) {
        _node_setNodeValue(c, data);
    }
    
    public static String _characterData_substringData(final Dom c, final int offset, int count) {
        final String s = _characterData_getData(c);
        if (offset < 0 || offset > s.length() || count < 0) {
            throw new IndexSizeError();
        }
        if (offset + count > s.length()) {
            count = s.length() - offset;
        }
        return s.substring(offset, offset + count);
    }
    
    public static Text _text_splitText(final Dom t, final int offset) {
        assert t.nodeType() == 3;
        final String s = _characterData_getData(t);
        if (offset < 0 || offset > s.length()) {
            throw new IndexSizeError();
        }
        _characterData_deleteData(t, offset, s.length() - offset);
        final Dom t2 = (Dom)_document_createTextNode(t, s.substring(offset));
        final Dom p = (Dom)_node_getParentNode(t);
        if (p != null) {
            _node_insertBefore(p, (Node)t2, _node_getNextSibling(t));
            t.locale().invalidateDomCaches(p);
        }
        return (Text)t2;
    }
    
    public static String _text_getWholeText(final Dom t) {
        throw new DomLevel3NotImplemented();
    }
    
    public static boolean _text_isElementContentWhitespace(final Dom t) {
        throw new DomLevel3NotImplemented();
    }
    
    public static Text _text_replaceWholeText(final Dom t, final String content) {
        throw new DomLevel3NotImplemented();
    }
    
    public static XMLStreamReader _getXmlStreamReader(final Dom n) {
        return syncWrap(n, DomImpl::getXmlStreamReader);
    }
    
    public static XMLStreamReader getXmlStreamReader(final Dom n) {
        XMLStreamReader xs = null;
        switch (n.nodeType()) {
            case 1:
            case 2:
            case 7:
            case 8:
            case 9:
            case 11: {
                final Cur c = n.tempCur();
                xs = Jsr173.newXmlStreamReader(c, null);
                c.release();
                break;
            }
            case 3:
            case 4: {
                final CharNode cn = (CharNode)n;
                Cur c2;
                if ((c2 = cn.tempCur()) == null) {
                    c2 = n.locale().tempCur();
                    xs = Jsr173.newXmlStreamReader(c2, cn.getObject(), cn._off, cn._cch);
                }
                else {
                    xs = Jsr173.newXmlStreamReader(c2, c2.getChars(cn._cch), c2._offSrc, c2._cchSrc);
                }
                c2.release();
                break;
            }
            case 5:
            case 6:
            case 10:
            case 12: {
                throw new RuntimeException("Not impl");
            }
            default: {
                throw new RuntimeException("Unknown kind");
            }
        }
        return xs;
    }
    
    public static XmlCursor _getXmlCursor(final Dom n) {
        return syncWrap(n, DomImpl::getXmlCursor);
    }
    
    public static XmlCursor getXmlCursor(final Dom n) {
        final Cur c = n.tempCur();
        final Cursor xc = new Cursor(c);
        c.release();
        return xc;
    }
    
    public static XmlObject _getXmlObject(final Dom n) {
        return syncWrap(n, DomImpl::getXmlObject);
    }
    
    public static XmlObject getXmlObject(final Dom n) {
        final Cur c = n.tempCur();
        final XmlObject x = c.getObject();
        c.release();
        return x;
    }
    
    public static boolean _soapText_isComment(final Dom n) {
        final org.apache.xmlbeans.impl.soap.Text text = (org.apache.xmlbeans.impl.soap.Text)n;
        return syncWrap(n, p -> p.locale()._saaj.soapText_isComment(text));
    }
    
    public static void _soapNode_detachNode(final Dom n) {
        final org.apache.xmlbeans.impl.soap.Node node = (org.apache.xmlbeans.impl.soap.Node)n;
        syncWrapVoid(n, p -> p.locale()._saaj.soapNode_detachNode(node));
    }
    
    public static void _soapNode_recycleNode(final Dom n) {
        final org.apache.xmlbeans.impl.soap.Node node = (org.apache.xmlbeans.impl.soap.Node)n;
        syncWrapVoid(n, p -> p.locale()._saaj.soapNode_recycleNode(node));
    }
    
    public static String _soapNode_getValue(final Dom n) {
        final org.apache.xmlbeans.impl.soap.Node node = (org.apache.xmlbeans.impl.soap.Node)n;
        return syncWrap(n, p -> p.locale()._saaj.soapNode_getValue(node));
    }
    
    public static void _soapNode_setValue(final Dom n, final String value) {
        final org.apache.xmlbeans.impl.soap.Node node = (org.apache.xmlbeans.impl.soap.Node)n;
        syncWrapVoid(n, p -> p.locale()._saaj.soapNode_setValue(node, value));
    }
    
    public static SOAPElement _soapNode_getParentElement(final Dom n) {
        final org.apache.xmlbeans.impl.soap.Node node = (org.apache.xmlbeans.impl.soap.Node)n;
        return syncWrap(n, p -> p.locale()._saaj.soapNode_getParentElement(node));
    }
    
    public static void _soapNode_setParentElement(final Dom n, final SOAPElement p) {
        final org.apache.xmlbeans.impl.soap.Node node = (org.apache.xmlbeans.impl.soap.Node)n;
        syncWrapVoid(n, x -> x.locale()._saaj.soapNode_setParentElement(node, p));
    }
    
    public static void _soapElement_removeContents(final Dom d) {
        final SOAPElement se = (SOAPElement)d;
        syncWrapVoid(d, x -> x.locale()._saaj.soapElement_removeContents(se));
    }
    
    public static String _soapElement_getEncodingStyle(final Dom d) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getEncodingStyle(se));
    }
    
    public static void _soapElement_setEncodingStyle(final Dom d, final String encodingStyle) {
        final SOAPElement se = (SOAPElement)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapElement_setEncodingStyle(se, encodingStyle));
    }
    
    public static boolean _soapElement_removeNamespaceDeclaration(final Dom d, final String prefix) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_removeNamespaceDeclaration(se, prefix));
    }
    
    public static Iterator _soapElement_getAllAttributes(final Dom d) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getAllAttributes(se));
    }
    
    public static Iterator _soapElement_getChildElements(final Dom d) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getChildElements(se));
    }
    
    public static Iterator _soapElement_getNamespacePrefixes(final Dom d) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getNamespacePrefixes(se));
    }
    
    public static SOAPElement _soapElement_addAttribute(final Dom d, final Name name, final String value) throws SOAPException {
        final SOAPElement se = (SOAPElement)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapElement_addAttribute(se, name, value));
    }
    
    public static SOAPElement _soapElement_addChildElement(final Dom d, final SOAPElement oldChild) throws SOAPException {
        final SOAPElement se = (SOAPElement)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapElement_addChildElement(se, oldChild));
    }
    
    public static SOAPElement _soapElement_addChildElement(final Dom d, final Name name) throws SOAPException {
        final SOAPElement se = (SOAPElement)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapElement_addChildElement(se, name));
    }
    
    public static SOAPElement _soapElement_addChildElement(final Dom d, final String localName) throws SOAPException {
        final SOAPElement se = (SOAPElement)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapElement_addChildElement(se, localName));
    }
    
    public static SOAPElement _soapElement_addChildElement(final Dom d, final String localName, final String prefix) throws SOAPException {
        final SOAPElement se = (SOAPElement)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapElement_addChildElement(se, localName, prefix));
    }
    
    public static SOAPElement _soapElement_addChildElement(final Dom d, final String localName, final String prefix, final String uri) throws SOAPException {
        final SOAPElement se = (SOAPElement)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapElement_addChildElement(se, localName, prefix, uri));
    }
    
    public static SOAPElement _soapElement_addNamespaceDeclaration(final Dom d, final String prefix, final String uri) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_addNamespaceDeclaration(se, prefix, uri));
    }
    
    public static SOAPElement _soapElement_addTextNode(final Dom d, final String data) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_addTextNode(se, data));
    }
    
    public static String _soapElement_getAttributeValue(final Dom d, final Name name) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getAttributeValue(se, name));
    }
    
    public static Iterator _soapElement_getChildElements(final Dom d, final Name name) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getChildElements(se, name));
    }
    
    public static Name _soapElement_getElementName(final Dom d) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getElementName(se));
    }
    
    public static String _soapElement_getNamespaceURI(final Dom d, final String prefix) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getNamespaceURI(se, prefix));
    }
    
    public static Iterator _soapElement_getVisibleNamespacePrefixes(final Dom d) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_getVisibleNamespacePrefixes(se));
    }
    
    public static boolean _soapElement_removeAttribute(final Dom d, final Name name) {
        final SOAPElement se = (SOAPElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapElement_removeAttribute(se, name));
    }
    
    public static SOAPBody _soapEnvelope_addBody(final Dom d) throws SOAPException {
        final SOAPEnvelope se = (SOAPEnvelope)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapEnvelope_addBody(se));
    }
    
    public static SOAPBody _soapEnvelope_getBody(final Dom d) throws SOAPException {
        final SOAPEnvelope se = (SOAPEnvelope)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapEnvelope_getBody(se));
    }
    
    public static SOAPHeader _soapEnvelope_getHeader(final Dom d) throws SOAPException {
        final SOAPEnvelope se = (SOAPEnvelope)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapEnvelope_getHeader(se));
    }
    
    public static SOAPHeader _soapEnvelope_addHeader(final Dom d) throws SOAPException {
        final SOAPEnvelope se = (SOAPEnvelope)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapEnvelope_addHeader(se));
    }
    
    public static Name _soapEnvelope_createName(final Dom d, final String localName) {
        final SOAPEnvelope se = (SOAPEnvelope)d;
        return syncWrap(d, p -> p.locale()._saaj.soapEnvelope_createName(se, localName));
    }
    
    public static Name _soapEnvelope_createName(final Dom d, final String localName, final String prefix, final String namespaceURI) {
        final SOAPEnvelope se = (SOAPEnvelope)d;
        return syncWrap(d, p -> p.locale()._saaj.soapEnvelope_createName(se, localName, prefix, namespaceURI));
    }
    
    public static Iterator soapHeader_examineAllHeaderElements(final Dom d) {
        final SOAPHeader sh = (SOAPHeader)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeader_examineAllHeaderElements(sh));
    }
    
    public static Iterator soapHeader_extractAllHeaderElements(final Dom d) {
        final SOAPHeader sh = (SOAPHeader)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeader_extractAllHeaderElements(sh));
    }
    
    public static Iterator soapHeader_examineHeaderElements(final Dom d, final String actor) {
        final SOAPHeader sh = (SOAPHeader)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeader_examineHeaderElements(sh, actor));
    }
    
    public static Iterator soapHeader_examineMustUnderstandHeaderElements(final Dom d, final String mustUnderstandString) {
        final SOAPHeader sh = (SOAPHeader)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeader_examineMustUnderstandHeaderElements(sh, mustUnderstandString));
    }
    
    public static Iterator soapHeader_extractHeaderElements(final Dom d, final String actor) {
        final SOAPHeader sh = (SOAPHeader)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeader_extractHeaderElements(sh, actor));
    }
    
    public static SOAPHeaderElement soapHeader_addHeaderElement(final Dom d, final Name name) {
        final SOAPHeader sh = (SOAPHeader)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeader_addHeaderElement(sh, name));
    }
    
    public static boolean soapBody_hasFault(final Dom d) {
        final SOAPBody sb = (SOAPBody)d;
        return syncWrap(d, p -> p.locale()._saaj.soapBody_hasFault(sb));
    }
    
    public static SOAPFault soapBody_addFault(final Dom d) throws SOAPException {
        final SOAPBody sb = (SOAPBody)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapBody_addFault(sb));
    }
    
    public static SOAPFault soapBody_getFault(final Dom d) {
        final SOAPBody sb = (SOAPBody)d;
        return syncWrap(d, p -> p.locale()._saaj.soapBody_getFault(sb));
    }
    
    public static SOAPBodyElement soapBody_addBodyElement(final Dom d, final Name name) {
        final SOAPBody sb = (SOAPBody)d;
        return syncWrap(d, p -> p.locale()._saaj.soapBody_addBodyElement(sb, name));
    }
    
    public static SOAPBodyElement soapBody_addDocument(final Dom d, final Document document) {
        final SOAPBody sb = (SOAPBody)d;
        return syncWrap(d, p -> p.locale()._saaj.soapBody_addDocument(sb, document));
    }
    
    public static SOAPFault soapBody_addFault(final Dom d, final Name name, final String s) throws SOAPException {
        final SOAPBody sb = (SOAPBody)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapBody_addFault(sb, name, s));
    }
    
    public static SOAPFault soapBody_addFault(final Dom d, final Name faultCode, final String faultString, final java.util.Locale locale) throws SOAPException {
        final SOAPBody sb = (SOAPBody)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapBody_addFault(sb, faultCode, faultString, locale));
    }
    
    public static void soapFault_setFaultString(final Dom d, final String faultString) {
        final SOAPFault sf = (SOAPFault)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapFault_setFaultString(sf, faultString));
    }
    
    public static void soapFault_setFaultString(final Dom d, final String faultString, final java.util.Locale locale) {
        final SOAPFault sf = (SOAPFault)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapFault_setFaultString(sf, faultString, locale));
    }
    
    public static void soapFault_setFaultCode(final Dom d, final Name faultCodeName) throws SOAPException {
        final SOAPFault sf = (SOAPFault)d;
        syncWrapEx(d, () -> {
            d.locale()._saaj.soapFault_setFaultCode(sf, faultCodeName);
            return null;
        });
    }
    
    public static void soapFault_setFaultActor(final Dom d, final String faultActorString) {
        final SOAPFault sf = (SOAPFault)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapFault_setFaultActor(sf, faultActorString));
    }
    
    public static String soapFault_getFaultActor(final Dom d) {
        final SOAPFault sf = (SOAPFault)d;
        return syncWrap(d, p -> p.locale()._saaj.soapFault_getFaultActor(sf));
    }
    
    public static String soapFault_getFaultCode(final Dom d) {
        final SOAPFault sf = (SOAPFault)d;
        return syncWrap(d, p -> p.locale()._saaj.soapFault_getFaultCode(sf));
    }
    
    public static void soapFault_setFaultCode(final Dom d, final String faultCode) throws SOAPException {
        final SOAPFault sf = (SOAPFault)d;
        syncWrapEx(d, () -> {
            d.locale()._saaj.soapFault_setFaultCode(sf, faultCode);
            return null;
        });
    }
    
    public static java.util.Locale soapFault_getFaultStringLocale(final Dom d) {
        final SOAPFault sf = (SOAPFault)d;
        return syncWrap(d, p -> p.locale()._saaj.soapFault_getFaultStringLocale(sf));
    }
    
    public static Name soapFault_getFaultCodeAsName(final Dom d) {
        final SOAPFault sf = (SOAPFault)d;
        return syncWrap(d, p -> p.locale()._saaj.soapFault_getFaultCodeAsName(sf));
    }
    
    public static String soapFault_getFaultString(final Dom d) {
        final SOAPFault sf = (SOAPFault)d;
        return syncWrap(d, p -> p.locale()._saaj.soapFault_getFaultString(sf));
    }
    
    public static Detail soapFault_addDetail(final Dom d) throws SOAPException {
        final SOAPFault sf = (SOAPFault)d;
        return syncWrapEx(d, () -> d.locale()._saaj.soapFault_addDetail(sf));
    }
    
    public static Detail soapFault_getDetail(final Dom d) {
        final SOAPFault sf = (SOAPFault)d;
        return syncWrap(d, p -> p.locale()._saaj.soapFault_getDetail(sf));
    }
    
    public static void soapHeaderElement_setMustUnderstand(final Dom d, final boolean mustUnderstand) {
        final SOAPHeaderElement she = (SOAPHeaderElement)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapHeaderElement_setMustUnderstand(she, mustUnderstand));
    }
    
    public static boolean soapHeaderElement_getMustUnderstand(final Dom d) {
        final SOAPHeaderElement she = (SOAPHeaderElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeaderElement_getMustUnderstand(she));
    }
    
    public static void soapHeaderElement_setActor(final Dom d, final String actor) {
        final SOAPHeaderElement she = (SOAPHeaderElement)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapHeaderElement_setActor(she, actor));
    }
    
    public static String soapHeaderElement_getActor(final Dom d) {
        final SOAPHeaderElement she = (SOAPHeaderElement)d;
        return syncWrap(d, p -> p.locale()._saaj.soapHeaderElement_getActor(she));
    }
    
    public static DetailEntry detail_addDetailEntry(final Dom d, final Name name) {
        final Detail detail = (Detail)d;
        return syncWrap(d, p -> p.locale()._saaj.detail_addDetailEntry(detail, name));
    }
    
    public static Iterator detail_getDetailEntries(final Dom d) {
        final Detail detail = (Detail)d;
        return syncWrap(d, p -> p.locale()._saaj.detail_getDetailEntries(detail));
    }
    
    public static void _soapPart_removeAllMimeHeaders(final Dom d) {
        final SOAPPart sp = (SOAPPart)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapPart_removeAllMimeHeaders(sp));
    }
    
    public static void _soapPart_removeMimeHeader(final Dom d, final String name) {
        final SOAPPart sp = (SOAPPart)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapPart_removeMimeHeader(sp, name));
    }
    
    public static Iterator _soapPart_getAllMimeHeaders(final Dom d) {
        final SOAPPart sp = (SOAPPart)d;
        return syncWrap(d, p -> p.locale()._saaj.soapPart_getAllMimeHeaders(sp));
    }
    
    public static SOAPEnvelope _soapPart_getEnvelope(final Dom d) {
        final SOAPPart sp = (SOAPPart)d;
        return syncWrap(d, p -> p.locale()._saaj.soapPart_getEnvelope(sp));
    }
    
    public static Source _soapPart_getContent(final Dom d) {
        final SOAPPart sp = (SOAPPart)d;
        return syncWrap(d, p -> p.locale()._saaj.soapPart_getContent(sp));
    }
    
    public static void _soapPart_setContent(final Dom d, final Source source) {
        final SOAPPart sp = (SOAPPart)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapPart_setContent(sp, source));
    }
    
    public static String[] _soapPart_getMimeHeader(final Dom d, final String name) {
        final SOAPPart sp = (SOAPPart)d;
        return syncWrap(d, p -> p.locale()._saaj.soapPart_getMimeHeader(sp, name));
    }
    
    public static void _soapPart_addMimeHeader(final Dom d, final String name, final String value) {
        final SOAPPart sp = (SOAPPart)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapPart_addMimeHeader(sp, name, value));
    }
    
    public static void _soapPart_setMimeHeader(final Dom d, final String name, final String value) {
        final SOAPPart sp = (SOAPPart)d;
        syncWrapVoid(d, p -> p.locale()._saaj.soapPart_setMimeHeader(sp, name, value));
    }
    
    public static Iterator _soapPart_getMatchingMimeHeaders(final Dom d, final String[] names) {
        final SOAPPart sp = (SOAPPart)d;
        return syncWrap(d, p -> p.locale()._saaj.soapPart_getMatchingMimeHeaders(sp, names));
    }
    
    public static Iterator _soapPart_getNonMatchingMimeHeaders(final Dom d, final String[] names) {
        final SOAPPart sp = (SOAPPart)d;
        return syncWrap(d, p -> p.locale()._saaj.soapPart_getNonMatchingMimeHeaders(sp, names));
    }
    
    public static void saajCallback_setSaajData(final Dom d, final Object o) {
        syncWrapVoid(d, p -> impl_saajCallback_setSaajData(p, o));
    }
    
    public static void impl_saajCallback_setSaajData(final Dom d, final Object o) {
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.moveToDom(d);
        SaajData sd = null;
        if (o != null) {
            sd = (SaajData)c.getBookmark(SaajData.class);
            if (sd == null) {
                sd = new SaajData();
            }
            sd._obj = o;
        }
        c.setBookmark(SaajData.class, sd);
        c.release();
    }
    
    public static Object saajCallback_getSaajData(final Dom d) {
        return syncWrap(d, DomImpl::impl_saajCallback_getSaajData);
    }
    
    public static Object impl_saajCallback_getSaajData(final Dom d) {
        final Locale l = d.locale();
        final Cur c = l.tempCur();
        c.moveToDom(d);
        final SaajData sd = (SaajData)c.getBookmark(SaajData.class);
        final Object o = (sd == null) ? null : sd._obj;
        c.release();
        return o;
    }
    
    public static Element saajCallback_createSoapElement(final Dom d, final QName name, final QName parentName) {
        return syncWrap(d, p -> impl_saajCallback_createSoapElement(p, name, parentName));
    }
    
    public static Element impl_saajCallback_createSoapElement(final Dom d, final QName name, final QName parentName) {
        final Cur c = d.locale().tempCur();
        c.createElement(name, parentName);
        final Dom e = c.getDom();
        c.release();
        return (Element)e;
    }
    
    public static Element saajCallback_importSoapElement(final Dom d, final Element elem, final boolean deep, final QName parentName) {
        return syncWrap(d, p -> impl_saajCallback_importSoapElement(p, elem, deep, parentName));
    }
    
    public static Element impl_saajCallback_importSoapElement(final Dom d, final Element elem, final boolean deep, final QName parentName) {
        throw new RuntimeException("Not impl");
    }
    
    public static Text saajCallback_ensureSoapTextNode(final Dom d) {
        return syncWrap(d, DomImpl::impl_saajCallback_ensureSoapTextNode);
    }
    
    public static Text impl_saajCallback_ensureSoapTextNode(final Dom d) {
        return null;
    }
    
    private static <T> T syncWrap(final Dom d, final Function<Dom, T> inner) {
        return syncWrapHelper(d.locale(), true, () -> inner.apply(d));
    }
    
    private static <T> T syncWrapNoEnter(final Dom d, final Function<Dom, T> inner) {
        return syncWrapHelper(d.locale(), false, () -> inner.apply(d));
    }
    
    private static void syncWrapVoid(final Dom d, final Consumer<Dom> inner) {
        syncWrapHelper(d.locale(), true, () -> {
            inner.accept(d);
            return null;
        });
    }
    
    private static <T> T syncWrapEx(final Dom d, final WrapSoapEx<T> inner) throws SOAPException {
        return syncWrapHelperEx(d.locale(), true, inner);
    }
    
    private static <T> T syncWrapHelper(final Locale l, final boolean enter, final Supplier<T> inner) {
        if (l.noSync()) {
            return (T)syncWrapHelper2(l, enter, (Supplier<Object>)inner);
        }
        synchronized (l) {
            return (T)syncWrapHelper2(l, enter, (Supplier<Object>)inner);
        }
    }
    
    private static <T> T syncWrapHelper2(final Locale l, final boolean enter, final Supplier<T> inner) {
        if (enter) {
            l.enter();
        }
        try {
            return inner.get();
        }
        finally {
            if (enter) {
                l.exit();
            }
        }
    }
    
    private static <T> T syncWrapHelperEx(final Locale l, final boolean enter, final WrapSoapEx<T> inner) throws SOAPException {
        if (l.noSync()) {
            return (T)syncWrapHelperEx2(l, enter, (WrapSoapEx<Object>)inner);
        }
        synchronized (l) {
            return (T)syncWrapHelperEx2(l, enter, (WrapSoapEx<Object>)inner);
        }
    }
    
    private static <T> T syncWrapHelperEx2(final Locale l, final boolean enter, final WrapSoapEx<T> inner) throws SOAPException {
        if (enter) {
            l.enter();
        }
        try {
            return inner.get();
        }
        finally {
            if (enter) {
                l.exit();
            }
        }
    }
    
    static {
        _emptyNodeList = new EmptyNodeList();
    }
    
    static class HierarchyRequestErr extends DOMException
    {
        HierarchyRequestErr(final String message) {
            super((short)3, message);
        }
    }
    
    static class WrongDocumentErr extends DOMException
    {
        WrongDocumentErr(final String message) {
            super((short)4, message);
        }
    }
    
    static class NotFoundErr extends DOMException
    {
        NotFoundErr(final String message) {
            super((short)8, message);
        }
    }
    
    static class NamespaceErr extends DOMException
    {
        NamespaceErr(final String message) {
            super((short)14, message);
        }
    }
    
    static class NoModificationAllowedErr extends DOMException
    {
        NoModificationAllowedErr(final String message) {
            super((short)7, message);
        }
    }
    
    static class InuseAttributeError extends DOMException
    {
        InuseAttributeError() {
            this("Attribute currently in use error");
        }
        
        InuseAttributeError(final String message) {
            super((short)10, message);
        }
    }
    
    static class IndexSizeError extends DOMException
    {
        IndexSizeError() {
            this("Index Size Error");
        }
        
        IndexSizeError(final String message) {
            super((short)1, message);
        }
    }
    
    static class NotSupportedError extends DOMException
    {
        NotSupportedError(final String message) {
            super((short)9, message);
        }
    }
    
    static class InvalidCharacterError extends DOMException
    {
        InvalidCharacterError() {
            this("The name contains an invalid character");
        }
        
        InvalidCharacterError(final String message) {
            super((short)5, message);
        }
    }
    
    private static final class EmptyNodeList implements NodeList
    {
        @Override
        public int getLength() {
            return 0;
        }
        
        @Override
        public Node item(final int i) {
            return null;
        }
    }
    
    private abstract static class ElementsNodeList implements NodeList
    {
        private final Dom _root;
        private final Locale _locale;
        private long _version;
        private ArrayList<Dom> _elements;
        
        ElementsNodeList(final Dom root) {
            assert root.nodeType() == 1;
            this._root = root;
            this._locale = this._root.locale();
            this._version = 0L;
        }
        
        @Override
        public int getLength() {
            this.ensureElements();
            return this._elements.size();
        }
        
        @Override
        public Node item(final int i) {
            this.ensureElements();
            return (i < 0 || i >= this._elements.size()) ? null : ((Node)this._elements.get(i));
        }
        
        private void ensureElements() {
            if (this._version == this._locale.version()) {
                return;
            }
            this._version = this._locale.version();
            this._elements = new ArrayList<Dom>();
            syncWrapHelper(this._locale, true, () -> {
                this.addElements(this._root);
                return null;
            });
        }
        
        private void addElements(final Dom node) {
            for (Node c = DomImpl.firstChild(node); c != null; c = DomImpl.nextSibling((Dom)c)) {
                if (((Dom)c).nodeType() == 1) {
                    if (this.match((Dom)c)) {
                        this._elements.add((Dom)c);
                    }
                    this.addElements((Dom)c);
                }
            }
        }
        
        protected abstract boolean match(final Dom p0);
    }
    
    private static class ElementsByTagNameNodeList extends ElementsNodeList
    {
        private final String _name;
        
        ElementsByTagNameNodeList(final Dom root, final String name) {
            super(root);
            this._name = name;
            assert this._name != null;
        }
        
        @Override
        protected boolean match(final Dom element) {
            return this._name.equals("*") || this._name.equals(DomImpl._node_getNodeName(element));
        }
    }
    
    private static class ElementsByTagNameNSNodeList extends ElementsNodeList
    {
        private final String _uri;
        private final String _local;
        
        ElementsByTagNameNSNodeList(final Dom root, final String uri, final String local) {
            super(root);
            this._uri = ((uri == null) ? "" : uri);
            this._local = local;
            assert local != null;
        }
        
        @Override
        protected boolean match(final Dom element) {
            return (this._uri.equals("*") || this._uri.equals(DomImpl._node_getNamespaceURI(element))) && (this._local.equals("*") || this._local.equals(DomImpl._node_getLocalName(element)));
        }
    }
    
    private static class SaajData
    {
        Object _obj;
    }
    
    public static class DomLevel3NotImplemented extends RuntimeException
    {
        DomLevel3NotImplemented() {
            super("DOM Level 3 Not implemented");
        }
    }
    
    private interface WrapSoapEx<T>
    {
        T get() throws SOAPException;
    }
    
    public interface Dom
    {
        Locale locale();
        
        int nodeType();
        
        Cur tempCur();
        
        QName getQName();
        
        boolean nodeCanHavePrefixUri();
        
        void dump();
        
        void dump(final PrintStream p0);
        
        void dump(final PrintStream p0, final Object p1);
    }
}
