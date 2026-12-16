// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;

public class SqlFragmentPredicate implements Predicate
{
    private final String fragment;
    
    public SqlFragmentPredicate(final String fragment) {
        this.fragment = fragment;
    }
    
    public String getSqlFragment() {
        return this.fragment;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitSqlFragmentPredicate(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return false;
    }
}
