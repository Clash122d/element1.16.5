// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.mvstore.RootReference;

final class Snapshot<K, V>
{
    final RootReference<K, V> root;
    final BitSet committingTransactions;
    
    Snapshot(final RootReference<K, V> root, final BitSet committingTransactions) {
        this.root = root;
        this.committingTransactions = committingTransactions;
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * 1 + this.committingTransactions.hashCode()) + this.root.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Snapshot)) {
            return false;
        }
        final Snapshot snapshot = (Snapshot)o;
        return this.committingTransactions == snapshot.committingTransactions && this.root == snapshot.root;
    }
}
