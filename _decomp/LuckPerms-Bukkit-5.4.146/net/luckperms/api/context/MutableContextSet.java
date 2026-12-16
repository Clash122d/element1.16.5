// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import java.util.Iterator;
import java.util.Objects;
import net.luckperms.api.LuckPermsProvider;

public interface MutableContextSet extends ContextSet
{
    default MutableContextSet create() {
        return LuckPermsProvider.get().getContextManager().getContextSetFactory().mutable();
    }
    
    default MutableContextSet of(final String key, final String value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        final MutableContextSet set = create();
        set.add(key, value);
        return set;
    }
    
    void add(final String p0, final String p1);
    
    default void add(final Context entry) {
        Objects.requireNonNull(entry, "entry");
        this.add(entry.getKey(), entry.getValue());
    }
    
    default void addAll(final Iterable<Context> iterable) {
        for (final Context e : Objects.requireNonNull(iterable, "iterable")) {
            this.add(e);
        }
    }
    
    void addAll(final ContextSet p0);
    
    void remove(final String p0, final String p1);
    
    void removeAll(final String p0);
    
    void clear();
}
