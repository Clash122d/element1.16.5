// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.procedure.ProcedureParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterBindingImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;

public class ProcedureParamBindings implements QueryParameterBindings
{
    private static final Logger LOG;
    private final ProcedureParameterMetadataImpl parameterMetadata;
    private final SessionFactoryImplementor sessionFactory;
    private final Map<ProcedureParameterImplementor<?>, ProcedureParameterBindingImplementor<?>> bindingMap;
    
    public ProcedureParamBindings(final ProcedureParameterMetadataImpl parameterMetadata, final SessionFactoryImplementor sessionFactory) {
        this.bindingMap = new HashMap<ProcedureParameterImplementor<?>, ProcedureParameterBindingImplementor<?>>();
        this.parameterMetadata = parameterMetadata;
        this.sessionFactory = sessionFactory;
    }
    
    public ProcedureParameterMetadataImpl getParameterMetadata() {
        return this.parameterMetadata;
    }
    
    @Override
    public boolean isBound(final QueryParameterImplementor<?> parameter) {
        return this.bindingMap.containsKey(parameter);
    }
    
    @Override
    public <P> ProcedureParameterBinding<P> getBinding(final QueryParameterImplementor<P> parameter) {
        return this.getQueryParamerBinding((ProcedureParameterImplementor<P>)(ProcedureParameterImplementor)parameter);
    }
    
    public <P> ProcedureParameterBinding<P> getQueryParamerBinding(final ProcedureParameterImplementor<P> parameter) {
        final ProcedureParameterImplementor<P> procParam = this.parameterMetadata.resolve((Parameter<P>)parameter);
        ProcedureParameterBindingImplementor<?> binding = this.bindingMap.get(procParam);
        if (binding == null) {
            if (!this.parameterMetadata.containsReference(parameter)) {
                throw new IllegalArgumentException("Passed parameter is not registered with this query");
            }
            binding = new ProcedureParameterBindingImpl<Object>(procParam, this.sessionFactory);
            this.bindingMap.put(procParam, binding);
        }
        return (ProcedureParameterBinding<P>)binding;
    }
    
    @Override
    public <P> ProcedureParameterBinding<P> getBinding(final String name) {
        final ProcedureParameterImplementor<P> parameter = (ProcedureParameterImplementor<P>)this.parameterMetadata.getQueryParameter(name);
        if (parameter == null) {
            throw new IllegalArgumentException("Parameter does not exist: " + name);
        }
        return this.getQueryParamerBinding(parameter);
    }
    
    @Override
    public <P> ProcedureParameterBinding<P> getBinding(final int position) {
        final ProcedureParameterImplementor<P> parameter = (ProcedureParameterImplementor<P>)this.parameterMetadata.getQueryParameter(position);
        if (parameter == null) {
            throw new IllegalArgumentException("Parameter at position " + position + "does not exist");
        }
        return this.getQueryParamerBinding(parameter);
    }
    
    @Override
    public void validate() {
        this.parameterMetadata.visitRegistrations(queryParameter -> {
            final ProcedureParameterImplementor procParam = (ProcedureParameterImplementor)queryParameter;
            if ((procParam.getMode() == ParameterMode.IN || procParam.getMode() == ParameterMode.INOUT) && !this.getBinding((QueryParameterImplementor<Object>)procParam).isBound()) {
                if (procParam.getPosition() != null) {
                    ProcedureParamBindings.LOG.debugf("Procedure parameter at position %s is not bound", procParam.getPosition());
                }
                else {
                    ProcedureParamBindings.LOG.debugf("Procedure parameter %s is not bound", procParam.getName());
                }
            }
        });
    }
    
    @Override
    public boolean hasAnyMultiValuedBindings() {
        return false;
    }
    
    @Override
    public void visitBindings(final BiConsumer<QueryParameterImplementor<?>, QueryParameterBinding<?>> action) {
        this.bindingMap.forEach(action);
    }
    
    @Override
    public QueryKey.ParameterBindingsMemento generateQueryKeyMemento(final SharedSessionContractImplementor persistenceContext) {
        return ProcedureParamBindings.NO_PARAMETER_BINDING_MEMENTO;
    }
    
    static {
        LOG = Logger.getLogger(QueryParameterBindings.class);
    }
}
