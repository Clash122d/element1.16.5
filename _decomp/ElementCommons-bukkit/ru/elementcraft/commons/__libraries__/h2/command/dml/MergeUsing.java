// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.HashSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;

public final class MergeUsing extends DataChangeStatement
{
    TableFilter targetTableFilter;
    TableFilter sourceTableFilter;
    Expression onCondition;
    private ArrayList<When> when;
    private final HashSet<Long> targetRowidsRemembered;
    
    public MergeUsing(final SessionLocal sessionLocal, final TableFilter targetTableFilter) {
        super(sessionLocal);
        this.when = Utils.newSmallArrayList();
        this.targetRowidsRemembered = new HashSet<Long>();
        this.targetTableFilter = targetTableFilter;
    }
    
    @Override
    public long update(final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
        long n = 0L;
        this.targetRowidsRemembered.clear();
        this.checkRights();
        this.setCurrentRowNumber(0L);
        this.sourceTableFilter.startQuery(this.session);
        this.sourceTableFilter.reset();
        final Table table = this.targetTableFilter.getTable();
        table.fire(this.session, this.evaluateTriggerMasks(), true);
        table.lock(this.session, 1);
        this.setCurrentRowNumber(0L);
        long n2 = 0L;
        Row row = null;
        Row row2 = null;
        final boolean b = table.getRowIdColumn() != null;
        while (this.sourceTableFilter.next()) {
            final Row value = this.sourceTableFilter.get();
            if (row2 != null) {
                if (value != row2) {
                    final Row value2 = this.targetTableFilter.get();
                    this.sourceTableFilter.set(row2);
                    this.targetTableFilter.set(table.getNullRow());
                    n += this.merge(true, resultTarget, resultOption);
                    this.sourceTableFilter.set(value);
                    this.targetTableFilter.set(value2);
                    ++n2;
                }
                row2 = null;
            }
            this.setCurrentRowNumber(n2 + 1L);
            final boolean nullRow = this.targetTableFilter.isNullRow();
            if (!nullRow) {
                Row value3 = this.targetTableFilter.get();
                if (table.isRowLockable()) {
                    final Row lockRow = table.lockRow(this.session, value3);
                    if (lockRow == null) {
                        if (row != value) {
                            row2 = value;
                            continue;
                        }
                        continue;
                    }
                    else if (!value3.hasSharedData(lockRow)) {
                        value3 = lockRow;
                        this.targetTableFilter.set(value3);
                        if (!this.onCondition.getBooleanValue(this.session)) {
                            if (row != value) {
                                row2 = value;
                                continue;
                            }
                            continue;
                        }
                    }
                }
                if (b) {
                    final long key = value3.getKey();
                    if (!this.targetRowidsRemembered.add(key)) {
                        throw DbException.get(23505, "Merge using ON column expression, duplicate _ROWID_ target record already processed:_ROWID_=" + key + ":in:" + this.targetTableFilter.getTable());
                    }
                }
            }
            n += this.merge(nullRow, resultTarget, resultOption);
            ++n2;
            row = value;
        }
        if (row2 != null) {
            this.sourceTableFilter.set(row2);
            this.targetTableFilter.set(table.getNullRow());
            n += this.merge(true, resultTarget, resultOption);
        }
        this.targetRowidsRemembered.clear();
        table.fire(this.session, this.evaluateTriggerMasks(), false);
        return n;
    }
    
    private int merge(final boolean b, final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
        for (final When when : this.when) {
            if (when.getClass() == WhenNotMatched.class == b) {
                final Expression andCondition = when.andCondition;
                if (andCondition == null || andCondition.getBooleanValue(this.session)) {
                    when.merge(this.session, resultTarget, resultOption);
                    return 1;
                }
                continue;
            }
        }
        return 0;
    }
    
    private int evaluateTriggerMasks() {
        int n = 0;
        final Iterator<When> iterator = this.when.iterator();
        while (iterator.hasNext()) {
            n |= iterator.next().evaluateTriggerMasks();
        }
        return n;
    }
    
