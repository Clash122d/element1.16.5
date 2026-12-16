// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public class ExtractUnit implements Expression, SqlAstNode
{
    private TemporalUnit unit;
    private BasicValuedMapping type;
    
    public ExtractUnit(final TemporalUnit unit, final BasicValuedMapping type) {
        this.unit = unit;
        this.type = type;
    }
    
    public TemporalUnit getUnit() {
        return this.unit;
    }
    
    @Override
    public BasicValuedMapping getExpressionType() {
        return this.type;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitExtractUnit(this);
    }
}
