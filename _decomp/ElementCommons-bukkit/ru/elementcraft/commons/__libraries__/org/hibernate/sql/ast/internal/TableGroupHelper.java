// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnWriteFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.SqlFragmentPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.AggregateColumnWriteExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.CaseStatementDiscriminatorMappingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingSqlFragmentExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTupleContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.NamedTableReference;
import java.util.List;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReferenceJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstWalker;

public class TableGroupHelper extends AbstractSqlAstWalker
{
    public static final int REAL_TABLE_GROUP_REQUIRED = Integer.MAX_VALUE;
    public static final int NO_TABLE_GROUP_REQUIRED = -1;
    private final String primaryQualifier;
    private final Map<String, Integer> qualifiers;
    private final String[] qualifierFragments;
    private Integer usedTableReferenceJoinIndex;
    
    private TableGroupHelper(final String primaryQualifier, final Map<String, Integer> qualifiers) {
        this.primaryQualifier = primaryQualifier;
        this.qualifiers = qualifiers;
        final String[] qualifierFragments = new String[qualifiers.size()];
        for (Map.Entry<String, Integer> entry : qualifiers.entrySet()) {
            qualifierFragments[entry.getValue()] = (String)entry.getKey();
        }
        this.qualifierFragments = qualifierFragments;
    }
    
    public static int findReferenceJoinForPredicateSwap(final TableGroup tableGroup, final Predicate predicate) {
        if (predicate != null && !tableGroup.getTableReferenceJoins().isEmpty()) {
            final TableReference primaryTableReference = tableGroup.getPrimaryTableReference();
            final HashMap<String, Integer> qualifiers = CollectionHelper.mapOfSize(tableGroup.getTableReferenceJoins().size());
            final List<TableReferenceJoin> tableReferenceJoins = tableGroup.getTableReferenceJoins();
            for (int i = 0; i < tableReferenceJoins.size(); ++i) {
                final TableReferenceJoin tableReferenceJoin = tableReferenceJoins.get(i);
                if (!tableGroup.canUseInnerJoins() && !isSimplePredicate(tableGroup, i)) {
                    return Integer.MAX_VALUE;
                }
                qualifiers.put(tableReferenceJoin.getJoinedTableReference().getIdentificationVariable(), i);
            }
            final TableGroupHelper qualifierCollector = new TableGroupHelper(primaryTableReference.getIdentificationVariable(), qualifiers);
            try {
                predicate.accept(qualifierCollector);
                if (qualifierCollector.usedTableReferenceJoinIndex == null) {
                    return -1;
                }
                if (qualifierCollector.usedTableReferenceJoinIndex != -1 && !tableGroup.canUseInnerJoins() && !isSimpleTableReference(primaryTableReference)) {
                    return Integer.MAX_VALUE;
                }
                return qualifierCollector.usedTableReferenceJoinIndex;
            }
            catch (final MultipleUsesFoundException ex) {
                return Integer.MAX_VALUE;
            }
        }
        return -1;
    }
    
    private static boolean isSimpleTableReference(final TableReference tableReference) {
        return tableReference instanceof NamedTableReference && !tableReference.getTableId().startsWith("(select");
    }
    
