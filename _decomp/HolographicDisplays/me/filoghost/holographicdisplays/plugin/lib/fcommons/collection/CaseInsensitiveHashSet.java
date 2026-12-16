// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import java.util.HashSet;

public class CaseInsensitiveHashSet extends HashSet<CaseInsensitiveString> implements CaseInsensitiveSet
{
    public CaseInsensitiveHashSet() {
    }
    
    public CaseInsensitiveHashSet(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public CaseInsensitiveHashSet(final int initialCapacity, final float loadFactor) {
        super(initialCapacity, loadFactor);
    }
    
    public CaseInsensitiveHashSet(@NotNull final Collection<? extends CaseInsensitiveString> collection) {
        super(collection);
    }
}
