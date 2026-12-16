// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;

public abstract class AbstractPredicate implements Predicate
{
    private final JdbcMappingContainer expressionType;
    private final boolean negated;
    
    public AbstractPredicate(final JdbcMappingContainer expressionType) {
        this(expressionType, false);
    }
    
    public AbstractPredicate(final JdbcMappingContainer expressionType, final boolean negated) {
        this.expressionType = expressionType;
        this.negated = negated;
    }
    
    public boolean isNegated() {
        return this.negated;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.expressionType;
    }
}
