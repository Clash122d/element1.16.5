// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONByteArrayTarget;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONStringSource;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONItemType;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONTarget;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONBytesSource;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONStringTarget;

public final class ValueJson extends ValueBytesBase
{
    private static final byte[] NULL_BYTES;
    private static final byte[] TRUE_BYTES;
    private static final byte[] FALSE_BYTES;
    public static final ValueJson NULL;
    public static final ValueJson TRUE;
    public static final ValueJson FALSE;
    public static final ValueJson ZERO;
    
    private ValueJson(final byte[] array) {
        super(array);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append("JSON '").append(JSONBytesSource.parse(this.value, (JSONTarget<String>)new JSONStringTarget(true))).append('\'');
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_JSON;
    }
    
    @Override
    public int getValueType() {
        return 38;
    }
    
    @Override
    public String getString() {
        return new String(this.value, StandardCharsets.UTF_8);
    }
    
    public JSONItemType getItemType() {
        switch (this.value[0]) {
            case 91: {
                return JSONItemType.ARRAY;
            }
            case 123: {
                return JSONItemType.OBJECT;
            }
            default: {
                return JSONItemType.SCALAR;
            }
        }
    }
    
    public static ValueJson fromJson(String string) {
        byte[] normalize;
        try {
            normalize = JSONStringSource.normalize(string);
        }
        catch (final RuntimeException ex) {
            if (string.length() > 80) {
                string = new StringBuilder(83).append(string, 0, 80).append("...").toString();
            }
            throw DbException.get(22018, string);
        }
        return getInternal(normalize);
    }
    
    public static ValueJson fromJson(byte[] normalize) {
        try {
            normalize = JSONBytesSource.normalize(normalize);
        }
        catch (final RuntimeException ex) {
            final StringBuilder append = new StringBuilder().append("X'");
            if (normalize.length > 40) {
                StringUtils.convertBytesToHex(append, normalize, 40).append("...");
            }
            else {
                StringUtils.convertBytesToHex(append, normalize);
            }
            throw DbException.get(22018, append.append('\'').toString());
        }
        return getInternal(normalize);
    }
    
    public static ValueJson get(final boolean b) {
        return b ? ValueJson.TRUE : ValueJson.FALSE;
    }
    
    public static ValueJson get(final int i) {
        return (i != 0) ? getNumber(Integer.toString(i)) : ValueJson.ZERO;
    }
    
    public static ValueJson get(final long i) {
        return (i != 0L) ? getNumber(Long.toString(i)) : ValueJson.ZERO;
    }
    
    public static ValueJson get(final BigDecimal bigDecimal) {
        if (bigDecimal.signum() == 0 && bigDecimal.scale() == 0) {
            return ValueJson.ZERO;
        }
        String s = bigDecimal.toString();
        int index = s.indexOf(69);
        if (index >= 0 && s.charAt(++index) == '+') {
            final int length = s.length();
            s = new StringBuilder(length - 1).append(s, 0, index).append(s, index + 1, length).toString();
        }
        return getNumber(s);
    }
    
    public static ValueJson get(final String s) {
        return new ValueJson(JSONByteArrayTarget.encodeString(new ByteArrayOutputStream(s.length() + 2), s).toByteArray());
    }
    
    public static ValueJson getInternal(final byte[] a2) {
        switch (a2.length) {
            case 1: {
                if (a2[0] == 48) {
                    return ValueJson.ZERO;
                }
                break;
            }
            case 4: {
                if (Arrays.equals(ValueJson.TRUE_BYTES, a2)) {
                    return ValueJson.TRUE;
                }
                if (Arrays.equals(ValueJson.NULL_BYTES, a2)) {
                    return ValueJson.NULL;
                }
                break;
            }
            case 5: {
                if (Arrays.equals(ValueJson.FALSE_BYTES, a2)) {
                    return ValueJson.FALSE;
                }
                break;
            }
        }
        return new ValueJson(a2);
    }
    
    private static ValueJson getNumber(final String s) {
        return new ValueJson(s.getBytes(StandardCharsets.ISO_8859_1));
    }
    
    static {
        NULL_BYTES = "null".getBytes(StandardCharsets.ISO_8859_1);
        TRUE_BYTES = "true".getBytes(StandardCharsets.ISO_8859_1);
        FALSE_BYTES = "false".getBytes(StandardCharsets.ISO_8859_1);
        NULL = new ValueJson(ValueJson.NULL_BYTES);
        TRUE = new ValueJson(ValueJson.TRUE_BYTES);
        FALSE = new ValueJson(ValueJson.FALSE_BYTES);
        ZERO = new ValueJson(new byte[] { 48 });
    }
}
