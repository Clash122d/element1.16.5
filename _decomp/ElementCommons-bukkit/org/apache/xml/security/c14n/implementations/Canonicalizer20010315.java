// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import org.apache.xml.security.parser.XMLParserException;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.signature.XMLSignatureInput;
import java.io.IOException;
import org.w3c.dom.DOMException;
import java.util.Iterator;
import org.w3c.dom.NamedNodeMap;
import java.util.SortedSet;
import java.util.Collection;
import org.apache.xml.security.c14n.helper.C14nHelper;
import java.util.Comparator;
import org.w3c.dom.Attr;
import java.util.TreeSet;
import java.util.Map;
import org.w3c.dom.Element;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.OutputStream;
import org.w3c.dom.Node;
import java.util.Set;

public abstract class Canonicalizer20010315 extends CanonicalizerBase
{
    private boolean firstCall;
    private final XmlAttrStack xmlattrStack;
    private final boolean c14n11;
    
    public Canonicalizer20010315(final boolean includeComments) {
        this(includeComments, false);
    }
    
    public Canonicalizer20010315(final boolean includeComments, final boolean c14n11) {
        super(includeComments);
        this.firstCall = true;
        this.xmlattrStack = new XmlAttrStack(c14n11);
        this.c14n11 = c14n11;
    }
    
    @Override
    public void engineCanonicalizeXPathNodeSet(final Set<Node> xpathNodeSet, final String inclusiveNamespaces, final OutputStream writer) throws CanonicalizationException {
        throw new CanonicalizationException("c14n.Canonicalizer.UnsupportedOperation");
    }
    
    @Override
    public void engineCanonicalizeSubTree(final Node rootNode, final String inclusiveNamespaces, final OutputStream writer) throws CanonicalizationException {
        throw new CanonicalizationException("c14n.Canonicalizer.UnsupportedOperation");
    }
    
    @Override
    public void engineCanonicalizeSubTree(final Node rootNode, final String inclusiveNamespaces, final boolean propagateDefaultNamespace, final OutputStream writer) throws CanonicalizationException {
        throw new CanonicalizationException("c14n.Canonicalizer.UnsupportedOperation");
    }
    
    protected void outputAttributesSubtree(final Element element, final NameSpaceSymbTable ns, final Map<String, byte[]> cache, final OutputStream writer) throws CanonicalizationException, DOMException, IOException {
        if (!element.hasAttributes() && !this.firstCall) {
            return;
        }
        final SortedSet<Attr> result = new TreeSet<Attr>(Canonicalizer20010315.COMPARE);
        if (element.hasAttributes()) {
            final NamedNodeMap attrs = element.getAttributes();
            for (int attrsLength = attrs.getLength(), i = 0; i < attrsLength; ++i) {
                final Attr attribute = (Attr)attrs.item(i);
                final String NUri = attribute.getNamespaceURI();
                final String NName = attribute.getLocalName();
                final String NValue = attribute.getValue();
                if (!"http://www.w3.org/2000/xmlns/".equals(NUri)) {
                    result.add(attribute);
                }
                else if (!"xml".equals(NName) || !"http://www.w3.org/XML/1998/namespace".equals(NValue)) {
                    final Node n = ns.addMappingAndRender(NName, NValue, attribute);
                    if (n != null) {
                        result.add((Attr)n);
                        if (C14nHelper.namespaceIsRelative(attribute)) {
                            final Object[] exArgs = { element.getTagName(), NName, attribute.getNodeValue() };
                            throw new CanonicalizationException("c14n.Canonicalizer.RelativeNamespace", exArgs);
                        }
                    }
                }
            }
        }
        if (this.firstCall) {
            ns.getUnrenderedNodes(result);
            this.xmlattrStack.getXmlnsAttr(result);
            this.firstCall = false;
        }
        for (final Attr attr : result) {
            CanonicalizerBase.outputAttrToWriter(attr.getNodeName(), attr.getNodeValue(), writer, cache);
        }
    }
    
