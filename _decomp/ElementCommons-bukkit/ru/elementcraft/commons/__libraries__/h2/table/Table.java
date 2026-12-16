// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.result.DefaultRow;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleRowValue;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.concurrent.CopyOnWriteArrayList;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;

public abstract class Table extends SchemaObject
{
    public static final int TYPE_CACHED = 0;
    public static final int TYPE_MEMORY = 1;
    public static final int READ_LOCK = 0;
    public static final int WRITE_LOCK = 1;
    public static final int EXCLUSIVE_LOCK = 2;
    protected Column[] columns;
    protected CompareMode compareMode;
    protected boolean isHidden;
    private final HashMap<String, Column> columnMap;
    private final boolean persistIndexes;
    private final boolean persistData;
    private ArrayList<TriggerObject> triggers;
    private ArrayList<Constraint> constraints;
    private ArrayList<Sequence> sequences;
    private final CopyOnWriteArrayList<TableView> dependentViews;
    private ArrayList<TableSynonym> synonyms;
    private boolean checkForeignKeyConstraints;
    private boolean onCommitDrop;
    private boolean onCommitTruncate;
    private volatile Row nullRow;
    private RowFactory rowFactory;
    private boolean tableExpression;
    
    protected Table(final Schema schema, final int n, final String s, final boolean persistIndexes, final boolean persistData) {
        super(schema, n, s, 11);
        this.dependentViews = new CopyOnWriteArrayList<TableView>();
        this.checkForeignKeyConstraints = true;
        this.rowFactory = RowFactory.getRowFactory();
        this.columnMap = schema.getDatabase().newStringMap();
        this.persistIndexes = persistIndexes;
        this.persistData = persistData;
        this.compareMode = schema.getDatabase().getCompareMode();
    }
    
    @Override
    public void rename(final String s) {
        super.rename(s);
        if (this.constraints != null) {
            final Iterator<Constraint> iterator = this.constraints.iterator();
            while (iterator.hasNext()) {
                iterator.next().rebuild();
            }
        }
    }
    
    public boolean isView() {
        return false;
    }
    
    public boolean lock(final SessionLocal sessionLocal, final int n) {
        return false;
    }
    
    public abstract void close(final SessionLocal p0);
    
    public void unlock(final SessionLocal sessionLocal) {
    }
    
    public abstract Index addIndex(final SessionLocal p0, final String p1, final int p2, final IndexColumn[] p3, final int p4, final IndexType p5, final boolean p6, final String p7);
    
    public Row getRow(final SessionLocal sessionLocal, final long n) {
        return null;
    }
    
    public boolean isInsertable() {
        return true;
    }
    
    public abstract void removeRow(final SessionLocal p0, final Row p1);
    
    public Row lockRow(final SessionLocal sessionLocal, final Row row) {
        throw DbException.getUnsupportedException("lockRow()");
    }
    
    public abstract long truncate(final SessionLocal p0);
    
    public abstract void addRow(final SessionLocal p0, final Row p1);
    
    public void updateRow(final SessionLocal sessionLocal, final Row row, final Row row2) {
        row2.setKey(row.getKey());
        this.removeRow(sessionLocal, row);
        this.addRow(sessionLocal, row2);
    }
    
    public abstract void checkSupportAlter();
    
    public abstract TableType getTableType();
    
    public String getSQLTableType() {
        if (this.isView()) {
            return "VIEW";
        }
        if (this.isTemporary()) {
            return this.isGlobalTemporary() ? "GLOBAL TEMPORARY" : "LOCAL TEMPORARY";
        }
        return "BASE TABLE";
    }
    
    public abstract Index getScanIndex(final SessionLocal p0);
    
    public Index getScanIndex(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        return this.getScanIndex(sessionLocal);
    }
    
    public abstract ArrayList<Index> getIndexes();
    
    public Index getIndex(final String anObject) {
        final ArrayList<Index> indexes = this.getIndexes();
        if (indexes != null) {
            for (final Index index : indexes) {
                if (index.getName().equals(anObject)) {
                    return index;
                }
            }
        }
        throw DbException.get(42112, anObject);
    }
    
    public boolean isLockedExclusively() {
        return false;
    }
    
    public abstract long getMaxDataModificationId();
    
    public abstract boolean isDeterministic();
    
