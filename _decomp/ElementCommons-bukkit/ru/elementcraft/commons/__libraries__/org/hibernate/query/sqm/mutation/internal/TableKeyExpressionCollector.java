// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public class TableKeyExpressionCollector
{
    private final EntityMappingType entityMappingType;
    private Expression firstColumnExpression;
    private List<Expression> collectedColumnExpressions;
    
    public TableKeyExpressionCollector(final EntityMappingType entityMappingType) {
        this.entityMappingType = entityMappingType;
    }
    
    public void apply(final ColumnReference columnReference) {
        if (this.firstColumnExpression == null) {
            this.firstColumnExpression = columnReference;
        }
        else if (this.collectedColumnExpressions == null) {
            (this.collectedColumnExpressions = new ArrayList<Expression>()).add(this.firstColumnExpression);
            this.collectedColumnExpressions.add(columnReference);
        }
        else {
            this.collectedColumnExpressions.add(columnReference);
        }
    }
    
    public Expression buildKeyExpression() {
        if (this.collectedColumnExpressions == null) {
            return this.firstColumnExpression;
        }
        return new SqlTuple(this.collectedColumnExpressions, this.entityMappingType.getIdentifierMapping());
    }
}
