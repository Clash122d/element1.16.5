// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import org.apache.xml.security.parser.XMLParserException;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.XMLUtils;
import java.io.IOException;
import org.w3c.dom.DOMException;
import java.util.Iterator;
import org.w3c.dom.NamedNodeMap;
import org.apache.xml.security.c14n.helper.C14nHelper;
import java.util.Collection;
import java.util.Comparator;
import org.w3c.dom.Attr;
import java.util.TreeSet;
import java.util.Map;
import org.w3c.dom.Element;
import java.util.Set;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.params.InclusiveNamespaces;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.OutputStream;
import org.w3c.dom.Node;
import java.util.Collections;
import java.util.SortedSet;

public abstract class Canonicalizer20010315Excl extends CanonicalizerBase
{
    private SortedSet<String> inclusiveNSSet;
    private boolean propagateDefaultNamespace;
    
    public Canonicalizer20010315Excl(final boolean includeComments) {
        super(includeComments);
        this.inclusiveNSSet = Collections.emptySortedSet();
        this.propagateDefaultNamespace = false;
    }
    
    @Override
    public void engineCanonicalizeSubTree(final Node rootNode, final OutputStream writer) throws CanonicalizationException {
        this.engineCanonicalizeSubTree(rootNode, "", null, writer);
    }
    
    @Override
    public void engineCanonicalizeSubTree(final Node rootNode, final String inclusiveNamespaces, final OutputStream writer) throws CanonicalizationException {
        this.engineCanonicalizeSubTree(rootNode, inclusiveNamespaces, null, writer);
    }
    
    @Override
    public void engineCanonicalizeSubTree(final Node rootNode, final String inclusiveNamespaces, final boolean propagateDefaultNamespace, final OutputStream writer) throws CanonicalizationException {
        this.propagateDefaultNamespace = propagateDefaultNamespace;
        this.engineCanonicalizeSubTree(rootNode, inclusiveNamespaces, null, writer);
    }
    
    public void engineCanonicalizeSubTree(final Node rootNode, final String inclusiveNamespaces, final Node excl, final OutputStream writer) throws CanonicalizationException {
        this.inclusiveNSSet = InclusiveNamespaces.prefixStr2Set(inclusiveNamespaces);
        super.engineCanonicalizeSubTree(rootNode, excl, writer);
    }
    
    public void engineCanonicalize(final XMLSignatureInput rootNode, final String inclusiveNamespaces, final OutputStream writer, final boolean secureValidation) throws CanonicalizationException {
        this.inclusiveNSSet = InclusiveNamespaces.prefixStr2Set(inclusiveNamespaces);
        super.engineCanonicalize(rootNode, writer, secureValidation);
    }
    
    @Override
    public void engineCanonicalizeXPathNodeSet(final Set<Node> xpathNodeSet, final String inclusiveNamespaces, final OutputStream writer) throws CanonicalizationException {
        this.inclusiveNSSet = InclusiveNamespaces.prefixStr2Set(inclusiveNamespaces);
        super.engineCanonicalizeXPathNodeSet(xpathNodeSet, writer);
    }
    
    protected void outputAttributesSubtree(final Element element, final NameSpaceSymbTable ns, final Map<String, byte[]> cache, final OutputStream writer) throws CanonicalizationException, DOMException, IOException {
        final SortedSet<Attr> result = new TreeSet<Attr>(Canonicalizer20010315Excl.COMPARE);
        final SortedSet<String> visiblyUtilized = new TreeSet<String>();
        if (!this.inclusiveNSSet.isEmpty()) {
            visiblyUtilized.addAll((Collection<?>)this.inclusiveNSSet);
        }
        if (element.hasAttributes()) {
            final NamedNodeMap attrs = element.getAttributes();
            for (int attrsLength = attrs.getLength(), i = 0; i < attrsLength; ++i) {
                final Attr attribute = (Attr)attrs.item(i);
                final String NName = attribute.getLocalName();
                final String NNodeValue = attribute.getNodeValue();
                if (!"http://www.w3.org/2000/xmlns/".equals(attribute.getNamespaceURI())) {
                    final String prefix = attribute.getPrefix();
                    if (prefix != null && !prefix.equals("xml") && !prefix.equals("xmlns")) {
                        visiblyUtilized.add(prefix);
                    }
                    result.add(attribute);
                }
                else if ((!"xml".equals(NName) || !"http://www.w3.org/XML/1998/namespace".equals(NNodeValue)) && ns.addMapping(NName, NNodeValue, attribute) && C14nHelper.namespaceIsRelative(NNodeValue)) {
                    final Object[] exArgs = { element.getTagName(), NName, attribute.getNodeValue() };
                    throw new CanonicalizationException("c14n.Canonicalizer.RelativeNamespace", exArgs);
                }
            }
        }
        if (this.propagateDefaultNamespace && ns.getLevel() == 1 && this.inclusiveNSSet.contains("xmlns") && ns.getMappingWithoutRendered("xmlns") == null) {
            ns.removeMapping("xmlns");
            ns.addMapping("xmlns", "", this.getNullNode(element.getOwnerDocument()));
        }
        String prefix2 = null;
        if (element.getNamespaceURI() != null && element.getPrefix() != null && element.getPrefix().length() != 0) {
            prefix2 = element.getPrefix();
        }
        else {
            prefix2 = "xmlns";
        }
        visiblyUtilized.add(prefix2);
        for (final String s : visiblyUtilized) {
            final Attr key = ns.getMapping(s);
            if (key != null) {
                result.add(key);
            }
        }
        for (final Attr attr : result) {
            CanonicalizerBase.outputAttrToWriter(attr.getNodeName(), attr.getNodeValue(), writer, cache);
        }
    }
    
