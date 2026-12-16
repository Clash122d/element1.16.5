// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;

public class NegatedPredicate implements Predicate
{
    private final Predicate predicate;
    
    public NegatedPredicate(final Predicate predicate) {
        this.predicate = predicate;
    }
    
    public Predicate getPredicate() {
        return this.predicate;
    }
    
    @Override
    public boolean isEmpty() {
        return this.predicate.isEmpty();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitNegatedPredicate(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.predicate.getExpressionType();
    }
}
