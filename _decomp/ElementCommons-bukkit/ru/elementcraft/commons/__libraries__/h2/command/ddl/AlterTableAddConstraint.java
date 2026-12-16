// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintReferential;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.IndexHints;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintCheck;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintUnique;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;

public class AlterTableAddConstraint extends AlterTable
{
    private final int type;
    private String constraintName;
    private IndexColumn[] indexColumns;
    private ConstraintActionType deleteAction;
    private ConstraintActionType updateAction;
    private Schema refSchema;
    private String refTableName;
    private IndexColumn[] refIndexColumns;
    private Expression checkExpression;
    private Index index;
    private Index refIndex;
    private String comment;
    private boolean checkExisting;
    private boolean primaryKeyHash;
    private final boolean ifNotExists;
    private final ArrayList<Index> createdIndexes;
    private ConstraintUnique createdUniqueConstraint;
    
    public AlterTableAddConstraint(final SessionLocal sessionLocal, final Schema schema, final int type, final boolean ifNotExists) {
        super(sessionLocal, schema);
        this.deleteAction = ConstraintActionType.RESTRICT;
        this.updateAction = ConstraintActionType.RESTRICT;
        this.createdIndexes = new ArrayList<Index>();
        this.ifNotExists = ifNotExists;
        this.type = type;
    }
    
    private String generateConstraintName(final Table table) {
        if (this.constraintName == null) {
            this.constraintName = this.getSchema().getUniqueConstraintName(this.session, table);
        }
        return this.constraintName;
    }
    
    public long update(final Table table) {
        try {
            return this.tryUpdate(table);
        }
        catch (final DbException ex) {
            try {
                if (this.createdUniqueConstraint != null) {
                    final Index index = this.createdUniqueConstraint.getIndex();
                    this.session.getDatabase().removeSchemaObject(this.session, this.createdUniqueConstraint);
                    this.createdIndexes.remove(index);
                }
                final Iterator<Index> iterator = this.createdIndexes.iterator();
                while (iterator.hasNext()) {
                    this.session.getDatabase().removeSchemaObject(this.session, iterator.next());
                }
            }
            catch (final Throwable exception) {
                ex.addSuppressed(exception);
            }
            throw ex;
        }
        finally {
            this.getSchema().freeUniqueName(this.constraintName);
        }
    }
    
