// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ParameterStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.NamedCallableQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.Util;
import java.util.Objects;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.QueryHintDefinition;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedStoredProcedureQuery;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;

public class NamedProcedureCallDefinitionImpl implements NamedProcedureCallDefinition
{
    private final String registeredName;
    private final String procedureName;
    private final Class<?>[] resultClasses;
    private final String[] resultSetMappings;
    private final ParameterDefinitions parameterDefinitions;
    private final Map<String, Object> hints;
    
    public NamedProcedureCallDefinitionImpl(final NamedStoredProcedureQuery annotation) {
        this.registeredName = annotation.name();
        this.procedureName = annotation.procedureName();
        this.hints = new QueryHintDefinition(this.registeredName, annotation.hints()).getHintsMap();
        this.resultClasses = annotation.resultClasses();
        this.resultSetMappings = annotation.resultSetMappings();
        this.parameterDefinitions = new ParameterDefinitions(annotation.parameters());
        final boolean specifiesResultClasses = this.resultClasses != null && this.resultClasses.length > 0;
        final boolean specifiesResultSetMappings = this.resultSetMappings != null && this.resultSetMappings.length > 0;
        if (specifiesResultClasses && specifiesResultSetMappings) {
            throw new MappingException(String.format("NamedStoredProcedureQuery [%s] specified both resultClasses and resultSetMappings", this.registeredName));
        }
    }
    
    @Override
    public String getRegistrationName() {
        return this.registeredName;
    }
    
    @Override
    public String getProcedureName() {
        return this.procedureName;
    }
    
    @Override
    public NamedCallableQueryMemento resolve(final SessionFactoryImplementor sessionFactory) {
        final Set<String> collectedQuerySpaces = new HashSet<String>();
        final boolean specifiesResultClasses = this.resultClasses != null && this.resultClasses.length > 0;
        final boolean specifiesResultSetMappings = this.resultSetMappings != null && this.resultSetMappings.length > 0;
        final ResultSetMapping resultSetMapping = this.buildResultSetMapping(this.registeredName, sessionFactory);
        if (specifiesResultClasses) {
            final Class<?>[] resultClasses = this.resultClasses;
            final ResultSetMapping resultSetMapping2 = resultSetMapping;
            final Set<String> obj = collectedQuerySpaces;
            Objects.requireNonNull((HashSet)obj);
            Util.resolveResultSetMappingClasses(resultClasses, resultSetMapping2, (Consumer<String>)obj::add, () -> sessionFactory);
        }
        else if (specifiesResultSetMappings) {
            final String[] resultSetMappings = this.resultSetMappings;
            final ResultSetMapping resultSetMapping3 = resultSetMapping;
            final Set<String> obj2 = collectedQuerySpaces;
            Objects.requireNonNull((HashSet)obj2);
            Util.resolveResultSetMappingNames(resultSetMappings, resultSetMapping3, (Consumer<String>)obj2::add, () -> sessionFactory);
        }
        return new NamedCallableQueryMementoImpl(this.getRegistrationName(), this.procedureName, this.parameterDefinitions.getParameterStrategy(), this.parameterDefinitions.toMementos(sessionFactory), this.resultSetMappings, this.resultClasses, collectedQuerySpaces, false, null, CacheMode.IGNORE, FlushMode.AUTO, false, null, null, null, this.hints);
    }
    
    private ResultSetMapping buildResultSetMapping(final String registeredName, final SessionFactoryImplementor sessionFactory) {
        return sessionFactory.getFastSessionServices().getJdbcValuesMappingProducerProvider().buildResultSetMapping(registeredName, false, sessionFactory);
    }
    
    private static String normalize(final String name) {
        return StringHelper.isNotEmpty(name) ? name : null;
    }
    
    static class ParameterDefinitions
    {
        private final ParameterStrategy parameterStrategy;
        private final ParameterDefinition<?>[] parameterDefinitions;
        
        ParameterDefinitions(final StoredProcedureParameter[] parameters) {
            if (parameters == null || parameters.length == 0) {
                this.parameterStrategy = ParameterStrategy.POSITIONAL;
                this.parameterDefinitions = new ParameterDefinition[0];
            }
            else {
                this.parameterStrategy = (StringHelper.isNotEmpty(parameters[0].name()) ? ParameterStrategy.NAMED : ParameterStrategy.POSITIONAL);
                this.parameterDefinitions = new ParameterDefinition[parameters.length];
                for (int i = 0; i < parameters.length; ++i) {
                    this.parameterDefinitions[i] = new ParameterDefinition<Object>(i + 1, parameters[i]);
                }
            }
        }
        
        public ParameterStrategy getParameterStrategy() {
            return this.parameterStrategy;
        }
        
        public List<NamedCallableQueryMemento.ParameterMemento> toMementos(final SessionFactoryImplementor sessionFactory) {
            final List<NamedCallableQueryMemento.ParameterMemento> mementos = new ArrayList<NamedCallableQueryMemento.ParameterMemento>();
            for (final ParameterDefinition<?> definition : this.parameterDefinitions) {
                mementos.add(definition.toMemento(sessionFactory));
            }
            return mementos;
        }
    }
    
    static class ParameterDefinition<T>
    {
        private final Integer position;
        private final String name;
        private final ParameterMode parameterMode;
        private final Class<T> type;
        
        ParameterDefinition(final int position, final StoredProcedureParameter annotation) {
            this.position = position;
            this.name = NamedProcedureCallDefinitionImpl.normalize(annotation.name());
            this.parameterMode = annotation.mode();
            this.type = annotation.type();
        }
        
        public NamedCallableQueryMemento.ParameterMemento toMemento(final SessionFactoryImplementor sessionFactory) {
            return new NamedCallableQueryMementoImpl.ParameterMementoImpl<Object>(this.position, this.name, this.parameterMode, this.type, sessionFactory.getTypeConfiguration().getBasicTypeForJavaType(this.type));
        }
    }
}
