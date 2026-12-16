// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;

public final class CastSpecification extends Function1
{
    private Domain domain;
    
    public CastSpecification(final Expression expression, final Column column) {
        super(expression);
        this.type = column.getType();
        this.domain = column.getDomain();
    }
    
    public CastSpecification(final Expression expression, final TypeInfo type) {
        super(expression);
        this.type = type;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value castTo = this.arg.getValue(sessionLocal).castTo(this.type, sessionLocal);
        if (this.domain != null) {
            this.domain.checkConstraints(sessionLocal, castTo);
        }
        return castTo;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        if (this.arg.isConstant()) {
            final Value value = this.getValue(sessionLocal);
            if (value == ValueNull.INSTANCE || canOptimizeCast(this.arg.getType().getValueType(), this.type.getValueType())) {
                return TypedValueExpression.get(value, this.type);
            }
        }
        return this;
    }
    
    @Override
    public boolean isConstant() {
        return this.arg instanceof ValueExpression && canOptimizeCast(this.arg.getType().getValueType(), this.type.getValueType());
    }
    
    private static boolean canOptimizeCast(final int n, final int n2) {
        Label_0178: {
            switch (n) {
                case 18: {
                    switch (n2) {
                        case 19:
                        case 20:
                        case 21: {
                            return false;
                        }
                        default: {
                            break Label_0178;
                        }
                    }
                    break;
                }
                case 19: {
                    switch (n2) {
                        case 18:
                        case 20:
                        case 21: {
                            return false;
                        }
                        default: {
                            break Label_0178;
                        }
                    }
                    break;
                }
                case 17: {
                    if (n2 == 21) {
                        return false;
                    }
                    break;
                }
                case 20: {
                    switch (n2) {
                        case 19:
                        case 21: {
                            return false;
                        }
                        default: {
                            break Label_0178;
                        }
                    }
                    break;
                }
                case 21: {
                    switch (n2) {
                        case 17:
                        case 18:
                        case 20: {
                            return false;
                        }
                        default: {
                            break Label_0178;
                        }
                    }
                    break;
                }
            }
        }
        return true;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        sb.append("CAST(");
        this.arg.getUnenclosedSQL(sb, (this.arg instanceof ValueExpression) ? (n | 0x4) : n).append(" AS ");
        return ((this.domain != null) ? this.domain : this.type).getSQL(sb, n).append(')');
    }
    
    @Override
    public String getName() {
        return "CAST";
    }
}
