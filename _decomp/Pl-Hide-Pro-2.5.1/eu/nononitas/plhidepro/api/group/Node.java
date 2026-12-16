// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.group;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Node<O>
{
    private O value;
    private final List<Node<O>> children;
    private boolean isRoot;
    private Node<O> parent;
    
    public Node() {
        this.children = new LinkedList<Node<O>>();
        this.isRoot = false;
        this.isRoot = true;
    }
    
    public Node(final O value) {
        this.children = new LinkedList<Node<O>>();
        this.isRoot = false;
        this.value = value;
    }
    
    public boolean hasChildren() {
        return !this.children.isEmpty();
    }
    
    public List<Node<O>> getChildren() {
        return this.children;
    }
    
    public List<O> getChildrenValues() {
        final LinkedList list = new LinkedList();
        this.getChildren().forEach(node -> list2.add(node.getValue()));
        return list;
    }
    
    public Node<O> addChildren(final O o) {
        if (!this.containsChildren(o)) {
            final Node node = new Node(o);
            this.children.add(node);
            node.parent = this;
            return node;
        }
        return this.getChild(o);
    }
    
    @Nullable
    public Node<O> getChild(final O obj) {
        for (final Node node : this.children) {
            if (node.getValue().equals(obj)) {
                return node;
            }
        }
        return null;
    }
    
    public boolean containsChildren(final O obj) {
        final Iterator<Node<O>> iterator = this.children.iterator();
        while (iterator.hasNext()) {
            if (((Node<Object>)iterator.next()).getValue().equals(obj)) {
                return true;
            }
        }
        return false;
    }
    
    public O getValue() {
        return this.value;
    }
    
    public boolean isRoot() {
        return this.isRoot;
    }
    
    @Nullable
    public Node<O> getParent() {
        return this.parent;
    }
}
