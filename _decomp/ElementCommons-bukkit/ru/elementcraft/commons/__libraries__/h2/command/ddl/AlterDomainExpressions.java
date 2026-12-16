// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.ColumnTemplate;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class AlterDomainExpressions extends AlterDomain
{
    private final int type;
    private Expression expression;
    
    public AlterDomainExpressions(final SessionLocal sessionLocal, final Schema schema, final int type) {
        super(sessionLocal, schema);
        this.type = type;
    }
    
    public void setExpression(final Expression expression) {
        this.expression = expression;
    }
    
    @Override
    long update(final Schema schema, final Domain domain) {
        switch (this.type) {
            case 94: {
                domain.setDefaultExpression(this.session, this.expression);
                break;
            }
            case 95: {
                domain.setOnUpdateExpression(this.session, this.expression);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.type);
            }
        }
        if (this.expression != null) {
            AlterDomain.forAllDependencies(this.session, domain, this::copyColumn, this::copyDomain, true);
        }
        this.session.getDatabase().updateMeta(this.session, domain);
        return 0L;
    }
    
    private boolean copyColumn(final Domain domain, final Column column) {
        return this.copyExpressions(this.session, domain, column);
    }
    
    private boolean copyDomain(final Domain domain, final Domain domain2) {
        return this.copyExpressions(this.session, domain, domain2);
    }
    
    private boolean copyExpressions(final SessionLocal sessionLocal, final Domain domain, final ColumnTemplate columnTemplate) {
        switch (this.type) {
            case 94: {
                final Expression defaultExpression = domain.getDefaultExpression();
                if (defaultExpression != null && columnTemplate.getDefaultExpression() == null) {
                    columnTemplate.setDefaultExpression(sessionLocal, defaultExpression);
                    return true;
                }
                break;
            }
            case 95: {
                final Expression onUpdateExpression = domain.getOnUpdateExpression();
                if (onUpdateExpression != null && columnTemplate.getOnUpdateExpression() == null) {
                    columnTemplate.setOnUpdateExpression(sessionLocal, onUpdateExpression);
                    return true;
                }
                break;
            }
        }
        return false;
    }
    
    @Override
    public int getType() {
        return this.type;
    }
}
