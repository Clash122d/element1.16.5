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

public class AlterDomainDropConstraint extends AlterDomain
{
    private String constraintName;
    private final boolean ifConstraintExists;
    
    public AlterDomainDropConstraint(final SessionLocal sessionLocal, final Schema schema, final boolean ifConstraintExists) {
        super(sessionLocal, schema);
        this.ifConstraintExists = ifConstraintExists;
    }
    
    public void setConstraintName(final String constraintName) {
        this.constraintName = constraintName;
    }
    
    @Override
    long update(final Schema schema, final Domain domain) {
        final Constraint constraint = schema.findConstraint(this.session, this.constraintName);
        if (constraint == null || constraint.getConstraintType() != Constraint.Type.DOMAIN || ((ConstraintDomain)constraint).getDomain() != domain) {
            if (!this.ifConstraintExists) {
                throw DbException.get(90057, this.constraintName);
            }
        }
        else {
            this.session.getDatabase().removeSchemaObject(this.session, constraint);
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 93;
    }
}
