// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.inline;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.InListPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.QueryLiteral;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.List;

public class InPredicateRestrictionProducer implements MatchingIdRestrictionProducer
{
    @Override
    public List<Expression> produceIdExpressionList(final List<Object> idsAndFks, final EntityMappingType entityDescriptor) {
        final List<Expression> inListExpressions = new ArrayList<Expression>(idsAndFks.size());
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        if (identifierMapping instanceof BasicValuedModelPart) {
            final BasicValuedModelPart basicValuedModelPart = (BasicValuedModelPart)identifierMapping;
            for (int i = 0; i < idsAndFks.size(); ++i) {
                inListExpressions.add(new QueryLiteral<Object>(idsAndFks.get(i), basicValuedModelPart));
            }
        }
        else {
            final int jdbcTypeCount = identifierMapping.getJdbcTypeCount();
            for (int i = 0; i < idsAndFks.size(); ++i) {
                final Object[] id = idsAndFks.get(i);
                final List<Expression> tupleElements = new ArrayList<Expression>(jdbcTypeCount);
                inListExpressions.add(new SqlTuple(tupleElements, identifierMapping));
                identifierMapping.forEachJdbcType((index, jdbcMapping) -> tupleElements.add(new QueryLiteral(id[index], (SqlExpressible)jdbcMapping)));
            }
        }
        return inListExpressions;
    }
    
    @Override
    public InListPredicate produceRestriction(final List<Expression> matchingIdValueExpressions, final EntityMappingType entityDescriptor, final int valueIndex, final ModelPart valueModelPart, final TableReference mutatingTableReference, final Supplier<Consumer<SelectableConsumer>> columnsToMatchVisitationSupplier, final ExecutionContext executionContext) {
        assert matchingIdValueExpressions != null;
        assert !matchingIdValueExpressions.isEmpty();
        final EntityIdentifierMapping identifierMapping = entityDescriptor.getIdentifierMapping();
        final int idColumnCount = identifierMapping.getJdbcTypeCount();
        assert idColumnCount > 0;
        InListPredicate predicate;
        if (idColumnCount == 1) {
            final BasicValuedModelPart basicIdMapping = NullnessUtil.castNonNull(identifierMapping.asBasicValuedModelPart());
            final String idColumn = basicIdMapping.getSelectionExpression();
            final Expression inFixture = new ColumnReference(mutatingTableReference, idColumn, false, null, basicIdMapping.getJdbcMapping());
            predicate = new InListPredicate(inFixture, matchingIdValueExpressions);
        }
        else {
            final List<ColumnReference> columnReferences = new ArrayList<ColumnReference>(idColumnCount);
            final SelectableConsumer selectableConsumer = (columnIndex, selection) -> columnReferences.add(new ColumnReference(mutatingTableReference, selection));
            if (columnsToMatchVisitationSupplier == null) {
                identifierMapping.forEachSelectable(selectableConsumer);
            }
            else {
                columnsToMatchVisitationSupplier.get().accept(selectableConsumer);
            }
            final Expression inFixture = new SqlTuple(columnReferences, identifierMapping);
            predicate = new InListPredicate(inFixture, matchingIdValueExpressions);
        }
        return predicate;
    }
}
