// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaSearchOrder extends JpaCriteriaNode
{
    SortDirection getSortOrder();
    
    JpaSearchOrder nullPrecedence(final NullPrecedence p0);
    
    NullPrecedence getNullPrecedence();
    
    boolean isAscending();
    
    JpaSearchOrder reverse();
    
    JpaCteCriteriaAttribute getAttribute();
}
