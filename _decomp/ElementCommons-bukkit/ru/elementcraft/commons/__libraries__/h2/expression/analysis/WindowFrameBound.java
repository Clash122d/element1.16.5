// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class WindowFrameBound
{
    private final WindowFrameBoundType type;
    private Expression value;
    private boolean isVariable;
    private int expressionIndex;
    
    public WindowFrameBound(final WindowFrameBoundType type, final Expression value) {
        this.expressionIndex = -1;
        this.type = type;
        if (type == WindowFrameBoundType.PRECEDING || type == WindowFrameBoundType.FOLLOWING) {
            this.value = value;
        }
        else {
            this.value = null;
        }
    }
    
    public WindowFrameBoundType getType() {
        return this.type;
    }
    
    public Expression getValue() {
        return this.value;
    }
    
    public boolean isParameterized() {
        return this.type == WindowFrameBoundType.PRECEDING || this.type == WindowFrameBoundType.FOLLOWING;
    }
    
    public boolean isVariable() {
        return this.isVariable;
    }
    
    public int getExpressionIndex() {
        return this.expressionIndex;
    }
    
    void setExpressionIndex(final int expressionIndex) {
        this.expressionIndex = expressionIndex;
    }
    
    void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.value != null) {
            this.value.mapColumns(columnResolver, n, n2);
        }
    }
    
    void optimize(final SessionLocal sessionLocal) {
        if (this.value != null) {
            this.value = this.value.optimize(sessionLocal);
            if (!this.value.isConstant()) {
                this.isVariable = true;
            }
        }
    }
    
    void updateAggregate(final SessionLocal sessionLocal, final int n) {
        if (this.value != null) {
            this.value.updateAggregate(sessionLocal, n);
        }
    }
    
    public StringBuilder getSQL(final StringBuilder sb, final boolean b, final int n) {
        if (this.type == WindowFrameBoundType.PRECEDING || this.type == WindowFrameBoundType.FOLLOWING) {
            this.value.getUnenclosedSQL(sb, n).append(' ');
        }
        return sb.append(this.type.getSQL());
    }
}
