// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.EntityTypeException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownEntityException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TerminalPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.PathElementException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import java.util.HashMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NamedQueryValidationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedObjectRepository;

public class NamedObjectRepositoryImpl implements NamedObjectRepository
{
    private static final Logger log;
    private final Map<String, NamedSqmQueryMemento> sqmMementoMap;
    private final Map<String, NamedNativeQueryMemento> sqlMementoMap;
    private final Map<String, NamedCallableQueryMemento> callableMementoMap;
    private final Map<String, NamedResultSetMappingMemento> resultSetMappingMementoMap;
    
    public NamedObjectRepositoryImpl(final Map<String, NamedSqmQueryMemento> sqmMementoMap, final Map<String, NamedNativeQueryMemento> sqlMementoMap, final Map<String, NamedCallableQueryMemento> callableMementoMap, final Map<String, NamedResultSetMappingMemento> resultSetMappingMementoMap) {
        this.sqmMementoMap = sqmMementoMap;
        this.sqlMementoMap = sqlMementoMap;
        this.callableMementoMap = callableMementoMap;
        this.resultSetMappingMementoMap = resultSetMappingMementoMap;
    }
    
    @Override
    public NamedSqmQueryMemento getSqmQueryMemento(final String queryName) {
        return this.sqmMementoMap.get(queryName);
    }
    
    @Override
    public void visitSqmQueryMementos(final Consumer<NamedSqmQueryMemento> action) {
        this.sqmMementoMap.values().forEach(action);
    }
    
    @Override
    public void registerSqmQueryMemento(final String name, final NamedSqmQueryMemento descriptor) {
        this.sqmMementoMap.put(name, descriptor);
        this.sqlMementoMap.remove(name);
    }
    
    @Override
    public NamedNativeQueryMemento getNativeQueryMemento(final String queryName) {
        return this.sqlMementoMap.get(queryName);
    }
    
    @Override
    public void visitNativeQueryMementos(final Consumer<NamedNativeQueryMemento> action) {
        this.sqlMementoMap.values().forEach(action);
    }
    
    @Override
    public synchronized void registerNativeQueryMemento(final String name, final NamedNativeQueryMemento descriptor) {
        this.sqlMementoMap.put(name, descriptor);
        this.sqmMementoMap.remove(name);
    }
    
    @Override
    public NamedCallableQueryMemento getCallableQueryMemento(final String name) {
        return this.callableMementoMap.get(name);
    }
    
    @Override
    public void visitCallableQueryMementos(final Consumer<NamedCallableQueryMemento> action) {
        this.callableMementoMap.values().forEach(action);
    }
    
    @Override
    public synchronized void registerCallableQueryMemento(final String name, final NamedCallableQueryMemento memento) {
        this.callableMementoMap.put(name, memento);
    }
    
    @Override
    public NamedResultSetMappingMemento getResultSetMappingMemento(final String mappingName) {
        return this.resultSetMappingMementoMap.get(mappingName);
    }
    
    @Override
    public void visitResultSetMappingMementos(final Consumer<NamedResultSetMappingMemento> action) {
        this.resultSetMappingMementoMap.values().forEach(action);
    }
    
    @Override
    public void registerResultSetMappingMemento(final String name, final NamedResultSetMappingMemento memento) {
        this.resultSetMappingMementoMap.put(name, memento);
    }
    
    @Override
    public NamedQueryMemento resolve(final SessionFactoryImplementor sessionFactory, final MetadataImplementor bootMetamodel, final String registrationName) {
        NamedQueryMemento namedQuery = this.sqlMementoMap.get(registrationName);
        if (namedQuery != null) {
            return namedQuery;
        }
        namedQuery = this.sqmMementoMap.get(registrationName);
        if (namedQuery != null) {
            return namedQuery;
        }
        namedQuery = this.callableMementoMap.get(registrationName);
        if (namedQuery != null) {
            return namedQuery;
        }
        final NamedHqlQueryDefinition namedHqlQueryDefinition = bootMetamodel.getNamedHqlQueryMapping(registrationName);
        if (namedHqlQueryDefinition != null) {
            final NamedSqmQueryMemento resolved = namedHqlQueryDefinition.resolve(sessionFactory);
            this.sqmMementoMap.put(namedHqlQueryDefinition.getRegistrationName(), resolved);
            return resolved;
        }
        final NamedNativeQueryDefinition namedNativeQueryDefinition = bootMetamodel.getNamedNativeQueryMapping(registrationName);
        if (namedNativeQueryDefinition != null) {
            final NamedNativeQueryMemento resolved2 = namedNativeQueryDefinition.resolve(sessionFactory);
            this.sqlMementoMap.put(namedNativeQueryDefinition.getRegistrationName(), resolved2);
            return resolved2;
        }
        final NamedProcedureCallDefinition namedCallableQueryDefinition = bootMetamodel.getNamedProcedureCallMapping(registrationName);
        if (namedCallableQueryDefinition != null) {
            final NamedCallableQueryMemento resolved3 = namedCallableQueryDefinition.resolve(sessionFactory);
            this.callableMementoMap.put(namedCallableQueryDefinition.getRegistrationName(), resolved3);
            return resolved3;
        }
        return null;
    }
    
