// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class DynamicInstantiationArgument<T>
{
    private final DomainResultProducer<T> argumentResultProducer;
    private final String alias;
    
    public DynamicInstantiationArgument(final DomainResultProducer<T> argumentResultProducer, final String alias) {
        this.argumentResultProducer = argumentResultProducer;
        this.alias = alias;
    }
    
    public String getAlias() {
        return this.alias;
    }
    
    public ArgumentDomainResult<T> buildArgumentDomainResult(final DomainResultCreationState creationState) {
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlAstCreationState().getCurrentProcessingState().getSqlExpressionResolver();
        if (sqlExpressionResolver instanceof BaseSqmToSqlAstConverter.SqmAliasedNodeCollector && !(this.argumentResultProducer instanceof DynamicInstantiation)) {
            ((BaseSqmToSqlAstConverter.SqmAliasedNodeCollector)sqlExpressionResolver).next();
        }
        return new ArgumentDomainResult<T>(this.argumentResultProducer.createDomainResult(this.alias, creationState));
    }
}
