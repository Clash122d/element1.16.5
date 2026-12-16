// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.command.query.TableValueConstructor;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;

public class TableValueConstructorTable extends VirtualConstructedTable
{
    private final ArrayList<ArrayList<Expression>> rows;
    
    public TableValueConstructorTable(final Schema schema, final SessionLocal sessionLocal, final Column[] columns, final ArrayList<ArrayList<Expression>> rows) {
        super(schema, 0, "VALUES");
        this.setColumns(columns);
        this.rows = rows;
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        return true;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.rows.size();
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return this.rows.size();
    }
    
    @Override
    public ResultInterface getResult(final SessionLocal sessionLocal) {
        final SimpleResult simpleResult = new SimpleResult();
        for (int length = this.columns.length, i = 0; i < length; ++i) {
            final Column column = this.columns[i];
            simpleResult.addColumn(column.getName(), column.getType());
        }
        TableValueConstructor.getVisibleResult(sessionLocal, simpleResult, this.columns, this.rows);
        return simpleResult;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append('(');
        TableValueConstructor.getValuesSQL(sb, n, this.rows);
        return sb.append(')');
    }
    
    @Override
    public boolean isDeterministic() {
        return true;
    }
}
