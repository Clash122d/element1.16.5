// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.constraint;

import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;

public class ConstraintReferential extends Constraint
{
    private IndexColumn[] columns;
    private IndexColumn[] refColumns;
    private ConstraintActionType deleteAction;
    private ConstraintActionType updateAction;
    private Table refTable;
    private Index index;
    private ConstraintUnique refConstraint;
    private boolean indexOwner;
    private String deleteSQL;
    private String updateSQL;
    private boolean skipOwnTable;
    
    public ConstraintReferential(final Schema schema, final int n, final String s, final Table table) {
        super(schema, n, s, table);
        this.deleteAction = ConstraintActionType.RESTRICT;
        this.updateAction = ConstraintActionType.RESTRICT;
    }
    
    @Override
    public Type getConstraintType() {
        return Type.REFERENTIAL;
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String s) {
        return this.getCreateSQLForCopy(table, this.refTable, s, true);
    }
    
    public String getCreateSQLForCopy(final Table table, final Table table2, final String str, final boolean b) {
        final StringBuilder sb = new StringBuilder("ALTER TABLE ");
        table.getSQL(sb, 0).append(" ADD CONSTRAINT ");
        if (table.isHidden()) {
            sb.append("IF NOT EXISTS ");
        }
        sb.append(str);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        final IndexColumn[] columns = this.columns;
        final IndexColumn[] refColumns = this.refColumns;
        sb.append(" FOREIGN KEY(");
        IndexColumn.writeColumns(sb, columns, 0);
        sb.append(')');
        if (b && this.indexOwner && table == this.table) {
            sb.append(" INDEX ");
            this.index.getSQL(sb, 0);
        }
        sb.append(" REFERENCES ");
        if (this.table == this.refTable) {
            table.getSQL(sb, 0);
        }
        else {
            table2.getSQL(sb, 0);
        }
        sb.append('(');
        IndexColumn.writeColumns(sb, refColumns, 0);
        sb.append(')');
        if (this.deleteAction != ConstraintActionType.RESTRICT) {
            sb.append(" ON DELETE ").append(this.deleteAction.getSqlName());
        }
        if (this.updateAction != ConstraintActionType.RESTRICT) {
            sb.append(" ON UPDATE ").append(this.updateAction.getSqlName());
        }
        return sb.append(" NOCHECK").toString();
    }
    
    private String getShortDescription(final Index index, final SearchRow searchRow) {
        final StringBuilder append = new StringBuilder(this.getName()).append(": ");
        this.table.getSQL(append, 3).append(" FOREIGN KEY(");
        IndexColumn.writeColumns(append, this.columns, 3);
        append.append(") REFERENCES ");
        this.refTable.getSQL(append, 3).append('(');
        IndexColumn.writeColumns(append, this.refColumns, 3);
        append.append(')');
        if (index != null && searchRow != null) {
            append.append(" (");
            final Column[] columns = index.getColumns();
            for (int min = Math.min(this.columns.length, columns.length), i = 0; i < min; ++i) {
                final Value value = searchRow.getValue(columns[i].getColumnId());
                if (i > 0) {
                    append.append(", ");
                }
                append.append((value == null) ? "" : value.toString());
            }
            append.append(')');
        }
        return append.toString();
    }
    
    @Override
    public String getCreateSQLWithoutIndexes() {
        return this.getCreateSQLForCopy(this.table, this.refTable, this.getSQL(0), false);
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQLForCopy(this.table, this.getSQL(0));
    }
    
    public void setColumns(final IndexColumn[] columns) {
        this.columns = columns;
    }
    
    public IndexColumn[] getColumns() {
        return this.columns;
    }
    
    @Override
    public HashSet<Column> getReferencedColumns(final Table table) {
        final HashSet set = new HashSet();
        if (table == this.table) {
            final IndexColumn[] columns = this.columns;
            for (int length = columns.length, i = 0; i < length; ++i) {
                set.add(columns[i].column);
            }
        }
        else if (table == this.refTable) {
            final IndexColumn[] refColumns = this.refColumns;
            for (int length2 = refColumns.length, j = 0; j < length2; ++j) {
                set.add(refColumns[j].column);
            }
        }
        return set;
    }
    