    @Override
    public void prepare(final SessionFactoryImplementor sessionFactory, final Metadata bootMetamodel) {
        bootMetamodel.visitNamedHqlQueryDefinitions(namedHqlQueryDefinition -> {
            final NamedSqmQueryMemento resolved = namedHqlQueryDefinition.resolve(sessionFactory);
            this.sqmMementoMap.put(namedHqlQueryDefinition.getRegistrationName(), resolved);
            return;
        });
        bootMetamodel.visitNamedNativeQueryDefinitions(namedNativeQueryDefinition -> {
            final NamedNativeQueryMemento resolved2 = namedNativeQueryDefinition.resolve(sessionFactory);
            this.sqlMementoMap.put(namedNativeQueryDefinition.getRegistrationName(), resolved2);
            return;
        });
        bootMetamodel.visitNamedResultSetMappingDefinition(namedResultSetMappingDefinition -> {
            final NamedResultSetMappingMemento resolved3 = namedResultSetMappingDefinition.resolve(() -> sessionFactory);
            this.resultSetMappingMementoMap.put(namedResultSetMappingDefinition.getRegistrationName(), resolved3);
            return;
        });
        bootMetamodel.visitNamedProcedureCallDefinition(namedProcedureCallDefinition -> {
            final NamedCallableQueryMemento resolved4 = namedProcedureCallDefinition.resolve(sessionFactory);
            this.callableMementoMap.put(namedProcedureCallDefinition.getRegistrationName(), resolved4);
        });
    }
    
    @Override
    public void validateNamedQueries(final QueryEngine queryEngine) {
        final Map<String, HibernateException> errors = this.checkNamedQueries(queryEngine);
        if (!errors.isEmpty()) {
            int i = 0;
            final StringBuilder failingQueries = new StringBuilder("Errors in named queries: ");
            for (final Map.Entry<String, HibernateException> entry : errors.entrySet()) {
                QueryLogging.QUERY_MESSAGE_LOGGER.namedQueryError(entry.getKey(), entry.getValue());
                failingQueries.append("\n").append("  [").append(++i).append("] Error in query named '").append(entry.getKey()).append("'").append(": ").append(entry.getValue().getMessage());
            }
            final NamedQueryValidationException exception = new NamedQueryValidationException(failingQueries.toString(), errors);
            final Collection<HibernateException> values = errors.values();
            final NamedQueryValidationException obj = exception;
            Objects.requireNonNull(obj);
            values.forEach(obj::addSuppressed);
            throw exception;
        }
    }
    
    @Override
    public Map<String, HibernateException> checkNamedQueries(final QueryEngine queryEngine) {
        final Map<String, HibernateException> errors = new HashMap<String, HibernateException>();
        final QueryInterpretationCache interpretationCache = queryEngine.getInterpretationCache();
        NamedObjectRepositoryImpl.log.debugf("Checking %s named HQL queries", this.sqmMementoMap.size());
        for (final NamedSqmQueryMemento hqlMemento : this.sqmMementoMap.values()) {
            final String queryString = hqlMemento.getHqlString();
            final String registrationName = hqlMemento.getRegistrationName();
            try {
                NamedObjectRepositoryImpl.log.debugf("Checking named HQL query: %s", registrationName);
                interpretationCache.resolveHqlInterpretation(queryString, (Class<Object>)null, queryEngine.getHqlTranslator());
            }
            catch (final QueryException e) {
                errors.put(registrationName, e);
            }
            catch (final PathElementException | TerminalPathException e2) {
                errors.put(registrationName, new UnknownPathException(e2.getMessage(), queryString, e2));
            }
            catch (final EntityTypeException e3) {
                errors.put(registrationName, new UnknownEntityException(e3.getMessage(), e3.getReference(), e3));
            }
        }
        NamedObjectRepositoryImpl.log.debugf("Checking %s named SQL queries", this.sqlMementoMap.size());
        for (final NamedNativeQueryMemento memento : this.sqlMementoMap.values()) {
            memento.validate(queryEngine);
        }
        return errors;
    }
    
    @Override
    public void close() {
        this.sqmMementoMap.clear();
        this.sqlMementoMap.clear();
        this.callableMementoMap.clear();
        this.resultSetMappingMementoMap.clear();
    }
    
    static {
        log = Logger.getLogger(NamedObjectRepository.class);
    }
}
