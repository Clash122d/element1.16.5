// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class StringFunction extends FunctionN
{
    public static final int LOCATE = 0;
    public static final int INSERT = 1;
    public static final int REPLACE = 2;
    public static final int LPAD = 3;
    public static final int RPAD = 4;
    public static final int TRANSLATE = 5;
    private static final String[] NAMES;
    private final int function;
    
    public StringFunction(final Expression expression, final Expression expression2, final Expression expression3, final int function) {
        super((expression3 == null) ? new Expression[] { expression, expression2 } : new Expression[] { expression, expression2, expression3 });
        this.function = function;
    }
    
    public StringFunction(final Expression expression, final Expression expression2, final Expression expression3, final Expression expression4, final int function) {
        super(new Expression[] { expression, expression2, expression3, expression4 });
        this.function = function;
    }
    
    public StringFunction(final Expression[] array, final int function) {
        super(array);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        Value value = this.args[0].getValue(sessionLocal);
        final Value value2 = this.args[1].getValue(sessionLocal);
        switch (this.function) {
            case 0: {
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                final Value value3 = (this.args.length >= 3) ? this.args[2].getValue(sessionLocal) : null;
                if (value3 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                value = ValueInteger.get(locate(value.getString(), value2.getString(), (value3 == null) ? 1 : value3.getInt()));
                break;
            }
            case 1: {
                final Value value4 = this.args[2].getValue(sessionLocal);
                final Value value5 = this.args[3].getValue(sessionLocal);
                if (value2 != ValueNull.INSTANCE && value4 != ValueNull.INSTANCE) {
                    final String insert = insert(value.getString(), value2.getInt(), value4.getInt(), value5.getString());
                    value = ((insert != null) ? ValueVarchar.get(insert, sessionLocal) : ValueNull.INSTANCE);
                    break;
                }
                break;
            }
            case 2: {
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                String string;
                if (this.args.length >= 3) {
                    final Value value6 = this.args[2].getValue(sessionLocal);
                    if (value6 == ValueNull.INSTANCE && sessionLocal.getMode().getEnum() != Mode.ModeEnum.Oracle) {
                        return ValueNull.INSTANCE;
                    }
                    string = value6.getString();
                    if (string == null) {
                        string = "";
                    }
                }
                else {
                    string = "";
                }
                value = ValueVarchar.get(StringUtils.replaceAll(value.getString(), value2.getString(), string), sessionLocal);
                break;
            }
            case 3:
            case 4: {
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                String string2;
                if (this.args.length >= 3) {
                    final Value value7 = this.args[2].getValue(sessionLocal);
                    if (value7 == ValueNull.INSTANCE) {
                        return ValueNull.INSTANCE;
                    }
                    string2 = value7.getString();
                }
                else {
                    string2 = null;
                }
                value = ValueVarchar.get(StringUtils.pad(value.getString(), value2.getInt(), string2, this.function == 4), sessionLocal);
                break;
            }
            case 5: {
                if (value == ValueNull.INSTANCE || value2 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                final Value value8 = this.args[2].getValue(sessionLocal);
                if (value8 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                String string3 = value2.getString();
                String string4 = value8.getString();
                if (sessionLocal.getMode().getEnum() == Mode.ModeEnum.DB2) {
                    final String s = string3;
                    string3 = string4;
                    string4 = s;
                }
                value = ValueVarchar.get(translate(value.getString(), string3, string4), sessionLocal);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    private static int locate(final String s, final String s2, final int n) {
        if (n < 0) {
            return s2.lastIndexOf(s, s2.length() + n) + 1;
        }
        return s2.indexOf(s, (n == 0) ? 0 : (n - 1)) + 1;
    }
    
    private static String insert(final String s, int endIndex, int n, final String str) {
        if (s == null) {
            return str;
        }
        if (str == null) {
            return s;
        }
        final int length = s.length();
        final int length2 = str.length();
        if (--endIndex < 0 || n <= 0 || length2 == 0 || endIndex > length) {
            return s;
        }
        if (endIndex + n > length) {
            n = length - endIndex;
        }
        return s.substring(0, endIndex) + str + s.substring(endIndex + n);
    }
    
    private static String translate(final String s, final String s2, final String s3) {
        if (StringUtils.isNullOrEmpty(s) || StringUtils.isNullOrEmpty(s2)) {
            return s;
        }
        StringBuilder sb = null;
        final int n = (s3 == null) ? 0 : s3.length();
        for (int i = 0, length = s.length(); i < length; ++i) {
            char c = s.charAt(i);
            final int index = s2.indexOf(c);
            if (index >= 0) {
                if (sb == null) {
                    sb = new StringBuilder(length);
                    if (i > 0) {
                        sb.append(s, 0, i);
                    }
                }
                if (index < n) {
                    c = s3.charAt(index);
                }
            }
            if (sb != null) {
                sb.append(c);
            }
        }
        return (sb == null) ? s : sb.toString();
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal, true);
        switch (this.function) {
            case 0: {
                this.type = TypeInfo.TYPE_INTEGER;
                break;
            }
            case 1:
            case 2:
            case 3:
            case 4:
            case 5: {
                this.type = TypeInfo.TYPE_VARCHAR;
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
        return StringFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "LOCATE", "INSERT", "REPLACE", "LPAD", "RPAD", "TRANSLATE" };
    }
}