    public abstract boolean canGetRowCount(final SessionLocal p0);
    
    public boolean canReference() {
        return true;
    }
    
    public abstract boolean canDrop();
    
    public abstract long getRowCount(final SessionLocal p0);
    
    public abstract long getRowCountApproximation(final SessionLocal p0);
    
    public long getDiskSpaceUsed() {
        return 0L;
    }
    
    public Column getRowIdColumn() {
        return null;
    }
    
    public boolean isQueryComparable() {
        return true;
    }
    
    public void addDependencies(final HashSet<DbObject> set) {
        if (set.contains(this)) {
            return;
        }
        if (this.sequences != null) {
            set.addAll((Collection<?>)this.sequences);
        }
        final ExpressionVisitor dependenciesVisitor = ExpressionVisitor.getDependenciesVisitor(set);
        final Column[] columns = this.columns;
        for (int length = columns.length, i = 0; i < length; ++i) {
            columns[i].isEverything(dependenciesVisitor);
        }
        if (this.constraints != null) {
            final Iterator<Constraint> iterator = this.constraints.iterator();
            while (iterator.hasNext()) {
                iterator.next().isEverything(dependenciesVisitor);
            }
        }
        set.add(this);
    }
    
    @Override
    public ArrayList<DbObject> getChildren() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final ArrayList<Index> indexes = this.getIndexes();
        if (indexes != null) {
            smallArrayList.addAll(indexes);
        }
        if (this.constraints != null) {
            smallArrayList.addAll(this.constraints);
        }
        if (this.triggers != null) {
            smallArrayList.addAll(this.triggers);
        }
        if (this.sequences != null) {
            smallArrayList.addAll(this.sequences);
        }
        smallArrayList.addAll(this.dependentViews);
        if (this.synonyms != null) {
            smallArrayList.addAll(this.synonyms);
        }
        for (final Right e : this.database.getAllRights()) {
            if (e.getGrantedObject() == this) {
                smallArrayList.add(e);
            }
        }
        return (ArrayList<DbObject>)smallArrayList;
    }
    
    protected void setColumns(final Column[] columns) {
        if (columns.length > 16384) {
            throw DbException.get(54011, "16384");
        }
        this.columns = columns;
        if (this.columnMap.size() > 0) {
            this.columnMap.clear();
        }
        for (int i = 0; i < columns.length; ++i) {
            final Column value = columns[i];
            if (value.getType().getValueType() == -1) {
                throw DbException.get(50004, value.getTraceSQL());
            }
            value.setTable(this, i);
            final String name = value.getName();
            if (this.columnMap.putIfAbsent(name, value) != null) {
                throw DbException.get(42121, name);
            }
        }
        this.rowFactory = this.database.getRowFactory().createRowFactory(this.database, this.database.getCompareMode(), this.database, columns, null, false);
    }
    
    public void renameColumn(final Column value, final String s) {
        for (final Column column : this.columns) {
            if (column != value) {
                if (column.getName().equals(s)) {
                    throw DbException.get(42121, s);
                }
            }
        }
        this.columnMap.remove(value.getName());
        value.rename(s);
        this.columnMap.put(s, value);
    }
    
    public boolean isLockedExclusivelyBy(final SessionLocal sessionLocal) {
        return false;
    }
    
    public void updateRows(final Prepared prepared, final SessionLocal sessionLocal, final LocalResult localResult) {
        final SessionLocal.Savepoint setSavepoint = sessionLocal.setSavepoint();
        int n = 0;
        while (localResult.next()) {
            if ((++n & 0x7F) == 0x0) {
                prepared.checkCanceled();
            }
            final Row currentRowForTable = localResult.currentRowForTable();
            localResult.next();
            try {
                this.removeRow(sessionLocal, currentRowForTable);
            }
            catch (final DbException ex) {
                if (ex.getErrorCode() == 90131 || ex.getErrorCode() == 90112) {
                    sessionLocal.rollbackTo(setSavepoint);
                }
                throw ex;
            }
        }
        localResult.reset();
        while (localResult.next()) {
            if ((++n & 0x7F) == 0x0) {
                prepared.checkCanceled();
            }
            localResult.next();
            final Row currentRowForTable2 = localResult.currentRowForTable();
            try {
                this.addRow(sessionLocal, currentRowForTable2);
            }
            catch (final DbException ex2) {
                if (ex2.getErrorCode() == 90131) {
                    sessionLocal.rollbackTo(setSavepoint);
                }
                throw ex2;
            }
        }
    }
    
    public CopyOnWriteArrayList<TableView> getDependentViews() {
        return this.dependentViews;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        while (!this.dependentViews.isEmpty()) {
            final TableView tableView = this.dependentViews.get(0);
            this.dependentViews.remove(0);
            this.database.removeSchemaObject(sessionLocal, tableView);
        }
        while (this.synonyms != null && !this.synonyms.isEmpty()) {
            this.database.removeSchemaObject(sessionLocal, this.synonyms.remove(0));
        }
        while (this.triggers != null && !this.triggers.isEmpty()) {
            this.database.removeSchemaObject(sessionLocal, this.triggers.remove(0));
        }
        while (this.constraints != null && !this.constraints.isEmpty()) {
            this.database.removeSchemaObject(sessionLocal, this.constraints.remove(0));
        }
        for (final Right right : this.database.getAllRights()) {
            if (right.getGrantedObject() == this) {
                this.database.removeDatabaseObject(sessionLocal, right);
            }
        }
        this.database.removeMeta(sessionLocal, this.getId());
        while (this.sequences != null && !this.sequences.isEmpty()) {
            final Sequence sequence = this.sequences.remove(0);
            if (this.database.getDependentTable(sequence, this) == null) {
                this.database.removeSchemaObject(sessionLocal, sequence);
            }
        }
    }
    
    public void dropMultipleColumnsConstraintsAndIndexes(final SessionLocal sessionLocal, final ArrayList<Column> list) {
        final HashSet set = new HashSet();
        if (this.constraints != null) {
            for (final Column o : list) {
                for (final Constraint e : this.constraints) {
                    final HashSet<Column> referencedColumns = e.getReferencedColumns(this);
                    if (!referencedColumns.contains(o)) {
                        continue;
                    }
                    if (referencedColumns.size() != 1) {
                        throw DbException.get(90083, e.getTraceSQL());
                    }
                    set.add(e);
                }
            }
        }
        final HashSet<Index> set2 = new HashSet<Index>();
        final ArrayList<Index> indexes = this.getIndexes();
        if (indexes != null) {
            for (final Column column : list) {
                for (final Index e2 : indexes) {
                    if (e2.getCreateSQL() == null) {
                        continue;
                    }
                    if (e2.getColumnIndex(column) < 0) {
                        continue;
                    }
                    if (e2.getColumns().length != 1) {
                        throw DbException.get(90083, e2.getTraceSQL());
                    }
                    set2.add(e2);
                }
            }
        }
        for (final Constraint constraint : set) {
            if (constraint.isValid()) {
                sessionLocal.getDatabase().removeSchemaObject(sessionLocal, constraint);
            }
        }
        for (final Index o2 : set2) {
            if (this.getIndexes().contains(o2)) {
                sessionLocal.getDatabase().removeSchemaObject(sessionLocal, o2);
            }
        }
    }
    
    public RowFactory getRowFactory() {
        return this.rowFactory;
    }
    
    public Row createRow(final Value[] array, final int n) {
        return this.rowFactory.createRow(array, n);
    }
    
    public Row getTemplateRow() {
        return this.createRow(new Value[this.getColumns().length], -1);
    }
    
    public SearchRow getTemplateSimpleRow(final boolean b) {
        if (b) {
            return new SimpleRowValue(this.columns.length);
        }
        return new DefaultRow(new Value[this.columns.length]);
    }
    
    public Row getNullRow() {
        Row nullRow = this.nullRow;
        if (nullRow == null) {
            final Value[] a = new Value[this.columns.length];
            Arrays.fill(a, ValueNull.INSTANCE);
            nullRow = (this.nullRow = this.createRow(a, 1));
        }
        return nullRow;
    }
    
    public Column[] getColumns() {
        return this.columns;
    }
    
    @Override
    public int getType() {
        return 0;
    }
    
    public Column getColumn(final int n) {
        return this.columns[n];
    }
    
    public Column getColumn(final String key) {
        final Column column = this.columnMap.get(key);
        if (column == null) {
            throw DbException.get(42122, key);
        }
        return column;
    }
    
    public Column getColumn(final String key, final boolean b) {
        final Column column = this.columnMap.get(key);
        if (column == null && !b) {
            throw DbException.get(42122, key);
        }
        return column;
    }
    
    public Column findColumn(final String key) {
        return this.columnMap.get(key);
    }
    
    public boolean doesColumnExist(final String key) {
        return this.columnMap.containsKey(key);
    }
    
    public Column getIdentityColumn() {
        for (final Column column : this.columns) {
            if (column.isIdentity()) {
                return column;
            }
        }
        return null;
    }
    
    public PlanItem getBestPlanItem(final SessionLocal sessionLocal, final int[] array, final TableFilter[] array2, final int n, final SortOrder sortOrder, final AllColumnsForPlan allColumnsForPlan) {
        final PlanItem planItem = new PlanItem();
        planItem.setIndex(this.getScanIndex(sessionLocal));
        planItem.cost = planItem.getIndex().getCost(sessionLocal, null, array2, n, null, allColumnsForPlan);
        final Trace trace = sessionLocal.getTrace();
        if (trace.isDebugEnabled()) {
            trace.debug("Table      :     potential plan item cost {0} index {1}", planItem.cost, planItem.getIndex().getPlanSQL());
        }
        final ArrayList<Index> indexes = this.getIndexes();
        final IndexHints indexHints = getIndexHints(array2, n);
        if (indexes != null && array != null) {
            for (int i = 1; i < indexes.size(); ++i) {
                final Index index = indexes.get(i);
                if (!isIndexExcludedByHints(indexHints, index)) {
                    final double cost = index.getCost(sessionLocal, array, array2, n, sortOrder, allColumnsForPlan);
                    if (trace.isDebugEnabled()) {
                        trace.debug("Table      :     potential plan item cost {0} index {1}", cost, index.getPlanSQL());
                    }
                    if (cost < planItem.cost) {
                        planItem.cost = cost;
                        planItem.setIndex(index);
                    }
                }
            }
        }
        return planItem;
    }
    
    private static boolean isIndexExcludedByHints(final IndexHints indexHints, final Index index) {
        return indexHints != null && !indexHints.allowIndex(index);
    }
    
    private static IndexHints getIndexHints(final TableFilter[] array, final int n) {
        return (array == null) ? null : array[n].getIndexHints();
    }
    
    public Index findPrimaryKey() {
        final ArrayList<Index> indexes = this.getIndexes();
        if (indexes != null) {
            for (final Index index : indexes) {
                if (index.getIndexType().isPrimaryKey()) {
                    return index;
                }
            }
        }
        return null;
    }
    
    public Index getPrimaryKey() {
        final Index primaryKey = this.findPrimaryKey();
        if (primaryKey != null) {
            return primaryKey;
        }
        throw DbException.get(42112, "PRIMARY_KEY_");
    }
    
    public void convertInsertRow(final SessionLocal sessionLocal, final Row row, final Boolean b) {
        final int length = this.columns.length;
        int n = 0;
        for (int i = 0; i < length; ++i) {
            Value value = row.getValue(i);
            final Column column = this.columns[i];
            if (value == ValueNull.INSTANCE && column.isDefaultOnNull()) {
                value = null;
            }
            if (column.isIdentity()) {
                if (b != null) {
                    if (!b) {
                        value = null;
                    }
                }
                else if (value != null && column.isGeneratedAlways()) {
                    throw DbException.get(90154, column.getSQLWithTable(new StringBuilder(), 3).toString());
                }
            }
            else if (column.isGeneratedAlways()) {
                if (value != null) {
                    throw DbException.get(90154, column.getSQLWithTable(new StringBuilder(), 3).toString());
                }
                ++n;
                continue;
            }
            final Value validateConvertUpdateSequence = column.validateConvertUpdateSequence(sessionLocal, value, row);
            if (validateConvertUpdateSequence != value) {
                row.setValue(i, validateConvertUpdateSequence);
            }
        }
        if (n > 0) {
            for (int j = 0; j < length; ++j) {
                if (row.getValue(j) == null) {
                    row.setValue(j, this.columns[j].validateConvertUpdateSequence(sessionLocal, null, row));
                }
            }
        }
    }
    
    public void convertUpdateRow(final SessionLocal sessionLocal, final Row row, final boolean b) {
        final int length = this.columns.length;
        int n = 0;
        for (int i = 0; i < length; ++i) {
            final Value value = row.getValue(i);
            final Column column = this.columns[i];
            if (column.isGenerated()) {
                if (value != null) {
                    if (!b) {
                        throw DbException.get(90154, column.getSQLWithTable(new StringBuilder(), 3).toString());
                    }
                    row.setValue(i, null);
                }
                ++n;
            }
            else {
                final Value validateConvertUpdateSequence = column.validateConvertUpdateSequence(sessionLocal, value, row);
                if (validateConvertUpdateSequence != value) {
                    row.setValue(i, validateConvertUpdateSequence);
                }
            }
        }
        if (n > 0) {
            for (int j = 0; j < length; ++j) {
                if (row.getValue(j) == null) {
                    row.setValue(j, this.columns[j].validateConvertUpdateSequence(sessionLocal, null, row));
                }
            }
        }
    }
    
    private static void remove(final ArrayList<? extends DbObject> list, final DbObject o) {
        if (list != null) {
            list.remove(o);
        }
    }
    
    public void removeIndex(final Index index) {
        final ArrayList<Index> indexes = this.getIndexes();
        if (indexes != null) {
            remove(indexes, index);
            if (index.getIndexType().isPrimaryKey()) {
                final Column[] columns = index.getColumns();
                for (int length = columns.length, i = 0; i < length; ++i) {
                    columns[i].setPrimaryKey(false);
                }
            }
        }
    }
    
    public void removeDependentView(final TableView o) {
        this.dependentViews.remove(o);
    }
    
    public void removeSynonym(final TableSynonym tableSynonym) {
        remove(this.synonyms, tableSynonym);
    }
    
    public void removeConstraint(final Constraint constraint) {
        remove(this.constraints, constraint);
    }
    
    public final void removeSequence(final Sequence sequence) {
        remove(this.sequences, sequence);
    }
    
    public void removeTrigger(final TriggerObject triggerObject) {
        remove(this.triggers, triggerObject);
    }
    
    public void addDependentView(final TableView e) {
        this.dependentViews.add(e);
    }
    
    public void addSynonym(final TableSynonym tableSynonym) {
        this.synonyms = add(this.synonyms, tableSynonym);
    }
    
    public void addConstraint(final Constraint o) {
        if (this.constraints == null || !this.constraints.contains(o)) {
            this.constraints = add(this.constraints, o);
        }
    }
    
    public ArrayList<Constraint> getConstraints() {
        return this.constraints;
    }
    
    public void addSequence(final Sequence sequence) {
        this.sequences = add(this.sequences, sequence);
    }
    
    public void addTrigger(final TriggerObject triggerObject) {
        this.triggers = add(this.triggers, triggerObject);
    }
    
    private static <T> ArrayList<T> add(ArrayList<T> smallArrayList, final T e) {
        if (smallArrayList == null) {
            smallArrayList = Utils.newSmallArrayList();
        }
        smallArrayList.add(e);
        return smallArrayList;
    }
    
    public void fire(final SessionLocal sessionLocal, final int n, final boolean b) {
        if (this.triggers != null) {
            final Iterator<TriggerObject> iterator = this.triggers.iterator();
            while (iterator.hasNext()) {
                iterator.next().fire(sessionLocal, n, b);
            }
        }
    }
    
    public boolean hasSelectTrigger() {
        if (this.triggers != null) {
            final Iterator<TriggerObject> iterator = this.triggers.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().isSelectTrigger()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean fireRow() {
        return (this.constraints != null && !this.constraints.isEmpty()) || (this.triggers != null && !this.triggers.isEmpty());
    }
    
    public boolean fireBeforeRow(final SessionLocal sessionLocal, final Row row, final Row row2) {
        final boolean fireRow = this.fireRow(sessionLocal, row, row2, true, false);
        this.fireConstraints(sessionLocal, row, row2, true);
        return fireRow;
    }
    
    private void fireConstraints(final SessionLocal sessionLocal, final Row row, final Row row2, final boolean b) {
        if (this.constraints != null) {
            for (final Constraint constraint : this.constraints) {
                if (constraint.isBefore() == b) {
                    constraint.checkRow(sessionLocal, this, row, row2);
                }
            }
        }
    }
    
    public void fireAfterRow(final SessionLocal sessionLocal, final Row row, final Row row2, final boolean b) {
        this.fireRow(sessionLocal, row, row2, false, b);
        if (!b) {
            this.fireConstraints(sessionLocal, row, row2, false);
        }
    }
    
    private boolean fireRow(final SessionLocal sessionLocal, final Row row, final Row row2, final boolean b, final boolean b2) {
        if (this.triggers != null) {
            final Iterator<TriggerObject> iterator = this.triggers.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().fireRow(sessionLocal, this, row, row2, b, b2)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean isGlobalTemporary() {
        return false;
    }
    
    public boolean canTruncate() {
        return false;
    }
    
    public void setCheckForeignKeyConstraints(final SessionLocal sessionLocal, final boolean checkForeignKeyConstraints, final boolean b) {
        if (checkForeignKeyConstraints && b && this.constraints != null) {
            for (final Constraint constraint : this.constraints) {
                if (constraint.getConstraintType() == Constraint.Type.REFERENTIAL) {
                    constraint.checkExistingData(sessionLocal);
                }
            }
        }
        this.checkForeignKeyConstraints = checkForeignKeyConstraints;
    }
    
    public boolean getCheckForeignKeyConstraints() {
        return this.checkForeignKeyConstraints;
    }
    
    public Index getIndexForColumn(final Column column, final boolean b, final boolean b2) {
        final ArrayList<Index> indexes = this.getIndexes();
        Index index = null;
        if (indexes != null) {
            for (int i = 1; i < indexes.size(); ++i) {
                final Index index2 = indexes.get(i);
                if (!b || index2.canGetFirstOrLast()) {
                    if (!b2 || index2.canFindNext()) {
                        if (index2.isFirstColumn(column) && (index == null || index.getColumns().length > index2.getColumns().length)) {
                            index = index2;
                        }
                    }
                }
            }
        }
        return index;
    }
    
    public boolean getOnCommitDrop() {
        return this.onCommitDrop;
    }
    
    public void setOnCommitDrop(final boolean onCommitDrop) {
        this.onCommitDrop = onCommitDrop;
    }
    
    public boolean getOnCommitTruncate() {
        return this.onCommitTruncate;
    }
    
    public void setOnCommitTruncate(final boolean onCommitTruncate) {
        this.onCommitTruncate = onCommitTruncate;
    }
    
    public void removeIndexOrTransferOwnership(final SessionLocal sessionLocal, final Index indexOwner) {
        boolean b = false;
        if (this.constraints != null) {
            for (final Constraint constraint : this.constraints) {
                if (constraint.usesIndex(indexOwner)) {
                    constraint.setIndexOwner(indexOwner);
                    this.database.updateMeta(sessionLocal, constraint);
                    b = true;
                }
            }
        }
        if (!b) {
            this.database.removeSchemaObject(sessionLocal, indexOwner);
        }
    }
    
    public void removeColumnExpressionsDependencies(final SessionLocal sessionLocal) {
        for (final Column column : this.columns) {
            column.setDefaultExpression(sessionLocal, null);
            column.setOnUpdateExpression(sessionLocal, null);
        }
    }
    
    public ArrayList<SessionLocal> checkDeadlock(final SessionLocal sessionLocal, final SessionLocal sessionLocal2, final Set<SessionLocal> set) {
        return null;
    }
    
    public boolean isPersistIndexes() {
        return this.persistIndexes;
    }
    
    public boolean isPersistData() {
        return this.persistData;
    }
    
    public int compareValues(final CastDataProvider castDataProvider, final Value value, final Value value2) {
        return value.compareTo(value2, castDataProvider, this.compareMode);
    }
    
    public CompareMode getCompareMode() {
        return this.compareMode;
    }
    
    public void checkWritingAllowed() {
        this.database.checkWritingAllowed();
    }
    
    @Override
    public boolean isHidden() {
        return this.isHidden;
    }
    
    public void setHidden(final boolean isHidden) {
        this.isHidden = isHidden;
    }
    
    public boolean isRowLockable() {
        return false;
    }
    
    public void setTableExpression(final boolean tableExpression) {
        this.tableExpression = tableExpression;
    }
    
    public boolean isTableExpression() {
        return this.tableExpression;
    }
    
    public ArrayList<TriggerObject> getTriggers() {
        return this.triggers;
    }
    
    public int getMainIndexColumn() {
        return -1;
    }
}
