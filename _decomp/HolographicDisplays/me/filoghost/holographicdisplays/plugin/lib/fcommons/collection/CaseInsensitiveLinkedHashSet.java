// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import java.util.LinkedHashSet;

public class CaseInsensitiveLinkedHashSet extends LinkedHashSet<CaseInsensitiveString> implements CaseInsensitiveSet
{
    public CaseInsensitiveLinkedHashSet() {
    }
    
    public CaseInsensitiveLinkedHashSet(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public CaseInsensitiveLinkedHashSet(final int initialCapacity, final float loadFactor) {
        super(initialCapacity, loadFactor);
    }
    
    public CaseInsensitiveLinkedHashSet(@NotNull final Collection<? extends CaseInsensitiveString> collection) {
        super(collection);
    }
}
