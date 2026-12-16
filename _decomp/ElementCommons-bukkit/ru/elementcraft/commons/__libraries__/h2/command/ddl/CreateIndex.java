// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;

public class CreateIndex extends SchemaCommand
{
    private String tableName;
    private String indexName;
    private IndexColumn[] indexColumns;
    private int uniqueColumnCount;
    private boolean primaryKey;
    private boolean hash;
    private boolean spatial;
    private boolean ifTableExists;
    private boolean ifNotExists;
    private String comment;
    
    public CreateIndex(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfTableExists(final boolean ifTableExists) {
        this.ifTableExists = ifTableExists;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setTableName(final String tableName) {
        this.tableName = tableName;
    }
    
    public void setIndexName(final String indexName) {
        this.indexName = indexName;
    }
    
    public void setIndexColumns(final IndexColumn[] indexColumns) {
        this.indexColumns = indexColumns;
    }
    
    @Override
    public long update() {
        boolean persistent = this.session.getDatabase().isPersistent();
        final Table tableOrView = this.getSchema().findTableOrView(this.session, this.tableName);
        if (tableOrView == null) {
            if (this.ifTableExists) {
                return 0L;
            }
            throw DbException.get(42102, this.tableName);
        }
        else {
            if (this.indexName == null || this.getSchema().findIndex(this.session, this.indexName) == null) {
                this.session.getUser().checkTableRight(tableOrView, 32);
                tableOrView.lock(this.session, 2);
                if (!tableOrView.isPersistIndexes()) {
                    persistent = false;
                }
                final int objectId = this.getObjectId();
                if (this.indexName == null) {
                    if (this.primaryKey) {
                        this.indexName = tableOrView.getSchema().getUniqueIndexName(this.session, tableOrView, "PRIMARY_KEY_");
                    }
                    else {
                        this.indexName = tableOrView.getSchema().getUniqueIndexName(this.session, tableOrView, "INDEX_");
                    }
                }
                IndexType indexType;
                if (this.primaryKey) {
                    if (tableOrView.findPrimaryKey() != null) {
                        throw DbException.get(90017);
                    }
                    indexType = IndexType.createPrimaryKey(persistent, this.hash);
                }
                else if (this.uniqueColumnCount > 0) {
                    indexType = IndexType.createUnique(persistent, this.hash);
                }
                else {
                    indexType = IndexType.createNonUnique(persistent, this.hash, this.spatial);
                }
                IndexColumn.mapColumns(this.indexColumns, tableOrView);
                tableOrView.addIndex(this.session, this.indexName, objectId, this.indexColumns, this.uniqueColumnCount, indexType, this.create, this.comment);
                return 0L;
            }
            if (this.ifNotExists) {
                return 0L;
            }
            throw DbException.get(42111, this.indexName);
        }
    }
    
    public void setPrimaryKey(final boolean primaryKey) {
        this.primaryKey = primaryKey;
    }
    
    public void setUniqueColumnCount(final int uniqueColumnCount) {
        this.uniqueColumnCount = uniqueColumnCount;
    }
    
    public void setHash(final boolean hash) {
        this.hash = hash;
    }
    
    public void setSpatial(final boolean spatial) {
        this.spatial = spatial;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    @Override
    public int getType() {
        return 25;
    }
}
