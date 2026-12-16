// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast.OrderingSpecification;
import java.util.List;

public class OrderByFragmentImpl implements OrderByFragment
{
    private final List<OrderingSpecification> fragmentSpecs;
    
    public OrderByFragmentImpl(final List<OrderingSpecification> fragmentSpecs) {
        this.fragmentSpecs = fragmentSpecs;
    }
    
    public List<OrderingSpecification> getFragmentSpecs() {
        return this.fragmentSpecs;
    }
    
    @Override
    public void apply(final QuerySpec ast, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        for (int i = 0; i < this.fragmentSpecs.size(); ++i) {
            final OrderingSpecification orderingSpec = this.fragmentSpecs.get(i);
            orderingSpec.getExpression().apply(ast, tableGroup, orderingSpec.getCollation(), orderingSpec.getOrderByValue(), orderingSpec.getSortOrder(), orderingSpec.getNullPrecedence(), creationState);
        }
    }
}
