// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.constraint;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;

public abstract class Constraint extends SchemaObject implements Comparable<Constraint>
{
    protected Table table;
    
    Constraint(final Schema schema, final int n, final String s, final Table table) {
        super(schema, n, s, 1);
        this.table = table;
        if (table != null) {
            this.setTemporary(table.isTemporary());
        }
    }
    
    public abstract Type getConstraintType();
    
    public abstract void checkRow(final SessionLocal p0, final Table p1, final Row p2, final Row p3);
    
    public abstract boolean usesIndex(final Index p0);
    
    public abstract void setIndexOwner(final Index p0);
    
    public abstract HashSet<Column> getReferencedColumns(final Table p0);
    
    public Expression getExpression() {
        return null;
    }
    
    public abstract String getCreateSQLWithoutIndexes();
    
    public abstract boolean isBefore();
    
    public abstract void checkExistingData(final SessionLocal p0);
    
    public abstract void rebuild();
    
    public Index getIndex() {
        return null;
    }
    
    public ConstraintUnique getReferencedConstraint() {
        return null;
    }
    
    @Override
    public int getType() {
        return 5;
    }
    
    public Table getTable() {
        return this.table;
    }
    
    public Table getRefTable() {
        return this.table;
    }
    
    @Override
    public int compareTo(final Constraint constraint) {
        if (this == constraint) {
            return 0;
        }
        return Integer.compare(this.getConstraintType().ordinal(), constraint.getConstraintType().ordinal());
    }
    
    @Override
    public boolean isHidden() {
        return this.table != null && this.table.isHidden();
    }
    
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return true;
    }
    
    public enum Type
    {
        CHECK, 
        PRIMARY_KEY, 
        UNIQUE, 
        REFERENTIAL, 
        DOMAIN;
        
        public String getSqlName() {
            if (this == Type.PRIMARY_KEY) {
                return "PRIMARY KEY";
            }
            if (this == Type.REFERENTIAL) {
                return "FOREIGN KEY";
            }
            return this.name();
        }
    }
}
