// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CreateSequence extends SchemaOwnerCommand
{
    private String sequenceName;
    private boolean ifNotExists;
    private SequenceOptions options;
    private boolean belongsToTable;
    
    public CreateSequence(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.transactional = true;
    }
    
    public void setSequenceName(final String sequenceName) {
        this.sequenceName = sequenceName;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setOptions(final SequenceOptions options) {
        this.options = options;
    }
    
    @Override
    long update(final Schema schema) {
        final Database database = this.session.getDatabase();
        if (schema.findSequence(this.sequenceName) == null) {
            database.addSchemaObject(this.session, new Sequence(this.session, schema, this.getObjectId(), this.sequenceName, this.options, this.belongsToTable));
            return 0L;
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(90035, this.sequenceName);
    }
    
    public void setBelongsToTable(final boolean belongsToTable) {
        this.belongsToTable = belongsToTable;
    }
    
    @Override
    public int getType() {
        return 29;
    }
}
