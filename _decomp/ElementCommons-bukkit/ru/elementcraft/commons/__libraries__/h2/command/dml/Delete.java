// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class Delete extends FilteredDataChangeStatement
{
    public Delete(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public long update(final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
        this.targetTableFilter.startQuery(this.session);
        this.targetTableFilter.reset();
        final Table table = this.targetTableFilter.getTable();
        this.session.getUser().checkTableRight(table, 2);
        table.fire(this.session, 4, true);
        table.lock(this.session, 1);
        long long1 = -1L;
        if (this.fetchExpr != null) {
            final Value value = this.fetchExpr.getValue(this.session);
            if (value == ValueNull.INSTANCE || (long1 = value.getLong()) < 0L) {
                throw DbException.getInvalidValueException("FETCH", value);
            }
        }
        try (final LocalResult forTable = LocalResult.forTable(this.session, table)) {
            this.setCurrentRowNumber(0L);
            long n = 0L;
            while (this.nextRow(long1, n)) {
                Row value2 = this.targetTableFilter.get();
                if (table.isRowLockable()) {
                    final Row lockRow = table.lockRow(this.session, value2);
                    if (lockRow == null) {
                        continue;
                    }
                    if (!value2.hasSharedData(lockRow)) {
                        value2 = lockRow;
                        this.targetTableFilter.set(value2);
                        if (this.condition != null && !this.condition.getBooleanValue(this.session)) {
                            continue;
                        }
                    }
                }
                if (resultOption == DataChangeDeltaTable.ResultOption.OLD) {
                    resultTarget.addRow(value2.getValueList());
                }
                if (!table.fireRow() || !table.fireBeforeRow(this.session, value2, null)) {
                    forTable.addRowForTable(value2);
                }
                ++n;
            }
            forTable.done();
            long n2 = 0L;
            while (forTable.next()) {
                if ((++n2 & 0x7FL) == 0x0L) {
                    this.checkCanceled();
                }
                table.removeRow(this.session, forTable.currentRowForTable());
            }
            if (table.fireRow()) {
                forTable.reset();
                while (forTable.next()) {
                    table.fireAfterRow(this.session, forTable.currentRowForTable(), null, false);
                }
            }
            table.fire(this.session, 4, false);
            return n;
        }
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final StringBuilder sb = new StringBuilder("DELETE FROM ");
        this.targetTableFilter.getPlanSQL(sb, false, n);
        this.appendFilterCondition(sb, n);
        return sb.toString();
    }
    
    @Override
    void doPrepare() {
        if (this.condition != null) {
            this.condition.mapColumns(this.targetTableFilter, 0, 0);
            this.condition = this.condition.optimizeCondition(this.session);
            if (this.condition != null) {
                this.condition.createIndexConditions(this.session, this.targetTableFilter);
            }
        }
        final TableFilter[] array = { this.targetTableFilter };
        this.targetTableFilter.setPlanItem(this.targetTableFilter.getBestPlanItem(this.session, array, 0, new AllColumnsForPlan(array)));
        this.targetTableFilter.prepare();
    }
    
    @Override
    public int getType() {
        return 58;
    }
    
    @Override
    public String getStatementName() {
        return "DELETE";
    }
    
    @Override
    public void collectDependencies(final HashSet<DbObject> set) {
        final ExpressionVisitor dependenciesVisitor = ExpressionVisitor.getDependenciesVisitor(set);
        if (this.condition != null) {
            this.condition.isEverything(dependenciesVisitor);
        }
    }
}
