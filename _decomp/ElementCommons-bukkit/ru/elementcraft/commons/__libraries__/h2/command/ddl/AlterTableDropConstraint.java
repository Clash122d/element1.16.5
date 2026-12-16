// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;

public class AlterTableDropConstraint extends AlterTable
{
    private String constraintName;
    private final boolean ifExists;
    private ConstraintActionType dropAction;
    
    public AlterTableDropConstraint(final SessionLocal sessionLocal, final Schema schema, final boolean ifExists) {
        super(sessionLocal, schema);
        this.ifExists = ifExists;
        this.dropAction = (sessionLocal.getDatabase().getSettings().dropRestrict ? ConstraintActionType.RESTRICT : ConstraintActionType.CASCADE);
    }
    
    public void setConstraintName(final String constraintName) {
        this.constraintName = constraintName;
    }
    
    public void setDropAction(final ConstraintActionType dropAction) {
        this.dropAction = dropAction;
    }
    
    public long update(final Table table) {
        final Constraint constraint = this.getSchema().findConstraint(this.session, this.constraintName);
        final Constraint.Type constraintType;
        if (constraint == null || (constraintType = constraint.getConstraintType()) == Constraint.Type.DOMAIN || constraint.getTable() != table) {
            if (!this.ifExists) {
                throw DbException.get(90057, this.constraintName);
            }
        }
        else {
            final Table refTable = constraint.getRefTable();
            if (refTable != table) {
                this.session.getUser().checkTableRight(refTable, 32);
            }
            if (constraintType == Constraint.Type.PRIMARY_KEY || constraintType == Constraint.Type.UNIQUE) {
                for (final Constraint constraint2 : constraint.getTable().getConstraints()) {
                    if (constraint2.getReferencedConstraint() == constraint) {
                        if (this.dropAction == ConstraintActionType.RESTRICT) {
                            throw DbException.get(90152, constraint.getTraceSQL(), constraint2.getTraceSQL());
                        }
                        final Table table2 = constraint2.getTable();
                        if (table2 == table || table2 == refTable) {
                            continue;
                        }
                        this.session.getUser().checkTableRight(table2, 32);
                    }
                }
            }
            this.session.getDatabase().removeSchemaObject(this.session, constraint);
        }
        return 0L;
    }
    
    @Override
    public int getType() {
        return 14;
    }
}
