// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnTemplate;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintDomain;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;

public class DropDomain extends AlterDomain
{
    private ConstraintActionType dropAction;
    
    public DropDomain(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
        this.dropAction = (sessionLocal.getDatabase().getSettings().dropRestrict ? ConstraintActionType.RESTRICT : ConstraintActionType.CASCADE);
    }
    
    public void setDropAction(final ConstraintActionType dropAction) {
        this.dropAction = dropAction;
    }
    
    @Override
    long update(final Schema schema, final Domain domain) {
        AlterDomain.forAllDependencies(this.session, domain, this::copyColumn, this::copyDomain, true);
        this.session.getDatabase().removeSchemaObject(this.session, domain);
        return 0L;
    }
    
    private boolean copyColumn(final Domain domain, final Column column) {
        final Table table = column.getTable();
        if (this.dropAction == ConstraintActionType.RESTRICT) {
            throw DbException.get(90107, this.domainName, table.getCreateSQL());
        }
        final String name = column.getName();
        final ArrayList<ConstraintDomain> constraints = domain.getConstraints();
        if (constraints != null && !constraints.isEmpty()) {
            final Iterator iterator = constraints.iterator();
            while (iterator.hasNext()) {
                final Expression checkConstraint = ((ConstraintDomain)iterator.next()).getCheckConstraint(this.session, name);
                final AlterTableAddConstraint alterTableAddConstraint = new AlterTableAddConstraint(this.session, table.getSchema(), 3, false);
                alterTableAddConstraint.setTableName(table.getName());
                alterTableAddConstraint.setCheckExpression(checkConstraint);
                alterTableAddConstraint.update();
            }
        }
        copyExpressions(this.session, domain, column);
        return true;
    }
    
    private boolean copyDomain(final Domain domain, final Domain domain2) {
        if (this.dropAction == ConstraintActionType.RESTRICT) {
            throw DbException.get(90107, this.domainName, domain2.getTraceSQL());
        }
        final ArrayList<ConstraintDomain> constraints = domain.getConstraints();
        if (constraints != null && !constraints.isEmpty()) {
            final Iterator iterator = constraints.iterator();
            while (iterator.hasNext()) {
                final Expression checkConstraint = ((ConstraintDomain)iterator.next()).getCheckConstraint(this.session, null);
                final AlterDomainAddConstraint alterDomainAddConstraint = new AlterDomainAddConstraint(this.session, domain2.getSchema(), false);
                alterDomainAddConstraint.setDomainName(domain2.getName());
                alterDomainAddConstraint.setCheckExpression(checkConstraint);
                alterDomainAddConstraint.update();
            }
        }
        copyExpressions(this.session, domain, domain2);
        return true;
    }
    
    private static boolean copyExpressions(final SessionLocal sessionLocal, final Domain domain, final ColumnTemplate columnTemplate) {
        columnTemplate.setDomain(domain.getDomain());
        final Expression defaultExpression = domain.getDefaultExpression();
        boolean b = false;
        if (defaultExpression != null && columnTemplate.getDefaultExpression() == null) {
            columnTemplate.setDefaultExpression(sessionLocal, defaultExpression);
            b = true;
        }
        final Expression onUpdateExpression = domain.getOnUpdateExpression();
        if (onUpdateExpression != null && columnTemplate.getOnUpdateExpression() == null) {
            columnTemplate.setOnUpdateExpression(sessionLocal, onUpdateExpression);
            b = true;
        }
        return b;
    }
    
    @Override
    public int getType() {
        return 47;
    }
}
