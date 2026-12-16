// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionList;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;

public final class SetClauseList implements HasSQL
{
    private final Table table;
    private final UpdateAction[] actions;
    private boolean onUpdate;
    
    public SetClauseList(final Table table) {
        this.table = table;
        this.actions = new UpdateAction[table.getColumns().length];
    }
    
    public void addSingle(final Column column, final Expression expression) {
        final int columnId = column.getColumnId();
        if (this.actions[columnId] != null) {
            throw DbException.get(42121, column.getName());
        }
        if (expression != ValueExpression.DEFAULT) {
            this.actions[columnId] = new SetSimple(expression);
            if (expression instanceof Parameter) {
                ((Parameter)expression).setColumn(column);
            }
        }
        else {
            this.actions[columnId] = UpdateAction.SET_DEFAULT;
        }
    }
    
    public void addMultiple(final ArrayList<Column> list, final Expression expression) {
        final int size = list.size();
        if (expression instanceof ExpressionList) {
            final ExpressionList list2 = (ExpressionList)expression;
            if (!list2.isArray()) {
                if (size != list2.getSubexpressionCount()) {
                    throw DbException.get(21002);
                }
                for (int i = 0; i < size; ++i) {
                    this.addSingle((Column)list.get(i), list2.getSubexpression(i));
                }
                return;
            }
        }
        if (size == 1) {
            this.addSingle((Column)list.get(0), expression);
        }
        else {
            final int[] array = new int[size];
            final RowExpression rowExpression = new RowExpression(expression, array);
            int n = this.table.getColumns().length - 1;
            int n2 = 0;
            for (int j = 0; j < size; ++j) {
                final int columnId = list.get(j).getColumnId();
                if (columnId < n) {
                    n = columnId;
                }
                if (columnId > n2) {
                    n2 = columnId;
                }
            }
            for (int k = 0; k < size; ++k) {
                final Column column = list.get(k);
                final int columnId2 = column.getColumnId();
                array[k] = columnId2;
                if (this.actions[columnId2] != null) {
                    throw DbException.get(42121, column.getName());
                }
                this.actions[columnId2] = new SetMultiple(rowExpression, k, columnId2 == n, columnId2 == n2);
            }
        }
    }
    
    boolean prepareUpdate(final Table table, final SessionLocal sessionLocal, final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption, final LocalResult localResult, final Row row, final boolean b) {
        final Column[] columns = table.getColumns();
        final int length = columns.length;
        final Row templateRow = table.getTemplateRow();
        for (int i = 0; i < length; ++i) {
            final UpdateAction updateAction = this.actions[i];
            final Column column = columns[i];
            Value update;
            if (updateAction == null || updateAction == UpdateAction.ON_UPDATE) {
                update = (column.isGenerated() ? null : row.getValue(i));
            }
            else if (updateAction == UpdateAction.SET_DEFAULT) {
                update = (column.isIdentity() ? row.getValue(i) : null);
            }
            else {
                update = updateAction.update(sessionLocal);
                if (update == ValueNull.INSTANCE && column.isDefaultOnNull()) {
                    update = (column.isIdentity() ? row.getValue(i) : null);
                }
                else if (column.isGeneratedAlways()) {
                    throw DbException.get(90154, column.getSQLWithTable(new StringBuilder(), 3).toString());
                }
            }
            templateRow.setValue(i, update);
        }
        templateRow.setKey(row.getKey());
        table.convertUpdateRow(sessionLocal, templateRow, false);
        boolean b2 = true;
        if (this.onUpdate) {
            if (!row.hasSameValues(templateRow)) {
                for (int j = 0; j < length; ++j) {
                    if (this.actions[j] == UpdateAction.ON_UPDATE) {
                        templateRow.setValue(j, columns[j].getEffectiveOnUpdateExpression().getValue(sessionLocal));
                    }
                    else if (columns[j].isGenerated()) {
                        templateRow.setValue(j, null);
                    }
                }
                table.convertUpdateRow(sessionLocal, templateRow, false);
            }
            else if (b) {
                b2 = false;
            }
        }
        else if (b && row.hasSameValues(templateRow)) {
            b2 = false;
        }
        if (resultOption == DataChangeDeltaTable.ResultOption.OLD) {
            resultTarget.addRow(row.getValueList());
        }
        else if (resultOption == DataChangeDeltaTable.ResultOption.NEW) {
            resultTarget.addRow((Value[])templateRow.getValueList().clone());
        }
        if (!table.fireRow() || !table.fireBeforeRow(sessionLocal, row, templateRow)) {
            localResult.addRowForTable(row);
            localResult.addRowForTable(templateRow);
        }
        if (resultOption == DataChangeDeltaTable.ResultOption.FINAL) {
            resultTarget.addRow(templateRow.getValueList());
        }
        return b2;
    }
    
    boolean isEverything(final ExpressionVisitor expressionVisitor) {
        for (final UpdateAction updateAction : this.actions) {
            if (updateAction != null && !updateAction.isEverything(expressionVisitor)) {
                return false;
            }
        }
        return true;
    }
    
