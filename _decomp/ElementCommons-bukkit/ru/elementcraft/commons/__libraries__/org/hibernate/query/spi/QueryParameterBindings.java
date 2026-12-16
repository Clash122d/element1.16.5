// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterBindingsImpl;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface QueryParameterBindings
{
    public static final QueryKey.ParameterBindingsMemento NO_PARAMETER_BINDING_MEMENTO = new QueryKey.ParameterBindingsMemento() {};
    @Deprecated(forRemoval = true, since = "6.6")
    public static final QueryParameterBindings NO_PARAM_BINDINGS = new QueryParameterBindings() {
        @Override
        public boolean isBound(final QueryParameterImplementor parameter) {
            return false;
        }
        
        @Override
        public QueryParameterBinding<?> getBinding(final QueryParameterImplementor parameter) {
            return null;
        }
        
        @Override
        public QueryParameterBinding<?> getBinding(final String name) {
            return null;
        }
        
        @Override
        public QueryParameterBinding<?> getBinding(final int position) {
            return null;
        }
        
        @Override
        public void visitBindings(final BiConsumer action) {
        }
        
        @Override
        public void validate() {
        }
        
        @Override
        public boolean hasAnyMultiValuedBindings() {
            return false;
        }
        
        @Override
        public QueryKey.ParameterBindingsMemento generateQueryKeyMemento(final SharedSessionContractImplementor session) {
            return QueryParameterBindings$2.NO_PARAMETER_BINDING_MEMENTO;
        }
    };
    
    boolean isBound(final QueryParameterImplementor<?> p0);
    
    default <P> QueryParameterBinding<P> getBinding(final QueryParameter<P> parameter) {
        return this.getBinding((QueryParameterImplementor<P>)(QueryParameterImplementor)parameter);
    }
    
     <P> QueryParameterBinding<P> getBinding(final QueryParameterImplementor<P> p0);
    
     <P> QueryParameterBinding<P> getBinding(final String p0);
    
     <P> QueryParameterBinding<P> getBinding(final int p0);
    
    void validate();
    
    boolean hasAnyMultiValuedBindings();
    
    QueryKey.ParameterBindingsMemento generateQueryKeyMemento(final SharedSessionContractImplementor p0);
    
    void visitBindings(final BiConsumer<QueryParameterImplementor<?>, QueryParameterBinding<?>> p0);
    
    default QueryParameterBindings empty() {
        return QueryParameterBindingsImpl.EMPTY;
    }
}