    private void checkRights() {
        final Iterator<When> iterator = this.when.iterator();
        while (iterator.hasNext()) {
            iterator.next().checkRights();
        }
        this.session.getUser().checkTableRight(this.targetTableFilter.getTable(), 1);
        this.session.getUser().checkTableRight(this.sourceTableFilter.getTable(), 1);
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final StringBuilder sb = new StringBuilder("MERGE INTO ");
        this.targetTableFilter.getPlanSQL(sb, false, n);
        sb.append('\n').append("USING ");
        this.sourceTableFilter.getPlanSQL(sb, false, n);
        final Iterator<When> iterator = this.when.iterator();
        while (iterator.hasNext()) {
            iterator.next().getSQL(sb.append('\n'), n);
        }
        return sb.toString();
    }
    
    @Override
    void doPrepare() {
        this.onCondition.addFilterConditions(this.sourceTableFilter);
        this.onCondition.addFilterConditions(this.targetTableFilter);
        this.onCondition.mapColumns(this.sourceTableFilter, 0, 0);
        this.onCondition.mapColumns(this.targetTableFilter, 0, 0);
        (this.onCondition = this.onCondition.optimize(this.session)).createIndexConditions(this.session, this.targetTableFilter);
        final TableFilter[] array = { this.sourceTableFilter, this.targetTableFilter };
        this.sourceTableFilter.addJoin(this.targetTableFilter, true, this.onCondition);
        this.sourceTableFilter.setPlanItem(this.sourceTableFilter.getBestPlanItem(this.session, array, 0, new AllColumnsForPlan(array)));
        this.sourceTableFilter.prepare();
        int n = 0;
        int n2 = 0;
        final Iterator<When> iterator = this.when.iterator();
        while (iterator.hasNext()) {
            final When when = iterator.next();
            if (!when.prepare(this.session)) {
                iterator.remove();
            }
            else if (when.getClass() == WhenNotMatched.class) {
                if (n != 0) {
                    iterator.remove();
                }
                else {
                    if (when.andCondition != null) {
                        continue;
                    }
                    n = 1;
                }
            }
            else if (n2 != 0) {
                iterator.remove();
            }
            else {
                if (when.andCondition != null) {
                    continue;
                }
                n2 = 1;
            }
        }
    }
    
    public void setSourceTableFilter(final TableFilter sourceTableFilter) {
        this.sourceTableFilter = sourceTableFilter;
    }
    
    public TableFilter getSourceTableFilter() {
        return this.sourceTableFilter;
    }
    
    public void setOnCondition(final Expression onCondition) {
        this.onCondition = onCondition;
    }
    
    public Expression getOnCondition() {
        return this.onCondition;
    }
    
    public ArrayList<When> getWhen() {
        return this.when;
    }
    
    public void addWhen(final When e) {
        this.when.add(e);
    }
    
    @Override
    public Table getTable() {
        return this.targetTableFilter.getTable();
    }
    
    public void setTargetTableFilter(final TableFilter targetTableFilter) {
        this.targetTableFilter = targetTableFilter;
    }
    
    public TableFilter getTargetTableFilter() {
        return this.targetTableFilter;
    }
    
    @Override
    public int getType() {
        return 62;
    }
    
    @Override
    public String getStatementName() {
        return "MERGE";
    }
    
    @Override
    public void collectDependencies(final HashSet<DbObject> set) {
        set.add(this.targetTableFilter.getTable());
        set.add(this.sourceTableFilter.getTable());
        final ExpressionVisitor dependenciesVisitor = ExpressionVisitor.getDependenciesVisitor(set);
        final Iterator<When> iterator = this.when.iterator();
        while (iterator.hasNext()) {
            iterator.next().collectDependencies(dependenciesVisitor);
        }
        this.onCondition.isEverything(dependenciesVisitor);
    }
    
    public abstract class When implements HasSQL
    {
        Expression andCondition;
        
