// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.inline;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;

public class InlineMutationStrategy implements SqmMultiTableMutationStrategy
{
    private final Function<SqmDeleteOrUpdateStatement<?>, MatchingIdRestrictionProducer> matchingIdsStrategy;
    
    public InlineMutationStrategy(final Dialect dialect) {
        this(determinePredicateProducer(dialect));
    }
    
    private static Function<SqmDeleteOrUpdateStatement<?>, MatchingIdRestrictionProducer> determinePredicateProducer(final Dialect dialect) {
        return (Function<SqmDeleteOrUpdateStatement<?>, MatchingIdRestrictionProducer>)(statement -> new InPredicateRestrictionProducer());
    }
    
    public InlineMutationStrategy(final Function<SqmDeleteOrUpdateStatement<?>, MatchingIdRestrictionProducer> matchingIdsStrategy) {
        this.matchingIdsStrategy = matchingIdsStrategy;
    }
    
    @Override
    public int executeUpdate(final SqmUpdateStatement<?> sqmUpdate, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        final InlineUpdateHandler handler = new InlineUpdateHandler(this.matchingIdsStrategy.apply(sqmUpdate), sqmUpdate, domainParameterXref, context);
        return handler.execute(context);
    }
    
    @Override
    public int executeDelete(final SqmDeleteStatement<?> sqmDelete, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        final InlineDeleteHandler deleteHandler = new InlineDeleteHandler(this.matchingIdsStrategy.apply(sqmDelete), sqmDelete, domainParameterXref, context);
        return deleteHandler.execute(context);
    }
}
