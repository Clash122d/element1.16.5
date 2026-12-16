// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import java.util.HashSet;
import java.util.Iterator;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.NodeList;
import java.util.List;
import org.w3c.dom.Node;
import java.util.Set;
import org.apache.xml.security.signature.NodeFilter;

class XPath2NodeFilter implements NodeFilter
{
    private final boolean hasUnionFilter;
    private final boolean hasSubtractFilter;
    private final boolean hasIntersectFilter;
    private final Set<Node> unionNodes;
    private final Set<Node> subtractNodes;
    private final Set<Node> intersectNodes;
    private int inSubtract;
    private int inIntersect;
    private int inUnion;
    
    XPath2NodeFilter(final List<NodeList> unionNodes, final List<NodeList> subtractNodes, final List<NodeList> intersectNodes) {
        this.inSubtract = -1;
        this.inIntersect = -1;
        this.inUnion = -1;
        this.hasUnionFilter = !unionNodes.isEmpty();
        this.unionNodes = convertNodeListToSet(unionNodes);
        this.hasSubtractFilter = !subtractNodes.isEmpty();
        this.subtractNodes = convertNodeListToSet(subtractNodes);
        this.hasIntersectFilter = !intersectNodes.isEmpty();
        this.intersectNodes = convertNodeListToSet(intersectNodes);
    }
    
    @Override
    public int isNodeInclude(final Node currentNode) {
        int result = 1;
        if (this.hasSubtractFilter && rooted(currentNode, this.subtractNodes)) {
            result = -1;
        }
        else if (this.hasIntersectFilter && !rooted(currentNode, this.intersectNodes)) {
            result = 0;
        }
        if (result == 1) {
            return 1;
        }
        if (this.hasUnionFilter) {
            if (rooted(currentNode, this.unionNodes)) {
                return 1;
            }
            result = 0;
        }
        return result;
    }
    
    @Override
    public int isNodeIncludeDO(final Node n, final int level) {
        int result = 1;
        if (this.hasSubtractFilter) {
            if (this.inSubtract == -1 || level <= this.inSubtract) {
                if (inList(n, this.subtractNodes)) {
                    this.inSubtract = level;
                }
                else {
                    this.inSubtract = -1;
                }
            }
            if (this.inSubtract != -1) {
                result = -1;
            }
        }
        if (result != -1 && this.hasIntersectFilter && (this.inIntersect == -1 || level <= this.inIntersect)) {
            if (!inList(n, this.intersectNodes)) {
                this.inIntersect = -1;
                result = 0;
            }
            else {
                this.inIntersect = level;
            }
        }
        if (level <= this.inUnion) {
            this.inUnion = -1;
        }
        if (result == 1) {
            return 1;
        }
        if (this.hasUnionFilter) {
            if (this.inUnion == -1 && inList(n, this.unionNodes)) {
                this.inUnion = level;
            }
            if (this.inUnion != -1) {
                return 1;
            }
            result = 0;
        }
        return result;
    }
    
    static boolean rooted(final Node currentNode, final Set<Node> nodeList) {
        if (nodeList.isEmpty()) {
            return false;
        }
        if (nodeList.contains(currentNode)) {
            return true;
        }
        for (final Node rootNode : nodeList) {
            if (XMLUtils.isDescendantOrSelf(rootNode, currentNode)) {
                return true;
            }
        }
        return false;
    }
    
    static boolean inList(final Node currentNode, final Set<Node> nodeList) {
        return nodeList.contains(currentNode);
    }
    
    private static Set<Node> convertNodeListToSet(final List<NodeList> l) {
        final Set<Node> result = new HashSet<Node>();
        for (final NodeList rootNodes : l) {
            for (int length = rootNodes.getLength(), i = 0; i < length; ++i) {
                final Node rootNode = rootNodes.item(i);
                result.add(rootNode);
            }
        }
        return result;
    }
}
