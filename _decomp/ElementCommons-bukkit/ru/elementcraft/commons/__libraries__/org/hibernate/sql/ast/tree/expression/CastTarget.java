// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public class CastTarget implements Expression, SqlAstNode, SqlTypedMapping
{
    private final JdbcMapping type;
    private final String sqlType;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    
    public CastTarget(final JdbcMapping type) {
        this(type, null, null, null);
    }
    
    public CastTarget(final JdbcMapping type, final Long length, final Integer precision, final Integer scale) {
        this(type, null, length, precision, scale);
    }
    
    public CastTarget(final JdbcMapping type, final String sqlType, final Long length, final Integer precision, final Integer scale) {
        this.type = type;
        this.sqlType = sqlType;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
    }
    
    public String getSqlType() {
        return this.sqlType;
    }
    
    @Override
    public String getColumnDefinition() {
        return this.sqlType;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.type;
    }
    
    @Override
    public Long getLength() {
        return this.length;
    }
    
    @Override
    public Integer getPrecision() {
        return this.precision;
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return null;
    }
    
    @Override
    public Integer getScale() {
        return this.scale;
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return this.type;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitCastTarget(this);
    }
}
