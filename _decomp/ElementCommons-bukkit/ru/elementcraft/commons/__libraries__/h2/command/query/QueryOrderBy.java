// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class QueryOrderBy
{
    public Expression expression;
    public Expression columnIndexExpr;
    public int sortType;
    
    public void getSQL(final StringBuilder sb, final int n) {
        ((this.expression != null) ? this.expression : this.columnIndexExpr).getUnenclosedSQL(sb, n);
        SortOrder.typeToString(sb, this.sortType);
    }
}
