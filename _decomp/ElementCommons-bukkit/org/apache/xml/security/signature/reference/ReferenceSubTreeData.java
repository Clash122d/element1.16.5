// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature.reference;

import org.w3c.dom.NamedNodeMap;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.ListIterator;
import java.util.List;
import java.util.Iterator;
import org.w3c.dom.Node;

public class ReferenceSubTreeData implements ReferenceNodeSetData
{
    private boolean excludeComments;
    private Node root;
    
    public ReferenceSubTreeData(final Node root, final boolean excludeComments) {
        this.root = root;
        this.excludeComments = excludeComments;
    }
    
    @Override
    public Iterator<Node> iterator() {
        return new DelayedNodeIterator(this.root, this.excludeComments);
    }
    
    public Node getRoot() {
        return this.root;
    }
    
    public boolean excludeComments() {
        return this.excludeComments;
    }
    
    static class DelayedNodeIterator implements Iterator<Node>
    {
        private Node root;
        private List<Node> nodeSet;
        private ListIterator<Node> li;
        private boolean withComments;
        
        DelayedNodeIterator(final Node root, final boolean excludeComments) {
            this.root = root;
            this.withComments = !excludeComments;
        }
        
        @Override
        public boolean hasNext() {
            if (this.nodeSet == null) {
                this.nodeSet = this.dereferenceSameDocumentURI(this.root);
                this.li = this.nodeSet.listIterator();
            }
            return this.li.hasNext();
        }
        
        @Override
        public Node next() {
            if (this.nodeSet == null) {
                this.nodeSet = this.dereferenceSameDocumentURI(this.root);
                this.li = this.nodeSet.listIterator();
            }
            if (this.li.hasNext()) {
                return this.li.next();
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
        
        private List<Node> dereferenceSameDocumentURI(final Node node) {
            final List<Node> nodeSet = new ArrayList<Node>();
            if (node != null) {
                this.nodeSetMinusCommentNodes(node, nodeSet, null);
            }
            return nodeSet;
        }
        
        private void nodeSetMinusCommentNodes(final Node node, final List<Node> nodeSet, final Node prevSibling) {
            switch (node.getNodeType()) {
                case 1: {
                    nodeSet.add(node);
                    final NamedNodeMap attrs = node.getAttributes();
                    if (attrs != null) {
                        for (int i = 0, len = attrs.getLength(); i < len; ++i) {
                            nodeSet.add(attrs.item(i));
                        }
                    }
                    Node pSibling = null;
                    for (Node child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
                        this.nodeSetMinusCommentNodes(child, nodeSet, pSibling);
                        pSibling = child;
                    }
                    break;
                }
                case 9: {
                    Node pSibling = null;
                    for (Node child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
                        this.nodeSetMinusCommentNodes(child, nodeSet, pSibling);
                        pSibling = child;
                    }
                    break;
                }
                case 3:
                case 4: {
                    if (prevSibling != null && (prevSibling.getNodeType() == 3 || prevSibling.getNodeType() == 4)) {
                        return;
                    }
                    nodeSet.add(node);
                    break;
                }
                case 7: {
                    nodeSet.add(node);
                    break;
                }
                case 8: {
                    if (this.withComments) {
                        nodeSet.add(node);
                        break;
                    }
                    break;
                }
            }
        }
    }
}
