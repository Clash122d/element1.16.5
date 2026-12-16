// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;

public class ModifiedSubQueryExpression implements Expression
{
    private final SelectStatement subQuery;
    private final Modifier modifier;
    
    public ModifiedSubQueryExpression(final SelectStatement subQuery, final Modifier modifier) {
        this.subQuery = subQuery;
        this.modifier = modifier;
    }
    
    public SelectStatement getSubQuery() {
        return this.subQuery;
    }
    
    public Modifier getModifier() {
        return this.modifier;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitModifiedSubQueryExpression(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.subQuery.getExpressionType();
    }
    
    public enum Modifier
    {
        ALL("all"), 
        ANY("any"), 
        SOME("some");
        
        private final String sqlName;
        
        private Modifier(final String sqlName) {
            this.sqlName = sqlName;
        }
        
        public String getSqlName() {
            return this.sqlName;
        }
    }
}
