// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public class SqmMutationStrategyHelper
{
    private SqmMutationStrategyHelper() {
    }
    
    public static void visitCollectionTables(final EntityMappingType entityDescriptor, final Consumer<PluralAttributeMapping> consumer) {
        if (!entityDescriptor.getEntityPersister().hasCollections()) {
            return;
        }
        entityDescriptor.visitSubTypeAttributeMappings(attributeMapping -> {
            if (attributeMapping instanceof PluralAttributeMapping) {
                consumer.accept(attributeMapping);
            }
            else if (attributeMapping instanceof EmbeddedAttributeMapping) {
                visitCollectionTables((EmbeddedAttributeMapping)attributeMapping, consumer);
            }
        });
    }
    
    private static void visitCollectionTables(final EmbeddedAttributeMapping attributeMapping, final Consumer<PluralAttributeMapping> consumer) {
        attributeMapping.visitSubParts(modelPart -> {
            if (modelPart instanceof PluralAttributeMapping) {
                consumer.accept(modelPart);
            }
            else if (modelPart instanceof EmbeddedAttributeMapping) {
                visitCollectionTables((EmbeddedAttributeMapping)modelPart, consumer);
            }
        }, null);
    }
    
    public static void cleanUpCollectionTables(final EntityMappingType entityDescriptor, final BiFunction<TableReference, PluralAttributeMapping, Predicate> restrictionProducer, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        if (!entityDescriptor.getEntityPersister().hasCollections()) {
            return;
        }
        entityDescriptor.visitSubTypeAttributeMappings(attributeMapping -> {
            if (attributeMapping instanceof PluralAttributeMapping) {
                cleanUpCollectionTable((PluralAttributeMapping)attributeMapping, entityDescriptor, restrictionProducer, jdbcParameterBindings, executionContext);
            }
            else if (attributeMapping instanceof EmbeddedAttributeMapping) {
                cleanUpCollectionTables((EmbeddedAttributeMapping)attributeMapping, entityDescriptor, restrictionProducer, jdbcParameterBindings, executionContext);
            }
        });
    }
    
    private static void cleanUpCollectionTables(final EmbeddedAttributeMapping attributeMapping, final EntityMappingType entityDescriptor, final BiFunction<TableReference, PluralAttributeMapping, Predicate> restrictionProducer, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        attributeMapping.visitSubParts(modelPart -> {
            if (modelPart instanceof PluralAttributeMapping) {
                cleanUpCollectionTable((PluralAttributeMapping)modelPart, entityDescriptor, restrictionProducer, jdbcParameterBindings, executionContext);
            }
            else if (modelPart instanceof EmbeddedAttributeMapping) {
                cleanUpCollectionTables((EmbeddedAttributeMapping)modelPart, entityDescriptor, restrictionProducer, jdbcParameterBindings, executionContext);
            }
        }, null);
    }
    
    private static void cleanUpCollectionTable(final PluralAttributeMapping attributeMapping, final EntityMappingType entityDescriptor, final BiFunction<TableReference, PluralAttributeMapping, Predicate> restrictionProducer, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext) {
        final String separateCollectionTable = attributeMapping.getSeparateCollectionTable();
        final SessionFactoryImplementor sessionFactory = executionContext.getSession().getFactory();
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        if (separateCollectionTable != null) {
            final NamedTableReference tableReference = new NamedTableReference(separateCollectionTable, "to_delete_", true);
            final DeleteStatement sqlAstDelete = new DeleteStatement(tableReference, restrictionProducer.apply(tableReference, attributeMapping));
            jdbcServices.getJdbcMutationExecutor().execute((JdbcOperationQueryMutation)jdbcServices.getJdbcEnvironment().getSqlAstTranslatorFactory().buildMutationTranslator(sessionFactory, sqlAstDelete).translate(jdbcParameterBindings, executionContext.getQueryOptions()), jdbcParameterBindings, sql -> executionContext.getSession().getJdbcCoordinator().getStatementPreparer().prepareStatement(sql), (integer, preparedStatement) -> {}, executionContext);
        }
    }
}
