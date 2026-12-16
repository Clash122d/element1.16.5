// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVPrimaryIndex;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.Table;

public final class Merge extends CommandWithValues
{
    private boolean isReplace;
    private Table table;
    private Column[] columns;
    private Column[] keys;
    private Query query;
    private Update update;
    
    public Merge(final SessionLocal sessionLocal, final boolean isReplace) {
        super(sessionLocal);
        this.isReplace = isReplace;
    }
    
    @Override
    public void setCommand(final Command command) {
        super.setCommand(command);
        if (this.query != null) {
            this.query.setCommand(command);
        }
    }
    
    @Override
    public Table getTable() {
        return this.table;
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    public void setColumns(final Column[] columns) {
        this.columns = columns;
    }
    
    public void setKeys(final Column[] keys) {
        this.keys = keys;
    }
    
    public void setQuery(final Query query) {
        this.query = query;
    }
    
    @Override
    public long update(final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
        long currentRowNumber = 0L;
        this.session.getUser().checkTableRight(this.table, 4);
        this.session.getUser().checkTableRight(this.table, 8);
        this.setCurrentRowNumber(0L);
        if (!this.valuesExpressionList.isEmpty()) {
            for (int i = 0; i < this.valuesExpressionList.size(); ++i) {
                this.setCurrentRowNumber(i + 1);
                final Expression[] array = this.valuesExpressionList.get(i);
                final Row templateRow = this.table.getTemplateRow();
                for (int j = 0; j < this.columns.length; ++j) {
                    final int columnId = this.columns[j].getColumnId();
                    final Expression expression = array[j];
                    if (expression != ValueExpression.DEFAULT) {
                        try {
                            templateRow.setValue(columnId, expression.getValue(this.session));
                        }
                        catch (final DbException ex) {
                            throw this.setRow(ex, currentRowNumber, Prepared.getSimpleSQL(array));
                        }
                    }
                }
                currentRowNumber += this.merge(templateRow, array, resultTarget, resultOption);
            }
        }
        else {
            this.query.setNeverLazy(true);
            final ResultInterface query = this.query.query(0L);
            this.table.fire(this.session, 3, true);
            this.table.lock(this.session, 1);
            while (query.next()) {
                final Value[] currentRow = query.currentRow();
                final Row templateRow2 = this.table.getTemplateRow();
                this.setCurrentRowNumber(currentRowNumber);
                for (int k = 0; k < this.columns.length; ++k) {
                    templateRow2.setValue(this.columns[k].getColumnId(), currentRow[k]);
                }
                currentRowNumber += this.merge(templateRow2, null, resultTarget, resultOption);
            }
            query.close();
            this.table.fire(this.session, 3, false);
        }
        return currentRowNumber;
    }
    
    private int merge(final Row row, final Expression[] array, final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
        long update;
        if (this.update == null) {
            update = 0L;
        }
        else {
            final ArrayList<Parameter> parameters = this.update.getParameters();
            int n = 0;
            for (int i = 0; i < this.columns.length; ++i) {
                final Column column = this.columns[i];
                if (column.isGeneratedAlways()) {
                    if (array == null || array[i] != ValueExpression.DEFAULT) {
                        throw DbException.get(90154, column.getSQLWithTable(new StringBuilder(), 3).toString());
                    }
                }
                else {
                    Value value = row.getValue(column.getColumnId());
                    if (value == null) {
                        final Expression effectiveDefaultExpression = column.getEffectiveDefaultExpression();
                        value = ((effectiveDefaultExpression != null) ? effectiveDefaultExpression.getValue(this.session) : ValueNull.INSTANCE);
                    }
                    parameters.get(n++).setValue(value);
                }
            }
            for (final Column column2 : this.keys) {
                final Value value2 = row.getValue(column2.getColumnId());
                if (value2 == null) {
                    throw DbException.get(90081, column2.getTraceSQL());
                }
                parameters.get(n++).setValue(value2);
            }
            update = this.update.update(resultTarget, resultOption);
        }
        if (update == 0L) {
            try {
                this.table.convertInsertRow(this.session, row, null);
                if (resultOption == DataChangeDeltaTable.ResultOption.NEW) {
                    resultTarget.addRow((Value[])row.getValueList().clone());
                }
                if (!this.table.fireBeforeRow(this.session, null, row)) {
                    this.table.lock(this.session, 1);
                    this.table.addRow(this.session, row);
                    DataChangeDeltaTable.collectInsertedFinalRow(this.session, this.table, resultTarget, resultOption, row);
                    this.table.fireAfterRow(this.session, null, row, false);
                }
                else {
                    DataChangeDeltaTable.collectInsertedFinalRow(this.session, this.table, resultTarget, resultOption, row);
                }
                return 1;
            }
            catch (final DbException ex) {
                if (ex.getErrorCode() == 23505) {
                    final Index index = (Index)ex.getSource();
                    if (index != null) {
                        Column[] columns;
                        if (index instanceof MVPrimaryIndex) {
                            final MVPrimaryIndex mvPrimaryIndex = (MVPrimaryIndex)index;
                            columns = new Column[] { mvPrimaryIndex.getIndexColumns()[mvPrimaryIndex.getMainIndexColumn()].column };
                        }
                        else {
                            columns = index.getColumns();
                        }
                        boolean b;
                        if (columns.length <= this.keys.length) {
                            b = true;
                            for (int k = 0; k < columns.length; ++k) {
                                if (columns[k] != this.keys[k]) {
                                    b = false;
                                    break;
                                }
                            }
                        }
                        else {
                            b = false;
                        }
                        if (b) {
                            throw DbException.get(90131, this.table.getName());
                        }
                    }
                }
                throw ex;
            }
        }
        if (update == 1L) {
            return this.isReplace ? 2 : 1;
        }
        throw DbException.get(23505, this.table.getTraceSQL());
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final StringBuilder sb = new StringBuilder(this.isReplace ? "REPLACE INTO " : "MERGE INTO ");
        this.table.getSQL(sb, n).append('(');
        Column.writeColumns(sb, this.columns, n);
        sb.append(')');
        if (!this.isReplace && this.keys != null) {
            sb.append(" KEY(");
            Column.writeColumns(sb, this.keys, n);
            sb.append(')');
        }
        sb.append('\n');
        if (!this.valuesExpressionList.isEmpty()) {
            sb.append("VALUES ");
            int n2 = 0;
            for (final Expression[] array : this.valuesExpressionList) {
                if (n2++ > 0) {
                    sb.append(", ");
                }
                Expression.writeExpressions(sb.append('('), array, n).append(')');
            }
        }
        else {
            sb.append(this.query.getPlanSQL(n));
        }
        return sb.toString();
    }
    
    @Override
    void doPrepare() {
        if (this.columns == null) {
            if (!this.valuesExpressionList.isEmpty() && this.valuesExpressionList.get(0).length == 0) {
                this.columns = new Column[0];
            }
            else {
                this.columns = this.table.getColumns();
            }
        }
        if (!this.valuesExpressionList.isEmpty()) {
            for (final Expression[] array : this.valuesExpressionList) {
                if (array.length != this.columns.length) {
                    throw DbException.get(21002);
                }
                for (int i = 0; i < array.length; ++i) {
                    final Expression expression = array[i];
                    if (expression != null) {
                        array[i] = expression.optimize(this.session);
                    }
                }
            }
        }
        else {
            this.query.prepare();
            if (this.query.getColumnCount() != this.columns.length) {
                throw DbException.get(21002);
            }
        }
        if (this.keys == null) {
            final Index primaryKey = this.table.getPrimaryKey();
            if (primaryKey == null) {
                throw DbException.get(90057, "PRIMARY KEY");
            }
            this.keys = primaryKey.getColumns();
        }
        if (this.isReplace) {
            for (final Column column : this.keys) {
                boolean b = false;
                final Column[] columns = this.columns;
                for (int length2 = columns.length, k = 0; k < length2; ++k) {
                    if (columns[k].getColumnId() == column.getColumnId()) {
                        b = true;
                        break;
                    }
                }
                if (!b) {
                    return;
                }
            }
        }
        final StringBuilder append = this.table.getSQL(new StringBuilder("UPDATE "), 0).append(" SET ");
        int n = 0;
        for (int l = 0; l < this.columns.length; ++l) {
            final Column column2 = this.columns[l];
            if (!column2.isGeneratedAlways()) {
                if (n != 0) {
                    append.append(", ");
                }
                n = 1;
                column2.getSQL(append, 0).append("=?");
            }
        }
        if (n == 0) {
            throw DbException.getSyntaxError(this.sqlStatement, this.sqlStatement.length(), "Valid MERGE INTO statement with at least one updatable column");
        }
        Column.writeColumns(append.append(" WHERE "), this.keys, " AND ", "=?", 0);
        this.update = (Update)this.session.prepare(append.toString());
    }
    
    @Override
    public int getType() {
        return this.isReplace ? 63 : 62;
    }
    
    @Override
    public String getStatementName() {
        return this.isReplace ? "REPLACE" : "MERGE";
    }
    
    @Override
    public void collectDependencies(final HashSet<DbObject> set) {
        if (this.query != null) {
            this.query.collectDependencies(set);
        }
    }
}
