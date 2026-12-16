// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import org.w3c.dom.Comment;
import org.w3c.dom.ProcessingInstruction;
import org.apache.xml.security.parser.XMLParserException;
import org.apache.xml.security.signature.XMLSignatureInput;
import java.io.IOException;
import org.w3c.dom.DOMException;
import java.util.Iterator;
import org.w3c.dom.NamedNodeMap;
import java.util.SortedSet;
import java.util.Comparator;
import org.w3c.dom.Attr;
import java.util.TreeSet;
import java.util.Map;
import org.w3c.dom.Element;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.OutputStream;
import org.w3c.dom.Node;
import java.util.Set;

public class CanonicalizerPhysical extends CanonicalizerBase
{
    public CanonicalizerPhysical() {
        super(true);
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
        if (element.hasAttributes()) {
            final SortedSet<Attr> result = new TreeSet<Attr>(CanonicalizerPhysical.COMPARE);
            final NamedNodeMap attrs = element.getAttributes();
            for (int attrsLength = attrs.getLength(), i = 0; i < attrsLength; ++i) {
                final Attr attribute = (Attr)attrs.item(i);
                result.add(attribute);
            }
            for (final Attr attr : result) {
                CanonicalizerBase.outputAttrToWriter(attr.getNodeName(), attr.getNodeValue(), writer, cache);
            }
        }
    }
    
    protected void outputAttributes(final Element element, final NameSpaceSymbTable ns, final Map<String, byte[]> cache, final OutputStream writer) throws CanonicalizationException, DOMException, IOException {
        throw new CanonicalizationException("c14n.Canonicalizer.UnsupportedOperation");
    }
    
    protected void circumventBugIfNeeded(final XMLSignatureInput input) throws XMLParserException, IOException {
    }
    
    @Override
    protected void handleParent(final Element e, final NameSpaceSymbTable ns) {
    }
    
    @Override
    public final String engineGetURI() {
        return "http://santuario.apache.org/c14n/physical";
    }
    
    @Override
    protected void outputPItoWriter(final ProcessingInstruction currentPI, final OutputStream writer, final int position) throws IOException {
        super.outputPItoWriter(currentPI, writer, 0);
    }
    
    @Override
    protected void outputCommentToWriter(final Comment currentComment, final OutputStream writer, final int position) throws IOException {
        super.outputCommentToWriter(currentComment, writer, 0);
    }
}
