// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ParameterStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.AbstractNamedQueryMemento;

public class NamedCallableQueryMementoImpl extends AbstractNamedQueryMemento implements NamedCallableQueryMemento
{
    private final String callableName;
    private final ParameterStrategy parameterStrategy;
    private final List<NamedCallableQueryMemento.ParameterMemento> parameterMementos;
    private final String[] resultSetMappingNames;
    private final Class<?>[] resultSetMappingClasses;
    private final Set<String> querySpaces;
    
    public NamedCallableQueryMementoImpl(final String name, final String callableName, final ParameterStrategy parameterStrategy, final List<NamedCallableQueryMemento.ParameterMemento> parameterMementos, final String[] resultSetMappingNames, final Class<?>[] resultSetMappingClasses, final Set<String> querySpaces, final Boolean cacheable, final String cacheRegion, final CacheMode cacheMode, final FlushMode flushMode, final Boolean readOnly, final Integer timeout, final Integer fetchSize, final String comment, final Map<String, Object> hints) {
        super(name, Object.class, cacheable, cacheRegion, cacheMode, flushMode, readOnly, timeout, fetchSize, comment, hints);
        this.callableName = callableName;
        this.parameterStrategy = parameterStrategy;
        this.parameterMementos = parameterMementos;
        this.resultSetMappingNames = resultSetMappingNames;
        this.resultSetMappingClasses = resultSetMappingClasses;
        this.querySpaces = querySpaces;
    }
    
    @Override
    public String getCallableName() {
        return this.callableName;
    }
    
    @Override
    public List<NamedCallableQueryMemento.ParameterMemento> getParameterMementos() {
        return this.parameterMementos;
    }
    
    @Override
    public ParameterStrategy getParameterStrategy() {
        return this.parameterStrategy;
    }
    
    @Override
    public String[] getResultSetMappingNames() {
        return this.resultSetMappingNames;
    }
    
    @Override
    public Class<?>[] getResultSetMappingClasses() {
        return this.resultSetMappingClasses;
    }
    
    @Override
    public Set<String> getQuerySpaces() {
        return this.querySpaces;
    }
    
    @Override
    public ProcedureCallImplementor<?> makeProcedureCall(final SharedSessionContractImplementor session) {
        return new ProcedureCallImpl<Object>(session, (NamedCallableQueryMemento)this);
    }
    
    @Override
    public ProcedureCall makeProcedureCall(final SharedSessionContractImplementor session, final String... resultSetMappingNames) {
        return new ProcedureCallImpl<Object>(session, this, resultSetMappingNames);
    }
    
    @Override
    public ProcedureCall makeProcedureCall(final SharedSessionContractImplementor session, final Class<?>... resultSetJavaTypes) {
        return null;
    }
    
    @Override
    public <T> QueryImplementor<T> toQuery(final SharedSessionContractImplementor session) {
        return new ProcedureCallImpl<T>(session, (NamedCallableQueryMemento)this);
    }
    
    @Override
    public <T> ProcedureCallImplementor<T> toQuery(final SharedSessionContractImplementor session, final Class<T> javaType) {
        return new ProcedureCallImpl<T>(session, (NamedCallableQueryMemento)this, (Class<?>[])new Class[] { javaType });
    }
    
    @Override
    public NamedQueryMemento makeCopy(final String name) {
        return new NamedCallableQueryMementoImpl(name, this.callableName, this.parameterStrategy, this.parameterMementos, this.resultSetMappingNames, this.resultSetMappingClasses, this.querySpaces, this.getCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getFlushMode(), this.getReadOnly(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.getHints());
    }
    
    @Override
    public void validate(final QueryEngine queryEngine) {
    }
    
    public static class ParameterMementoImpl<T> implements NamedCallableQueryMemento.ParameterMemento
    {
        private final Integer position;
        private final String name;
        private final ParameterMode mode;
        private final Class<T> type;
        private final BindableType<T> hibernateType;
        
        public ParameterMementoImpl(final int position, final String name, final ParameterMode mode, final Class<T> type, final BindableType<T> hibernateType) {
            this.position = position;
            this.name = name;
            this.mode = mode;
            this.type = type;
            this.hibernateType = hibernateType;
        }
        
        public Integer getPosition() {
            return this.position;
        }
        
        public String getName() {
            return this.name;
        }
        
        public ParameterMode getMode() {
            return this.mode;
        }
        
        public Class<T> getType() {
            return this.type;
        }
        
        public BindableType<T> getHibernateType() {
            return this.hibernateType;
        }
        
        @Override
        public ProcedureParameterImplementor<T> resolve(final SharedSessionContractImplementor session) {
            if (this.getName() != null) {
                return new ProcedureParameterImpl<T>(this.getName(), this.getMode(), this.type, this.getHibernateType());
            }
            return new ProcedureParameterImpl<T>(this.getPosition(), this.getMode(), this.type, this.getHibernateType());
        }
        
        public static <U> ParameterMementoImpl<U> fromRegistration(final ProcedureParameterImplementor<U> registration) {
            return new ParameterMementoImpl<U>(registration.getPosition(), registration.getName(), registration.getMode(), registration.getParameterType(), registration.getHibernateType());
        }
    }
}
