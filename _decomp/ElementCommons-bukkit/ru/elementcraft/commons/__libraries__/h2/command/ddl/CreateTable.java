// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Insert;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

public class CreateTable extends CommandWithColumns
{
    private final CreateTableData data;
    private boolean ifNotExists;
    private boolean onCommitDrop;
    private boolean onCommitTruncate;
    private Query asQuery;
    private String comment;
    private boolean withNoData;
    
    public CreateTable(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.data = new CreateTableData();
        this.data.persistIndexes = true;
        this.data.persistData = true;
    }
    
    public void setQuery(final Query asQuery) {
        this.asQuery = asQuery;
    }
    
    public void setTemporary(final boolean temporary) {
        this.data.temporary = temporary;
    }
    
    public void setTableName(final String tableName) {
        this.data.tableName = tableName;
    }
    
    @Override
    public void addColumn(final Column e) {
        this.data.columns.add(e);
    }
    
    public ArrayList<Column> getColumns() {
        return this.data.columns;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    @Override
    public long update() {
        final Schema schema = this.getSchema();
        final boolean b = this.data.temporary && !this.data.globalTemporary;
        final Database database = this.session.getDatabase();
        if (this.data.tableEngine != null || database.getSettings().defaultTableEngine != null) {
            this.session.getUser().checkAdmin();
        }
        else if (!b) {
            this.session.getUser().checkSchemaOwner(schema);
        }
        if (!database.isPersistent()) {
            this.data.persistIndexes = false;
        }
        if (!b) {
            database.lockMeta(this.session);
        }
        if (schema.resolveTableOrView(this.session, this.data.tableName) == null) {
            if (this.asQuery != null) {
                this.asQuery.prepare();
                if (this.data.columns.isEmpty()) {
                    this.generateColumnsFromQuery();
                }
                else {
                    if (this.data.columns.size() != this.asQuery.getColumnCount()) {
                        throw DbException.get(21002);
                    }
                    final ArrayList<Column> columns = this.data.columns;
                    for (int i = 0; i < columns.size(); ++i) {
                        final Column column = columns.get(i);
                        if (column.getType().getValueType() == -1) {
                            columns.set(i, new Column(column.getName(), this.asQuery.getExpressions().get(i).getType()));
                        }
                    }
                }
            }
            this.changePrimaryKeysToNotNull(this.data.columns);
            this.data.id = this.getObjectId();
            this.data.session = this.session;
            final Table table = schema.createTable(this.data);
            final ArrayList<Sequence> generateSequences = this.generateSequences(this.data.columns, this.data.temporary);
            table.setComment(this.comment);
            if (b) {
                if (this.onCommitDrop) {
                    table.setOnCommitDrop(true);
                }
                if (this.onCommitTruncate) {
                    table.setOnCommitTruncate(true);
                }
                this.session.addLocalTempTable(table);
            }
            else {
                database.lockMeta(this.session);
                database.addSchemaObject(this.session, table);
            }
            try {
                final Iterator<Column> iterator = this.data.columns.iterator();
                while (iterator.hasNext()) {
                    iterator.next().prepareExpressions(this.session);
                }
                final Iterator<Sequence> iterator2 = generateSequences.iterator();
                while (iterator2.hasNext()) {
                    table.addSequence(iterator2.next());
                }
                this.createConstraints();
                final HashSet<DbObject> set = new HashSet<DbObject>();
                table.addDependencies(set);
                for (final DbObject dbObject : set) {
                    if (dbObject == table) {
                        continue;
                    }
                    if (dbObject.getType() != 0 || !(dbObject instanceof Table)) {
                        continue;
                    }
                    final Table obj = (Table)dbObject;
                    if (obj.getId() > table.getId()) {
                        throw DbException.get(50100, "Table depends on another table with a higher ID: " + obj + ", this is currently not supported, as it would prevent the database from being re-opened");
                    }
                }
                if (this.asQuery != null && !this.withNoData) {
                    boolean b2 = false;
                    if (!b) {
                        database.unlockMeta(this.session);
                        final Column[] columns2 = table.getColumns();
                        for (int length = columns2.length, j = 0; j < length; ++j) {
                            final Sequence sequence = columns2[j].getSequence();
                            if (sequence != null) {
                                b2 = true;
                                sequence.setTemporary(true);
                            }
                        }
                    }
                    try {
                        this.session.startStatementWithinTransaction(null);
                        final Insert insert = new Insert(this.session);
                        insert.setQuery(this.asQuery);
                        insert.setTable(table);
                        insert.setInsertFromSelect(true);
                        insert.prepare();
                        insert.update();
                    }
                    finally {
                        this.session.endStatement();
                    }
                    if (b2) {
                        database.lockMeta(this.session);
                        final Column[] columns3 = table.getColumns();
                        for (int length2 = columns3.length, k = 0; k < length2; ++k) {
                            final Sequence sequence2 = columns3[k].getSequence();
                            if (sequence2 != null) {
                                sequence2.setTemporary(false);
                                sequence2.flush(this.session);
                            }
                        }
                    }
                }
            }
            catch (final DbException ex) {
                try {
                    database.checkPowerOff();
                    database.removeSchemaObject(this.session, table);
                    if (!this.transactional) {
                        this.session.commit(true);
                    }
                }
                catch (final Throwable exception) {
                    ex.addSuppressed(exception);
                }
                throw ex;
            }
            return 0L;
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(42101, this.data.tableName);
    }
    
    private void generateColumnsFromQuery() {
        final int columnCount = this.asQuery.getColumnCount();
        final ArrayList<Expression> expressions = this.asQuery.getExpressions();
        for (int i = 0; i < columnCount; ++i) {
            final Expression expression = expressions.get(i);
            this.addColumn(new Column(expression.getColumnNameForView(this.session, i), expression.getType()));
        }
    }
    
    public void setPersistIndexes(final boolean persistIndexes) {
        this.data.persistIndexes = persistIndexes;
    }
    
    public void setGlobalTemporary(final boolean globalTemporary) {
        this.data.globalTemporary = globalTemporary;
    }
    
    public void setOnCommitDrop() {
        this.onCommitDrop = true;
    }
    
    public void setOnCommitTruncate() {
        this.onCommitTruncate = true;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public void setPersistData(final boolean persistData) {
        if (!(this.data.persistData = persistData)) {
            this.data.persistIndexes = false;
        }
    }
    
    public void setWithNoData(final boolean withNoData) {
        this.withNoData = withNoData;
    }
    
    public void setTableEngine(final String tableEngine) {
        this.data.tableEngine = tableEngine;
    }
    
    public void setTableEngineParams(final ArrayList<String> tableEngineParams) {
        this.data.tableEngineParams = tableEngineParams;
    }
    
    public void setHidden(final boolean isHidden) {
        this.data.isHidden = isHidden;
    }
    
    @Override
    public int getType() {
        return 30;
    }
}
