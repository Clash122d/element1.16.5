// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public final class SimpleCase extends Expression
{
    private Expression operand;
    private SimpleWhen when;
    private Expression elseResult;
    private TypeInfo type;
    
    public SimpleCase(final Expression operand, final SimpleWhen when, final Expression elseResult) {
        this.operand = operand;
        this.when = when;
        this.elseResult = elseResult;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.operand.getValue(sessionLocal);
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            final Expression[] operands = simpleWhen.operands;
            for (int length = operands.length, i = 0; i < length; ++i) {
                if (operands[i].getWhenValue(sessionLocal, value)) {
                    return simpleWhen.result.getValue(sessionLocal).convertTo(this.type, sessionLocal);
                }
            }
        }
        if (this.elseResult != null) {
            return this.elseResult.getValue(sessionLocal).convertTo(this.type, sessionLocal);
        }
        return ValueNull.INSTANCE;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        TypeInfo type = TypeInfo.TYPE_UNKNOWN;
        this.operand = this.operand.optimize(sessionLocal);
        int constant = this.operand.isConstant() ? 1 : 0;
        Value value = null;
        if (constant != 0) {
            value = this.operand.getValue(sessionLocal);
        }
        final TypeInfo type2 = this.operand.getType();
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            final Expression[] operands = simpleWhen.operands;
            for (int i = 0; i < operands.length; ++i) {
                final Expression optimize = operands[i].optimize(sessionLocal);
                if (!optimize.isWhenConditionOperand()) {
                    TypeInfo.checkComparable(type2, optimize.getType());
                }
                if (constant != 0) {
                    if (optimize.isConstant()) {
                        if (optimize.getWhenValue(sessionLocal, value)) {
                            return simpleWhen.result.optimize(sessionLocal);
                        }
                    }
                    else {
                        constant = 0;
                    }
                }
                operands[i] = optimize;
            }
            simpleWhen.result = simpleWhen.result.optimize(sessionLocal);
            type = combineTypes(type, simpleWhen.result);
        }
        if (this.elseResult != null) {
            this.elseResult = this.elseResult.optimize(sessionLocal);
            if (constant != 0) {
                return this.elseResult;
            }
            type = combineTypes(type, this.elseResult);
        }
        else if (constant != 0) {
            return ValueExpression.NULL;
        }
        if (type.getValueType() == -1) {
            type = TypeInfo.TYPE_VARCHAR;
        }
        this.type = type;
        return this;
    }
    
    static TypeInfo combineTypes(TypeInfo higherType, final Expression expression) {
        if (!expression.isNullConstant()) {
            final TypeInfo type = expression.getType();
            final int valueType = type.getValueType();
            if (valueType != -1 && valueType != 0) {
                higherType = TypeInfo.getHigherType(higherType, type);
            }
        }
        return higherType;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        this.operand.getUnenclosedSQL(sb.append("CASE "), n);
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            sb.append(" WHEN");
            final Expression[] operands = simpleWhen.operands;
            for (int i = 0; i < operands.length; ++i) {
                if (i > 0) {
                    sb.append(',');
                }
                operands[i].getWhenSQL(sb, n);
            }
            simpleWhen.result.getUnenclosedSQL(sb.append(" THEN "), n);
        }
        if (this.elseResult != null) {
            this.elseResult.getUnenclosedSQL(sb.append(" ELSE "), n);
        }
        return sb.append(" END");
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.operand.mapColumns(columnResolver, n, n2);
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            final Expression[] operands = simpleWhen.operands;
            for (int length = operands.length, i = 0; i < length; ++i) {
                operands[i].mapColumns(columnResolver, n, n2);
            }
            simpleWhen.result.mapColumns(columnResolver, n, n2);
        }
        if (this.elseResult != null) {
            this.elseResult.mapColumns(columnResolver, n, n2);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.operand.setEvaluatable(tableFilter, b);
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            final Expression[] operands = simpleWhen.operands;
            for (int length = operands.length, i = 0; i < length; ++i) {
                operands[i].setEvaluatable(tableFilter, b);
            }
            simpleWhen.result.setEvaluatable(tableFilter, b);
        }
        if (this.elseResult != null) {
            this.elseResult.setEvaluatable(tableFilter, b);
        }
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.operand.updateAggregate(sessionLocal, n);
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            final Expression[] operands = simpleWhen.operands;
            for (int length = operands.length, i = 0; i < length; ++i) {
                operands[i].updateAggregate(sessionLocal, n);
            }
            simpleWhen.result.updateAggregate(sessionLocal, n);
        }
        if (this.elseResult != null) {
            this.elseResult.updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (!this.operand.isEverything(expressionVisitor)) {
            return false;
        }
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            final Expression[] operands = simpleWhen.operands;
            for (int length = operands.length, i = 0; i < length; ++i) {
                if (!operands[i].isEverything(expressionVisitor)) {
                    return false;
                }
            }
            if (!simpleWhen.result.isEverything(expressionVisitor)) {
                return false;
            }
        }
        return this.elseResult == null || this.elseResult.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        final int n = 1;
        int n2 = 0;
        int n3 = n + this.operand.getCost();
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            final Expression[] operands = simpleWhen.operands;
            for (int length = operands.length, i = 0; i < length; ++i) {
                n3 += operands[i].getCost();
            }
            n2 = Math.max(n2, simpleWhen.result.getCost());
        }
        if (this.elseResult != null) {
            n2 = Math.max(n2, this.elseResult.getCost());
        }
        return n3 + n2;
    }
    
    @Override
    public int getSubexpressionCount() {
        int n = 1;
        for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
            n += simpleWhen.operands.length + 1;
        }
        if (this.elseResult != null) {
            ++n;
        }
        return n;
    }
    
    @Override
    public Expression getSubexpression(final int n) {
        if (n >= 0) {
            if (n == 0) {
                return this.operand;
            }
            int n2 = 1;
            for (SimpleWhen simpleWhen = this.when; simpleWhen != null; simpleWhen = simpleWhen.next) {
                final Expression[] operands = simpleWhen.operands;
                final int length = operands.length;
                final int n3 = n - n2;
                if (n3 < length) {
                    return operands[n3];
                }
                n2 += length;
                if (n == n2++) {
                    return simpleWhen.result;
                }
            }
            if (this.elseResult != null && n == n2) {
                return this.elseResult;
            }
        }
        throw new IndexOutOfBoundsException();
    }
    
    public static final class SimpleWhen
    {
        Expression[] operands;
        Expression result;
        SimpleWhen next;
        
        public SimpleWhen(final Expression expression, final Expression expression2) {
            this(new Expression[] { expression }, expression2);
        }
        
        public SimpleWhen(final Expression[] operands, final Expression result) {
            this.operands = operands;
            this.result = result;
        }
        
        public void setWhen(final SimpleWhen next) {
            this.next = next;
        }
    }
}