    void mapAndOptimize(final SessionLocal sessionLocal, final ColumnResolver columnResolver, final ColumnResolver columnResolver2) {
        final Column[] columns = this.table.getColumns();
        boolean onUpdate = false;
        for (int i = 0; i < this.actions.length; ++i) {
            final UpdateAction updateAction = this.actions[i];
            if (updateAction != null) {
                updateAction.mapAndOptimize(sessionLocal, columnResolver, columnResolver2);
            }
            else if (columns[i].getEffectiveOnUpdateExpression() != null) {
                this.actions[i] = UpdateAction.ON_UPDATE;
                onUpdate = true;
            }
        }
        this.onUpdate = onUpdate;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        final Column[] columns = this.table.getColumns();
        sb.append("\nSET\n    ");
        int n2 = 0;
        for (int i = 0; i < this.actions.length; ++i) {
            final UpdateAction updateAction = this.actions[i];
            if (updateAction != null && updateAction != UpdateAction.ON_UPDATE) {
                if (((SetMultiple)updateAction).getClass() == SetMultiple.class) {
                    final SetMultiple setMultiple = (SetMultiple)updateAction;
                    if (setMultiple.first) {
                        if (n2 != 0) {
                            sb.append(",\n    ");
                        }
                        n2 = 1;
                        final RowExpression row = setMultiple.row;
                        sb.append('(');
                        final int[] columns2 = row.columns;
                        for (int j = 0; j < columns2.length; ++j) {
                            if (j > 0) {
                                sb.append(", ");
                            }
                            columns[columns2[j]].getSQL(sb, n);
                        }
                        row.expression.getUnenclosedSQL(sb.append(") = "), n);
                    }
                }
                else {
                    if (n2 != 0) {
                        sb.append(",\n    ");
                    }
                    n2 = 1;
                    final Column column = columns[i];
                    if (updateAction != UpdateAction.SET_DEFAULT) {
                        updateAction.getSQL(sb, n, column);
                    }
                    else {
                        column.getSQL(sb, n).append(" = DEFAULT");
                    }
                }
            }
        }
        return sb;
    }
    
    private static class UpdateAction
    {
        static UpdateAction ON_UPDATE;
        static UpdateAction SET_DEFAULT;
        
        UpdateAction() {
        }
        
        Value update(final SessionLocal sessionLocal) {
            throw DbException.getInternalError();
        }
        
        boolean isEverything(final ExpressionVisitor expressionVisitor) {
            return true;
        }
        
        void mapAndOptimize(final SessionLocal sessionLocal, final ColumnResolver columnResolver, final ColumnResolver columnResolver2) {
        }
        
        void getSQL(final StringBuilder sb, final int n, final Column column) {
            throw DbException.getInternalError();
        }
        
        static {
            UpdateAction.ON_UPDATE = new UpdateAction();
            UpdateAction.SET_DEFAULT = new UpdateAction();
        }
    }
    
    private static final class SetSimple extends UpdateAction
    {
        private Expression expression;
        
        SetSimple(final Expression expression) {
            this.expression = expression;
        }
        
        @Override
        Value update(final SessionLocal sessionLocal) {
            return this.expression.getValue(sessionLocal);
        }
        
        @Override
        boolean isEverything(final ExpressionVisitor expressionVisitor) {
            return this.expression.isEverything(expressionVisitor);
        }
        
        @Override
        void mapAndOptimize(final SessionLocal sessionLocal, final ColumnResolver columnResolver, final ColumnResolver columnResolver2) {
            this.expression.mapColumns(columnResolver, 0, 0);
            if (columnResolver2 != null) {
                this.expression.mapColumns(columnResolver2, 0, 0);
            }
            this.expression = this.expression.optimize(sessionLocal);
        }
        
        @Override
        void getSQL(final StringBuilder sb, final int n, final Column column) {
            this.expression.getUnenclosedSQL(column.getSQL(sb, n).append(" = "), n);
        }
    }
    
    private static final class RowExpression
    {
        Expression expression;
        final int[] columns;
        Value[] values;
        
        RowExpression(final Expression expression, final int[] columns) {
            this.expression = expression;
            this.columns = columns;
        }
        
        boolean isEverything(final ExpressionVisitor expressionVisitor) {
            return this.expression.isEverything(expressionVisitor);
        }
        
        void mapAndOptimize(final SessionLocal sessionLocal, final ColumnResolver columnResolver, final ColumnResolver columnResolver2) {
            this.expression.mapColumns(columnResolver, 0, 0);
            if (columnResolver2 != null) {
                this.expression.mapColumns(columnResolver2, 0, 0);
            }
            this.expression = this.expression.optimize(sessionLocal);
        }
    }
    
    private static final class SetMultiple extends UpdateAction
    {
        final RowExpression row;
        private final int position;
        boolean first;
        private boolean last;
        
        SetMultiple(final RowExpression row, final int position, final boolean first, final boolean last) {
            this.row = row;
            this.position = position;
            this.first = first;
            this.last = last;
        }
        
        @Override
        Value update(final SessionLocal sessionLocal) {
            Value[] values;
            if (this.first) {
                final Value value = this.row.expression.getValue(sessionLocal);
                if (value == ValueNull.INSTANCE) {
                    throw DbException.get(22018, "NULL to assigned row value");
                }
                values = (this.row.values = value.convertToAnyRow().getList());
                if (values.length != this.row.columns.length) {
                    throw DbException.get(21002);
                }
            }
            else {
                values = this.row.values;
                if (this.last) {
                    this.row.values = null;
                }
            }
            return values[this.position];
        }
        
        @Override
        boolean isEverything(final ExpressionVisitor expressionVisitor) {
            return !this.first || this.row.isEverything(expressionVisitor);
        }
        
        @Override
        void mapAndOptimize(final SessionLocal sessionLocal, final ColumnResolver columnResolver, final ColumnResolver columnResolver2) {
            if (this.first) {
                this.row.mapAndOptimize(sessionLocal, columnResolver, columnResolver2);
            }
        }
    }
}
