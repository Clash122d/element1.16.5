// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.TableSynonym;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropSynonym extends SchemaOwnerCommand
{
    private String synonymName;
    private boolean ifExists;
    
    public DropSynonym(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setSynonymName(final String synonymName) {
        this.synonymName = synonymName;
    }
    
    @Override
    long update(final Schema schema) {
        final TableSynonym synonym = schema.getSynonym(this.synonymName);
        if (synonym == null) {
            if (!this.ifExists) {
                throw DbException.get(42102, this.synonymName);
            }
        }
        else {
            this.session.getDatabase().removeSchemaObject(this.session, synonym);
        }
        return 0L;
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    @Override
    public int getType() {
        return 89;
    }
}
