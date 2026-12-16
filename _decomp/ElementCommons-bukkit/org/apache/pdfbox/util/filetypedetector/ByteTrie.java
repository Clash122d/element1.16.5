// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util.filetypedetector;

import java.util.HashMap;
import java.util.Map;

class ByteTrie<T>
{
    private final ByteTrieNode<T> root;
    private int maxDepth;
    
    ByteTrie() {
        this.root = new ByteTrieNode<T>();
    }
    
    public T find(final byte[] bytes) {
        ByteTrieNode<T> node = this.root;
        T val = node.getValue();
        for (final byte b : bytes) {
            final ByteTrieNode<T> child = ((ByteTrieNode<Object>)node).children.get(b);
            if (child == null) {
                break;
            }
            node = child;
            if (node.getValue() != null) {
                val = node.getValue();
            }
        }
        return val;
    }
    
    public void addPath(final T value, final byte[]... parts) {
        int depth = 0;
        ByteTrieNode<T> node = this.root;
        for (final byte[] array : parts) {
            final byte[] part = array;
            for (final byte b : array) {
                ByteTrieNode<T> child = ((ByteTrieNode<Object>)node).children.get(b);
                if (child == null) {
                    child = new ByteTrieNode<T>();
                    ((ByteTrieNode<Object>)node).children.put(b, child);
                }
                node = child;
                ++depth;
            }
        }
        node.setValue(value);
        this.maxDepth = Math.max(this.maxDepth, depth);
    }
    
    public void setDefaultValue(final T defaultValue) {
        this.root.setValue(defaultValue);
    }
    
    public int getMaxDepth() {
        return this.maxDepth;
    }
    
    static class ByteTrieNode<T>
    {
        private final Map<Byte, ByteTrieNode<T>> children;
        private T value;
        
        ByteTrieNode() {
            this.children = new HashMap<Byte, ByteTrieNode<T>>();
            this.value = null;
        }
        
        public void setValue(final T value) {
            if (this.value != null) {
                throw new IllegalStateException("Value already set for this trie node");
            }
            this.value = value;
        }
        
        public T getValue() {
            return this.value;
        }
    }
}
