// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query;

import net.luckperms.api.context.ContextSatisfyMode;
import java.util.Map;
import java.util.Optional;
import net.luckperms.api.context.ImmutableContextSet;
import java.util.Set;
import net.luckperms.api.context.ContextSet;
import net.luckperms.api.LuckPermsProvider;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface QueryOptions
{
    default Builder builder(final QueryMode mode) {
        return LuckPermsProvider.get().getContextManager().queryOptionsBuilder(mode);
    }
    
    default QueryOptions contextual(final ContextSet context, final Set<Flag> flags) {
        return builder(QueryMode.CONTEXTUAL).context(context).flags(flags).build();
    }
    
    default QueryOptions contextual(final ContextSet context) {
        return builder(QueryMode.CONTEXTUAL).context(context).build();
    }
    
    default QueryOptions nonContextual(final Set<Flag> flags) {
        return builder(QueryMode.NON_CONTEXTUAL).flags(flags).build();
    }
    
    default QueryOptions nonContextual() {
        return LuckPermsProvider.get().getQueryOptionsRegistry().defaultNonContextualOptions();
    }
    
    default QueryOptions defaultContextualOptions() {
        return LuckPermsProvider.get().getQueryOptionsRegistry().defaultContextualOptions();
    }
    
    QueryMode mode();
    
    ImmutableContextSet context();
    
    boolean flag(final Flag p0);
    
    Set<Flag> flags();
    
     <O> Optional<O> option(final OptionKey<O> p0);
    
    Map<OptionKey<?>, Object> options();
    
    default boolean satisfies(final ContextSet contextSet) {
        return this.satisfies(contextSet, ContextSatisfyMode.AT_LEAST_ONE_VALUE_PER_KEY);
    }
    
    boolean satisfies(final ContextSet p0, final ContextSatisfyMode p1);
    
    Builder toBuilder();
    
    @ApiStatus.NonExtendable
    public interface Builder
    {
        Builder mode(final QueryMode p0);
        
        Builder context(final ContextSet p0);
        
        Builder flag(final Flag p0, final boolean p1);
        
        Builder flags(final Set<Flag> p0);
        
         <O> Builder option(final OptionKey<O> p0, final O p1);
        
        QueryOptions build();
    }
}
