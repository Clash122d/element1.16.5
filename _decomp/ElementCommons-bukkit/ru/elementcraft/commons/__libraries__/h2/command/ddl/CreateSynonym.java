// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.TableSynonym;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CreateSynonym extends SchemaOwnerCommand
{
    private final CreateSynonymData data;
    private boolean ifNotExists;
    private boolean orReplace;
    private String comment;
    
    public CreateSynonym(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.data = new CreateSynonymData();
    }
    
    public void setName(final String synonymName) {
        this.data.synonymName = synonymName;
    }
    
    public void setSynonymFor(final String synonymFor) {
        this.data.synonymFor = synonymFor;
    }
    
    public void setSynonymForSchema(final Schema synonymForSchema) {
        this.data.synonymForSchema = synonymForSchema;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setOrReplace(final boolean orReplace) {
        this.orReplace = orReplace;
    }
    
    @Override
    long update(final Schema schema) {
        final Database database = this.session.getDatabase();
        this.data.session = this.session;
        database.lockMeta(this.session);
        if (schema.findTableOrView(this.session, this.data.synonymName) != null) {
            throw DbException.get(42101, this.data.synonymName);
        }
        if (this.data.synonymForSchema.findTableOrView(this.session, this.data.synonymFor) != null) {
            return this.createTableSynonym(database);
        }
        throw DbException.get(42102, this.data.synonymForSchema.getName() + "." + this.data.synonymFor);
    }
    
    private int createTableSynonym(final Database database) {
        final TableSynonym synonym = this.getSchema().getSynonym(this.data.synonymName);
        if (synonym == null || this.orReplace) {
            TableSynonym synonym2;
            if (synonym != null) {
                synonym2 = synonym;
                this.data.schema = synonym2.getSchema();
                synonym2.updateData(this.data);
                synonym2.setComment(this.comment);
                synonym2.setModified();
                database.updateMeta(this.session, synonym2);
            }
            else {
                this.data.id = this.getObjectId();
                synonym2 = this.getSchema().createSynonym(this.data);
                synonym2.setComment(this.comment);
                database.addSchemaObject(this.session, synonym2);
            }
            synonym2.updateSynonymFor();
            return 0;
        }
        if (this.ifNotExists) {
            return 0;
        }
        throw DbException.get(42101, this.data.synonymName);
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    @Override
    public int getType() {
        return 88;
    }
}
