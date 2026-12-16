// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstTreeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmWhereClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.SqlAstProcessingStateImpl;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter;

public class MultiTableSqmMutationConverter extends BaseSqmToSqlAstConverter<Statement>
{
    private final EntityMappingType mutatingEntityDescriptor;
    private final TableGroup mutatingTableGroup;
    private Predicate discriminatorPredicate;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public MultiTableSqmMutationConverter(final EntityMappingType mutatingEntityDescriptor, final SqmStatement<?> statement, final SqmRoot<?> sqmRoot, final DomainParameterXref domainParameterXref, final QueryOptions queryOptions, final LoadQueryInfluencers loadQueryInfluencers, final QueryParameterBindings domainParameterBindings, final SqlAstCreationContext creationContext) {
        this(mutatingEntityDescriptor, statement, sqmRoot, sqmRoot.getExplicitAlias(), domainParameterXref, queryOptions, loadQueryInfluencers, domainParameterBindings, creationContext);
    }
    
    public MultiTableSqmMutationConverter(final EntityMappingType mutatingEntityDescriptor, final SqmStatement<?> statement, final SqmRoot<?> sqmRoot, final String sourceAlias, final DomainParameterXref domainParameterXref, final QueryOptions queryOptions, final LoadQueryInfluencers loadQueryInfluencers, final QueryParameterBindings domainParameterBindings, final SqlAstCreationContext creationContext) {
        super(creationContext, statement, queryOptions, loadQueryInfluencers, domainParameterXref, domainParameterBindings, false);
        this.mutatingEntityDescriptor = mutatingEntityDescriptor;
        final SqlAstProcessingState parentState = null;
        final Stack<Clause> currentClauseStack = this.getCurrentClauseStack();
        Objects.requireNonNull(currentClauseStack);
        final SqlAstProcessingStateImpl rootProcessingState = new SqlAstProcessingStateImpl(parentState, this, (Supplier<Clause>)currentClauseStack::getCurrent);
        this.pushProcessingState(rootProcessingState);
        this.mutatingTableGroup = mutatingEntityDescriptor.createRootTableGroup(true, sqmRoot.getNavigablePath(), sourceAlias, (SqlAliasBase)null, () -> predicate -> {
            if (!MultiTableSqmMutationConverter.$assertionsDisabled && this.discriminatorPredicate != null) {
                throw new AssertionError();
            }
            else {
                this.discriminatorPredicate = predicate;
                return;
            }
        }, (SqlAstCreationState)this);
        this.getFromClauseAccess().registerTableGroup(sqmRoot.getNavigablePath(), this.mutatingTableGroup);
    }
    
    public void pruneTableGroupJoins() {
        super.pruneTableGroupJoins();
    }
    
    public EntityMappingType getMutatingEntityDescriptor() {
        return this.mutatingEntityDescriptor;
    }
    
    public TableGroup getMutatingTableGroup() {
        return this.mutatingTableGroup;
    }
    
    public Stack<SqlAstProcessingState> getProcessingStateStack() {
        return super.getProcessingStateStack();
    }
    
    @Override
    public Predicate visitWhereClause(final SqmWhereClause whereClause) {
        return SqlAstTreeHelper.combinePredicates(super.visitWhereClause(whereClause), this.discriminatorPredicate);
    }
}
