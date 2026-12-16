// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;

public class GroupedPredicate implements Predicate
{
    private final Predicate subPredicate;
    
    public GroupedPredicate(final Predicate subPredicate) {
        this.subPredicate = subPredicate;
    }
    
    public Predicate getSubPredicate() {
        return this.subPredicate;
    }
    
    @Override
    public boolean isEmpty() {
        return this.subPredicate.isEmpty();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitGroupedPredicate(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.subPredicate.getExpressionType();
    }
}
