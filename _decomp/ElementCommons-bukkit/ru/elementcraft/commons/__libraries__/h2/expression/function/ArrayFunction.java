// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueCollectionBase;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class ArrayFunction extends FunctionN
{
    public static final int TRIM_ARRAY = 0;
    public static final int ARRAY_CONTAINS = 1;
    public static final int ARRAY_SLICE = 2;
    private static final String[] NAMES;
    private final int function;
    
    public ArrayFunction(final Expression expression, final Expression expression2, final Expression expression3, final int function) {
        super((expression3 == null) ? new Expression[] { expression, expression2 } : new Expression[] { expression, expression2, expression3 });
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        Value value = this.args[0].getValue(sessionLocal);
        final Value value2 = this.args[1].getValue(sessionLocal);
        switch (this.function) {
            case 0: {
                if (value2 == ValueNull.INSTANCE) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                final int int1 = value2.getInt();
                if (int1 < 0) {
                    throw DbException.get(22034, Integer.toString(int1), "0..CARDINALITY(array)");
                }
                if (value == ValueNull.INSTANCE) {
                    break;
                }
                final ValueArray convertToAnyArray = value.convertToAnyArray(sessionLocal);
                final Value[] list = convertToAnyArray.getList();
                final int length = list.length;
                if (int1 > length) {
                    throw DbException.get(22034, Integer.toString(int1), "0.." + length);
                }
                if (int1 == 0) {
                    value = convertToAnyArray;
                    break;
                }
                value = ValueArray.get(convertToAnyArray.getComponentType(), Arrays.copyOf(list, length - int1), sessionLocal);
                break;
            }
            case 1: {
                final int valueType = value.getValueType();
                if (valueType == 40 || valueType == 41) {
                    final Value[] list2 = ((ValueCollectionBase)value).getList();
                    value = ValueBoolean.FALSE;
                    final Value[] array = list2;
                    for (int length2 = array.length, i = 0; i < length2; ++i) {
                        if (sessionLocal.areEqual(array[i], value2)) {
                            value = ValueBoolean.TRUE;
                            break;
                        }
                    }
                    break;
                }
                value = ValueNull.INSTANCE;
                break;
            }
            case 2: {
                final Value value3;
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE || (value3 = this.args[2].getValue(sessionLocal)) == ValueNull.INSTANCE) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                final ValueArray convertToAnyArray2 = value.convertToAnyArray(sessionLocal);
                int from = value2.getInt() - 1;
                int to = value3.getInt();
                final boolean b = sessionLocal.getMode().getEnum() == Mode.ModeEnum.PostgreSQL;
                if (from > to) {
                    value = (b ? ValueArray.get(convertToAnyArray2.getComponentType(), Value.EMPTY_VALUES, sessionLocal) : ValueNull.INSTANCE);
                    break;
                }
                if (from < 0) {
                    if (!b) {
                        value = ValueNull.INSTANCE;
                        break;
                    }
                    from = 0;
                }
                if (to > convertToAnyArray2.getList().length) {
                    if (!b) {
                        value = ValueNull.INSTANCE;
                        break;
                    }
                    to = convertToAnyArray2.getList().length;
                }
                value = ValueArray.get(convertToAnyArray2.getComponentType(), Arrays.copyOfRange(convertToAnyArray2.getList(), from, to), sessionLocal);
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
        switch (this.function) {
            case 0:
            case 2: {
                final Expression expression = this.args[0];
                this.type = expression.getType();
                final int valueType = this.type.getValueType();
                if (valueType != 40 && valueType != 0) {
                    throw Store.getInvalidExpressionTypeException(this.getName() + " array argument", expression);
                }
                break;
            }
            case 1: {
                this.type = TypeInfo.TYPE_BOOLEAN;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        if (optimizeArguments) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return ArrayFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "TRIM_ARRAY", "ARRAY_CONTAINS", "ARRAY_SLICE" };
    }
}
