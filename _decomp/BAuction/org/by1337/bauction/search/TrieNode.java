// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.search;

import java.util.ArrayList;
import java.util.List;

public class TrieNode
{
    char value;
    boolean isEnd;
    List<TrieNode> children;
    String storedValue;
    
    public TrieNode(final char value) {
        this.value = value;
        this.isEnd = false;
        this.children = new ArrayList<TrieNode>();
        this.storedValue = null;
    }
}