    private static boolean isSimplePredicate(final TableGroup tableGroup, final int index) {
        final TableReference primaryTableReference = tableGroup.getPrimaryTableReference();
        final TableReferenceJoin tableReferenceJoin = tableGroup.getTableReferenceJoins().get(index);
        final NamedTableReference joinedTableReference = tableReferenceJoin.getJoinedTableReference();
        final Predicate predicate = tableReferenceJoin.getPredicate();
        if (!(predicate instanceof Junction)) {
            return isComparison(predicate, primaryTableReference, joinedTableReference);
        }
        final Junction junction = (Junction)predicate;
        if (junction.getNature() == Junction.Nature.CONJUNCTION) {
            for (final Predicate subPredicate : junction.getPredicates()) {
                if (!isComparison(subPredicate, primaryTableReference, joinedTableReference)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    private static boolean isComparison(final Predicate predicate, final TableReference table1, final TableReference table2) {
        if (!(predicate instanceof ComparisonPredicate)) {
            return false;
        }
        final ComparisonPredicate comparisonPredicate = (ComparisonPredicate)predicate;
        final Expression lhs = comparisonPredicate.getLeftHandExpression();
        final Expression rhs = comparisonPredicate.getRightHandExpression();
        final SqlTuple lhsTuple;
        if (lhs instanceof SqlTupleContainer && (lhsTuple = ((SqlTupleContainer)lhs).getSqlTuple()) != null) {
            final SqlTuple rhsTuple = ((SqlTupleContainer)rhs).getSqlTuple();
            final List<? extends Expression> lhsExpressions = lhsTuple.getExpressions();
            final List<? extends Expression> rhsExpressions = rhsTuple.getExpressions();
            for (int i = 0; i < lhsExpressions.size(); ++i) {
                final ColumnReference lhsColumn = ((Expression)lhsExpressions.get(i)).getColumnReference();
                final ColumnReference rhsColumn = ((Expression)rhsExpressions.get(i)).getColumnReference();
                if (!isComparison(table1, table2, lhsColumn, rhsColumn)) {
                    return false;
                }
            }
            return true;
        }
        return isComparison(table1, table2, lhs.getColumnReference(), rhs.getColumnReference());
    }
    
    private static boolean isComparison(final TableReference table1, final TableReference table2, final ColumnReference column1, final ColumnReference column2) {
        if (column1 != null && column2 != null) {
            final String column1Qualifier = column1.getQualifier();
            final String column2Qualifier = column2.getQualifier();
            final String table1Qualifier = table1.getIdentificationVariable();
            final String table2Qualifier = table2.getIdentificationVariable();
            return (column1Qualifier.equals(table1Qualifier) && column2Qualifier.equals(table2Qualifier)) || (column1Qualifier.equals(table2Qualifier) && column2Qualifier.equals(table1Qualifier));
        }
        return false;
    }
    
    private void checkQualifier(final String qualifier) {
        if (this.primaryQualifier.equals(qualifier)) {
            if (this.usedTableReferenceJoinIndex != null && this.usedTableReferenceJoinIndex != -1) {
                throw new MultipleUsesFoundException();
            }
            this.usedTableReferenceJoinIndex = -1;
        }
        else {
            final Integer index = this.qualifiers.get(qualifier);
            if (index != null) {
                if (this.usedTableReferenceJoinIndex != null && this.usedTableReferenceJoinIndex != (int)index) {
                    throw new MultipleUsesFoundException();
                }
                this.usedTableReferenceJoinIndex = index;
            }
        }
    }
    
    private void checkSql(final String sql) {
        if (sql.contains(this.primaryQualifier)) {
            if (this.usedTableReferenceJoinIndex != null && this.usedTableReferenceJoinIndex != -1) {
                throw new MultipleUsesFoundException();
            }
            this.usedTableReferenceJoinIndex = -1;
        }
        else {
            for (int i = 0; i < this.qualifierFragments.length; ++i) {
                if (sql.contains(this.qualifierFragments[i])) {
                    if (this.usedTableReferenceJoinIndex != null && this.usedTableReferenceJoinIndex != i) {
                        throw new MultipleUsesFoundException();
                    }
                    this.usedTableReferenceJoinIndex = i;
                }
            }
        }
    }
    
    @Override
    public void visitSelfRenderingExpression(final SelfRenderingExpression expression) {
        if (expression instanceof SelfRenderingSqlFragmentExpression) {
            this.checkSql(((SelfRenderingSqlFragmentExpression)expression).getExpression());
        }
        else if (expression instanceof CaseStatementDiscriminatorMappingImpl.CaseStatementDiscriminatorExpression) {
            for (final TableReference usedTableReference : ((CaseStatementDiscriminatorMappingImpl.CaseStatementDiscriminatorExpression)expression).getUsedTableReferences()) {
                usedTableReference.accept(this);
            }
        }
        else {
            super.visitSelfRenderingExpression(expression);
        }
    }
    
    @Override
    public void visitNamedTableReference(final NamedTableReference tableReference) {
        this.checkQualifier(tableReference.getIdentificationVariable());
    }
    
    @Override
    public void visitColumnReference(final ColumnReference columnReference) {
        this.checkQualifier(columnReference.getQualifier());
    }
    
    @Override
    public void visitAggregateColumnWriteExpression(final AggregateColumnWriteExpression aggregateColumnWriteExpression) {
        this.checkQualifier(aggregateColumnWriteExpression.getAggregateColumnReference().getQualifier());
    }
    
    @Override
    public void visitFilterPredicate(final FilterPredicate filterPredicate) {
        for (final FilterPredicate.FilterFragmentPredicate fragment : filterPredicate.getFragments()) {
            this.visitFilterFragmentPredicate(fragment);
        }
    }
    
    @Override
    public void visitFilterFragmentPredicate(final FilterPredicate.FilterFragmentPredicate fragmentPredicate) {
        this.checkSql(fragmentPredicate.getSqlFragment());
    }
    
    @Override
    public void visitSqlFragmentPredicate(final SqlFragmentPredicate predicate) {
        this.checkSql(predicate.getSqlFragment());
    }
    
    @Override
    public void visitColumnWriteFragment(final ColumnWriteFragment columnWriteFragment) {
        this.checkSql(columnWriteFragment.getFragment());
    }
    
    private static class MultipleUsesFoundException extends RuntimeException
    {
        public MultipleUsesFoundException() {
        }
        
        @Override
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
