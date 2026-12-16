// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelectionProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public interface Expression extends SqlAstNode, SqlSelectionProducer
{
    JdbcMappingContainer getExpressionType();
    
    default ColumnReference getColumnReference() {
        return null;
    }
    
    default SqlSelection createSqlSelection(final int jdbcPosition, final int valuesArrayPosition, final JavaType javaType, final boolean virtual, final TypeConfiguration typeConfiguration) {
        return new SqlSelectionImpl(jdbcPosition, valuesArrayPosition, javaType, this, virtual);
    }
    
    default SqlSelection createDomainResultSqlSelection(final int jdbcPosition, final int valuesArrayPosition, final JavaType javaType, final boolean virtual, final TypeConfiguration typeConfiguration) {
        final JdbcMappingContainer expressionType = this.getExpressionType();
        Expression expression;
        if (expressionType == null) {
            expression = this;
        }
        else {
            expression = expressionType.getJdbcMapping(0).getJdbcType().wrapTopLevelSelectionExpression(this);
        }
        return (expression == this) ? this.createSqlSelection(jdbcPosition, valuesArrayPosition, javaType, virtual, typeConfiguration) : new SqlSelectionImpl(jdbcPosition, valuesArrayPosition, expression, virtual);
    }
}
