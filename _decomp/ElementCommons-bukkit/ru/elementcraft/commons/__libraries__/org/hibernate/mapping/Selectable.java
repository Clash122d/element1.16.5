// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public interface Selectable
{
    String getText();
    
    String getText(final Dialect p0);
    
    boolean isFormula();
    
    String getCustomReadExpression();
    
    String getCustomWriteExpression();
    
    @Deprecated(since = "6.0")
    String getAlias(final Dialect p0);
    
    @Deprecated(since = "6.0")
    String getAlias(final Dialect p0, final Table p1);
    
    String getTemplate(final Dialect p0, final TypeConfiguration p1, final SqmFunctionRegistry p2);
    
    @Incubating
    default String getWriteExpr() {
        final String customWriteExpression = this.getCustomWriteExpression();
        return (customWriteExpression == null || customWriteExpression.isEmpty()) ? "?" : customWriteExpression;
    }
    
    @Incubating
    default String getWriteExpr(final JdbcMapping jdbcMapping, final Dialect dialect) {
        return jdbcMapping.getJdbcType().wrapWriteExpression(this.getWriteExpr(), dialect);
    }
}
