// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;

public class SelectListColumnResolver implements ColumnResolver
{
    private final Select select;
    private final Expression[] expressions;
    private final Column[] columns;
    
    SelectListColumnResolver(final Select select) {
        this.select = select;
        final int columnCount = select.getColumnCount();
        this.columns = new Column[columnCount];
        this.expressions = new Expression[columnCount];
        final ArrayList<Expression> expressions = select.getExpressions();
        final SessionLocal session = select.getSession();
        for (int i = 0; i < columnCount; ++i) {
            final Expression expression = expressions.get(i);
            this.columns[i] = new Column(expression.getAlias(session, i), TypeInfo.TYPE_NULL, null, i);
            this.expressions[i] = expression.getNonAliasExpression();
        }
    }
    
    @Override
    public Column[] getColumns() {
        return this.columns;
    }
    
    @Override
    public Column findColumn(final String s) {
        final Database database = this.select.getSession().getDatabase();
        for (final Column column : this.columns) {
            if (database.equalsIdentifiers(column.getName(), s)) {
                return column;
            }
        }
        return null;
    }
    
    @Override
    public Select getSelect() {
        return this.select;
    }
    
    @Override
    public Value getValue(final Column column) {
        return null;
    }
    
    @Override
    public Expression optimize(final ExpressionColumn expressionColumn, final Column column) {
        return this.expressions[column.getColumnId()];
    }
}