    private int tryUpdate(final Table table) {
        if (this.constraintName != null && this.getSchema().findConstraint(this.session, this.constraintName) != null) {
            if (this.ifNotExists) {
                return 0;
            }
            if (!this.session.isQuirksMode()) {
                throw DbException.get(90045, this.constraintName);
            }
            this.constraintName = null;
        }
        final Database database = this.session.getDatabase();
        database.lockMeta(this.session);
        table.lock(this.session, 2);
        Constraint uniqueConstraint = null;
        switch (this.type) {
            case 6: {
                IndexColumn.mapColumns(this.indexColumns, table);
                this.index = table.findPrimaryKey();
                final ArrayList<Constraint> constraints = table.getConstraints();
                for (int index = 0; constraints != null && index < constraints.size(); ++index) {
                    if (Constraint.Type.PRIMARY_KEY == ((Constraint)constraints.get(index)).getConstraintType()) {
                        throw DbException.get(90017);
                    }
                }
                if (this.index != null) {
                    final IndexColumn[] indexColumns = this.index.getIndexColumns();
                    if (indexColumns.length != this.indexColumns.length) {
                        throw DbException.get(90017);
                    }
                    for (int i = 0; i < indexColumns.length; ++i) {
                        if (indexColumns[i].column != this.indexColumns[i].column) {
                            throw DbException.get(90017);
                        }
                    }
                }
                else {
                    final IndexType primaryKey = IndexType.createPrimaryKey(table.isPersistIndexes(), this.primaryKeyHash);
                    final String uniqueIndexName = table.getSchema().getUniqueIndexName(this.session, table, "PRIMARY_KEY_");
                    final int allocateObjectId = this.session.getDatabase().allocateObjectId();
                    try {
                        this.index = table.addIndex(this.session, uniqueIndexName, allocateObjectId, this.indexColumns, this.indexColumns.length, primaryKey, true, null);
                    }
                    finally {
                        this.getSchema().freeUniqueName(uniqueIndexName);
                    }
                }
                this.index.getIndexType().setBelongsToConstraint(true);
                final ConstraintUnique constraintUnique = new ConstraintUnique(this.getSchema(), this.getObjectId(), this.generateConstraintName(table), table, true);
                constraintUnique.setColumns(this.indexColumns);
                constraintUnique.setIndex(this.index, true);
                uniqueConstraint = constraintUnique;
                break;
            }
            case 4: {
                if (this.indexColumns == null) {
                    final Column[] columns = table.getColumns();
                    final int length = columns.length;
                    final ArrayList list = new ArrayList<IndexColumn>(length);
                    for (final Column column : columns) {
                        if (column.getVisible()) {
                            final IndexColumn e = new IndexColumn(column.getName());
                            e.column = column;
                            list.add(e);
                        }
                    }
                    if (list.isEmpty()) {
                        throw DbException.get(42000, "UNIQUE(VALUE) on table without columns");
                    }
                    this.indexColumns = list.toArray(new IndexColumn[0]);
                }
                else {
                    IndexColumn.mapColumns(this.indexColumns, table);
                }
                uniqueConstraint = this.createUniqueConstraint(table, this.index, this.indexColumns, false);
                break;
            }
            case 3: {
                final ConstraintCheck constraintCheck = new ConstraintCheck(this.getSchema(), this.getObjectId(), this.generateConstraintName(table), table);
                final TableFilter tableFilter = new TableFilter(this.session, table, null, false, null, 0, null);
                this.checkExpression.mapColumns(tableFilter, 0, 0);
                constraintCheck.setExpression(this.checkExpression = this.checkExpression.optimize(this.session));
                constraintCheck.setTableFilter(tableFilter);
                uniqueConstraint = constraintCheck;
                if (this.checkExisting) {
                    constraintCheck.checkExistingData(this.session);
                    break;
                }
                break;
            }
            case 5: {
                final Table resolveTableOrView = this.refSchema.resolveTableOrView(this.session, this.refTableName);
                if (resolveTableOrView == null) {
                    throw DbException.get(42102, this.refTableName);
                }
                if (resolveTableOrView != table) {
                    this.session.getUser().checkTableRight(resolveTableOrView, 32);
                }
                if (!resolveTableOrView.canReference()) {
                    final StringBuilder sb = new StringBuilder("Reference ");
                    resolveTableOrView.getSQL(sb, 3);
                    throw DbException.getUnsupportedException(sb.toString());
                }
                boolean b = false;
                IndexColumn.mapColumns(this.indexColumns, table);
                if (this.refIndexColumns == null) {
                    this.refIndexColumns = resolveTableOrView.getPrimaryKey().getIndexColumns();
                }
                else {
                    IndexColumn.mapColumns(this.refIndexColumns, resolveTableOrView);
                }
                final int length2 = this.indexColumns.length;
                if (this.refIndexColumns.length != length2) {
                    throw DbException.get(21002);
                }
                final IndexColumn[] indexColumns2 = this.indexColumns;
                for (int length3 = indexColumns2.length, k = 0; k < length3; ++k) {
                    final Column column2 = indexColumns2[k].column;
                    if (column2.isGeneratedAlways()) {
                        switch (this.deleteAction) {
                            case SET_DEFAULT:
                            case SET_NULL: {
                                throw DbException.get(90155, column2.getSQLWithTable(new StringBuilder(), 3).toString(), "ON DELETE " + this.deleteAction.getSqlName());
                            }
                            default: {
                                switch (this.updateAction) {
                                    case SET_DEFAULT:
                                    case SET_NULL:
                                    case CASCADE: {
                                        throw DbException.get(90155, column2.getSQLWithTable(new StringBuilder(), 3).toString(), "ON UPDATE " + this.updateAction.getSqlName());
                                    }
                                    default: {
                                        continue;
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                for (int l = 0; l < length2; ++l) {
                    final Column column3 = this.indexColumns[l].column;
                    final Column column4 = this.refIndexColumns[l].column;
                    if (!DataType.areStableComparable(column3.getType(), column4.getType())) {
                        throw DbException.get(90153, column3.getCreateSQL(), column4.getCreateSQL());
                    }
                }
                ConstraintUnique constraintUnique2 = getUniqueConstraint(resolveTableOrView, this.refIndexColumns);
                if (constraintUnique2 == null && !this.session.isQuirksMode() && !this.session.getMode().createUniqueConstraintForReferencedColumns) {
                    throw DbException.get(90057, IndexColumn.writeColumns(new StringBuilder("PRIMARY KEY | UNIQUE ("), this.refIndexColumns, 3).append(')').toString());
                }
                if (this.index != null && canUseIndex(this.index, table, this.indexColumns, false)) {
                    b = true;
                    this.index.getIndexType().setBelongsToConstraint(true);
                }
                else {
                    this.index = getIndex(table, this.indexColumns, false);
                    if (this.index == null) {
                        this.index = this.createIndex(table, this.indexColumns, false);
                        b = true;
                    }
                }
                final ConstraintReferential constraintReferential = new ConstraintReferential(this.getSchema(), this.getObjectId(), this.generateConstraintName(table), table);
                constraintReferential.setColumns(this.indexColumns);
                constraintReferential.setIndex(this.index, b);
                constraintReferential.setRefTable(resolveTableOrView);
                constraintReferential.setRefColumns(this.refIndexColumns);
                if (constraintUnique2 == null) {
                    constraintUnique2 = this.createUniqueConstraint(resolveTableOrView, this.refIndex, this.refIndexColumns, true);
                    this.addConstraintToTable(database, resolveTableOrView, constraintUnique2);
                    this.createdUniqueConstraint = constraintUnique2;
                }
                constraintReferential.setRefConstraint(constraintUnique2);
                if (this.checkExisting) {
                    constraintReferential.checkExistingData(this.session);
                }
                resolveTableOrView.addConstraint(constraintReferential);
                constraintReferential.setDeleteAction(this.deleteAction);
                constraintReferential.setUpdateAction(this.updateAction);
                uniqueConstraint = constraintReferential;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
        uniqueConstraint.setComment(this.comment);
        this.addConstraintToTable(database, table, uniqueConstraint);
        return 0;
    }
    
    private ConstraintUnique createUniqueConstraint(final Table table, Index index, final IndexColumn[] columns, final boolean b) {
        boolean b2 = false;
        if (index != null && canUseIndex(index, table, columns, true)) {
            b2 = true;
            index.getIndexType().setBelongsToConstraint(true);
        }
        else {
            index = getIndex(table, columns, true);
            if (index == null) {
                index = this.createIndex(table, columns, true);
                b2 = true;
            }
        }
        final Schema schema = table.getSchema();
        int n;
        String s;
        if (b) {
            n = this.session.getDatabase().allocateObjectId();
            try {
                schema.reserveUniqueName(this.constraintName);
                s = schema.getUniqueConstraintName(this.session, table);
            }
            finally {
                schema.freeUniqueName(this.constraintName);
            }
        }
        else {
            n = this.getObjectId();
            s = this.generateConstraintName(table);
        }
        final ConstraintUnique constraintUnique = new ConstraintUnique(schema, n, s, table, false);
        constraintUnique.setColumns(columns);
        constraintUnique.setIndex(index, b2);
        return constraintUnique;
    }
    
    private void addConstraintToTable(final Database database, final Table table, final Constraint constraint) {
        if (table.isTemporary() && !table.isGlobalTemporary()) {
            this.session.addLocalTempTableConstraint(constraint);
        }
        else {
            database.addSchemaObject(this.session, constraint);
        }
        table.addConstraint(constraint);
    }
    
    private Index createIndex(final Table table, final IndexColumn[] array, final boolean b) {
        final int allocateObjectId = this.session.getDatabase().allocateObjectId();
        IndexType indexType;
        if (b) {
            indexType = IndexType.createUnique(table.isPersistIndexes(), false);
        }
        else {
            indexType = IndexType.createNonUnique(table.isPersistIndexes());
        }
        indexType.setBelongsToConstraint(true);
        final String uniqueIndexName = table.getSchema().getUniqueIndexName(this.session, table, ((this.constraintName == null) ? "CONSTRAINT" : this.constraintName) + "_INDEX_");
        try {
            final Index addIndex = table.addIndex(this.session, uniqueIndexName, allocateObjectId, array, b ? array.length : 0, indexType, true, null);
            this.createdIndexes.add(addIndex);
            return addIndex;
        }
        finally {
            this.getSchema().freeUniqueName(uniqueIndexName);
        }
    }
    
    public void setDeleteAction(final ConstraintActionType deleteAction) {
        this.deleteAction = deleteAction;
    }
    
    public void setUpdateAction(final ConstraintActionType updateAction) {
        this.updateAction = updateAction;
    }
    
    private static ConstraintUnique getUniqueConstraint(final Table table, final IndexColumn[] array) {
        final ArrayList<Constraint> constraints = table.getConstraints();
        if (constraints != null) {
            for (final Constraint constraint : constraints) {
                if (constraint.getTable() == table) {
                    final Constraint.Type constraintType = constraint.getConstraintType();
                    if ((constraintType == Constraint.Type.PRIMARY_KEY || constraintType == Constraint.Type.UNIQUE) && canUseIndex(constraint.getIndex(), table, array, true)) {
                        return (ConstraintUnique)constraint;
                    }
                    continue;
                }
            }
        }
        return null;
    }
    
    private static Index getIndex(final Table table, final IndexColumn[] array, final boolean b) {
        final ArrayList<Index> indexes = table.getIndexes();
        Index index = null;
        if (indexes != null) {
            for (final Index index2 : indexes) {
                if (canUseIndex(index2, table, array, b) && (index == null || index2.getIndexColumns().length < index.getIndexColumns().length)) {
                    index = index2;
                }
            }
        }
        return index;
    }
    
    private static boolean canUseIndex(final Index index, final Table table, final IndexColumn[] array, final boolean b) {
        if (index.getTable() != table) {
            return false;
        }
        int n;
        if (b) {
            n = index.getUniqueColumnCount();
            if (n != array.length) {
                return false;
            }
        }
        else if (index.getCreateSQL() == null || (n = index.getColumns().length) != array.length) {
            return false;
        }
        for (int length = array.length, i = 0; i < length; ++i) {
            final int columnIndex = index.getColumnIndex(array[i].column);
            if (columnIndex < 0 || columnIndex >= n) {
                return false;
            }
        }
        return true;
    }
    
    public void setConstraintName(final String constraintName) {
        this.constraintName = constraintName;
    }
    
    public String getConstraintName() {
        return this.constraintName;
    }
    
    @Override
    public int getType() {
        return this.type;
    }
    
    public void setCheckExpression(final Expression checkExpression) {
        this.checkExpression = checkExpression;
    }
    
    public void setIndexColumns(final IndexColumn[] indexColumns) {
        this.indexColumns = indexColumns;
    }
    
    public IndexColumn[] getIndexColumns() {
        return this.indexColumns;
    }
    
    public void setRefTableName(final Schema refSchema, final String refTableName) {
        this.refSchema = refSchema;
        this.refTableName = refTableName;
    }
    
    public void setRefIndexColumns(final IndexColumn[] refIndexColumns) {
        this.refIndexColumns = refIndexColumns;
    }
    
    public void setIndex(final Index index) {
        this.index = index;
    }
    
    public void setRefIndex(final Index refIndex) {
        this.refIndex = refIndex;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public void setCheckExisting(final boolean checkExisting) {
        this.checkExisting = checkExisting;
    }
    
    public void setPrimaryKeyHash(final boolean primaryKeyHash) {
        this.primaryKeyHash = primaryKeyHash;
    }
}
