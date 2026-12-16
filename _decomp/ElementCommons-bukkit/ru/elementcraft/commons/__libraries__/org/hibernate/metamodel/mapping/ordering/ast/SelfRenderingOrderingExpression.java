// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingSqlFragmentExpression;

public class SelfRenderingOrderingExpression extends SelfRenderingSqlFragmentExpression implements OrderingExpression
{
    public SelfRenderingOrderingExpression(final String expression) {
        super(expression);
    }
    
    @Override
    public Expression resolve(final QuerySpec ast, final TableGroup tableGroup, final String modelPartName, final SqlAstCreationState creationState) {
        return this;
    }
    
    @Override
    public void apply(final QuerySpec ast, final TableGroup tableGroup, final String collation, final String modelPartName, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final SqlAstCreationState creationState) {
        final Expression expression = this.resolve(ast, tableGroup, modelPartName, creationState);
        if (ast.hasSortSpecifications()) {
            for (final SortSpecification sortSpecification : ast.getSortSpecifications()) {
                if (sortSpecification.getSortExpression() == expression) {
                    return;
                }
            }
        }
        final Expression sortExpression = OrderingExpression.applyCollation(expression, collation, creationState);
        ast.addSortSpecification(new SortSpecification(sortExpression, sortOrder, nullPrecedence));
    }
    
    @Override
    public String toDescriptiveText() {
        return "unknown";
    }
}
