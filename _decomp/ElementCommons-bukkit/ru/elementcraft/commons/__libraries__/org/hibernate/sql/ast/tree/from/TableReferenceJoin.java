// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstTreeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.PredicateContainer;

public class TableReferenceJoin implements TableJoin, PredicateContainer
{
    private final boolean innerJoin;
    private final NamedTableReference joinedTableBinding;
    private Predicate predicate;
    
    public TableReferenceJoin(final boolean innerJoin, final NamedTableReference joinedTableBinding, final Predicate predicate) {
        this.innerJoin = innerJoin;
        this.joinedTableBinding = joinedTableBinding;
        this.predicate = predicate;
    }
    
    @Override
    public SqlAstJoinType getJoinType() {
        return this.innerJoin ? SqlAstJoinType.INNER : SqlAstJoinType.LEFT;
    }
    
    public NamedTableReference getJoinedTableReference() {
        return this.joinedTableBinding;
    }
    
    @Override
    public SqlAstNode getJoinedNode() {
        return this.joinedTableBinding;
    }
    
    @Override
    public Predicate getPredicate() {
        return this.predicate;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitTableReferenceJoin(this);
    }
    
    @Override
    public String toString() {
        return this.getJoinType().getText() + "join " + this.getJoinedTableReference().toString();
    }
    
    @Override
    public boolean isInitialized() {
        return true;
    }
    
    @Override
    public void applyPredicate(final Predicate newPredicate) {
        this.predicate = SqlAstTreeHelper.combinePredicates(this.predicate, newPredicate);
    }
}