        When() {
        }
        
        public void setAndCondition(final Expression andCondition) {
            this.andCondition = andCondition;
        }
        
        abstract void merge(final SessionLocal p0, final ResultTarget p1, final DataChangeDeltaTable.ResultOption p2);
        
        boolean prepare(final SessionLocal sessionLocal) {
            if (this.andCondition != null) {
                this.andCondition.mapColumns(MergeUsing.this.targetTableFilter, 0, 0);
                this.andCondition.mapColumns(MergeUsing.this.sourceTableFilter, 0, 0);
                this.andCondition = this.andCondition.optimize(sessionLocal);
                if (this.andCondition.isConstant()) {
                    if (!this.andCondition.getBooleanValue(sessionLocal)) {
                        return false;
                    }
                    this.andCondition = null;
                }
            }
            return true;
        }
        
        abstract int evaluateTriggerMasks();
        
        abstract void checkRights();
        
        void collectDependencies(final ExpressionVisitor expressionVisitor) {
            if (this.andCondition != null) {
                this.andCondition.isEverything(expressionVisitor);
            }
        }
        
        @Override
        public StringBuilder getSQL(final StringBuilder sb, final int n) {
            sb.append("WHEN ");
            if (this.getClass() == WhenNotMatched.class) {
                sb.append("NOT ");
            }
            sb.append("MATCHED");
            if (this.andCondition != null) {
                this.andCondition.getUnenclosedSQL(sb.append(" AND "), n);
            }
            return sb.append(" THEN ");
        }
    }
    
    public final class WhenMatchedThenDelete extends When
    {
        @Override
        void merge(final SessionLocal sessionLocal, final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
            final TableFilter targetTableFilter = MergeUsing.this.targetTableFilter;
            final Table table = targetTableFilter.getTable();
            final Row value = targetTableFilter.get();
            if (resultOption == DataChangeDeltaTable.ResultOption.OLD) {
                resultTarget.addRow(value.getValueList());
            }
            if (!table.fireRow() || !table.fireBeforeRow(sessionLocal, value, null)) {
                table.removeRow(sessionLocal, value);
                table.fireAfterRow(sessionLocal, value, null, false);
            }
        }
        
        @Override
        int evaluateTriggerMasks() {
            return 4;
        }
        
        @Override
        void checkRights() {
            MergeUsing.this.getSession().getUser().checkTableRight(MergeUsing.this.targetTableFilter.getTable(), 2);
        }
        
        @Override
        public StringBuilder getSQL(final StringBuilder sb, final int n) {
            return super.getSQL(sb, n).append("DELETE");
        }
    }
    
    public final class WhenMatchedThenUpdate extends When
    {
        private SetClauseList setClauseList;
        
        public void setSetClauseList(final SetClauseList setClauseList) {
            this.setClauseList = setClauseList;
        }
        
        @Override
        void merge(final SessionLocal sessionLocal, final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
            final TableFilter targetTableFilter = MergeUsing.this.targetTableFilter;
            final Table table = targetTableFilter.getTable();
            try (final LocalResult forTable = LocalResult.forTable(sessionLocal, table)) {
                this.setClauseList.prepareUpdate(table, sessionLocal, resultTarget, resultOption, forTable, targetTableFilter.get(), false);
                Update.doUpdate(MergeUsing.this, sessionLocal, table, forTable);
            }
        }
        
        @Override
        boolean prepare(final SessionLocal sessionLocal) {
            final boolean prepare = super.prepare(sessionLocal);
            this.setClauseList.mapAndOptimize(sessionLocal, MergeUsing.this.targetTableFilter, MergeUsing.this.sourceTableFilter);
            return prepare;
        }
        
        @Override
        int evaluateTriggerMasks() {
            return 2;
        }
        
        @Override
        void checkRights() {
            MergeUsing.this.getSession().getUser().checkTableRight(MergeUsing.this.targetTableFilter.getTable(), 8);
        }
        
