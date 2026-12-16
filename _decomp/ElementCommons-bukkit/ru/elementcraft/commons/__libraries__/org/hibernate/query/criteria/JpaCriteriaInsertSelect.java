// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaCriteriaInsertSelect<T> extends JpaCriteriaInsert<T>
{
    JpaCriteriaInsertSelect<T> select(final CriteriaQuery<Tuple> p0);
    
    JpaCriteriaInsertSelect<T> onConflict(final JpaConflictClause<T> p0);
}
