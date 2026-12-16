// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class AlterTableRenameConstraint extends AlterTable
{
    private String constraintName;
    private String newConstraintName;
    
    public AlterTableRenameConstraint(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setConstraintName(final String constraintName) {
        this.constraintName = constraintName;
    }
    
    public void setNewConstraintName(final String newConstraintName) {
        this.newConstraintName = newConstraintName;
    }
    
    public long update(final Table table) {
        final Constraint constraint = this.getSchema().findConstraint(this.session, this.constraintName);
        final Database database = this.session.getDatabase();
        if (constraint == null || constraint.getConstraintType() == Constraint.Type.DOMAIN || constraint.getTable() != table) {
            throw DbException.get(90057, this.constraintName);
        }
        if (this.getSchema().findConstraint(this.session, this.newConstraintName) != null || this.newConstraintName.equals(this.constraintName)) {
            throw DbException.get(90045, this.newConstraintName);
        }
        final User user = this.session.getUser();
        final Table refTable = constraint.getRefTable();
        if (refTable != table) {
            user.checkTableRight(refTable, 32);
        }
        database.renameSchemaObject(this.session, constraint, this.newConstraintName);
        return 0L;
    }
    
    @Override
    public int getType() {
        return 85;
    }
}
