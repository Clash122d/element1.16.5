// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.util.function.Consumer;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ParameterMetadata
{
    int getParameterCount();
    
    QueryParameter<?> findQueryParameter(final String p0);
    
    QueryParameter<?> getQueryParameter(final String p0);
    
    QueryParameter<?> findQueryParameter(final int p0);
    
    QueryParameter<?> getQueryParameter(final int p0);
    
     <P> QueryParameter<P> resolve(final Parameter<P> p0);
    
    default <T> BindableType<T> getInferredParameterType(final QueryParameter<T> parameter) {
        return null;
    }
    
    boolean containsReference(final QueryParameter<?> p0);
    
    Set<? extends QueryParameter<?>> getRegistrations();
    
    void visitRegistrations(final Consumer<? extends QueryParameter<?>> p0);
    
    boolean hasNamedParameters();
    
    Set<String> getNamedParameterNames();
    
    boolean hasPositionalParameters();
    
    Set<Integer> getOrdinalParameterLabels();
}
