// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;

public class DropSchema extends DefineCommand
{
    private String schemaName;
    private boolean ifExists;
    private ConstraintActionType dropAction;
    
    public DropSchema(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.dropAction = (sessionLocal.getDatabase().getSettings().dropRestrict ? ConstraintActionType.RESTRICT : ConstraintActionType.CASCADE);
    }
    
    public void setSchemaName(final String schemaName) {
        this.schemaName = schemaName;
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        final Schema schema = database.findSchema(this.schemaName);
        if (schema == null) {
            if (!this.ifExists) {
                throw DbException.get(90079, this.schemaName);
            }
        }
        else {
            this.session.getUser().checkSchemaOwner(schema);
            if (!schema.canDrop()) {
                throw DbException.get(90090, this.schemaName);
            }
            if (this.dropAction == ConstraintActionType.RESTRICT && !schema.isEmpty()) {
                final ArrayList<SchemaObject> all = schema.getAll(null);
                final int size = all.size();
                if (size > 0) {
                    final StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < size; ++i) {
                        if (i > 0) {
                            sb.append(", ");
                        }
                        sb.append(((SchemaObject)all.get(i)).getName());
                    }
                    throw DbException.get(90107, this.schemaName, sb.toString());
                }
            }
            database.removeDatabaseObject(this.session, schema);
        }
        return 0L;
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setDropAction(final ConstraintActionType dropAction) {
        this.dropAction = dropAction;
    }
    
    @Override
    public int getType() {
        return 42;
    }
}
