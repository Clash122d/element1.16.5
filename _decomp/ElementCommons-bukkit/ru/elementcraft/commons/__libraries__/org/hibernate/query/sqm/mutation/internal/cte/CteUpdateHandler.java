// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedNameParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmSetClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertSelectStatement;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.TableGroupImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.Assignment;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.UpdateHandler;

public class CteUpdateHandler extends AbstractCteMutationHandler implements UpdateHandler
{
    private static final String UPDATE_RESULT_TABLE_NAME_PREFIX = "update_cte_";
    private static final String INSERT_RESULT_TABLE_NAME_PREFIX = "insert_cte_";
    
    public CteUpdateHandler(final CteTable cteTable, final SqmUpdateStatement<?> sqmStatement, final DomainParameterXref domainParameterXref, final CteMutationStrategy strategy, final SessionFactoryImplementor sessionFactory) {
        super(cteTable, sqmStatement, domainParameterXref, strategy, sessionFactory);
    }
    
    @Override
    protected void addDmlCtes(final CteContainer statement, final CteStatement idSelectCte, final MultiTableSqmMutationConverter sqmConverter, final Map<SqmParameter<?>, List<JdbcParameter>> parameterResolutions, final SessionFactoryImplementor factory) {
        final TableGroup updatingTableGroup = sqmConverter.getMutatingTableGroup();
        final SqmUpdateStatement<?> updateStatement = (SqmUpdateStatement)this.getSqmDeleteOrUpdateStatement();
        final EntityMappingType entityDescriptor = this.getEntityDescriptor();
        final AbstractEntityPersister entityPersister = (AbstractEntityPersister)entityDescriptor.getEntityPersister();
        final String rootEntityName = entityPersister.getRootEntityName();
        final EntityPersister rootEntityDescriptor = factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(rootEntityName);
        final String hierarchyRootTableName = ((Joinable)rootEntityDescriptor).getTableName();
        final TableReference hierarchyRootTableReference = updatingTableGroup.resolveTableReference(updatingTableGroup.getNavigablePath(), hierarchyRootTableName);
        assert hierarchyRootTableReference != null;
        final SqmSetClause setClause = updateStatement.getSetClause();
        final List<Assignment> assignments = sqmConverter.visitSetClause(setClause);
        for (final Map.Entry<SqmParameter<?>, List<List<JdbcParameter>>> entry : sqmConverter.getJdbcParamsBySqmParam().entrySet()) {
            parameterResolutions.put(entry.getKey(), entry.getValue().get(entry.getValue().size() - 1));
        }
        final List<Assignment> obj = assignments;
        Objects.requireNonNull(obj);
        sqmConverter.addVersionedAssignment((Consumer<Assignment>)obj::add, updateStatement);
        final Map<String, TableReference> tableReferenceByAlias = (Map<String, TableReference>)CollectionHelper.mapOfSize(updatingTableGroup.getTableReferenceJoins().size() + 1);
        final TableReference primaryTableReference = updatingTableGroup.getPrimaryTableReference();
        final Map<String, TableReference> obj2 = tableReferenceByAlias;
        Objects.requireNonNull(obj2);
        this.collectTableReference(primaryTableReference, (BiConsumer<String, TableReference>)obj2::put);
        for (int i = 0; i < updatingTableGroup.getTableReferenceJoins().size(); ++i) {
            final TableReferenceJoin tableReferenceJoin = updatingTableGroup.getTableReferenceJoins().get(i);
            final Map<String, TableReference> obj3 = tableReferenceByAlias;
            Objects.requireNonNull(obj3);
            this.collectTableReference(tableReferenceJoin, (BiConsumer<String, TableReference>)obj3::put);
        }
        final Map<TableReference, List<Assignment>> assignmentsByTable = (Map<TableReference, List<Assignment>>)CollectionHelper.mapOfSize(updatingTableGroup.getTableReferenceJoins().size() + 1);
        for (int j = 0; j < assignments.size(); ++j) {
            final Assignment assignment = assignments.get(j);
            final List<ColumnReference> assignmentColumnRefs = assignment.getAssignable().getColumnReferences();
            TableReference assignmentTableReference = null;
            for (int c = 0; c < assignmentColumnRefs.size(); ++c) {
                final ColumnReference columnReference = assignmentColumnRefs.get(c);
                final TableReference tableReference = this.resolveTableReference(columnReference, tableReferenceByAlias);
                if (assignmentTableReference != null && !assignmentTableReference.equals(tableReference)) {
                    throw new IllegalStateException("Assignment referred to columns from multiple tables");
                }
                assignmentTableReference = tableReference;
            }
            assert assignmentTableReference != null;
            List<Assignment> assignmentsForTable = assignmentsByTable.get(assignmentTableReference);
            if (assignmentsForTable == null) {
                assignmentsForTable = new ArrayList<Assignment>();
                assignmentsByTable.put(assignmentTableReference, assignmentsForTable);
            }
            assignmentsForTable.add(assignment);
        }
        String tableExpression = null;
        NamedTableReference dmlTableReference = null;
        for (int j = 0; j < entityPersister.getTableSpan(); ++j) {
            if (entityPersister.isNullableTable(j)) {
                tableExpression = entityPersister.getTableName(j);
                final TableReference updatingTableReference = updatingTableGroup.getTableReference(updatingTableGroup.getNavigablePath(), tableExpression, true);
                final List<Assignment> assignmentList = assignmentsByTable.get(updatingTableReference);
                if (assignmentList != null) {
                    final String insertCteTableName = this.getInsertCteTableName(tableExpression);
                    if (statement.getCteStatement(insertCteTableName) == null) {
                        final CteTable dmlResultCte = new CteTable(insertCteTableName, idSelectCte.getCteTable().getCteColumns());
                        dmlTableReference = this.resolveUnionTableReference(updatingTableReference, tableExpression);
                        final NamedTableReference existsTableReference = new NamedTableReference(tableExpression, "dml_");
                        final List<ColumnReference> existsKeyColumns = new ArrayList<ColumnReference>(idSelectCte.getCteTable().getCteColumns().size());
                        final String[] keyColumns = entityPersister.getKeyColumns(j);
                        entityPersister.getIdentifierMapping().forEachSelectable((selectionIndex, selectableMapping) -> existsKeyColumns.add(new ColumnReference(existsTableReference, keyColumns[selectionIndex], selectableMapping.getJdbcMapping())));
                        final QuerySpec querySpec = this.createIdSubQuery(idSelectCte, null, factory).asRootQuery();
                        final QuerySpec existsQuerySpec = new QuerySpec(false);
                        existsQuerySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(new QueryLiteral<Object>((Object)1, factory.getTypeConfiguration().getBasicTypeForJavaType(Integer.class))));
                        existsQuerySpec.getFromClause().addRoot(new TableGroupImpl(null, null, existsTableReference, entityPersister));
                        existsQuerySpec.applyPredicate(new ComparisonPredicate(this.asExpression(existsKeyColumns), ComparisonOperator.EQUAL, this.asExpression(querySpec.getSelectClause())));
                        querySpec.applyPredicate(new ExistsPredicate(existsQuerySpec, true, factory.getTypeConfiguration().getBasicTypeForJavaType(Boolean.class)));
                        final List<ColumnReference> targetColumnReferences = new ArrayList<ColumnReference>(existsKeyColumns);
                        for (final Assignment assignment2 : assignments) {
                            targetColumnReferences.addAll(assignment2.getAssignable().getColumnReferences());
                            querySpec.getSelectClause().addSqlSelection(new SqlSelectionImpl(assignment2.getAssignedValue()));
                        }
                        final InsertSelectStatement dmlStatement = new InsertSelectStatement(dmlTableReference, existsKeyColumns);
                        dmlStatement.addTargetColumnReferences((ColumnReference[])targetColumnReferences.toArray(new ColumnReference[0]));
                        dmlStatement.setSourceSelectStatement(querySpec);
                        statement.addCteStatement(new CteStatement(dmlResultCte, dmlStatement));
                    }
                }
            }
        }
        this.getEntityDescriptor().visitConstraintOrderedTables((tableExpression, tableColumnsVisitationSupplier) -> {
            final String cteTableName = this.getCteTableName(tableExpression);
            if (statement.getCteStatement(cteTableName) == null) {
                final CteTable dmlResultCte2 = new CteTable(cteTableName, idSelectCte.getCteTable().getCteColumns());
                final TableReference updatingTableReference2 = updatingTableGroup.getTableReference(updatingTableGroup.getNavigablePath(), tableExpression, true);
                final List<Assignment> assignmentList2 = assignmentsByTable.get(updatingTableReference2);
                if (assignmentList2 != null) {
                    final NamedTableReference dmlTableReference2 = this.resolveUnionTableReference(updatingTableReference2, tableExpression);
                    final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(idSelectCte.getCteTable().getCteColumns().size());
                    tableColumnsVisitationSupplier.get().accept((index, selectable) -> columnReferences.add(new ColumnReference(dmlTableReference, selectable)));
                    final MutationStatement dmlStatement2 = new UpdateStatement(dmlTableReference2, assignmentList2, this.createIdSubQueryPredicate(columnReferences, idSelectCte, factory), columnReferences);
                    statement.addCteStatement(new CteStatement(dmlResultCte2, dmlStatement2));
                }
            }
        });
    }
    
    private void collectTableReference(final TableReference tableReference, final BiConsumer<String, TableReference> consumer) {
        consumer.accept(tableReference.getIdentificationVariable(), tableReference);
    }
    
    private void collectTableReference(final TableReferenceJoin tableReferenceJoin, final BiConsumer<String, TableReference> consumer) {
        this.collectTableReference(tableReferenceJoin.getJoinedTableReference(), consumer);
    }
    
    private TableReference resolveTableReference(final ColumnReference columnReference, final Map<String, TableReference> tableReferenceByAlias) {
        final TableReference tableReferenceByQualifier = tableReferenceByAlias.get(columnReference.getQualifier());
        if (tableReferenceByQualifier != null) {
            return tableReferenceByQualifier;
        }
        throw new SemanticException("Assignment referred to column of a joined association: " + columnReference);
    }
    
    @Override
    protected String getCteTableName(String tableExpression) {
        final Dialect dialect = this.getSessionFactory().getJdbcServices().getDialect();
        if (Identifier.isQuoted(tableExpression)) {
            tableExpression = QualifiedNameParser.INSTANCE.parse(tableExpression).getObjectName().getText();
        }
        return Identifier.toIdentifier("update_cte_" + tableExpression).render(dialect);
    }
    
    protected String getInsertCteTableName(String tableExpression) {
        final Dialect dialect = this.getSessionFactory().getJdbcServices().getDialect();
        if (Identifier.isQuoted(tableExpression)) {
            tableExpression = tableExpression.substring(1, tableExpression.length() - 1);
        }
        return Identifier.toIdentifier("insert_cte_" + tableExpression).render(dialect);
    }
    
    private Expression asExpression(final SelectClause selectClause) {
        final List<SqlSelection> sqlSelections = selectClause.getSqlSelections();
        if (sqlSelections.size() == 1) {
            return sqlSelections.get(0).getExpression();
        }
        final List<Expression> expressions = new ArrayList<Expression>(sqlSelections.size());
        for (final SqlSelection sqlSelection : sqlSelections) {
            expressions.add(sqlSelection.getExpression());
        }
        return new SqlTuple(expressions, null);
    }
    
    private Expression asExpression(final List<ColumnReference> columnReferences) {
        if (columnReferences.size() == 1) {
            return columnReferences.get(0);
        }
        return new SqlTuple(columnReferences, null);
    }
}
