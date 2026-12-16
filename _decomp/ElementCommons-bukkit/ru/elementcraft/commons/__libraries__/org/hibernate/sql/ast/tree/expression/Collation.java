// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;

public class Collation implements SqlExpressible, SqlAstNode
{
    private final String collation;
    
    public Collation(final String collation) {
        this.collation = collation;
    }
    
    public String getCollation() {
        return this.collation;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitCollation(this);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return 0;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return null;
    }
}
