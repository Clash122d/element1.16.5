// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGeneratorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityTableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.UniqueKeySelectingDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.NaturalIdHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.GetGeneratedKeysDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.InsertReturningDelegate;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.TableGroupImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerArrayImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.CachedJdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.ResultSetAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesResultSetImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.DirectResultSetAccess;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.SQLException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValueBasicResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class GeneratedValuesHelper
{
    private static final CoreMessageLogger LOG;
    
    public static GeneratedValues getGeneratedValues(final ResultSet resultSet, final EntityPersister persister, final EventType timing, final WrapperOptions wrapperOptions) throws SQLException {
        if (resultSet == null) {
            return null;
        }
        final GeneratedValuesMutationDelegate delegate = persister.getMutationDelegate((timing == EventType.INSERT) ? MutationType.INSERT : MutationType.UPDATE);
        final GeneratedValuesMappingProducer mappingProducer = (GeneratedValuesMappingProducer)delegate.getGeneratedValuesMappingProducer();
        final List<GeneratedValueBasicResultBuilder> resultBuilders = mappingProducer.getResultBuilders();
        final List<ModelPart> generatedProperties = new ArrayList<ModelPart>(resultBuilders.size());
        for (final GeneratedValueBasicResultBuilder resultBuilder : resultBuilders) {
            generatedProperties.add(resultBuilder.getModelPart());
        }
        final GeneratedValuesImpl generatedValues = new GeneratedValuesImpl(generatedProperties);
        final Object[] results = readGeneratedValues(resultSet, persister, mappingProducer, wrapperOptions.getSession());
        if (GeneratedValuesHelper.LOG.isDebugEnabled()) {
            GeneratedValuesHelper.LOG.debugf("Extracted generated values %s: %s", MessageHelper.infoString(persister), results);
        }
        for (int i = 0; i < results.length; ++i) {
            generatedValues.addGeneratedValue(generatedProperties.get(i), results[i]);
        }
        return generatedValues;
    }
    
    private static Object[] readGeneratedValues(final ResultSet resultSet, final EntityPersister persister, final JdbcValuesMappingProducer mappingProducer, final SharedSessionContractImplementor session) {
        final ExecutionContext executionContext = new BaseExecutionContext(session);
        DirectResultSetAccess directResultSetAccess;
        try {
            directResultSetAccess = new DirectResultSetAccess(session, (PreparedStatement)resultSet.getStatement(), resultSet);
        }
        catch (final SQLException e) {
            throw new HibernateException("Could not retrieve statement from generated values result set", e);
        }
        final JdbcValues jdbcValues = new JdbcValuesResultSetImpl(directResultSetAccess, null, null, QueryOptions.NONE, true, mappingProducer.resolve(directResultSetAccess, session.getLoadQueryInfluencers(), session.getSessionFactory()), null, executionContext);
        final JdbcValuesSourceProcessingOptions processingOptions = new JdbcValuesSourceProcessingOptions() {
            @Override
            public Object getEffectiveOptionalObject() {
                return null;
            }
            
            @Override
            public String getEffectiveOptionalEntityName() {
                return null;
            }
            
            @Override
            public Object getEffectiveOptionalId() {
                return null;
            }
            
            @Override
            public boolean shouldReturnProxies() {
                return true;
            }
        };
        final JdbcValuesSourceProcessingStateStandardImpl valuesProcessingState = new JdbcValuesSourceProcessingStateStandardImpl(executionContext, processingOptions);
        final RowReader<Object[]> rowReader = ResultsHelper.createRowReader(session.getFactory(), RowTransformerArrayImpl.instance(), Object[].class, jdbcValues);
        final RowProcessingStateStandardImpl rowProcessingState = new RowProcessingStateStandardImpl(valuesProcessingState, executionContext, rowReader, jdbcValues);
        final List<Object[]> results = ListResultsConsumer.instance(ListResultsConsumer.UniqueSemantic.NONE).consume(jdbcValues, session, processingOptions, valuesProcessingState, rowProcessingState, rowReader);
        if (results.isEmpty()) {
            throw new HibernateException("The database returned no natively generated values : " + persister.getNavigableRole().getFullPath());
        }
        return results.get(0);
    }
    
    public static GeneratedValuesMappingProducer createMappingProducer(final EntityPersister persister, final EventType timing, final boolean supportsArbitraryValues, final boolean supportsRowId) {
        final NavigablePath parentNavigablePath = new NavigablePath(persister.getEntityName());
        final TableGroup tableGroup = new TableGroupImpl(parentNavigablePath, null, new NamedTableReference("t", "t"), persister);
        final List<? extends ModelPart> generatedProperties = getActualGeneratedModelParts(persister, timing, supportsArbitraryValues, supportsRowId);
        final GeneratedValuesMappingProducer mappingProducer = new GeneratedValuesMappingProducer();
        for (int i = 0; i < generatedProperties.size(); ++i) {
            final ModelPart modelPart = (ModelPart)generatedProperties.get(i);
            final BasicValuedModelPart basicModelPart = modelPart.asBasicValuedModelPart();
            if (basicModelPart == null) {
                throw new UnsupportedOperationException("Unsupported generated ModelPart: " + modelPart.getPartName());
            }
            final GeneratedValueBasicResultBuilder resultBuilder = new GeneratedValueBasicResultBuilder(parentNavigablePath.append(basicModelPart.getSelectableName()), basicModelPart, tableGroup, supportsArbitraryValues ? Integer.valueOf(i) : null);
            mappingProducer.addResultBuilder(resultBuilder);
        }
        return mappingProducer;
    }
    
    public static BasicValuedModelPart getActualGeneratedModelPart(final BasicValuedModelPart modelPart) {
        return modelPart.isEntityIdentifierMapping() ? modelPart.findContainingEntityMapping().getRootEntityDescriptor().getIdentifierMapping().asBasicValuedModelPart() : modelPart;
    }
    
    private static List<? extends ModelPart> getActualGeneratedModelParts(final EntityPersister persister, final EventType timing, final boolean supportsArbitraryValues, final boolean supportsRowId) {
        if (timing != EventType.INSERT) {
            return persister.getUpdateGeneratedProperties();
        }
        final List<? extends ModelPart> generatedProperties = supportsArbitraryValues ? persister.getInsertGeneratedProperties() : List.of(persister.getIdentifierMapping());
        if (persister.getRowIdMapping() != null && supportsRowId) {
            final List<ModelPart> newList = new ArrayList<ModelPart>(generatedProperties.size() + 1);
            newList.addAll(generatedProperties);
            newList.add(persister.getRowIdMapping());
            return Collections.unmodifiableList((List<? extends ModelPart>)newList);
        }
        return generatedProperties;
    }
    
    public static GeneratedValuesMutationDelegate getGeneratedValuesDelegate(final EntityPersister persister, final EventType timing) {
        final boolean hasGeneratedProperties = !persister.getGeneratedProperties(timing).isEmpty();
        final boolean hasRowId = timing == EventType.INSERT && persister.getRowIdMapping() != null;
        final Dialect dialect = persister.getFactory().getJdbcServices().getDialect();
        if (hasRowId && dialect.supportsInsertReturning() && dialect.supportsInsertReturningRowId() && noCustomSql(persister, timing)) {
            return new InsertReturningDelegate(persister, timing);
        }
        if (!hasGeneratedProperties) {
            return null;
        }
        if (dialect.supportsInsertReturningGeneratedKeys() && persister.getFactory().getSessionFactoryOptions().isGetGeneratedKeysEnabled()) {
            return new GetGeneratedKeysDelegate(persister, false, timing);
        }
        if (supportsReturning(dialect, timing) && noCustomSql(persister, timing)) {
            return new InsertReturningDelegate(persister, timing);
        }
        if (timing == EventType.INSERT && persister.getNaturalIdentifierProperties() != null && !persister.getEntityMetamodel().isNaturalIdentifierInsertGenerated()) {
            return new UniqueKeySelectingDelegate(persister, NaturalIdHelper.getNaturalIdPropertyNames(persister), timing);
        }
        return null;
    }
    
    private static boolean supportsReturning(final Dialect dialect, final EventType timing) {
        return (timing == EventType.INSERT) ? dialect.supportsInsertReturning() : dialect.supportsUpdateReturning();
    }
    
    public static boolean noCustomSql(final EntityPersister persister, final EventType timing) {
        final EntityTableMapping identifierTable = persister.getIdentifierTableMapping();
        final TableMapping.MutationDetails mutationDetails = (timing == EventType.INSERT) ? identifierTable.getInsertDetails() : identifierTable.getUpdateDetails();
        return mutationDetails.getCustomSql() == null;
    }
    
    static {
        LOG = CoreLogging.messageLogger(IdentifierGeneratorHelper.class);
    }
}
