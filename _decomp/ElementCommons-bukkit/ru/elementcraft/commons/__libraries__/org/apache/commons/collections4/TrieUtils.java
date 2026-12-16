// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.trie.UnmodifiableTrie;

public class TrieUtils
{
    private TrieUtils() {
    }
    
    public static <K, V> Trie<K, V> unmodifiableTrie(final Trie<K, ? extends V> trie) {
        return UnmodifiableTrie.unmodifiableTrie(trie);
    }
}
