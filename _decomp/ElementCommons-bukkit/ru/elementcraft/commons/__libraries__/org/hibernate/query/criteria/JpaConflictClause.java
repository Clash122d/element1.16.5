// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaConflictClause<T>
{
    JpaRoot<T> getExcludedRoot();
    
    String getConstraintName();
    
    JpaConflictClause<T> conflictOnConstraint(final String p0);
    
    List<? extends JpaPath<?>> getConstraintPaths();
    
    JpaConflictClause<T> conflictOnConstraintAttributes(final String... p0);
    
    JpaConflictClause<T> conflictOnConstraintAttributes(final SingularAttribute<T, ?>... p0);
    
    JpaConflictClause<T> conflictOnConstraintPaths(final Path<?>... p0);
    
    JpaConflictClause<T> conflictOnConstraintPaths(final List<? extends Path<?>> p0);
    
    JpaConflictUpdateAction<T> getConflictAction();
    
    JpaConflictClause<T> onConflictDo(final JpaConflictUpdateAction<T> p0);
    
    default JpaConflictUpdateAction<T> onConflictDoUpdate() {
        final JpaConflictUpdateAction<T> conflictUpdateAction = this.createConflictUpdateAction();
        this.onConflictDo(conflictUpdateAction);
        return conflictUpdateAction;
    }
    
    default JpaConflictClause<T> onConflictDoNothing() {
        return this.onConflictDo(null);
    }
    
    JpaConflictUpdateAction<T> createConflictUpdateAction();
}
