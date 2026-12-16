// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import java.util.Iterator;
import java.util.Objects;
import net.luckperms.api.LuckPermsProvider;

public interface ImmutableContextSet extends ContextSet
{
    default Builder builder() {
        return LuckPermsProvider.get().getContextManager().getContextSetFactory().immutableBuilder();
    }
    
    default ImmutableContextSet empty() {
        return LuckPermsProvider.get().getContextManager().getContextSetFactory().immutableEmpty();
    }
    
    default ImmutableContextSet of(final String key, final String value) {
        return LuckPermsProvider.get().getContextManager().getContextSetFactory().immutableOf(key, value);
    }
    
    @Deprecated
    ImmutableContextSet immutableCopy();
    
    public interface Builder
    {
        Builder add(final String p0, final String p1);
        
        default Builder add(final Context entry) {
            Objects.requireNonNull(entry, "entry");
            this.add(entry.getKey(), entry.getValue());
            return this;
        }
        
        default Builder addAll(final Iterable<Context> iterable) {
            for (final Context e : Objects.requireNonNull(iterable, "iterable")) {
                this.add(e);
            }
            return this;
        }
        
        Builder addAll(final ContextSet p0);
        
        ImmutableContextSet build();
    }
}