    protected void outputAttributes(final Element element, final NameSpaceSymbTable ns, final Map<String, byte[]> cache, final OutputStream writer) throws CanonicalizationException, DOMException, IOException {
        final SortedSet<Attr> result = new TreeSet<Attr>(Canonicalizer20010315Excl.COMPARE);
        Set<String> visiblyUtilized = null;
        final boolean isOutputElement = this.isVisibleDO(element, ns.getLevel()) == 1;
        if (isOutputElement) {
            visiblyUtilized = new TreeSet<String>();
            if (!this.inclusiveNSSet.isEmpty()) {
                visiblyUtilized.addAll(this.inclusiveNSSet);
            }
        }
        if (element.hasAttributes()) {
            final NamedNodeMap attrs = element.getAttributes();
            for (int attrsLength = attrs.getLength(), i = 0; i < attrsLength; ++i) {
                final Attr attribute = (Attr)attrs.item(i);
                final String NName = attribute.getLocalName();
                final String NNodeValue = attribute.getNodeValue();
                if (!"http://www.w3.org/2000/xmlns/".equals(attribute.getNamespaceURI())) {
                    if (this.isVisible(attribute) && isOutputElement) {
                        final String prefix = attribute.getPrefix();
                        if (prefix != null && !prefix.equals("xml") && !prefix.equals("xmlns")) {
                            visiblyUtilized.add(prefix);
                        }
                        result.add(attribute);
                    }
                }
                else if (isOutputElement && !this.isVisible(attribute) && !"xmlns".equals(NName)) {
                    ns.removeMappingIfNotRender(NName);
                }
                else {
                    if (!isOutputElement && this.isVisible(attribute) && this.inclusiveNSSet.contains(NName) && !ns.removeMappingIfRender(NName)) {
                        final Node n = ns.addMappingAndRender(NName, NNodeValue, attribute);
                        if (n != null) {
                            result.add((Attr)n);
                            if (C14nHelper.namespaceIsRelative(attribute)) {
                                final Object[] exArgs = { element.getTagName(), NName, attribute.getNodeValue() };
                                throw new CanonicalizationException("c14n.Canonicalizer.RelativeNamespace", exArgs);
                            }
                        }
                    }
                    if (ns.addMapping(NName, NNodeValue, attribute) && C14nHelper.namespaceIsRelative(NNodeValue)) {
                        final Object[] exArgs2 = { element.getTagName(), NName, attribute.getNodeValue() };
                        throw new CanonicalizationException("c14n.Canonicalizer.RelativeNamespace", exArgs2);
                    }
                }
            }
        }
        if (isOutputElement) {
            final Attr xmlns = element.getAttributeNodeNS("http://www.w3.org/2000/xmlns/", "xmlns");
            if (xmlns != null && !this.isVisible(xmlns)) {
                ns.addMapping("xmlns", "", this.getNullNode(xmlns.getOwnerDocument()));
            }
            String prefix2 = null;
            if (element.getNamespaceURI() != null && element.getPrefix() != null && element.getPrefix().length() != 0) {
                prefix2 = element.getPrefix();
            }
            else {
                prefix2 = "xmlns";
            }
            visiblyUtilized.add(prefix2);
            for (final String s : visiblyUtilized) {
                final Attr key = ns.getMapping(s);
                if (key != null) {
                    result.add(key);
                }
            }
        }
        for (final Attr attr : result) {
            CanonicalizerBase.outputAttrToWriter(attr.getNodeName(), attr.getNodeValue(), writer, cache);
        }
    }
    
    protected void circumventBugIfNeeded(final XMLSignatureInput input) throws XMLParserException, IOException {
        if (!input.isNeedsToBeExpanded() || this.inclusiveNSSet.isEmpty()) {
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
}
