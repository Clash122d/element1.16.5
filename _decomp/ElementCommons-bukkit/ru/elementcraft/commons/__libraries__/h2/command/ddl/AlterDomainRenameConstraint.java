// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintDomain;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class AlterDomainRenameConstraint extends AlterDomain
{
    private String constraintName;
    private String newConstraintName;
    
    public AlterDomainRenameConstraint(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setConstraintName(final String constraintName) {
        this.constraintName = constraintName;
    }
    
    public void setNewConstraintName(final String newConstraintName) {
        this.newConstraintName = newConstraintName;
    }
    
    @Override
    long update(final Schema schema, final Domain domain) {
        final Constraint constraint = this.getSchema().findConstraint(this.session, this.constraintName);
        if (constraint == null || constraint.getConstraintType() != Constraint.Type.DOMAIN || ((ConstraintDomain)constraint).getDomain() != domain) {
            throw DbException.get(90057, this.constraintName);
        }
        if (this.getSchema().findConstraint(this.session, this.newConstraintName) != null || this.newConstraintName.equals(this.constraintName)) {
            throw DbException.get(90045, this.newConstraintName);
        }
        this.session.getDatabase().renameSchemaObject(this.session, constraint, this.newConstraintName);
        return 0L;
    }
    
    @Override
    public int getType() {
        return 101;
    }
}
