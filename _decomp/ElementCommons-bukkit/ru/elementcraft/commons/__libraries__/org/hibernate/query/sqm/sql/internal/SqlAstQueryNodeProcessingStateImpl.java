// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.FromClause;

public class SqlAstQueryNodeProcessingStateImpl extends AbstractSqlAstQueryNodeProcessingStateImpl
{
    private final FromClause fromClause;
    private Predicate predicate;
    
    public SqlAstQueryNodeProcessingStateImpl(final FromClause fromClause, final SqlAstProcessingState parent, final SqlAstCreationState creationState, final Supplier<Clause> currentClauseAccess) {
        super(parent, creationState, currentClauseAccess);
        this.fromClause = fromClause;
    }
    
    public SqlAstQueryNodeProcessingStateImpl(final FromClause fromClause, final SqlAstProcessingState parent, final SqlAstCreationState creationState, final Function<SqlExpressionResolver, SqlExpressionResolver> expressionResolverDecorator, final Supplier<Clause> currentClauseAccess) {
        super(parent, creationState, expressionResolverDecorator, currentClauseAccess);
        this.fromClause = fromClause;
    }
    
    @Override
    public FromClause getFromClause() {
        return this.fromClause;
    }
    
    public Predicate getPredicate() {
        return this.predicate;
    }
    
    @Override
    public void applyPredicate(final Predicate predicate) {
        this.predicate = Predicate.combinePredicates(this.predicate, predicate);
    }
}
