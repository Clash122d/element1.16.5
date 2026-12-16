// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.command.CommandContainer;
import ru.elementcraft.commons.__libraries__.h2.table.TableBase;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintUnique;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintReferential;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import java.util.HashSet;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.Column;

public class AlterTableAlterColumn extends CommandWithColumns
{
    private String tableName;
    private Column oldColumn;
    private Column newColumn;
    private int type;
    private Expression defaultExpression;
    private Expression newSelectivity;
    private Expression usingExpression;
    private boolean addFirst;
    private String addBefore;
    private String addAfter;
    private boolean ifTableExists;
    private boolean ifNotExists;
    private ArrayList<Column> columnsToAdd;
    private ArrayList<Column> columnsToRemove;
    private boolean booleanFlag;
    
    public AlterTableAlterColumn(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfTableExists(final boolean ifTableExists) {
        this.ifTableExists = ifTableExists;
    }
    
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }
    
    public void setOldColumn(final Column oldColumn) {
        this.oldColumn = oldColumn;
    }
    
    public void setAddFirst() {
        this.addFirst = true;
    }
    
    public void setAddBefore(final String addBefore) {
        this.addBefore = addBefore;
    }
    
    public void setAddAfter(final String addAfter) {
        this.addAfter = addAfter;
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        final Table resolveTableOrView = this.getSchema().resolveTableOrView(this.session, this.tableName);
        if (resolveTableOrView != null) {
            this.session.getUser().checkTableRight(resolveTableOrView, 32);
            resolveTableOrView.checkSupportAlter();
            resolveTableOrView.lock(this.session, 2);
            if (this.newColumn != null) {
                checkDefaultReferencesTable(resolveTableOrView, this.newColumn.getDefaultExpression());
                this.checkClustering(this.newColumn);
            }
            if (this.columnsToAdd != null) {
                for (final Column column : this.columnsToAdd) {
                    checkDefaultReferencesTable(resolveTableOrView, column.getDefaultExpression());
                    this.checkClustering(column);
                }
            }
            switch (this.type) {
                case 8: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    if (!this.oldColumn.isNullable()) {
                        break;
                    }
                    this.checkNoNullValues(resolveTableOrView);
                    this.oldColumn.setNullable(false);
                    database.updateMeta(this.session, resolveTableOrView);
                    break;
                }
                case 9: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    if (this.oldColumn.isNullable()) {
                        break;
                    }
                    this.checkNullable(resolveTableOrView);
                    this.oldColumn.setNullable(true);
                    database.updateMeta(this.session, resolveTableOrView);
                    break;
                }
                case 10:
                case 98: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    if (this.oldColumn.isIdentity()) {
                        break;
                    }
                    if (this.defaultExpression != null) {
                        if (this.oldColumn.isGenerated()) {
                            break;
                        }
                        checkDefaultReferencesTable(resolveTableOrView, this.defaultExpression);
                        this.oldColumn.setDefaultExpression(this.session, this.defaultExpression);
                    }
                    else {
                        if (this.type == 98 != this.oldColumn.isGenerated()) {
                            break;
                        }
                        this.oldColumn.setDefaultExpression(this.session, null);
                    }
                    database.updateMeta(this.session, resolveTableOrView);
                    break;
                }
                case 99: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    final Sequence sequence = this.oldColumn.getSequence();
                    if (sequence == null) {
                        break;
                    }
                    this.oldColumn.setSequence(null, false);
                    this.removeSequence(resolveTableOrView, sequence);
                    database.updateMeta(this.session, resolveTableOrView);
                    break;
                }
                case 90: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    if (this.defaultExpression != null) {
                        if (this.oldColumn.isIdentity()) {
                            break;
                        }
                        if (this.oldColumn.isGenerated()) {
                            break;
                        }
                        checkDefaultReferencesTable(resolveTableOrView, this.defaultExpression);
                        this.oldColumn.setOnUpdateExpression(this.session, this.defaultExpression);
                    }
                    else {
                        this.oldColumn.setOnUpdateExpression(this.session, null);
                    }
                    database.updateMeta(this.session, resolveTableOrView);
                    break;
                }
                case 11: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    if (this.oldColumn.isWideningConversion(this.newColumn) && this.usingExpression == null) {
                        this.convertIdentityColumn(resolveTableOrView, this.newColumn);
                        this.oldColumn.copy(this.newColumn);
                        database.updateMeta(this.session, resolveTableOrView);
                    }
                    else {
                        this.oldColumn.setSequence(null, false);
                        this.oldColumn.setDefaultExpression(this.session, null);
                        if (this.oldColumn.isNullable() && !this.newColumn.isNullable()) {
                            this.checkNoNullValues(resolveTableOrView);
                        }
                        else if (!this.oldColumn.isNullable() && this.newColumn.isNullable()) {
                            this.checkNullable(resolveTableOrView);
                        }
                        if (this.oldColumn.getVisible() ^ this.newColumn.getVisible()) {
                            this.oldColumn.setVisible(this.newColumn.getVisible());
                        }
                        this.convertIdentityColumn(resolveTableOrView, this.newColumn);
                        this.copyData(resolveTableOrView, null, true);
                    }
                    resolveTableOrView.setModified();
                    break;
                }
                case 7: {
                    if (this.ifNotExists && this.columnsToAdd != null && this.columnsToAdd.size() == 1 && resolveTableOrView.doesColumnExist(this.columnsToAdd.get(0).getName())) {
                        break;
                    }
                    final ArrayList<Sequence> generateSequences = this.generateSequences(this.columnsToAdd, false);
                    if (this.columnsToAdd != null) {
                        this.changePrimaryKeysToNotNull(this.columnsToAdd);
                    }
                    this.copyData(resolveTableOrView, generateSequences, true);
                    break;
                }
                case 12: {
                    if (resolveTableOrView.getColumns().length - this.columnsToRemove.size() < 1) {
                        throw DbException.get(90084, this.columnsToRemove.get(0).getTraceSQL());
                    }
                    resolveTableOrView.dropMultipleColumnsConstraintsAndIndexes(this.session, this.columnsToRemove);
                    this.copyData(resolveTableOrView, null, false);
                    break;
                }
                case 13: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    this.oldColumn.setSelectivity(this.newSelectivity.optimize(this.session).getValue(this.session).getInt());
                    database.updateMeta(this.session, resolveTableOrView);
                    break;
                }
                case 87: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    if (this.oldColumn.getVisible() != this.booleanFlag) {
                        this.oldColumn.setVisible(this.booleanFlag);
                        resolveTableOrView.setModified();
                        database.updateMeta(this.session, resolveTableOrView);
                        break;
                    }
                    break;
                }
                case 100: {
                    if (this.oldColumn == null) {
                        break;
                    }
                    if (this.oldColumn.isDefaultOnNull() != this.booleanFlag) {
                        this.oldColumn.setDefaultOnNull(this.booleanFlag);
                        resolveTableOrView.setModified();
                        database.updateMeta(this.session, resolveTableOrView);
                        break;
                    }
                    break;
                }
                default: {
                    throw DbException.getInternalError("type=" + this.type);
                }
            }
            return 0L;
        }
        if (this.ifTableExists) {
            return 0L;
        }
        throw DbException.get(42102, this.tableName);
    }
    
    private static void checkDefaultReferencesTable(final Table o, final Expression expression) {
        if (expression == null) {
            return;
        }
        final HashSet set = new HashSet();
        expression.isEverything(ExpressionVisitor.getDependenciesVisitor(set));
        if (set.contains(o)) {
            throw DbException.get(90083, expression.getTraceSQL());
        }
    }
    
    private void checkClustering(final Column column) {
        if (!"''".equals(this.session.getDatabase().getCluster()) && column.hasIdentityOptions()) {
            throw DbException.getUnsupportedException("CLUSTERING && identity columns");
        }
    }
    
    private void convertIdentityColumn(final Table table, final Column column) {
        if (column.hasIdentityOptions()) {
            if (column.isPrimaryKey()) {
                this.addConstraintCommand(Parser.newPrimaryKeyConstraintCommand(this.session, table.getSchema(), table.getName(), column));
            }
            column.initializeSequence(this.session, this.getSchema(), this.getObjectId(), table.isTemporary());
        }
    }
    
    private void removeSequence(final Table table, final Sequence sequence) {
        if (sequence != null) {
            table.removeSequence(sequence);
            sequence.setBelongsToTable(false);
            this.session.getDatabase().removeSchemaObject(this.session, sequence);
        }
    }
    
    private void copyData(final Table table, final ArrayList<Sequence> list, final boolean b) {
        if (table.isTemporary()) {
            throw DbException.getUnsupportedException("TEMP TABLE");
        }
        final Database database = this.session.getDatabase();
        final String tempTableName = database.getTempTableName(table.getName(), this.session);
        final Column[] columns = table.getColumns();
        final Table cloneTableStructure = this.cloneTableStructure(table, columns, database, tempTableName, new ArrayList<Column>(columns.length));
        if (list != null) {
            final Iterator<Sequence> iterator = list.iterator();
            while (iterator.hasNext()) {
                table.addSequence(iterator.next());
            }
        }
        try {
            this.checkViews(table, cloneTableStructure);
        }
        catch (final DbException ex) {
            final StringBuilder sb = new StringBuilder("DROP TABLE ");
            cloneTableStructure.getSQL(sb, 0);
            this.execute(sb.toString());
            throw ex;
        }
        final String name = table.getName();
        final ArrayList list2 = new ArrayList(table.getDependentViews());
        final Iterator iterator2 = list2.iterator();
        while (iterator2.hasNext()) {
            table.removeDependentView((TableView)iterator2.next());
        }
        final StringBuilder sb2 = new StringBuilder("DROP TABLE ");
        table.getSQL(sb2, 0).append(" IGNORE");
        this.execute(sb2.toString());
        database.renameSchemaObject(this.session, cloneTableStructure, name);
        for (final DbObject dbObject : cloneTableStructure.getChildren()) {
            if (dbObject instanceof Sequence) {
                continue;
            }
            final String name2 = dbObject.getName();
            if (name2 == null) {
                continue;
            }
            if (dbObject.getCreateSQL() == null) {
                continue;
            }
            if (!name2.startsWith(tempTableName + "_")) {
                continue;
            }
            String s = name2.substring(tempTableName.length() + 1);
            final SchemaObject schemaObject = (SchemaObject)dbObject;
            if (schemaObject instanceof Constraint) {
                if (schemaObject.getSchema().findConstraint(this.session, s) != null) {
                    s = schemaObject.getSchema().getUniqueConstraintName(this.session, cloneTableStructure);
                }
            }
            else if (schemaObject instanceof Index && schemaObject.getSchema().findIndex(this.session, s) != null) {
                s = schemaObject.getSchema().getUniqueIndexName(this.session, cloneTableStructure, s);
            }
            database.renameSchemaObject(this.session, schemaObject, s);
        }
        if (b) {
            this.createConstraints();
        }
        final Iterator iterator4 = list2.iterator();
        while (iterator4.hasNext()) {
            this.execute(((TableView)iterator4.next()).getCreateSQL(true, true));
        }
    }
    
    private Table cloneTableStructure(final Table table, final Column[] array, final Database database, final String s, final ArrayList<Column> columns) {
        for (int length = array.length, i = 0; i < length; ++i) {
            columns.add(array[i].getClone());
        }
        switch (this.type) {
            case 12: {
                for (final Column column : this.columnsToRemove) {
                    Object o = null;
                    for (final Column column2 : columns) {
                        if (column2.getName().equals(column.getName())) {
                            o = column2;
                            break;
                        }
                    }
                    if (o == null) {
                        throw DbException.getInternalError(column.getCreateSQL());
                    }
                    columns.remove(o);
                }
                break;
            }
            case 7: {
                int n;
                if (this.addFirst) {
                    n = 0;
                }
                else if (this.addBefore != null) {
                    n = table.getColumn(this.addBefore).getColumnId();
                }
                else if (this.addAfter != null) {
                    n = table.getColumn(this.addAfter).getColumnId() + 1;
                }
                else {
                    n = array.length;
                }
                if (this.columnsToAdd != null) {
                    final Iterator<Column> iterator3 = this.columnsToAdd.iterator();
                    while (iterator3.hasNext()) {
                        columns.add(n++, iterator3.next());
                    }
                    break;
                }
                break;
            }
            case 11: {
                columns.set(this.oldColumn.getColumnId(), this.newColumn);
                break;
            }
        }
        final int allocateObjectId = database.allocateObjectId();
        final CreateTableData createTableData = new CreateTableData();
        createTableData.tableName = s;
        createTableData.id = allocateObjectId;
        createTableData.columns = columns;
        createTableData.temporary = table.isTemporary();
        createTableData.persistData = table.isPersistData();
        createTableData.persistIndexes = table.isPersistIndexes();
        createTableData.isHidden = table.isHidden();
        createTableData.session = this.session;
        final Table table2 = this.getSchema().createTable(createTableData);
        table2.setComment(table.getComment());
        final String createSQLForMeta = table2.getCreateSQLForMeta();
        final StringBuilder s2 = new StringBuilder();
        final StringBuilder s3 = new StringBuilder();
        for (final Column o2 : columns) {
            if (o2.isGenerated()) {
                continue;
            }
            switch (this.type) {
                case 7: {
                    if (this.columnsToAdd == null || !this.columnsToAdd.contains(o2)) {
                        break;
                    }
                    if (this.usingExpression != null) {
                        this.usingExpression.getUnenclosedSQL(addColumn(o2, s2, s3), 0);
                        continue;
                    }
                    continue;
                }
                case 11: {
                    if (o2.equals(this.newColumn) && this.usingExpression != null) {
                        this.usingExpression.getUnenclosedSQL(addColumn(o2, s2, s3), 0);
                        continue;
                    }
                    break;
                }
            }
            o2.getSQL(addColumn(o2, s2, s3), 0);
        }
        final String name = table2.getName();
        final Schema schema = table2.getSchema();
        table2.removeChildrenAndResources(this.session);
        this.execute(createSQLForMeta);
        final Table tableOrView = schema.getTableOrView(this.session, name);
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final ArrayList<Object> smallArrayList2 = Utils.newSmallArrayList();
        int n2 = 0;
        for (final DbObject dbObject : table.getChildren()) {
            if (dbObject instanceof Sequence) {
                continue;
            }
            if (dbObject instanceof Index && ((Index)dbObject).getIndexType().getBelongsToConstraint()) {
                continue;
            }
            if (dbObject.getCreateSQL() == null) {
                continue;
            }
            if (dbObject instanceof TableView) {
                continue;
            }
            if (dbObject.getType() == 0) {
                throw DbException.getInternalError();
            }
            final String quoteIdentifier = Parser.quoteIdentifier(s + "_" + dbObject.getName(), 0);
            String s4 = null;
            if (dbObject instanceof ConstraintReferential) {
                final ConstraintReferential constraintReferential = (ConstraintReferential)dbObject;
                if (constraintReferential.getTable() != table) {
                    s4 = constraintReferential.getCreateSQLForCopy(constraintReferential.getTable(), tableOrView, quoteIdentifier, false);
                }
            }
            if (s4 == null) {
                s4 = dbObject.getCreateSQLForCopy(tableOrView, quoteIdentifier);
            }
            if (s4 == null) {
                continue;
            }
            if (dbObject instanceof TriggerObject) {
                smallArrayList2.add(s4);
            }
            else {
                if (n2 == 0) {
                    Index index = null;
                    if (dbObject instanceof ConstraintUnique) {
                        final ConstraintUnique constraintUnique = (ConstraintUnique)dbObject;
                        if (constraintUnique.getConstraintType() == Constraint.Type.PRIMARY_KEY) {
                            index = constraintUnique.getIndex();
                        }
                    }
                    else if (dbObject instanceof Index) {
                        index = (Index)dbObject;
                    }
                    if (index != null && TableBase.getMainIndexColumn(index.getIndexType(), index.getIndexColumns()) != -1) {
                        this.execute(s4);
                        n2 = 1;
                        continue;
                    }
                }
                smallArrayList.add(s4);
            }
        }
        final StringBuilder append = tableOrView.getSQL(new StringBuilder(128).append("INSERT INTO "), 0).append('(').append((CharSequence)s2).append(") OVERRIDING SYSTEM VALUE SELECT ");
        if (s3.length() == 0) {
            append.append('*');
        }
        else {
            append.append((CharSequence)s3);
        }
        table.getSQL(append.append(" FROM "), 0);
        try {
            this.execute(append.toString());
        }
        catch (final Throwable t) {
            final StringBuilder sb = new StringBuilder("DROP TABLE ");
            tableOrView.getSQL(sb, 0);
            this.execute(sb.toString());
            throw t;
        }
        final Iterator<String> iterator6 = smallArrayList.iterator();
        while (iterator6.hasNext()) {
            this.execute(iterator6.next());
        }
        table.setModified();
        for (final Column column3 : columns) {
            final Sequence sequence = column3.getSequence();
            if (sequence != null) {
                table.removeSequence(sequence);
                column3.setSequence(null, false);
            }
        }
        final Iterator<String> iterator8 = smallArrayList2.iterator();
        while (iterator8.hasNext()) {
            this.execute(iterator8.next());
        }
        return tableOrView;
    }
    
    private static StringBuilder addColumn(final Column column, final StringBuilder sb, final StringBuilder sb2) {
        if (sb.length() > 0) {
            sb.append(", ");
        }
        column.getSQL(sb, 0);
        if (sb2.length() > 0) {
            sb2.append(", ");
        }
        return sb2;
    }
    
    private void checkViews(final SchemaObject schemaObject, final SchemaObject schemaObject2) {
        final String name = schemaObject.getName();
        final String name2 = schemaObject2.getName();
        final Database database = schemaObject.getDatabase();
        database.renameSchemaObject(this.session, schemaObject, database.getTempTableName(name, this.session));
        try {
            database.renameSchemaObject(this.session, schemaObject2, name);
            this.checkViewsAreValid(schemaObject);
        }
        finally {
            try {
                database.renameSchemaObject(this.session, schemaObject2, name2);
            }
            finally {
                database.renameSchemaObject(this.session, schemaObject, name);
            }
        }
    }
    
    private void checkViewsAreValid(final DbObject dbObject) {
        for (final DbObject dbObject2 : dbObject.getChildren()) {
            if (dbObject2 instanceof TableView) {
                final String querySQL = ((TableView)dbObject2).getQuerySQL();
                try {
                    this.session.prepare(querySQL);
                }
                catch (final DbException ex) {
                    throw DbException.get(90083, ex, dbObject2.getTraceSQL());
                }
                this.checkViewsAreValid(dbObject2);
            }
        }
    }
    
    private void execute(final String s) {
        new CommandContainer(this.session, s, this.session.prepare(s)).executeUpdate(null);
    }
    
    private void checkNullable(final Table table) {
        if (this.oldColumn.isIdentity()) {
            throw DbException.get(90023, this.oldColumn.getName());
        }
        for (final Index index : table.getIndexes()) {
            if (index.getColumnIndex(this.oldColumn) < 0) {
                continue;
            }
            if (index.getIndexType().isPrimaryKey()) {
                throw DbException.get(90023, this.oldColumn.getName());
            }
        }
    }
    
    private void checkNoNullValues(final Table table) {
        final StringBuilder sb = new StringBuilder("SELECT COUNT(*) FROM ");
        table.getSQL(sb, 0).append(" WHERE ");
        this.oldColumn.getSQL(sb, 0).append(" IS NULL");
        final ResultInterface query = this.session.prepare(sb.toString()).query(0L);
        query.next();
        if (query.currentRow()[0].getInt() > 0) {
            throw DbException.get(90081, this.oldColumn.getTraceSQL());
        }
    }
    
    public void setType(final int type) {
        this.type = type;
    }
    
    public void setSelectivity(final Expression newSelectivity) {
        this.newSelectivity = newSelectivity;
    }
    
    public void setDefaultExpression(final Expression defaultExpression) {
        this.defaultExpression = defaultExpression;
    }
    
    public void setUsingExpression(final Expression usingExpression) {
        this.usingExpression = usingExpression;
    }
    
    public void setNewColumn(final Column newColumn) {
        this.newColumn = newColumn;
    }
    
    @Override
    public int getType() {
        return this.type;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    @Override
    public void addColumn(final Column e) {
        if (this.columnsToAdd == null) {
            this.columnsToAdd = new ArrayList<Column>();
        }
        this.columnsToAdd.add(e);
    }
    
    public void setColumnsToRemove(final ArrayList<Column> columnsToRemove) {
        this.columnsToRemove = columnsToRemove;
    }
    
    public void setBooleanFlag(final boolean booleanFlag) {
        this.booleanFlag = booleanFlag;
    }
}
