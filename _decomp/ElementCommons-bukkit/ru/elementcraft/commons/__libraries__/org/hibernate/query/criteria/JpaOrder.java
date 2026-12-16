// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;

public interface JpaOrder extends Order, JpaCriteriaNode
{
    SortDirection getSortDirection();
    
    JpaOrder nullPrecedence(final NullPrecedence p0);
    
    NullPrecedence getNullPrecedence();
    
    JpaOrder reverse();
    
    JpaExpression<?> getExpression();
}