    public void setRefColumns(final IndexColumn[] refColumns) {
        this.refColumns = refColumns;
    }
    
    public IndexColumn[] getRefColumns() {
        return this.refColumns;
    }
    
    public void setRefTable(final Table refTable) {
        this.refTable = refTable;
        if (refTable.isTemporary()) {
            this.setTemporary(true);
        }
    }
    
    public void setIndex(final Index index, final boolean indexOwner) {
        this.index = index;
        this.indexOwner = indexOwner;
    }
    
    public void setRefConstraint(final ConstraintUnique refConstraint) {
        this.refConstraint = refConstraint;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.table.removeConstraint(this);
        this.refTable.removeConstraint(this);
        if (this.indexOwner) {
            this.table.removeIndexOrTransferOwnership(sessionLocal, this.index);
        }
        this.database.removeMeta(sessionLocal, this.getId());
        this.refTable = null;
        this.index = null;
        this.refConstraint = null;
        this.columns = null;
        this.refColumns = null;
        this.deleteSQL = null;
        this.updateSQL = null;
        this.table = null;
        this.invalidate();
    }
    
    @Override
    public void checkRow(final SessionLocal sessionLocal, final Table table, final Row row, final Row row2) {
        if (!this.database.getReferentialIntegrity()) {
            return;
        }
        if (!this.table.getCheckForeignKeyConstraints() || !this.refTable.getCheckForeignKeyConstraints()) {
            return;
        }
        if (table == this.table && !this.skipOwnTable) {
            this.checkRowOwnTable(sessionLocal, row, row2);
        }
        if (table == this.refTable) {
            this.checkRowRefTable(sessionLocal, row, row2);
        }
    }
    
    private void checkRowOwnTable(final SessionLocal sessionLocal, final Row row, final Row row2) {
        if (row2 == null) {
            return;
        }
        int n = (row != null) ? 1 : 0;
        final IndexColumn[] columns = this.columns;
        for (int length = columns.length, i = 0; i < length; ++i) {
            final int columnId = columns[i].column.getColumnId();
            final Value value = row2.getValue(columnId);
            if (value == ValueNull.INSTANCE) {
                return;
            }
            if (n != 0 && !sessionLocal.areEqual(value, row.getValue(columnId))) {
                n = 0;
            }
        }
        if (n != 0) {
            return;
        }
        if (this.refTable == this.table) {
            boolean b = true;
            for (int j = 0; j < this.columns.length; ++j) {
                if (!sessionLocal.areEqual(row2.getValue(this.refColumns[j].column.getColumnId()), row2.getValue(this.columns[j].column.getColumnId()))) {
                    b = false;
                    break;
                }
            }
            if (b) {
                return;
            }
        }
        final Row templateRow = this.refTable.getTemplateRow();
        for (int k = 0; k < this.columns.length; ++k) {
            final Value value2 = row2.getValue(this.columns[k].column.getColumnId());
            final Column column = this.refColumns[k].column;
            templateRow.setValue(column.getColumnId(), column.convert(sessionLocal, value2));
        }
        final Index index = this.refConstraint.getIndex();
        if (!this.existsRow(sessionLocal, index, templateRow, null)) {
            throw DbException.get(23506, this.getShortDescription(index, templateRow));
        }
    }
    
