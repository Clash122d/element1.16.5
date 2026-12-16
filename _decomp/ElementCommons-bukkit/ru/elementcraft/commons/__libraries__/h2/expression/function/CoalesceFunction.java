// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class CoalesceFunction extends FunctionN
{
    public static final int COALESCE = 0;
    public static final int GREATEST = 1;
    public static final int LEAST = 2;
    private static final String[] NAMES;
    private final int function;
    
    public CoalesceFunction(final int n) {
        this(n, new Expression[4]);
    }
    
    public CoalesceFunction(final int function, final Expression... array) {
        super(array);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        Value value = ValueNull.INSTANCE;
        switch (this.function) {
            case 0: {
                for (int i = 0; i < this.args.length; ++i) {
                    final Value value2 = this.args[i].getValue(sessionLocal);
                    if (value2 != ValueNull.INSTANCE) {
                        value = value2.convertTo(this.type, sessionLocal);
                        break;
                    }
                }
                break;
            }
            case 1:
            case 2: {
                for (int j = 0; j < this.args.length; ++j) {
                    final Value value3 = this.args[j].getValue(sessionLocal);
                    if (value3 != ValueNull.INSTANCE) {
                        final Value convertTo = value3.convertTo(this.type, sessionLocal);
                        if (value == ValueNull.INSTANCE) {
                            value = convertTo;
                        }
                        else {
                            final int compareTypeSafe = sessionLocal.compareTypeSafe(value, convertTo);
                            if (this.function == 1) {
                                if (compareTypeSafe < 0) {
                                    value = convertTo;
                                }
                            }
                            else if (compareTypeSafe > 0) {
                                value = convertTo;
                            }
                        }
                    }
                }
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        this.type = TypeInfo.getHigherType(this.args);
        if (this.type.getValueType() <= 0) {
            this.type = TypeInfo.TYPE_VARCHAR;
        }
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return CoalesceFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "COALESCE", "GREATEST", "LEAST" };
    }
}
