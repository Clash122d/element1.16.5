// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterMetadata;

public interface ParameterMetadataImplementor extends ParameterMetadata
{
    void visitParameters(final Consumer<QueryParameterImplementor<?>> p0);
    
    default void collectAllParameters(final Consumer<QueryParameterImplementor<?>> collector) {
        this.visitParameters(collector);
    }
    
    default void visitRegistrations(final Consumer<? extends QueryParameter<?>> action) {
        this.visitParameters((Consumer<QueryParameterImplementor<?>>)action);
    }
    
    boolean hasAnyMatching(final Predicate<QueryParameterImplementor<?>> p0);
    
    QueryParameterImplementor<?> findQueryParameter(final String p0);
    
    QueryParameterImplementor<?> getQueryParameter(final String p0);
    
    QueryParameterImplementor<?> findQueryParameter(final int p0);
    
    QueryParameterImplementor<?> getQueryParameter(final int p0);
    
     <P> QueryParameterImplementor<P> resolve(final Parameter<P> p0);
    
    QueryParameterBindings createBindings(final SessionFactoryImplementor p0);
}
