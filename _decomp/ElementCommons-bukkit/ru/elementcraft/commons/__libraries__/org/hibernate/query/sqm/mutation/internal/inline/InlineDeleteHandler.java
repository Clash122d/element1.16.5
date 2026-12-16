// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.inline;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.StatementCreatorHelper;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.SoftDeleteHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmJdbcExecutionContextAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmMutationStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.List;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MatchingIdSelectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcMutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.DeleteHandler;

public class InlineDeleteHandler implements DeleteHandler
{
    private final MatchingIdRestrictionProducer matchingIdsPredicateProducer;
    private final SqmDeleteStatement<?> sqmDeleteStatement;
    private final DomainParameterXref domainParameterXref;
    private final DomainQueryExecutionContext executionContext;
    private final SessionFactoryImplementor sessionFactory;
    private final SqlAstTranslatorFactory sqlAstTranslatorFactory;
    private final JdbcMutationExecutor jdbcMutationExecutor;
    
    protected InlineDeleteHandler(final MatchingIdRestrictionProducer matchingIdsPredicateProducer, final SqmDeleteStatement<?> sqmDeleteStatement, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        this.sqmDeleteStatement = sqmDeleteStatement;
        this.domainParameterXref = domainParameterXref;
        this.matchingIdsPredicateProducer = matchingIdsPredicateProducer;
        this.executionContext = context;
        this.sessionFactory = this.executionContext.getSession().getFactory();
        this.sqlAstTranslatorFactory = this.sessionFactory.getJdbcServices().getJdbcEnvironment().getSqlAstTranslatorFactory();
        this.jdbcMutationExecutor = this.sessionFactory.getJdbcServices().getJdbcMutationExecutor();
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        final List<Object> idsAndFks = MatchingIdSelectionHelper.selectMatchingIds(this.sqmDeleteStatement, this.domainParameterXref, executionContext);
        if (idsAndFks == null || idsAndFks.isEmpty()) {
            return 0;
        }
        final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
        final String mutatingEntityName = this.sqmDeleteStatement.getTarget().getModel().getHibernateEntityName();
        final EntityMappingType entityDescriptor = factory.getRuntimeMetamodels().getEntityMappingType(mutatingEntityName);
        final List<Expression> inListExpressions = this.matchingIdsPredicateProducer.produceIdExpressionList(idsAndFks, entityDescriptor);
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(this.domainParameterXref.getQueryParameterCount());
        final MutableInteger valueIndexCounter = new MutableInteger();
        SqmMutationStrategyHelper.visitCollectionTables(entityDescriptor, pluralAttribute -> {
            if (pluralAttribute.getSeparateCollectionTable() != null) {
                final ModelPart fkTargetPart = pluralAttribute.getKeyDescriptor().getTargetPart();
                int valueIndex;
                if (fkTargetPart.isEntityIdentifierMapping()) {
                    valueIndex = 0;
                }
                else {
                    if (valueIndexCounter.get() == 0) {
                        valueIndexCounter.set(entityDescriptor.getIdentifierMapping().getJdbcTypeCount());
                    }
                    valueIndex = valueIndexCounter.get();
                    valueIndexCounter.plus(fkTargetPart.getJdbcTypeCount());
                }
                this.executeDelete(pluralAttribute.getSeparateCollectionTable(), entityDescriptor, () -> {
                    Objects.requireNonNull(fkTargetPart);
                    return fkTargetPart::forEachSelectable;
                }, inListExpressions, valueIndex, fkTargetPart, jdbcParameterBindings, executionContext);
            }
            return;
        });
        final SoftDeleteMapping softDeleteMapping = entityDescriptor.getSoftDeleteMapping();
        if (softDeleteMapping != null) {
            this.performSoftDelete(entityDescriptor, inListExpressions, jdbcParameterBindings, executionContext);
        }
        else {
            entityDescriptor.visitConstraintOrderedTables((tableExpression, tableKeyColumnsVisitationSupplier) -> this.executeDelete(tableExpression, entityDescriptor, tableKeyColumnsVisitationSupplier, inListExpressions, 0, null, jdbcParameterBindings, executionContext));
        }
        return idsAndFks.size();
    }
    
    private void performSoftDelete(final EntityMappingType entityDescriptor, final List<Expression> idExpressions, final JdbcParameterBindings jdbcParameterBindings, final DomainQueryExecutionContext executionContext) {
        final TableDetails softDeleteTable = entityDescriptor.getSoftDeleteTableDetails();
        final SoftDeleteMapping softDeleteMapping = entityDescriptor.getSoftDeleteMapping();
        assert softDeleteMapping != null;
        final NamedTableReference targetTableReference = new NamedTableReference(softDeleteTable.getTableName(), "to_delete_");
        final SqmJdbcExecutionContextAdapter executionContextAdapter = SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext);
        final Predicate matchingIdsPredicate = this.matchingIdsPredicateProducer.produceRestriction(idExpressions, entityDescriptor, 0, entityDescriptor.getIdentifierMapping(), targetTableReference, null, executionContextAdapter);
        final Predicate predicate = Predicate.combinePredicates(matchingIdsPredicate, SoftDeleteHelper.createNonSoftDeletedRestriction(targetTableReference, softDeleteMapping));
        final Assignment softDeleteAssignment = SoftDeleteHelper.createSoftDeleteAssignment(targetTableReference, softDeleteMapping);
        final UpdateStatement updateStatement = new UpdateStatement(targetTableReference, Collections.singletonList(softDeleteAssignment), predicate);
        final JdbcOperationQueryMutation jdbcOperation = (JdbcOperationQueryMutation)this.sqlAstTranslatorFactory.buildMutationTranslator(this.sessionFactory, updateStatement).translate(jdbcParameterBindings, executionContext.getQueryOptions());
        this.jdbcMutationExecutor.execute(jdbcOperation, jdbcParameterBindings, this::prepareQueryStatement, (integer, preparedStatement) -> {}, executionContextAdapter);
    }
    
    private void executeDelete(final String targetTableExpression, final EntityMappingType entityDescriptor, final Supplier<Consumer<SelectableConsumer>> tableKeyColumnsVisitationSupplier, final List<Expression> idExpressions, final int valueIndex, final ModelPart valueModelPart, final JdbcParameterBindings jdbcParameterBindings, final DomainQueryExecutionContext executionContext) {
        final NamedTableReference targetTableReference = new NamedTableReference(targetTableExpression, "to_delete_");
        final SqmJdbcExecutionContextAdapter executionContextAdapter = SqmJdbcExecutionContextAdapter.omittingLockingAndPaging(executionContext);
        final Predicate matchingIdsPredicate = this.matchingIdsPredicateProducer.produceRestriction(idExpressions, entityDescriptor, valueIndex, valueModelPart, targetTableReference, tableKeyColumnsVisitationSupplier, executionContextAdapter);
        final DeleteStatement deleteStatement = new DeleteStatement(targetTableReference, matchingIdsPredicate);
        final JdbcOperationQueryMutation jdbcOperation = (JdbcOperationQueryMutation)this.sqlAstTranslatorFactory.buildMutationTranslator(this.sessionFactory, deleteStatement).translate(jdbcParameterBindings, executionContext.getQueryOptions());
        this.jdbcMutationExecutor.execute(jdbcOperation, jdbcParameterBindings, this::prepareQueryStatement, (integer, preparedStatement) -> {}, executionContextAdapter);
    }
    
    private PreparedStatement prepareQueryStatement(final String sql) {
        return StatementCreatorHelper.prepareQueryStatement(sql, this.executionContext.getSession());
    }
}
