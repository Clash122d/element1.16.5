// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public abstract class SchemaCommand extends DefineCommand
{
    private final Schema schema;
    
    public SchemaCommand(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal);
        this.schema = schema;
    }
    
    protected final Schema getSchema() {
        return this.schema;
    }
}