    private boolean existsRow(final SessionLocal sessionLocal, final Index index, final SearchRow searchRow, final Row row) {
        final Table table = index.getTable();
        table.lock(sessionLocal, 0);
        final Cursor find = index.find(sessionLocal, searchRow, searchRow);
        while (find.next()) {
            final SearchRow searchRow2 = find.getSearchRow();
            if (row != null && searchRow2.getKey() == row.getKey()) {
                continue;
            }
            final Column[] columns = index.getColumns();
            boolean b = true;
            for (int min = Math.min(this.columns.length, columns.length), i = 0; i < min; ++i) {
                final int columnId = columns[i].getColumnId();
                if (table.compareValues(sessionLocal, searchRow.getValue(columnId), searchRow2.getValue(columnId)) != 0) {
                    b = false;
                    break;
                }
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isEqual(final Row row, final Row row2) {
        return this.refConstraint.getIndex().compareRows(row, row2) == 0;
    }
    
    private void checkRow(final SessionLocal sessionLocal, final Row row) {
        final SearchRow row2 = this.table.getRowFactory().createRow();
        for (int i = 0; i < this.columns.length; ++i) {
            final int columnId = this.refColumns[i].column.getColumnId();
            final Column column = this.columns[i].column;
            final Value convert = column.convert(sessionLocal, row.getValue(columnId));
            if (convert == ValueNull.INSTANCE) {
                return;
            }
            row2.setValue(column.getColumnId(), convert);
        }
        if (this.existsRow(sessionLocal, this.index, row2, (this.refTable == this.table) ? row : null)) {
            throw DbException.get(23503, this.getShortDescription(this.index, row2));
        }
    }
    
    private void checkRowRefTable(final SessionLocal sessionLocal, final Row row, final Row row2) {
        if (row == null) {
            return;
        }
        if (row2 != null && this.isEqual(row, row2)) {
            return;
        }
        if (row2 == null) {
            if (this.deleteAction == ConstraintActionType.RESTRICT) {
                this.checkRow(sessionLocal, row);
            }
            else {
                final int n = (this.deleteAction == ConstraintActionType.CASCADE) ? 0 : this.columns.length;
                final Prepared delete = this.getDelete(sessionLocal);
                this.setWhere(delete, n, row);
                this.updateWithSkipCheck(delete);
            }
        }
        else if (this.updateAction == ConstraintActionType.RESTRICT) {
            this.checkRow(sessionLocal, row);
        }
        else {
            final Prepared update = this.getUpdate(sessionLocal);
            if (this.updateAction == ConstraintActionType.CASCADE) {
                final ArrayList<Parameter> parameters = update.getParameters();
                for (int i = 0; i < this.columns.length; ++i) {
                    parameters.get(i).setValue(row2.getValue(this.refColumns[i].column.getColumnId()));
                }
            }
            this.setWhere(update, this.columns.length, row);
            this.updateWithSkipCheck(update);
        }
    }
    
    private void updateWithSkipCheck(final Prepared prepared) {
        try {
            this.skipOwnTable = true;
            prepared.update();
        }
        finally {
            this.skipOwnTable = false;
        }
    }
    
    private void setWhere(final Prepared prepared, final int n, final Row row) {
        for (int i = 0; i < this.refColumns.length; ++i) {
            prepared.getParameters().get(n + i).setValue(row.getValue(this.refColumns[i].column.getColumnId()));
        }
    }
    
    public ConstraintActionType getDeleteAction() {
        return this.deleteAction;
    }
    
    public void setDeleteAction(final ConstraintActionType deleteAction) {
        if (deleteAction == this.deleteAction && this.deleteSQL == null) {
            return;
        }
        if (this.deleteAction != ConstraintActionType.RESTRICT) {
            throw DbException.get(90045, "ON DELETE");
        }
        this.deleteAction = deleteAction;
        this.buildDeleteSQL();
    }
    
    public void updateOnTableColumnRename() {
        if (this.deleteAction != null) {
            this.deleteSQL = null;
            this.buildDeleteSQL();
        }
        if (this.updateAction != null) {
            this.updateSQL = null;
            this.buildUpdateSQL();
        }
    }
    
    private void buildDeleteSQL() {
        if (this.deleteAction == ConstraintActionType.RESTRICT) {
            return;
        }
        final StringBuilder sb = new StringBuilder();
        if (this.deleteAction == ConstraintActionType.CASCADE) {
            sb.append("DELETE FROM ");
            this.table.getSQL(sb, 0);
        }
        else {
            this.appendUpdate(sb);
        }
        this.appendWhere(sb);
        this.deleteSQL = sb.toString();
    }
    
    private Prepared getUpdate(final SessionLocal sessionLocal) {
        return this.prepare(sessionLocal, this.updateSQL, this.updateAction);
    }
    
    private Prepared getDelete(final SessionLocal sessionLocal) {
        return this.prepare(sessionLocal, this.deleteSQL, this.deleteAction);
    }
    
    public ConstraintActionType getUpdateAction() {
        return this.updateAction;
    }
    
    public void setUpdateAction(final ConstraintActionType updateAction) {
        if (updateAction == this.updateAction && this.updateSQL == null) {
            return;
        }
        if (this.updateAction != ConstraintActionType.RESTRICT) {
            throw DbException.get(90045, "ON UPDATE");
        }
        this.updateAction = updateAction;
        this.buildUpdateSQL();
    }
    
    private void buildUpdateSQL() {
        if (this.updateAction == ConstraintActionType.RESTRICT) {
            return;
        }
        final StringBuilder sb = new StringBuilder();
        this.appendUpdate(sb);
        this.appendWhere(sb);
        this.updateSQL = sb.toString();
    }
    
    @Override
    public void rebuild() {
        this.buildUpdateSQL();
        this.buildDeleteSQL();
    }
    
    private Prepared prepare(final SessionLocal sessionLocal, final String s, final ConstraintActionType constraintActionType) {
        final Prepared prepare = sessionLocal.prepare(s);
        if (constraintActionType != ConstraintActionType.CASCADE) {
            final ArrayList<Parameter> parameters = prepare.getParameters();
            for (int i = 0; i < this.columns.length; ++i) {
                final Column column = this.columns[i].column;
                final Parameter parameter = parameters.get(i);
                Value value;
                if (constraintActionType == ConstraintActionType.SET_NULL) {
                    value = ValueNull.INSTANCE;
                }
                else {
                    final Expression effectiveDefaultExpression = column.getEffectiveDefaultExpression();
                    if (effectiveDefaultExpression == null) {
                        throw DbException.get(23507, column.getName());
                    }
                    value = effectiveDefaultExpression.getValue(sessionLocal);
                }
                parameter.setValue(value);
            }
        }
        return prepare;
    }
    
    private void appendUpdate(final StringBuilder sb) {
        sb.append("UPDATE ");
        this.table.getSQL(sb, 0).append(" SET ");
        IndexColumn.writeColumns(sb, this.columns, ", ", "=?", Integer.MIN_VALUE);
    }
    
    private void appendWhere(final StringBuilder sb) {
        sb.append(" WHERE ");
        IndexColumn.writeColumns(sb, this.columns, " AND ", "=?", Integer.MIN_VALUE);
    }
    
    @Override
    public Table getRefTable() {
        return this.refTable;
    }
    
    @Override
    public boolean usesIndex(final Index index) {
        return index == this.index;
    }
    
    @Override
    public void setIndexOwner(final Index obj) {
        if (this.index == obj) {
            this.indexOwner = true;
            return;
        }
        throw DbException.getInternalError(obj + " " + this.toString());
    }
    
    @Override
    public boolean isBefore() {
        return false;
    }
    
    @Override
    public void checkExistingData(final SessionLocal sessionLocal) {
        if (sessionLocal.getDatabase().isStarting()) {
            return;
        }
        final StringBuilder sb = new StringBuilder("SELECT 1 FROM (SELECT ");
        IndexColumn.writeColumns(sb, this.columns, Integer.MIN_VALUE);
        sb.append(" FROM ");
        this.table.getSQL(sb, 0).append(" WHERE ");
        IndexColumn.writeColumns(sb, this.columns, " AND ", " IS NOT NULL ", Integer.MIN_VALUE);
        sb.append(" ORDER BY ");
        IndexColumn.writeColumns(sb, this.columns, 0);
        sb.append(") C WHERE NOT EXISTS(SELECT 1 FROM ");
        this.refTable.getSQL(sb, 0).append(" P WHERE ");
        for (int i = 0; i < this.columns.length; ++i) {
            if (i > 0) {
                sb.append(" AND ");
            }
            sb.append("C.");
            this.columns[i].column.getSQL(sb, 0).append('=').append("P.");
            this.refColumns[i].column.getSQL(sb, 0);
        }
        sb.append(')');
        sessionLocal.startStatementWithinTransaction(null);
        try {
            if (sessionLocal.prepare(sb.toString()).query(1L).next()) {
                throw DbException.get(23506, this.getShortDescription(null, null));
            }
        }
        finally {
            sessionLocal.endStatement();
        }
    }
    
    @Override
    public Index getIndex() {
        return this.index;
    }
    
    @Override
    public ConstraintUnique getReferencedConstraint() {
        return this.refConstraint;
    }
}
