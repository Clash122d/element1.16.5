// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public final class ExpressionList extends Expression
{
    private final Expression[] list;
    private final boolean isArray;
    private TypeInfo type;
    
    public ExpressionList(final Expression[] list, final boolean isArray) {
        this.list = list;
        this.isArray = isArray;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value[] array = new Value[this.list.length];
        for (int i = 0; i < this.list.length; ++i) {
            array[i] = this.list[i].getValue(sessionLocal);
        }
        return this.isArray ? ValueArray.get((TypeInfo)this.type.getExtTypeInfo(), array, sessionLocal) : ValueRow.get(this.type, array);
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        final Expression[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            list[i].mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        boolean b = true;
        for (int length = this.list.length, i = 0; i < length; ++i) {
            final Expression optimize = this.list[i].optimize(sessionLocal);
            if (!optimize.isConstant()) {
                b = false;
            }
            this.list[i] = optimize;
        }
        this.initializeType();
        if (b) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
    
    void initializeType() {
        this.type = (this.isArray ? TypeInfo.getTypeInfo(40, this.list.length, 0, TypeInfo.getHigherType(this.list)) : TypeInfo.getTypeInfo(41, 0L, 0, new ExtTypeInfoRow(this.list)));
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        final Expression[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            list[i].setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return this.isArray ? Expression.writeExpressions(sb.append("ARRAY ["), this.list, n).append(']') : Expression.writeExpressions(sb.append("ROW ("), this.list, n).append(')');
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        final Expression[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            list[i].updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        final Expression[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            if (!list[i].isEverything(expressionVisitor)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getCost() {
        int n = 1;
        final Expression[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            n += list[i].getCost();
        }
        return n;
    }
    
    @Override
    public boolean isConstant() {
        final Expression[] list = this.list;
        for (int length = list.length, i = 0; i < length; ++i) {
            if (!list[i].isConstant()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getSubexpressionCount() {
        return this.list.length;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        return this.list[n];
    }
    
    public boolean isArray() {
        return this.isArray;
    }
}
