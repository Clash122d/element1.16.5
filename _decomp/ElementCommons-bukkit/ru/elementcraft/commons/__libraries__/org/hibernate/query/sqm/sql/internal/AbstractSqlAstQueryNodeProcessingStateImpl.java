// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstQueryPartProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import java.util.function.Function;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstQueryNodeProcessingState;

public abstract class AbstractSqlAstQueryNodeProcessingStateImpl extends SqlAstProcessingStateImpl implements SqlAstQueryNodeProcessingState
{
    private final Map<SqmFrom<?, ?>, Boolean> sqmFromRegistrations;
    
    public AbstractSqlAstQueryNodeProcessingStateImpl(final SqlAstProcessingState parent, final SqlAstCreationState creationState, final Supplier<Clause> currentClauseAccess) {
        super(parent, creationState, currentClauseAccess);
        this.sqmFromRegistrations = new HashMap<SqmFrom<?, ?>, Boolean>();
    }
    
    public AbstractSqlAstQueryNodeProcessingStateImpl(final SqlAstProcessingState parent, final SqlAstCreationState creationState, final Function<SqlExpressionResolver, SqlExpressionResolver> expressionResolverDecorator, final Supplier<Clause> currentClauseAccess) {
        super(parent, creationState, expressionResolverDecorator, currentClauseAccess);
        this.sqmFromRegistrations = new HashMap<SqmFrom<?, ?>, Boolean>();
    }
    
    @Override
    public void registerTreatedFrom(final SqmFrom<?, ?> sqmFrom) {
        this.sqmFromRegistrations.put(sqmFrom, null);
    }
    
    @Override
    public void registerFromUsage(final SqmFrom<?, ?> sqmFrom, final boolean downgradeTreatUses) {
        if (!(sqmFrom instanceof SqmTreatedPath)) {
            if (!this.sqmFromRegistrations.containsKey(sqmFrom)) {
                final SqlAstProcessingState parentState = this.getParentState();
                if (parentState instanceof SqlAstQueryPartProcessingState) {
                    ((SqlAstQueryPartProcessingState)parentState).registerFromUsage(sqmFrom, downgradeTreatUses);
                }
            }
            else {
                final Boolean currentValue = this.sqmFromRegistrations.get(sqmFrom);
                if (currentValue != Boolean.FALSE) {
                    this.sqmFromRegistrations.put(sqmFrom, downgradeTreatUses);
                }
            }
        }
    }
    
    @Override
    public Map<SqmFrom<?, ?>, Boolean> getFromRegistrations() {
        return this.sqmFromRegistrations;
    }
}
