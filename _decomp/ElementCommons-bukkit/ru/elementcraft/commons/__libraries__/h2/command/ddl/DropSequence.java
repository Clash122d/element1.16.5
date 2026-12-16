// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropSequence extends SchemaOwnerCommand
{
    private String sequenceName;
    private boolean ifExists;
    
    public DropSequence(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setSequenceName(final String sequenceName) {
        this.sequenceName = sequenceName;
    }
    
    @Override
    long update(final Schema schema) {
        final Sequence sequence = schema.findSequence(this.sequenceName);
        if (sequence == null) {
            if (!this.ifExists) {
                throw DbException.get(90036, this.sequenceName);
            }
        }
        else {
            if (sequence.getBelongsToTable()) {
                throw DbException.get(90082, this.sequenceName);
            }
            this.session.getDatabase().removeSchemaObject(this.session, sequence);
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 43;
    }
}
