// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import java.util.List;

public interface OrderedSetAggregateFunctionExpression extends AggregateFunctionExpression
{
    List<SortSpecification> getWithinGroup();
}
