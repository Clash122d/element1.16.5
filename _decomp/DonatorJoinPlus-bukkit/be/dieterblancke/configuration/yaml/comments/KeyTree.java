// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml.comments;

import java.util.LinkedList;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public class KeyTree
{
    private final Node root;
    private final Map<String, Node> nodes;
    
    public KeyTree() {
        this.root = new Node(null, 0, "");
        this.nodes = new HashMap<String, Node>();
    }
    
    public Node add(final String path) {
        Node parent = this.root;
        String key = path;
        if (path != null) {
            final int i = path.lastIndexOf(46);
            if (i >= 0) {
                final String parentPath = path.substring(0, i);
                key = path.substring(i + 1);
                parent = this.get(parentPath);
                if (parent == null) {
                    parent = this.add(parentPath);
                }
            }
        }
        return parent.add(key);
    }
    
    public Node findParent(final int indent) {
        return this.findParent(this.root, indent);
    }
    
    public Node get(final String path) {
        return this.nodes.get(path);
    }
    
    public Set<String> keys() {
        return this.nodes.keySet();
    }
    
    public Set<Map.Entry<String, Node>> entries() {
        return this.nodes.entrySet();
    }
    
    @Override
    public String toString() {
        return this.root.toString();
    }
    
    private Node findParent(final Node parent, final int indent) {
        if (parent.children.isEmpty()) {
            return parent;
        }
        final Node last = parent.children.getLast();
        if (last.indent < indent) {
            return this.findParent(last, indent);
        }
        return parent;
    }
    
    public class Node
    {
        private final String name;
        private final Node parent;
        private final LinkedList<Node> children;
        private final int indent;
        private String comment;
        private String path;
        
        Node(final Node parent, final int indent, final String name) {
            this.children = new LinkedList<Node>();
            this.parent = parent;
            this.indent = indent;
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
        
        public String getComment() {
            return this.comment;
        }
        
        public void setComment(final String comment) {
            this.comment = comment;
        }
        
        public int getIndentation() {
            return this.indent;
        }
        
        public String getPath() {
            if (this.path == null) {
                this.path = this.getPath(this.parent, this.name, '.');
            }
            return this.path;
        }
        
        public Node add(final String key) {
            return this.add((this == KeyTree.this.root) ? 0 : (this.indent + 2), key);
        }
        
        public Node add(final int indent, final String key) {
            return this.add(new Node(this, indent, key));
        }
        
        @Override
        public String toString() {
            return "{indent=" + this.indent + ", name='" + this.name + '\'' + ", comment='" + this.comment + '\'' + ", children=" + this.children + '}';
        }
        
        private String getPath(final Node parent, String name, final char separator) {
            if (parent == null) {
                return name;
            }
            if (parent != KeyTree.this.root) {
                name = parent.name + separator + name;
            }
            return this.getPath(parent.parent, name, separator);
        }
        
        private Node add(final Node child) {
            this.children.add(child);
            KeyTree.this.nodes.put(child.getPath(), child);
            return child;
        }
    }
}
