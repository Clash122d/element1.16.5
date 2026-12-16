// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaCriteriaInsertValues<T> extends JpaCriteriaInsert<T>
{
    JpaCriteriaInsertValues<T> values(final JpaValues... p0);
    
    JpaCriteriaInsertValues<T> values(final List<? extends JpaValues> p0);
    
    JpaCriteriaInsertValues<T> onConflict(final JpaConflictClause<T> p0);
}