        @Override
        void collectDependencies(final ExpressionVisitor expressionVisitor) {
            super.collectDependencies(expressionVisitor);
            this.setClauseList.isEverything(expressionVisitor);
        }
        
        @Override
        public StringBuilder getSQL(final StringBuilder sb, final int n) {
            return this.setClauseList.getSQL(super.getSQL(sb, n).append("UPDATE"), n);
        }
    }
    
    public final class WhenNotMatched extends When
    {
        private Column[] columns;
        private final Boolean overridingSystem;
        private final Expression[] values;
        
        public WhenNotMatched(final Column[] columns, final Boolean overridingSystem, final Expression[] values) {
            this.columns = columns;
            this.overridingSystem = overridingSystem;
            this.values = values;
        }
        
        @Override
        void merge(final SessionLocal sessionLocal, final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
            final Table table = MergeUsing.this.targetTableFilter.getTable();
            final Row templateRow = table.getTemplateRow();
            final Expression[] values = this.values;
            for (int i = 0; i < this.columns.length; ++i) {
                final int columnId = this.columns[i].getColumnId();
                final Expression expression = values[i];
                if (expression != ValueExpression.DEFAULT) {
                    try {
                        templateRow.setValue(columnId, expression.getValue(sessionLocal));
                    }
                    catch (final DbException ex) {
                        ex.addSQL("INSERT -- " + Prepared.getSimpleSQL(values));
                        throw ex;
                    }
                }
            }
            table.convertInsertRow(sessionLocal, templateRow, this.overridingSystem);
            if (resultOption == DataChangeDeltaTable.ResultOption.NEW) {
                resultTarget.addRow((Value[])templateRow.getValueList().clone());
            }
            if (!table.fireBeforeRow(sessionLocal, null, templateRow)) {
                table.addRow(sessionLocal, templateRow);
                DataChangeDeltaTable.collectInsertedFinalRow(sessionLocal, table, resultTarget, resultOption, templateRow);
                table.fireAfterRow(sessionLocal, null, templateRow, false);
            }
            else {
                DataChangeDeltaTable.collectInsertedFinalRow(sessionLocal, table, resultTarget, resultOption, templateRow);
            }
        }
        
        @Override
        boolean prepare(final SessionLocal sessionLocal) {
            final boolean prepare = super.prepare(sessionLocal);
            final TableFilter targetTableFilter = MergeUsing.this.targetTableFilter;
            final TableFilter sourceTableFilter = MergeUsing.this.sourceTableFilter;
            if (this.columns == null) {
                this.columns = targetTableFilter.getTable().getColumns();
            }
            if (this.values.length != this.columns.length) {
                throw DbException.get(21002);
            }
            for (int i = 0; i < this.values.length; ++i) {
                final Expression expression = this.values[i];
                expression.mapColumns(targetTableFilter, 0, 0);
                expression.mapColumns(sourceTableFilter, 0, 0);
                final Expression optimize = expression.optimize(sessionLocal);
                if (optimize instanceof Parameter) {
                    ((Parameter)optimize).setColumn(this.columns[i]);
                }
                this.values[i] = optimize;
            }
            return prepare;
        }
        
        @Override
        int evaluateTriggerMasks() {
            return 1;
        }
        
        @Override
        void checkRights() {
            MergeUsing.this.getSession().getUser().checkTableRight(MergeUsing.this.targetTableFilter.getTable(), 4);
        }
        
        @Override
        void collectDependencies(final ExpressionVisitor expressionVisitor) {
            super.collectDependencies(expressionVisitor);
            final Expression[] values = this.values;
            for (int length = values.length, i = 0; i < length; ++i) {
                values[i].isEverything(expressionVisitor);
            }
        }
        
        @Override
        public StringBuilder getSQL(final StringBuilder sb, final int n) {
            super.getSQL(sb, n).append("INSERT (");
            Column.writeColumns(sb, this.columns, n).append(")\nVALUES (");
            return Expression.writeExpressions(sb, this.values, n).append(')');
        }
    }
}
