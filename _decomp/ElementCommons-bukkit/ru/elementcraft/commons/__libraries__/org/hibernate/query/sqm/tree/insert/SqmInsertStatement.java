// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaConflictClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;

public interface SqmInsertStatement<T> extends SqmDmlStatement<T>, JpaCriteriaInsert<T>
{
    List<SqmPath<?>> getInsertionTargetPaths();
    
    SqmInsertStatement<T> setInsertionTargetPaths(final Path<?>... p0);
    
    SqmInsertStatement<T> setInsertionTargetPaths(final List<? extends Path<?>> p0);
    
    SqmInsertStatement<T> copy(final SqmCopyContext p0);
    
    void visitInsertionTargetPaths(final Consumer<SqmPath<?>> p0);
    
    SqmConflictClause<T> getConflictClause();
}
