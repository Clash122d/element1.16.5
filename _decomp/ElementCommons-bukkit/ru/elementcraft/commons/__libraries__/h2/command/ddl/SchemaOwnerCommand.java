// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

abstract class SchemaOwnerCommand extends SchemaCommand
{
    SchemaOwnerCommand(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    @Override
    public final long update() {
        final Schema schema = this.getSchema();
        this.session.getUser().checkSchemaOwner(schema);
        return this.update(schema);
    }
    
    abstract long update(final Schema p0);
}
