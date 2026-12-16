// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintDomain;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnTemplate;

public final class Domain extends SchemaObject implements ColumnTemplate
{
    private TypeInfo type;
    private Domain domain;
    private Expression defaultExpression;
    private Expression onUpdateExpression;
    private ArrayList<ConstraintDomain> constraints;
    
    public Domain(final Schema schema, final int n, final String s) {
        super(schema, n, s, 8);
    }
    
    @Override
    public String getDropSQL() {
        return this.getSQL(new StringBuilder("DROP DOMAIN IF EXISTS "), 0).toString();
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder append = this.getSQL(new StringBuilder("CREATE DOMAIN "), 0).append(" AS ");
        if (this.domain != null) {
            this.domain.getSQL(append, 0);
        }
        else {
            this.type.getSQL(append, 0);
        }
        if (this.defaultExpression != null) {
            this.defaultExpression.getUnenclosedSQL(append.append(" DEFAULT "), 0);
        }
        if (this.onUpdateExpression != null) {
            this.onUpdateExpression.getUnenclosedSQL(append.append(" ON UPDATE "), 0);
        }
        return append.toString();
    }
    
    public void setDataType(final TypeInfo type) {
        this.type = type;
    }
    
    public TypeInfo getDataType() {
        return this.type;
    }
    
    @Override
    public void setDomain(final Domain domain) {
        this.domain = domain;
    }
    
    @Override
    public Domain getDomain() {
        return this.domain;
    }
    
    @Override
    public void setDefaultExpression(final SessionLocal sessionLocal, Expression defaultExpression) {
        if (defaultExpression != null) {
            defaultExpression = defaultExpression.optimize(sessionLocal);
            if (defaultExpression.isConstant()) {
                defaultExpression = ValueExpression.get(defaultExpression.getValue(sessionLocal));
            }
        }
        this.defaultExpression = defaultExpression;
    }
    
    @Override
    public Expression getDefaultExpression() {
        return this.defaultExpression;
    }
    
    @Override
    public Expression getEffectiveDefaultExpression() {
        return (this.defaultExpression != null) ? this.defaultExpression : ((this.domain != null) ? this.domain.getEffectiveDefaultExpression() : null);
    }
    
    @Override
    public String getDefaultSQL() {
        return (this.defaultExpression == null) ? null : this.defaultExpression.getUnenclosedSQL(new StringBuilder(), 0).toString();
    }
    
    @Override
    public void setOnUpdateExpression(final SessionLocal sessionLocal, Expression onUpdateExpression) {
        if (onUpdateExpression != null) {
            onUpdateExpression = onUpdateExpression.optimize(sessionLocal);
            if (onUpdateExpression.isConstant()) {
                onUpdateExpression = ValueExpression.get(onUpdateExpression.getValue(sessionLocal));
            }
        }
        this.onUpdateExpression = onUpdateExpression;
    }
    
    @Override
    public Expression getOnUpdateExpression() {
        return this.onUpdateExpression;
    }
    
    @Override
    public Expression getEffectiveOnUpdateExpression() {
        return (this.onUpdateExpression != null) ? this.onUpdateExpression : ((this.domain != null) ? this.domain.getEffectiveOnUpdateExpression() : null);
    }
    
    @Override
    public String getOnUpdateSQL() {
        return (this.onUpdateExpression == null) ? null : this.onUpdateExpression.getUnenclosedSQL(new StringBuilder(), 0).toString();
    }
    
    @Override
    public void prepareExpressions(final SessionLocal sessionLocal) {
        if (this.defaultExpression != null) {
            this.defaultExpression = this.defaultExpression.optimize(sessionLocal);
        }
        if (this.onUpdateExpression != null) {
            this.onUpdateExpression = this.onUpdateExpression.optimize(sessionLocal);
        }
        if (this.domain != null) {
            this.domain.prepareExpressions(sessionLocal);
        }
    }
    
    public void addConstraint(final ConstraintDomain constraintDomain) {
        if (this.constraints == null) {
            this.constraints = Utils.newSmallArrayList();
        }
        if (!this.constraints.contains(constraintDomain)) {
            this.constraints.add(constraintDomain);
        }
    }
    
    public ArrayList<ConstraintDomain> getConstraints() {
        return this.constraints;
    }
    
    public void removeConstraint(final Constraint o) {
        if (this.constraints != null) {
            this.constraints.remove(o);
        }
    }
    
    @Override
    public int getType() {
        return 12;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        if (this.constraints != null && !this.constraints.isEmpty()) {
            final ConstraintDomain[] array = this.constraints.toArray(new ConstraintDomain[0]);
            for (int length = array.length, i = 0; i < length; ++i) {
                this.database.removeSchemaObject(sessionLocal, array[i]);
            }
            this.constraints = null;
        }
        this.database.removeMeta(sessionLocal, this.getId());
    }
    
    public void checkConstraints(final SessionLocal sessionLocal, final Value value) {
        if (this.constraints != null) {
            final Iterator<ConstraintDomain> iterator = this.constraints.iterator();
            while (iterator.hasNext()) {
                iterator.next().check(sessionLocal, value);
            }
        }
        if (this.domain != null) {
            this.domain.checkConstraints(sessionLocal, value);
        }
    }
}
