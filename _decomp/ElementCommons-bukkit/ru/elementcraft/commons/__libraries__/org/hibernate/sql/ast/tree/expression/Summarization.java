// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.List;

public class Summarization implements Expression
{
    private final Kind kind;
    private final List<Expression> groupings;
    
    public Summarization(final Kind kind, final List<Expression> groupings) {
        this.kind = kind;
        this.groupings = groupings;
    }
    
    public Kind getKind() {
        return this.kind;
    }
    
    public List<Expression> getGroupings() {
        return this.groupings;
    }
    
    @Override
    public MappingModelExpressible getExpressionType() {
        return null;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitSummarization(this);
    }
    
    public enum Kind
    {
        ROLLUP("rollup"), 
        CUBE("cube");
        
        private final String sqlText;
        
        private Kind(final String sqlText) {
            this.sqlText = sqlText;
        }
        
        public String sqlText() {
            return this.sqlText;
        }
    }
}
