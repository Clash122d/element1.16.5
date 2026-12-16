// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.dml.DataChangeStatement;

public class DataChangeDeltaTable extends VirtualConstructedTable
{
    private final DataChangeStatement statement;
    private final ResultOption resultOption;
    private final Expression[] expressions;
    
    public static void collectInsertedFinalRow(final SessionLocal sessionLocal, final Table table, final ResultTarget resultTarget, final ResultOption resultOption, final Row row) {
        if (sessionLocal.getMode().takeInsertedIdentity) {
            final Column identityColumn = table.getIdentityColumn();
            if (identityColumn != null) {
                sessionLocal.setLastIdentity(row.getValue(identityColumn.getColumnId()));
            }
        }
        if (resultOption == ResultOption.FINAL) {
            resultTarget.addRow(row.getValueList());
        }
    }
    
    public DataChangeDeltaTable(final Schema schema, final SessionLocal sessionLocal, final DataChangeStatement statement, final ResultOption resultOption) {
        super(schema, 0, statement.getStatementName());
        this.statement = statement;
        this.resultOption = resultOption;
        final Column[] columns = statement.getTable().getColumns();
        final int length = columns.length;
        final Column[] columns2 = new Column[length];
        for (int i = 0; i < length; ++i) {
            columns2[i] = columns[i].getClone();
        }
        this.setColumns(columns2);
        final Expression[] expressions = new Expression[length];
        final String name = this.getName();
        for (int j = 0; j < length; ++j) {
            expressions[j] = new ExpressionColumn(this.database, null, name, columns2[j].getName());
        }
        this.expressions = expressions;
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
        this.statement.prepare();
        final int length = this.expressions.length;
        final LocalResult localResult = new LocalResult(sessionLocal, this.expressions, length, length);
        localResult.setForDataChangeDeltaTable();
        this.statement.update(localResult, this.resultOption);
        return localResult;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append(this.resultOption.name()).append(" TABLE (").append(this.statement.getSQL()).append(')');
    }
    
    @Override
    public boolean isDeterministic() {
        return false;
    }
    
    public enum ResultOption
    {
        OLD, 
        NEW, 
        FINAL;
    }
}
