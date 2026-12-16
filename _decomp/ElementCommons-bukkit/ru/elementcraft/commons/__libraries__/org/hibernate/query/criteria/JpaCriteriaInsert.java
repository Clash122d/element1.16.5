// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaCriteriaInsert<T> extends JpaManipulationCriteria<T>
{
    List<? extends JpaPath<?>> getInsertionTargetPaths();
    
    JpaCriteriaInsert<T> setInsertionTargetPaths(final Path<?>... p0);
    
    JpaCriteriaInsert<T> setInsertionTargetPaths(final List<? extends Path<?>> p0);
    
    JpaConflictClause<T> onConflict();
    
    JpaCriteriaInsert<T> onConflict(final JpaConflictClause<T> p0);
    
    JpaConflictClause<T> getConflictClause();
    
    JpaConflictClause<T> createConflictClause();
}
