// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmMutationStrategyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqlAstQueryPartProcessingStateImpl;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.MultiTableSqmMutationConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.DeleteHandler;

public class CteDeleteHandler extends AbstractCteMutationHandler implements DeleteHandler
{
    private static final String DELETE_RESULT_TABLE_NAME_PREFIX = "delete_cte_";
    
    protected CteDeleteHandler(final CteTable cteTable, final SqmDeleteStatement<?> sqmDeleteStatement, final DomainParameterXref domainParameterXref, final CteMutationStrategy strategy, final SessionFactoryImplementor sessionFactory) {
        super(cteTable, sqmDeleteStatement, domainParameterXref, strategy, sessionFactory);
    }
    
    @Override
    protected void addDmlCtes(final CteContainer statement, final CteStatement idSelectCte, final MultiTableSqmMutationConverter sqmConverter, final Map<SqmParameter<?>, List<JdbcParameter>> parameterResolutions, final SessionFactoryImplementor factory) {
        final TableGroup mutatingTableGroup = sqmConverter.getMutatingTableGroup();
        final SelectStatement idSelectStatement = (SelectStatement)idSelectCte.getCteDefinition();
        final Stack<SqlAstProcessingState> processingStateStack = sqmConverter.getProcessingStateStack();
        final QuerySpec querySpec = idSelectStatement.getQuerySpec();
        final SqlAstProcessingState currentProcessingState = sqmConverter.getCurrentProcessingState();
        final SqlAstCreationState sqlAstCreationState = sqmConverter.getSqlAstCreationState();
        final Stack<Clause> currentClauseStack = sqmConverter.getCurrentClauseStack();
        Objects.requireNonNull(currentClauseStack);
        processingStateStack.push(new SqlAstQueryPartProcessingStateImpl(querySpec, currentProcessingState, sqlAstCreationState, (Supplier<Clause>)currentClauseStack::getCurrent, false));
        SqmMutationStrategyHelper.visitCollectionTables((EntityMappingType)mutatingTableGroup.getModelPart(), pluralAttribute -> {
            if (pluralAttribute.getSeparateCollectionTable() != null) {
                final boolean useFkTarget = !pluralAttribute.getKeyDescriptor().getTargetPart().isEntityIdentifierMapping();
                if (useFkTarget) {
                    pluralAttribute.getKeyDescriptor().getTargetPart().applySqlSelections(mutatingTableGroup.getNavigablePath(), mutatingTableGroup, sqmConverter, (selection, jdbcMapping) -> idSelectStatement.getDomainResultDescriptors().add(new BasicResult<Object>(selection.getValuesArrayPosition(), null, jdbcMapping)));
                }
                final String tableExpression = pluralAttribute.getSeparateCollectionTable();
                final CteTable dmlResultCte = new CteTable(this.getCteTableName(pluralAttribute), idSelectCte.getCteTable().getCteColumns());
                final NamedTableReference dmlTableReference = new NamedTableReference(tableExpression, "to_delete_", true);
                final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(idSelectCte.getCteTable().getCteColumns().size());
                pluralAttribute.getKeyDescriptor().visitKeySelectables((index, selectable) -> columnReferences.add(new ColumnReference(dmlTableReference, selectable)));
                new DeleteStatement(dmlTableReference, this.createIdSubQueryPredicate(columnReferences, idSelectCte, useFkTarget ? pluralAttribute.getKeyDescriptor().getTargetPart() : null, factory), columnReferences);
                final DeleteStatement deleteStatement;
                final MutationStatement dmlStatement = deleteStatement;
                statement.addCteStatement(new CteStatement(dmlResultCte, dmlStatement));
            }
            return;
        });
        sqmConverter.getProcessingStateStack().pop();
        this.applyDmlOperations(statement, idSelectCte, factory, mutatingTableGroup);
    }
    
    protected void applyDmlOperations(final CteContainer statement, final CteStatement idSelectCte, final SessionFactoryImplementor factory, final TableGroup updatingTableGroup) {
        this.getEntityDescriptor().visitConstraintOrderedTables((tableExpression, tableColumnsVisitationSupplier) -> {
            final String cteTableName = this.getCteTableName(tableExpression);
            if (statement.getCteStatement(cteTableName) == null) {
                final CteTable dmlResultCte = new CteTable(cteTableName, idSelectCte.getCteTable().getCteColumns());
                final TableReference updatingTableReference = updatingTableGroup.getTableReference(updatingTableGroup.getNavigablePath(), tableExpression, true);
                final NamedTableReference dmlTableReference = this.resolveUnionTableReference(updatingTableReference, tableExpression);
                final ArrayList<ColumnReference> columnReferences = new ArrayList<ColumnReference>(idSelectCte.getCteTable().getCteColumns().size());
                tableColumnsVisitationSupplier.get().accept((index, selectable) -> columnReferences.add(new ColumnReference(dmlTableReference, selectable)));
                final MutationStatement dmlStatement = new DeleteStatement(dmlTableReference, this.createIdSubQueryPredicate(columnReferences, idSelectCte, factory), columnReferences);
                statement.addCteStatement(new CteStatement(dmlResultCte, dmlStatement));
            }
        });
    }
    
    @Override
    protected String getCteTableName(String tableExpression) {
        final Dialect dialect = this.getSessionFactory().getJdbcServices().getDialect();
        if (Identifier.isQuoted(tableExpression)) {
            tableExpression = QualifiedNameParser.INSTANCE.parse(tableExpression).getObjectName().getText();
        }
        return Identifier.toIdentifier("delete_cte_" + tableExpression).render(dialect);
    }
    
    protected String getCteTableName(final PluralAttributeMapping pluralAttribute) {
        final Dialect dialect = this.getSessionFactory().getJdbcServices().getDialect();
        final String hibernateEntityName = pluralAttribute.findContainingEntityMapping().getEntityName();
        final String jpaEntityName = this.getSessionFactory().getJpaMetamodel().entity(hibernateEntityName).getName();
        return Identifier.toIdentifier("delete_cte_" + jpaEntityName + "_" + pluralAttribute.getRootPathName().substring(hibernateEntityName.length() + 1)).render(dialect);
    }
}
