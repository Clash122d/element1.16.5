// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.index.Index;
import java.util.Set;
import java.util.LinkedHashSet;

public final class IndexHints
{
    private final LinkedHashSet<String> allowedIndexes;
    
    private IndexHints(final LinkedHashSet<String> allowedIndexes) {
        this.allowedIndexes = allowedIndexes;
    }
    
    public static IndexHints createUseIndexHints(final LinkedHashSet<String> set) {
        return new IndexHints(set);
    }
    
    public Set<String> getAllowedIndexes() {
        return this.allowedIndexes;
    }
    
    @Override
    public String toString() {
        return "IndexHints{allowedIndexes=" + this.allowedIndexes + '}';
    }
    
    public boolean allowIndex(final Index index) {
        return this.allowedIndexes.contains(index.getName());
    }
}
