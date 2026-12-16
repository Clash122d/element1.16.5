// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.expression.function.table.TableFunction;

public class FunctionTable extends VirtualConstructedTable
{
    private final TableFunction function;
    
    public FunctionTable(final Schema schema, final SessionLocal sessionLocal, final TableFunction function) {
        super(schema, 0, function.getName());
        (this.function = function).optimize(sessionLocal);
        final ResultInterface valueTemplate = function.getValueTemplate(sessionLocal);
        final int visibleColumnCount = valueTemplate.getVisibleColumnCount();
        final Column[] columns = new Column[visibleColumnCount];
        for (int i = 0; i < visibleColumnCount; ++i) {
            columns[i] = new Column(valueTemplate.getColumnName(i), valueTemplate.getColumnType(i));
        }
        this.setColumns(columns);
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        return false;
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return Long.MAX_VALUE;
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return Long.MAX_VALUE;
    }
    
    @Override
    public ResultInterface getResult(final SessionLocal sessionLocal) {
        return this.function.getValue(sessionLocal);
    }
    
    @Override
    public String getSQL(final int n) {
        return this.function.getSQL(n);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append(this.function.getSQL(n));
    }
    
    @Override
    public boolean isDeterministic() {
        return this.function.isDeterministic();
    }
}
