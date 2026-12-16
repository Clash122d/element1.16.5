// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.TableLink;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CreateLinkedTable extends SchemaCommand
{
    private String tableName;
    private String driver;
    private String url;
    private String user;
    private String password;
    private String originalSchema;
    private String originalTable;
    private boolean ifNotExists;
    private String comment;
    private boolean emitUpdates;
    private boolean force;
    private boolean temporary;
    private boolean globalTemporary;
    private boolean readOnly;
    private int fetchSize;
    private boolean autocommit;
    
    public CreateLinkedTable(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.autocommit = true;
    }
    
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }
    
    public void setDriver(final String driver) {
        this.driver = driver;
    }
    
    public void setOriginalTable(final String originalTable) {
        this.originalTable = originalTable;
    }
    
    public void setPassword(final String password) {
        this.password = password;
    }
    
    public void setUrl(final String url) {
        this.url = url;
    }
    
    public void setUser(final String user) {
        this.user = user;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setFetchSize(final int fetchSize) {
        this.fetchSize = fetchSize;
    }
    
    public void setAutoCommit(final boolean autocommit) {
        this.autocommit = autocommit;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        if (this.getSchema().resolveTableOrView(this.session, this.tableName) == null) {
            final TableLink tableLink = this.getSchema().createTableLink(this.getObjectId(), this.tableName, this.driver, this.url, this.user, this.password, this.originalSchema, this.originalTable, this.emitUpdates, this.force);
            tableLink.setTemporary(this.temporary);
            tableLink.setGlobalTemporary(this.globalTemporary);
            tableLink.setComment(this.comment);
            tableLink.setReadOnly(this.readOnly);
            if (this.fetchSize > 0) {
                tableLink.setFetchSize(this.fetchSize);
            }
            tableLink.setAutoCommit(this.autocommit);
            if (this.temporary && !this.globalTemporary) {
                this.session.addLocalTempTable(tableLink);
            }
            else {
                database.addSchemaObject(this.session, tableLink);
            }
            return 0L;
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(42101, this.tableName);
    }
    
    public void setEmitUpdates(final boolean emitUpdates) {
        this.emitUpdates = emitUpdates;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public void setForce(final boolean force) {
        this.force = force;
    }
    
    public void setTemporary(final boolean temporary) {
        this.temporary = temporary;
    }
    
    public void setGlobalTemporary(final boolean globalTemporary) {
        this.globalTemporary = globalTemporary;
    }
    
    public void setReadOnly(final boolean readOnly) {
        this.readOnly = readOnly;
    }
    
    public void setOriginalSchema(final String originalSchema) {
        this.originalSchema = originalSchema;
    }
    
    @Override
    public int getType() {
        return 26;
    }
}