    protected void outputAttributes(final Element element, final NameSpaceSymbTable ns, final Map<String, byte[]> cache, final OutputStream writer) throws CanonicalizationException, DOMException, IOException {
        this.xmlattrStack.push(ns.getLevel());
        final boolean isRealVisible = this.isVisibleDO(element, ns.getLevel()) == 1;
        final SortedSet<Attr> result = new TreeSet<Attr>(Canonicalizer20010315.COMPARE);
        if (element.hasAttributes()) {
            final NamedNodeMap attrs = element.getAttributes();
            for (int attrsLength = attrs.getLength(), i = 0; i < attrsLength; ++i) {
                final Attr attribute = (Attr)attrs.item(i);
                final String NUri = attribute.getNamespaceURI();
                final String NName = attribute.getLocalName();
                final String NValue = attribute.getValue();
                if (!"http://www.w3.org/2000/xmlns/".equals(NUri)) {
                    if ("http://www.w3.org/XML/1998/namespace".equals(NUri)) {
                        if (this.c14n11 && "id".equals(NName)) {
                            if (isRealVisible) {
                                result.add(attribute);
                            }
                        }
                        else {
                            this.xmlattrStack.addXmlnsAttr(attribute);
                        }
                    }
                    else if (isRealVisible) {
                        result.add(attribute);
                    }
                }
                else if (!"xml".equals(NName) || !"http://www.w3.org/XML/1998/namespace".equals(NValue)) {
                    if (this.isVisible(attribute)) {
                        if (isRealVisible || !ns.removeMappingIfRender(NName)) {
                            final Node n = ns.addMappingAndRender(NName, NValue, attribute);
                            if (n != null) {
                                result.add((Attr)n);
                                if (C14nHelper.namespaceIsRelative(attribute)) {
                                    final Object[] exArgs = { element.getTagName(), NName, attribute.getNodeValue() };
                                    throw new CanonicalizationException("c14n.Canonicalizer.RelativeNamespace", exArgs);
                                }
                            }
                        }
                    }
                    else if (isRealVisible && !"xmlns".equals(NName)) {
                        ns.removeMapping(NName);
                    }
                    else {
                        ns.addMapping(NName, NValue, attribute);
                    }
                }
            }
        }
        if (isRealVisible) {
            final Attr xmlns = element.getAttributeNodeNS("http://www.w3.org/2000/xmlns/", "xmlns");
            Node n2 = null;
            if (xmlns == null) {
                n2 = ns.getMapping("xmlns");
            }
            else if (!this.isVisible(xmlns)) {
                n2 = ns.addMappingAndRender("xmlns", "", this.getNullNode(xmlns.getOwnerDocument()));
            }
            if (n2 != null) {
                result.add((Attr)n2);
            }
            this.xmlattrStack.getXmlnsAttr(result);
            ns.getUnrenderedNodes(result);
        }
        for (final Attr attr : result) {
            CanonicalizerBase.outputAttrToWriter(attr.getNodeName(), attr.getNodeValue(), writer, cache);
        }
    }
    
    protected void circumventBugIfNeeded(final XMLSignatureInput input) throws XMLParserException, IOException {
        if (!input.isNeedsToBeExpanded()) {
            return;
        }
        Document doc = null;
        if (input.getSubNode() != null) {
            doc = XMLUtils.getOwnerDocument(input.getSubNode());
        }
        else {
            doc = XMLUtils.getOwnerDocument(input.getNodeSet());
        }
        XMLUtils.circumventBug2650(doc);
    }
    
    @Override
    protected void handleParent(final Element e, final NameSpaceSymbTable ns) {
        if (!e.hasAttributes() && e.getNamespaceURI() == null) {
            return;
        }
        this.xmlattrStack.push(-1);
        final NamedNodeMap attrs = e.getAttributes();
        for (int attrsLength = attrs.getLength(), i = 0; i < attrsLength; ++i) {
            final Attr attribute = (Attr)attrs.item(i);
            final String NName = attribute.getLocalName();
            final String NValue = attribute.getNodeValue();
            if ("http://www.w3.org/2000/xmlns/".equals(attribute.getNamespaceURI())) {
                if (!"xml".equals(NName) || !"http://www.w3.org/XML/1998/namespace".equals(NValue)) {
                    ns.addMapping(NName, NValue, attribute);
                }
            }
            else if ("http://www.w3.org/XML/1998/namespace".equals(attribute.getNamespaceURI()) && (!this.c14n11 || !"id".equals(NName))) {
                this.xmlattrStack.addXmlnsAttr(attribute);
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
}
