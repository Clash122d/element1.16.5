// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintDomain;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class AlterDomainAddConstraint extends AlterDomain
{
    private String constraintName;
    private Expression checkExpression;
    private String comment;
    private boolean checkExisting;
    private final boolean ifNotExists;
    
    public AlterDomainAddConstraint(final SessionLocal sessionLocal, final Schema schema, final boolean ifNotExists) {
        super(sessionLocal, schema);
        this.ifNotExists = ifNotExists;
    }
    
    private String generateConstraintName(final Domain domain) {
        if (this.constraintName == null) {
            this.constraintName = this.getSchema().getUniqueDomainConstraintName(this.session, domain);
        }
        return this.constraintName;
    }
    
    @Override
    long update(final Schema schema, final Domain domain) {
        try {
            return this.tryUpdate(schema, domain);
        }
        finally {
            this.getSchema().freeUniqueName(this.constraintName);
        }
    }
    
    private int tryUpdate(final Schema schema, final Domain domain) {
        if (this.constraintName == null || schema.findConstraint(this.session, this.constraintName) == null) {
            final Database database = this.session.getDatabase();
            database.lockMeta(this.session);
            final ConstraintDomain constraintDomain = new ConstraintDomain(schema, this.getObjectId(), this.generateConstraintName(domain), domain);
            constraintDomain.setExpression(this.session, this.checkExpression);
            if (this.checkExisting) {
                constraintDomain.checkExistingData(this.session);
            }
            constraintDomain.setComment(this.comment);
            database.addSchemaObject(this.session, constraintDomain);
            domain.addConstraint(constraintDomain);
            return 0;
        }
        if (this.ifNotExists) {
            return 0;
        }
        throw DbException.get(90045, this.constraintName);
    }
    
    public void setConstraintName(final String constraintName) {
        this.constraintName = constraintName;
    }
    
    public String getConstraintName() {
        return this.constraintName;
    }
    
    @Override
    public int getType() {
        return 92;
    }
    
    public void setCheckExpression(final Expression checkExpression) {
        this.checkExpression = checkExpression;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public void setCheckExisting(final boolean checkExisting) {
        this.checkExisting = checkExisting;
    }
}
