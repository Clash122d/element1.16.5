// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.procedure.ProcedureParameter;
import java.util.HashSet;
import java.util.Collections;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ParameterStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;

public class ProcedureParameterMetadataImpl implements ProcedureParameterMetadataImplementor
{
    private ParameterStrategy parameterStrategy;
    private List<ProcedureParameterImplementor<?>> parameters;
    
    public ProcedureParameterMetadataImpl() {
        this.parameterStrategy = ParameterStrategy.UNKNOWN;
    }
    
    public ProcedureParameterMetadataImpl(final NamedCallableQueryMemento memento, final SharedSessionContractImplementor session) {
        this.parameterStrategy = ParameterStrategy.UNKNOWN;
        memento.getParameterMementos().forEach(parameterMemento -> this.registerParameter(parameterMemento.resolve(session)));
    }
    
    public void registerParameter(final ProcedureParameterImplementor parameter) {
        if (parameter.getName() != null) {
            if (this.parameterStrategy == ParameterStrategy.POSITIONAL) {
                throw new IllegalArgumentException("Cannot mix named parameter with positional parameter registrations");
            }
            this.parameterStrategy = ParameterStrategy.NAMED;
        }
        else {
            if (parameter.getPosition() == null) {
                throw new IllegalArgumentException("Unrecognized parameter type : " + parameter);
            }
            if (this.parameterStrategy == ParameterStrategy.NAMED) {
                throw new IllegalArgumentException("Cannot mix positional parameter with named parameter registrations");
            }
            this.parameterStrategy = ParameterStrategy.POSITIONAL;
        }
        if (this.parameters == null) {
            this.parameters = new ArrayList<ProcedureParameterImplementor<?>>();
        }
        this.parameters.add(parameter);
    }
    
    @Override
    public QueryParameterBindings createBindings(final SessionFactoryImplementor sessionFactory) {
        return QueryParameterBindingsImpl.from(this, sessionFactory);
    }
    
    @Override
    public void visitParameters(final Consumer<QueryParameterImplementor<?>> consumer) {
        if (this.parameters != null) {
            this.parameters.forEach(consumer);
        }
    }
    
    @Override
    public boolean hasNamedParameters() {
        return this.parameterStrategy == ParameterStrategy.NAMED;
    }
    
    @Override
    public boolean hasPositionalParameters() {
        return this.parameterStrategy == ParameterStrategy.POSITIONAL;
    }
    
    @Override
    public Set<String> getNamedParameterNames() {
        if (!this.hasNamedParameters()) {
            return Collections.emptySet();
        }
        final Set<String> rtn = new HashSet<String>();
        for (final ProcedureParameter parameter : this.parameters) {
            if (parameter.getName() != null) {
                rtn.add(parameter.getName());
            }
        }
        return rtn;
    }
    
    @Override
    public int getParameterCount() {
        if (this.parameters == null) {
            return 0;
        }
        return this.parameters.size();
    }
    
    @Override
    public boolean containsReference(final QueryParameter parameter) {
        return this.parameters != null && this.parameters.contains(parameter);
    }
    
    public ParameterStrategy getParameterStrategy() {
        return this.parameterStrategy;
    }
    
    @Override
    public boolean hasAnyMatching(final Predicate<QueryParameterImplementor<?>> filter) {
        if (this.parameters.isEmpty()) {
            return false;
        }
        for (final ProcedureParameterImplementor<?> parameter : this.parameters) {
            if (filter.test(parameter)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public ProcedureParameterImplementor<?> findQueryParameter(final String name) {
        for (final ProcedureParameterImplementor<?> parameter : this.parameters) {
            if (name.equals(parameter.getName())) {
                return parameter;
            }
        }
        return null;
    }
    
    @Override
    public ProcedureParameterImplementor<?> getQueryParameter(final String name) {
        final ProcedureParameterImplementor<?> parameter = this.findQueryParameter(name);
        if (parameter != null) {
            return parameter;
        }
        throw new IllegalArgumentException("Named parameter [" + name + "] is not registered with this procedure call");
    }
    
    @Override
    public ProcedureParameterImplementor<?> findQueryParameter(final int positionLabel) {
        for (final ProcedureParameterImplementor<?> parameter : this.parameters) {
            if (parameter.getName() == null && positionLabel == parameter.getPosition()) {
                return parameter;
            }
        }
        return null;
    }
    
    @Override
    public ProcedureParameterImplementor<?> getQueryParameter(final int positionLabel) {
        final ProcedureParameterImplementor<?> queryParameter = this.findQueryParameter(positionLabel);
        if (queryParameter != null) {
            return queryParameter;
        }
        throw new IllegalArgumentException("Positional parameter [" + positionLabel + "] is not registered with this procedure call");
    }
    
    @Override
    public <P> ProcedureParameterImplementor<P> resolve(final Parameter<P> param) {
        if (param instanceof ProcedureParameterImplementor) {
            for (final ProcedureParameterImplementor<?> p : this.parameters) {
                if (p == param) {
                    return (ProcedureParameterImplementor<P>)p;
                }
            }
        }
        return null;
    }
    
    @Override
    public Set<? extends QueryParameter<?>> getRegistrations() {
        if (this.parameters == null) {
            return Collections.emptySet();
        }
        return new HashSet<QueryParameter<?>>(this.parameters);
    }
    
    @Override
    public List<? extends ProcedureParameterImplementor<?>> getRegistrationsAsList() {
        if (this.parameters == null) {
            return Collections.emptyList();
        }
        return this.parameters;
    }
    
    @Override
    public void visitRegistrations(final Consumer<? extends QueryParameter<?>> action) {
        if (this.parameters != null) {
            this.parameters.forEach((Consumer<? super Object>)action);
        }
    }
    
    @Override
    public Set<Integer> getOrdinalParameterLabels() {
        final HashSet<Integer> labels = new HashSet<Integer>();
        this.visitRegistrations(p -> {
            if (p.getPosition() != null) {
                labels.add(p.getPosition());
            }
            return;
        });
        return labels;
    }
}
