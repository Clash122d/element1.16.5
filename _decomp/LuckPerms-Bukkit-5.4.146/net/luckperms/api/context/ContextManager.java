// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import org.jetbrains.annotations.ApiStatus;
import net.luckperms.api.query.QueryOptions;
import net.luckperms.api.query.QueryMode;
import java.util.Optional;
import net.luckperms.api.model.user.User;

public interface ContextManager
{
    ImmutableContextSet getContext(final Object p0);
    
    Optional<ImmutableContextSet> getContext(final User p0);
    
    ImmutableContextSet getStaticContext();
    
    QueryOptions.Builder queryOptionsBuilder(final QueryMode p0);
    
    QueryOptions getQueryOptions(final Object p0);
    
    Optional<QueryOptions> getQueryOptions(final User p0);
    
    QueryOptions getStaticQueryOptions();
    
    void registerCalculator(final ContextCalculator<?> p0);
    
    void unregisterCalculator(final ContextCalculator<?> p0);
    
    void signalContextUpdate(final Object p0);
    
    @ApiStatus.Internal
    ContextSetFactory getContextSetFactory();
    
    @Deprecated
    default void invalidateCache(final Object subject) {
        this.signalContextUpdate(subject);
    }
}
