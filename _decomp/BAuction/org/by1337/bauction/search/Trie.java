// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.search;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class Trie
{
    private TrieNode root;
    
    public Trie() {
        this.root = new TrieNode('\0');
    }
    
    public void insert(final String key, final String value) {
        TrieNode node = this.root;
        for (final char ch : key.toCharArray()) {
            TrieNode child = this.getChildWithChar(node, ch);
            if (child == null) {
                child = new TrieNode(ch);
                node.children.add(child);
            }
            node = child;
        }
        node.isEnd = true;
        node.storedValue = value;
    }
    
    public List<String> getAllWithPrefix(final String prefix) {
        final List<String> results = new ArrayList<String>();
        final TrieNode node = this.getNodeByPrefix(prefix);
        if (node == null) {
            return List.of(prefix);
        }
        this.getAllWithPrefixHelper(node, results);
        return results;
    }
    
    public List<String> getAllKeysWithPrefix(final String prefix) {
        return this.getAllKeysWithPrefix(prefix, -1);
    }
    
    public List<String> getAllKeysWithPrefix(final String prefix, final int limit) {
        List<String> keys;
        if (limit > 0) {
            keys = new ArrayList<String>(limit);
        }
        else {
            keys = new ArrayList<String>();
        }
        final TrieNode node = this.getNodeByPrefix(prefix);
        this.getAllKeysWithPrefixHelper(node, prefix, keys, limit);
        return keys;
    }
    
    private TrieNode getNodeByPrefix(final String prefix) {
        TrieNode node = this.root;
        for (final char ch : prefix.toCharArray()) {
            final TrieNode child = this.getChildWithChar(node, ch);
            if (child == null) {
                return null;
            }
            node = child;
        }
        return node;
    }
    
    private TrieNode getChildWithChar(final TrieNode node, final char ch) {
        for (final TrieNode child : node.children) {
            if (child.value == ch) {
                return child;
            }
        }
        return null;
    }
    
    private void getAllWithPrefixHelper(final TrieNode node, final List<String> results) {
        if (node == null) {
            return;
        }
        if (node.isEnd) {
            results.add(node.storedValue);
        }
        for (final TrieNode child : node.children) {
            this.getAllWithPrefixHelper(child, results);
        }
    }
    
    private void getAllKeysWithPrefixHelper(final TrieNode node, final String currentPrefix, final List<String> keys) {
        this.getAllKeysWithPrefixHelper(node, currentPrefix, keys, -1);
    }
    
    private void getAllKeysWithPrefixHelper(final TrieNode node, final String currentPrefix, final List<String> keys, final int limit) {
        if (node == null) {
            return;
        }
        if (node.isEnd) {
            keys.add(currentPrefix);
        }
        for (TrieNode child : node.children) {
            if (limit != -1 && keys.size() >= limit) {
                return;
            }
            if (child == null) {
                continue;
            }
            this.getAllKeysWithPrefixHelper(child, currentPrefix + child.value, keys, limit);
        }
    }
}
