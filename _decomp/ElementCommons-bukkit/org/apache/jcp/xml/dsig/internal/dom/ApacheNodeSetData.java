// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.LinkedHashSet;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.signature.NodeFilter;
import java.util.List;
import java.util.Set;
import java.util.Collections;
import org.w3c.dom.Node;
import java.util.Iterator;
import org.apache.xml.security.signature.XMLSignatureInput;
import javax.xml.crypto.NodeSetData;

public class ApacheNodeSetData implements ApacheData, NodeSetData
{
    private XMLSignatureInput xi;
    
    public ApacheNodeSetData(final XMLSignatureInput xi) {
        this.xi = xi;
    }
    
    @Override
    public Iterator<Node> iterator() {
        if (this.xi.getNodeFilters() != null && !this.xi.getNodeFilters().isEmpty()) {
            return Collections.unmodifiableSet((Set<? extends Node>)this.getNodeSet(this.xi.getNodeFilters())).iterator();
        }
        try {
            return Collections.unmodifiableSet((Set<? extends Node>)this.xi.getNodeSet()).iterator();
        }
        catch (final Exception e) {
            throw new RuntimeException("unrecoverable error retrieving nodeset", e);
        }
    }
    
    @Override
    public XMLSignatureInput getXMLSignatureInput() {
        return this.xi;
    }
    
    private Set<Node> getNodeSet(final List<NodeFilter> nodeFilters) {
        if (this.xi.isNeedsToBeExpanded()) {
            XMLUtils.circumventBug2650(XMLUtils.getOwnerDocument(this.xi.getSubNode()));
        }
        final Set<Node> inputSet = new LinkedHashSet<Node>();
        XMLUtils.getSet(this.xi.getSubNode(), inputSet, null, !this.xi.isExcludeComments());
        final Set<Node> nodeSet = new LinkedHashSet<Node>();
        for (final Node currentNode : inputSet) {
            Iterator<NodeFilter> it;
            boolean skipNode;
            NodeFilter nf;
            for (it = nodeFilters.iterator(), skipNode = false; it.hasNext() && !skipNode; skipNode = true) {
                nf = it.next();
                if (nf.isNodeInclude(currentNode) != 1) {}
            }
            if (!skipNode) {
                nodeSet.add(currentNode);
            }
        }
        return nodeSet;
    }
}
