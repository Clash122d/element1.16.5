// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class DropIndex extends SchemaCommand
{
    private String indexName;
    private boolean ifExists;
    
    public DropIndex(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfExists(final boolean ifExists) {
        this.ifExists = ifExists;
    }
    
    public void setIndexName(final String indexName) {
        this.indexName = indexName;
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        final Index index = this.getSchema().findIndex(this.session, this.indexName);
        if (index == null) {
            if (!this.ifExists) {
                throw DbException.get(42112, this.indexName);
            }
        }
        else {
            final Table table = index.getTable();
            this.session.getUser().checkTableRight(index.getTable(), 32);
            SchemaObject schemaObject = null;
            final ArrayList<Constraint> constraints = table.getConstraints();
            for (int index2 = 0; constraints != null && index2 < constraints.size(); ++index2) {
                final Constraint constraint = constraints.get(index2);
                if (constraint.usesIndex(index)) {
                    if (Constraint.Type.PRIMARY_KEY != constraint.getConstraintType()) {
                        throw DbException.get(90085, this.indexName, constraint.getName());
                    }
                    final Iterator iterator = constraints.iterator();
                    while (iterator.hasNext()) {
                        if (((Constraint)iterator.next()).getReferencedConstraint() == constraint) {
                            throw DbException.get(90085, this.indexName, constraint.getName());
                        }
                    }
                    schemaObject = constraint;
                }
            }
            index.getTable().setModified();
            if (schemaObject != null) {
                database.removeSchemaObject(this.session, schemaObject);
            }
            else {
                database.removeSchemaObject(this.session, index);
            }
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 40;
    }
}
