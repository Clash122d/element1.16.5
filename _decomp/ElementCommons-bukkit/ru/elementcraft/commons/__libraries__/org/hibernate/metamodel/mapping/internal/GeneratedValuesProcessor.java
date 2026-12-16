// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerArrayImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.NoCallbackExecutionContext;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.LoaderSelectBuilder;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class GeneratedValuesProcessor
{
    private final SelectStatement selectStatement;
    private final JdbcOperationQuerySelect jdbcSelect;
    private final List<AttributeMapping> generatedValuesToSelect;
    private final JdbcParametersList jdbcParameters;
    private final EntityPersister entityDescriptor;
    
    public GeneratedValuesProcessor(final EntityPersister entityDescriptor, final List<AttributeMapping> generatedAttributes, final EventType timing, final SessionFactoryImplementor sessionFactory) {
        this.entityDescriptor = entityDescriptor;
        this.generatedValuesToSelect = generatedAttributes;
        if (this.generatedValuesToSelect.isEmpty() || !this.needsSubsequentSelect(timing, generatedAttributes)) {
            this.selectStatement = null;
            this.jdbcSelect = null;
            this.jdbcParameters = null;
        }
        else {
            final JdbcParametersList.Builder builder = JdbcParametersList.newBuilder();
            final List<AttributeMapping> generatedValuesToSelect = this.generatedValuesToSelect;
            final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
            final DomainResult<?> cachedDomainResult = null;
            final int numberOfKeysToLoad = 1;
            final LoadQueryInfluencers loadQueryInfluencers = new LoadQueryInfluencers(sessionFactory);
            final LockOptions read = LockOptions.READ;
            final JdbcParametersList.Builder obj = builder;
            Objects.requireNonNull(obj);
            this.selectStatement = LoaderSelectBuilder.createSelect(entityDescriptor, generatedValuesToSelect, identifierMapping, cachedDomainResult, numberOfKeysToLoad, loadQueryInfluencers, read, obj::add, sessionFactory);
            this.jdbcSelect = sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory().buildSelectTranslator(sessionFactory, this.selectStatement).translate(JdbcParameterBindings.NO_BINDINGS, QueryOptions.NONE);
            this.jdbcParameters = builder.build();
        }
    }
    
    private boolean needsSubsequentSelect(final EventType timing, final List<AttributeMapping> generatedAttributes) {
        if (timing == EventType.INSERT) {
            return this.entityDescriptor.getInsertDelegate() == null || !this.entityDescriptor.getInsertDelegate().supportsArbitraryValues() || generatedAttributes.size() > this.numberOfGeneratedNonIdentifierProperties(timing);
        }
        return this.entityDescriptor.getUpdateDelegate() == null;
    }
    
    private int numberOfGeneratedNonIdentifierProperties(final EventType timing) {
        if (timing == EventType.INSERT) {
            return this.entityDescriptor.getInsertGeneratedProperties().size() - (this.entityDescriptor.isIdentifierAssignedByInsert() ? 1 : 0);
        }
        return 0;
    }
    
    public static List<AttributeMapping> getGeneratedAttributes(final EntityMappingType entityDescriptor, final EventType timing) {
        final Generator[] generators = entityDescriptor.getEntityPersister().getEntityMetamodel().getGenerators();
        final List<AttributeMapping> generatedValuesToSelect = new ArrayList<AttributeMapping>();
        entityDescriptor.forEachAttributeMapping(mapping -> {
            final Generator generator = generators[mapping.getStateArrayPosition()];
            if (generator != null && generator.generatedOnExecution() && generator.getEventTypes().contains(timing)) {
                generatedValuesToSelect.add(mapping);
            }
            return;
        });
        return generatedValuesToSelect;
    }
    
    public void processGeneratedValues(final Object entity, final Object id, final Object[] state, final GeneratedValues generatedValues, final SharedSessionContractImplementor session) {
        if (this.hasActualGeneratedValuesToSelect(session, entity)) {
            if (this.selectStatement != null) {
                final List<Object[]> results = this.executeSelect(id, session);
                assert results.size() == 1;
                this.setEntityAttributes(entity, state, results.get(0));
            }
            else if (generatedValues != null) {
                final List<Object> results2 = generatedValues.getGeneratedValues(this.generatedValuesToSelect);
                this.setEntityAttributes(entity, state, results2.toArray(new Object[0]));
            }
        }
    }
    
    private boolean hasActualGeneratedValuesToSelect(final SharedSessionContractImplementor session, final Object entity) {
        for (final AttributeMapping attributeMapping : this.generatedValuesToSelect) {
            if (attributeMapping.getGenerator().generatedOnExecution(entity, session)) {
                return true;
            }
        }
        return false;
    }
    
    private List<Object[]> executeSelect(final Object id, final SharedSessionContractImplementor session) {
        final JdbcParameterBindings jdbcParamBindings = this.getJdbcParameterBindings(id, session);
        return session.getFactory().getJdbcServices().getJdbcSelectExecutor().list(this.jdbcSelect, jdbcParamBindings, new NoCallbackExecutionContext(session), RowTransformerArrayImpl.INSTANCE, (Class<Object[]>)null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
    }
    
    private JdbcParameterBindings getJdbcParameterBindings(final Object id, final SharedSessionContractImplementor session) {
        final JdbcParameterBindings jdbcParamBindings = new JdbcParameterBindingsImpl(this.jdbcParameters.size());
        final int offset = jdbcParamBindings.registerParametersForEachJdbcValue(id, this.entityDescriptor.getIdentifierMapping(), this.jdbcParameters, session);
        assert offset == this.jdbcParameters.size();
        return jdbcParamBindings;
    }
    
    private void setEntityAttributes(final Object entity, final Object[] state, final Object[] selectionResults) {
        for (int i = 0; i < this.generatedValuesToSelect.size(); ++i) {
            final AttributeMapping attribute = this.generatedValuesToSelect.get(i);
            final Object generatedValue = selectionResults[i];
            state[attribute.getStateArrayPosition()] = generatedValue;
            attribute.getAttributeMetadata().getPropertyAccess().getSetter().set(entity, generatedValue);
        }
    }
    
    public SelectStatement getSelectStatement() {
        return this.selectStatement;
    }
    
    public List<AttributeMapping> getGeneratedValuesToSelect() {
        return this.generatedValuesToSelect;
    }
    
    public JdbcParametersList getJdbcParameters() {
        return this.jdbcParameters;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    public JdbcOperationQuerySelect getJdbcSelect() {
        return this.jdbcSelect;
    }
}
