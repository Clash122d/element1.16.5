// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;

public interface SqlAstQueryNodeProcessingState extends SqlAstProcessingState
{
    FromClause getFromClause();
    
    void applyPredicate(final Predicate p0);
    
    void registerTreatedFrom(final SqmFrom<?, ?> p0);
    
    void registerFromUsage(final SqmFrom<?, ?> p0, final boolean p1);
    
    Map<SqmFrom<?, ?>, Boolean> getFromRegistrations();
}
