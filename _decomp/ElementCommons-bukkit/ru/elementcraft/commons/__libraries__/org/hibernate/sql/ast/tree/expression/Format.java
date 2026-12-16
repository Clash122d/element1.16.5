// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;

public class Format implements SqlExpressible, SqlAstNode
{
    private final String format;
    
    public Format(final String format) {
        this.format = format;
    }
    
    public String getFormat() {
        return this.format;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return null;
    }
    
    @Override
    public void accept(final SqlAstWalker walker) {
        walker.visitFormat(this);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.getJdbcTypeCount();
    }
}
