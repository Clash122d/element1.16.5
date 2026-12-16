// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class StringFunction1 extends Function1
{
    public static final int UPPER = 0;
    public static final int LOWER = 1;
    public static final int ASCII = 2;
    public static final int CHAR = 3;
    public static final int STRINGENCODE = 4;
    public static final int STRINGDECODE = 5;
    public static final int STRINGTOUTF8 = 6;
    public static final int UTF8TOSTRING = 7;
    public static final int HEXTORAW = 8;
    public static final int RAWTOHEX = 9;
    public static final int SPACE = 10;
    public static final int QUOTE_IDENT = 11;
    private static final String[] NAMES;
    private final int function;
    
    public StringFunction1(final Expression expression, final int function) {
        super(expression);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value value = this.arg.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        Value value2 = null;
        switch (this.function) {
            case 0: {
                value2 = ValueVarchar.get(value.getString().toUpperCase(), sessionLocal);
                break;
            }
            case 1: {
                value2 = ValueVarchar.get(value.getString().toLowerCase(), sessionLocal);
                break;
            }
            case 2: {
                final String string = value.getString();
                value2 = (string.isEmpty() ? ValueNull.INSTANCE : ValueInteger.get(string.charAt(0)));
                break;
            }
            case 3: {
                value2 = ValueVarchar.get(String.valueOf((char)value.getInt()), sessionLocal);
                break;
            }
            case 4: {
                value2 = ValueVarchar.get(StringUtils.javaEncode(value.getString()), sessionLocal);
                break;
            }
            case 5: {
                value2 = ValueVarchar.get(StringUtils.javaDecode(value.getString()), sessionLocal);
                break;
            }
            case 6: {
                value2 = ValueVarbinary.getNoCopy(value.getString().getBytes(StandardCharsets.UTF_8));
                break;
            }
            case 7: {
                value2 = ValueVarchar.get(new String(value.getBytesNoCopy(), StandardCharsets.UTF_8), sessionLocal);
                break;
            }
            case 8: {
                value2 = hexToRaw(value.getString(), sessionLocal);
                break;
            }
            case 9: {
                value2 = ValueVarchar.get(rawToHex(value, sessionLocal.getMode()), sessionLocal);
                break;
            }
            case 10: {
                final byte[] array = new byte[Math.max(0, value.getInt())];
                Arrays.fill(array, (byte)32);
                value2 = ValueVarchar.get(new String(array, StandardCharsets.ISO_8859_1), sessionLocal);
                break;
            }
            case 11: {
                value2 = ValueVarchar.get(StringUtils.quoteIdentifier(value.getString()), sessionLocal);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value2;
    }
    
    private static Value hexToRaw(final String s, final SessionLocal sessionLocal) {
        if (sessionLocal.getMode().getEnum() == Mode.ModeEnum.Oracle) {
            return ValueVarbinary.get(StringUtils.convertHexToBytes(s));
        }
        final int length = s.length();
        if (length % 4 != 0) {
            throw DbException.get(22018, s);
        }
        final StringBuilder sb = new StringBuilder(length / 4);
        for (int i = 0; i < length; i += 4) {
            try {
                sb.append((char)Integer.parseInt(s.substring(i, i + 4), 16));
            }
            catch (final NumberFormatException ex) {
                throw DbException.get(22018, s);
            }
        }
        return ValueVarchar.get(sb.toString(), sessionLocal);
    }
    
    private static String rawToHex(final Value value, final Mode mode) {
        if (DataType.isBinaryStringOrSpecialBinaryType(value.getValueType())) {
            return StringUtils.convertBytesToHex(value.getBytesNoCopy());
        }
        final String string = value.getString();
        if (mode.getEnum() == Mode.ModeEnum.Oracle) {
            return StringUtils.convertBytesToHex(string.getBytes(StandardCharsets.UTF_8));
        }
        final int length = string.length();
        final StringBuilder sb = new StringBuilder(4 * length);
        for (int i = 0; i < length; ++i) {
            final String hexString = Integer.toHexString(string.charAt(i) & '\uffff');
            for (int j = hexString.length(); j < 4; ++j) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.arg = this.arg.optimize(sessionLocal);
        switch (this.function) {
            case 0:
            case 1:
            case 4:
            case 10:
            case 11: {
                this.type = TypeInfo.TYPE_VARCHAR;
                break;
            }
            case 2: {
                this.type = TypeInfo.TYPE_INTEGER;
                break;
            }
            case 3: {
                this.type = TypeInfo.getTypeInfo(2, 1L, 0, null);
                break;
            }
            case 5: {
                final TypeInfo type = this.arg.getType();
                this.type = (DataType.isCharacterStringType(type.getValueType()) ? TypeInfo.getTypeInfo(2, type.getPrecision(), 0, null) : TypeInfo.TYPE_VARCHAR);
                break;
            }
            case 6: {
                this.type = TypeInfo.TYPE_VARBINARY;
                break;
            }
            case 7: {
                final TypeInfo type2 = this.arg.getType();
                this.type = (DataType.isBinaryStringType(type2.getValueType()) ? TypeInfo.getTypeInfo(2, type2.getPrecision(), 0, null) : TypeInfo.TYPE_VARCHAR);
                break;
            }
            case 8: {
                final TypeInfo type3 = this.arg.getType();
                if (sessionLocal.getMode().getEnum() == Mode.ModeEnum.Oracle) {
                    if (DataType.isCharacterStringType(type3.getValueType())) {
                        this.type = TypeInfo.getTypeInfo(6, type3.getPrecision() / 2L, 0, null);
                        break;
                    }
                    this.type = TypeInfo.TYPE_VARBINARY;
                    break;
                }
                else {
                    if (DataType.isCharacterStringType(type3.getValueType())) {
                        this.type = TypeInfo.getTypeInfo(2, type3.getPrecision() / 4L, 0, null);
                        break;
                    }
                    this.type = TypeInfo.TYPE_VARCHAR;
                    break;
                }
                break;
            }
            case 9: {
                final TypeInfo type4 = this.arg.getType();
                final long precision = type4.getPrecision();
                final int n = DataType.isBinaryStringOrSpecialBinaryType(type4.getValueType()) ? 2 : ((sessionLocal.getMode().getEnum() == Mode.ModeEnum.Oracle) ? 6 : 4);
                this.type = TypeInfo.getTypeInfo(2, (precision <= Long.MAX_VALUE / n) ? (precision * n) : Long.MAX_VALUE, 0, null);
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        if (this.arg.isConstant()) {
            return TypedValueExpression.getTypedIfNull(this.getValue(sessionLocal), this.type);
        }
        return this;
    }
    
    @Override
    public String getName() {
        return StringFunction1.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "UPPER", "LOWER", "ASCII", "CHAR", "STRINGENCODE", "STRINGDECODE", "STRINGTOUTF8", "UTF8TOSTRING", "HEXTORAW", "RAWTOHEX", "SPACE", "QUOTE_IDENT" };
    }
}
