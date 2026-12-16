// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionAndOr;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.Comparison;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVPrimaryIndex;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;

public final class Insert extends CommandWithValues implements ResultTarget
{
    private Table table;
    private Column[] columns;
    private Query query;
    private long rowNumber;
    private boolean insertFromSelect;
    private Boolean overridingSystem;
    private HashMap<Column, Expression> duplicateKeyAssignmentMap;
    private Value[] onDuplicateKeyRow;
    private boolean ignore;
    private ResultTarget deltaChangeCollector;
    private DataChangeDeltaTable.ResultOption deltaChangeCollectionMode;
    
    public Insert(final SessionLocal sessionLocal) {
        super(sessionLocal);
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
    
    public void setIgnore(final boolean ignore) {
        this.ignore = ignore;
    }
    
    public void setQuery(final Query query) {
        this.query = query;
    }
    
    public void setOverridingSystem(final Boolean overridingSystem) {
        this.overridingSystem = overridingSystem;
    }
    
    public void addAssignmentForDuplicate(final Column key, final Expression value) {
        if (this.duplicateKeyAssignmentMap == null) {
            this.duplicateKeyAssignmentMap = new HashMap<Column, Expression>();
        }
        if (this.duplicateKeyAssignmentMap.putIfAbsent(key, value) != null) {
            throw DbException.get(42121, key.getName());
        }
    }
    
    @Override
    public long update(final ResultTarget deltaChangeCollector, final DataChangeDeltaTable.ResultOption deltaChangeCollectionMode) {
        this.deltaChangeCollector = deltaChangeCollector;
        this.deltaChangeCollectionMode = deltaChangeCollectionMode;
        try {
            return this.insertRows();
        }
        finally {
            this.deltaChangeCollector = null;
            this.deltaChangeCollectionMode = null;
        }
    }
    
    private long insertRows() {
        this.session.getUser().checkTableRight(this.table, 4);
        this.setCurrentRowNumber(0L);
        this.table.fire(this.session, 1, true);
        this.rowNumber = 0L;
        final int size = this.valuesExpressionList.size();
        if (size > 0) {
            final int length = this.columns.length;
            for (int i = 0; i < size; ++i) {
                final Row templateRow = this.table.getTemplateRow();
                final Expression[] array = this.valuesExpressionList.get(i);
                this.setCurrentRowNumber(i + 1);
                for (int j = 0; j < length; ++j) {
                    final int columnId = this.columns[j].getColumnId();
                    final Expression expression = array[j];
                    if (expression != ValueExpression.DEFAULT) {
                        try {
                            templateRow.setValue(columnId, expression.getValue(this.session));
                        }
                        catch (final DbException ex) {
                            throw this.setRow(ex, i, Prepared.getSimpleSQL(array));
                        }
                    }
                }
                ++this.rowNumber;
                this.table.convertInsertRow(this.session, templateRow, this.overridingSystem);
                if (this.deltaChangeCollectionMode == DataChangeDeltaTable.ResultOption.NEW) {
                    this.deltaChangeCollector.addRow((Value[])templateRow.getValueList().clone());
                }
                if (!this.table.fireBeforeRow(this.session, null, templateRow)) {
                    this.table.lock(this.session, 1);
                    try {
                        this.table.addRow(this.session, templateRow);
                    }
                    catch (final DbException ex2) {
                        if (this.handleOnDuplicate(ex2, null)) {
                            ++this.rowNumber;
                        }
                        else {
                            --this.rowNumber;
                        }
                        continue;
                    }
                    DataChangeDeltaTable.collectInsertedFinalRow(this.session, this.table, this.deltaChangeCollector, this.deltaChangeCollectionMode, templateRow);
                    this.table.fireAfterRow(this.session, null, templateRow, false);
                }
                else {
                    DataChangeDeltaTable.collectInsertedFinalRow(this.session, this.table, this.deltaChangeCollector, this.deltaChangeCollectionMode, templateRow);
                }
            }
        }
        else {
            this.table.lock(this.session, 1);
            if (this.insertFromSelect) {
                this.query.query(0L, this);
            }
            else {
                final ResultInterface query = this.query.query(0L);
                while (query.next()) {
                    final Value[] currentRow = query.currentRow();
                    try {
                        this.addRow(currentRow);
                    }
                    catch (final DbException ex3) {
                        if (this.handleOnDuplicate(ex3, currentRow)) {
                            ++this.rowNumber;
                        }
                        else {
                            --this.rowNumber;
                        }
                    }
                }
                query.close();
            }
        }
        this.table.fire(this.session, 1, false);
        return this.rowNumber;
    }
    
    @Override
    public void addRow(final Value... array) {
        final Row templateRow = this.table.getTemplateRow();
        this.setCurrentRowNumber(++this.rowNumber);
        for (int i = 0; i < this.columns.length; ++i) {
            templateRow.setValue(this.columns[i].getColumnId(), array[i]);
        }
        this.table.convertInsertRow(this.session, templateRow, this.overridingSystem);
        if (this.deltaChangeCollectionMode == DataChangeDeltaTable.ResultOption.NEW) {
            this.deltaChangeCollector.addRow((Value[])templateRow.getValueList().clone());
        }
        if (!this.table.fireBeforeRow(this.session, null, templateRow)) {
            this.table.addRow(this.session, templateRow);
            DataChangeDeltaTable.collectInsertedFinalRow(this.session, this.table, this.deltaChangeCollector, this.deltaChangeCollectionMode, templateRow);
            this.table.fireAfterRow(this.session, null, templateRow, false);
        }
        else {
            DataChangeDeltaTable.collectInsertedFinalRow(this.session, this.table, this.deltaChangeCollector, this.deltaChangeCollectionMode, templateRow);
        }
    }
    
    @Override
    public long getRowCount() {
        return this.rowNumber;
    }
    
    @Override
    public void limitsWereApplied() {
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final StringBuilder sb = new StringBuilder("INSERT INTO ");
        this.table.getSQL(sb, n).append('(');
        Column.writeColumns(sb, this.columns, n);
        sb.append(")\n");
        if (this.insertFromSelect) {
            sb.append("DIRECT ");
        }
        if (!this.valuesExpressionList.isEmpty()) {
            sb.append("VALUES ");
            int n2 = 0;
            if (this.valuesExpressionList.size() > 1) {
                sb.append('\n');
            }
            for (final Expression[] array : this.valuesExpressionList) {
                if (n2++ > 0) {
                    sb.append(",\n");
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
                        final Expression optimize = expression.optimize(this.session);
                        if (optimize instanceof Parameter) {
                            ((Parameter)optimize).setColumn(this.columns[i]);
                        }
                        array[i] = optimize;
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
    }
    
    @Override
    public int getType() {
        return 61;
    }
    
    @Override
    public String getStatementName() {
        return "INSERT";
    }
    
    public void setInsertFromSelect(final boolean insertFromSelect) {
        this.insertFromSelect = insertFromSelect;
    }
    
    @Override
    public boolean isCacheable() {
        return this.duplicateKeyAssignmentMap == null;
    }
    
    private boolean handleOnDuplicate(final DbException ex, final Value[] array) {
        if (ex.getErrorCode() != 23505) {
            throw ex;
        }
        if (this.duplicateKeyAssignmentMap == null) {
            if (this.ignore) {
                return false;
            }
            throw ex;
        }
        else {
            final int length = this.columns.length;
            final Expression[] array2 = (array == null) ? this.valuesExpressionList.get((int)this.getCurrentRowNumber() - 1) : new Expression[length];
            this.onDuplicateKeyRow = new Value[this.table.getColumns().length];
            for (int i = 0; i < length; ++i) {
                Value value;
                if (array != null) {
                    value = array[i];
                    array2[i] = ValueExpression.get(value);
                }
                else {
                    value = array2[i].getValue(this.session);
                }
                this.onDuplicateKeyRow[this.columns[i].getColumnId()] = value;
            }
            final StringBuilder sb = new StringBuilder("UPDATE ");
            this.table.getSQL(sb, 0).append(" SET ");
            int n = 0;
            for (final Map.Entry entry : this.duplicateKeyAssignmentMap.entrySet()) {
                if (n != 0) {
                    sb.append(", ");
                }
                n = 1;
                ((Column)entry.getKey()).getSQL(sb, 0).append('=');
                ((Expression)entry.getValue()).getUnenclosedSQL(sb, 0);
            }
            sb.append(" WHERE ");
            final Index index = (Index)ex.getSource();
            if (index == null) {
                throw DbException.getUnsupportedException("Unable to apply ON DUPLICATE KEY UPDATE, no index found!");
            }
            this.prepareUpdateCondition(index, array2).getUnenclosedSQL(sb, 0);
            final Update update = (Update)this.session.prepare(sb.toString());
            update.setOnDuplicateKeyInsert(this);
            for (final Parameter parameter : update.getParameters()) {
                parameter.setValue(this.parameters.get(parameter.getIndex()).getValue(this.session));
            }
            final boolean b = update.update() > 0L;
            this.onDuplicateKeyRow = null;
            return b;
        }
    }
    
    private Expression prepareUpdateCondition(final Index index, final Expression[] array) {
        Column[] columns;
        if (index instanceof MVPrimaryIndex) {
            final MVPrimaryIndex mvPrimaryIndex = (MVPrimaryIndex)index;
            columns = new Column[] { mvPrimaryIndex.getIndexColumns()[mvPrimaryIndex.getMainIndexColumn()].column };
        }
        else {
            columns = index.getColumns();
        }
        Expression expression = null;
        final Column[] array2 = columns;
        for (int length = array2.length, i = 0; i < length; ++i) {
            final ExpressionColumn expressionColumn = new ExpressionColumn(this.session.getDatabase(), this.table.getSchema().getName(), this.table.getName(), array2[i].getName());
            int j = 0;
            while (j < this.columns.length) {
                if (expressionColumn.getColumnName(this.session, j).equals(this.columns[j].getName())) {
                    if (expression == null) {
                        expression = new Comparison(0, expressionColumn, array[j], false);
                        break;
                    }
                    expression = new ConditionAndOr(0, expression, new Comparison(0, expressionColumn, array[j], false));
                    break;
                }
                else {
                    ++j;
                }
            }
        }
        return expression;
    }
    
    public Value getOnDuplicateKeyValue(final int n) {
        return this.onDuplicateKeyRow[n];
    }
    
    @Override
    public void collectDependencies(final HashSet<DbObject> set) {
        final ExpressionVisitor dependenciesVisitor = ExpressionVisitor.getDependenciesVisitor(set);
        if (!this.valuesExpressionList.isEmpty()) {
            for (final Expression[] array : this.valuesExpressionList) {
                for (int length = array.length, i = 0; i < length; ++i) {
                    array[i].isEverything(dependenciesVisitor);
                }
            }
        }
        else {
            this.query.isEverything(dependenciesVisitor);
        }
    }
}
