// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;

public final class Update extends FilteredDataChangeStatement
{
    private SetClauseList setClauseList;
    private Insert onDuplicateKeyInsert;
    private TableFilter fromTableFilter;
    
    public Update(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setSetClauseList(final SetClauseList setClauseList) {
        this.setClauseList = setClauseList;
    }
    
    public void setFromTableFilter(final TableFilter fromTableFilter) {
        this.fromTableFilter = fromTableFilter;
    }
    
    @Override
    public long update(final ResultTarget resultTarget, final DataChangeDeltaTable.ResultOption resultOption) {
        this.targetTableFilter.startQuery(this.session);
        this.targetTableFilter.reset();
        final Table table = this.targetTableFilter.getTable();
        try (final LocalResult forTable = LocalResult.forTable(this.session, table)) {
            this.session.getUser().checkTableRight(table, 8);
            table.fire(this.session, 2, true);
            table.lock(this.session, 1);
            this.setCurrentRowNumber(0L);
            long n = 0L;
            long long1 = -1L;
            if (this.fetchExpr != null) {
                final Value value = this.fetchExpr.getValue(this.session);
                if (value == ValueNull.INSTANCE || (long1 = value.getLong()) < 0L) {
                    throw DbException.getInvalidValueException("FETCH", value);
                }
            }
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
                if (this.setClauseList.prepareUpdate(table, this.session, resultTarget, resultOption, forTable, value2, this.onDuplicateKeyInsert != null)) {
                    ++n;
                }
            }
            doUpdate(this, this.session, table, forTable);
            table.fire(this.session, 2, false);
            return n;
        }
    }
    
    static void doUpdate(final Prepared prepared, final SessionLocal sessionLocal, final Table table, final LocalResult localResult) {
        localResult.done();
        table.updateRows(prepared, sessionLocal, localResult);
        if (table.fireRow()) {
            localResult.reset();
            while (localResult.next()) {
                final Row currentRowForTable = localResult.currentRowForTable();
                localResult.next();
                table.fireAfterRow(sessionLocal, currentRowForTable, localResult.currentRowForTable(), false);
            }
        }
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final StringBuilder sb = new StringBuilder("UPDATE ");
        this.targetTableFilter.getPlanSQL(sb, false, n);
        if (this.fromTableFilter != null) {
            sb.append("\nFROM ");
            this.fromTableFilter.getPlanSQL(sb, false, n);
        }
        this.setClauseList.getSQL(sb, n);
        this.appendFilterCondition(sb, n);
        return sb.toString();
    }
    
    @Override
    void doPrepare() {
        if (this.fromTableFilter != null) {
            this.targetTableFilter.addJoin(this.fromTableFilter, false, null);
        }
        if (this.condition != null) {
            this.condition.mapColumns(this.targetTableFilter, 0, 0);
            if (this.fromTableFilter != null) {
                this.condition.mapColumns(this.fromTableFilter, 0, 0);
            }
            this.condition = this.condition.optimizeCondition(this.session);
            if (this.condition != null) {
                this.condition.createIndexConditions(this.session, this.targetTableFilter);
            }
        }
        this.setClauseList.mapAndOptimize(this.session, this.targetTableFilter, this.fromTableFilter);
        TableFilter[] array;
        if (this.fromTableFilter == null) {
            array = new TableFilter[] { this.targetTableFilter };
        }
        else {
            array = new TableFilter[] { this.targetTableFilter, this.fromTableFilter };
        }
        this.targetTableFilter.setPlanItem(this.targetTableFilter.getBestPlanItem(this.session, array, 0, new AllColumnsForPlan(array)));
        this.targetTableFilter.prepare();
    }
    
    @Override
    public int getType() {
        return 68;
    }
    
    @Override
    public String getStatementName() {
        return "UPDATE";
    }
    
    @Override
    public void collectDependencies(final HashSet<DbObject> set) {
        final ExpressionVisitor dependenciesVisitor = ExpressionVisitor.getDependenciesVisitor(set);
        if (this.condition != null) {
            this.condition.isEverything(dependenciesVisitor);
        }
        this.setClauseList.isEverything(dependenciesVisitor);
    }
    
    public Insert getOnDuplicateKeyInsert() {
        return this.onDuplicateKeyInsert;
    }
    
    void setOnDuplicateKeyInsert(final Insert onDuplicateKeyInsert) {
        this.onDuplicateKeyInsert = onDuplicateKeyInsert;
    }
}
