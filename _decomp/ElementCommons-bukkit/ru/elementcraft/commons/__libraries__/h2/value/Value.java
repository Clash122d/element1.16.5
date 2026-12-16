// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.util.json.JsonConstructorUtils;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.GeoJsonUtils;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import java.math.RoundingMode;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import java.util.Arrays;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataInMemory;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringReader;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.math.BigDecimal;
import java.lang.ref.SoftReference;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;

public abstract class Value extends VersionedValue<Value> implements HasSQL, Typed
{
    public static final int UNKNOWN = -1;
    public static final int NULL = 0;
    public static final int CHAR = 1;
    public static final int VARCHAR = 2;
    public static final int CLOB = 3;
    public static final int VARCHAR_IGNORECASE = 4;
    public static final int BINARY = 5;
    public static final int VARBINARY = 6;
    public static final int BLOB = 7;
    public static final int BOOLEAN = 8;
    public static final int TINYINT = 9;
    public static final int SMALLINT = 10;
    public static final int INTEGER = 11;
    public static final int BIGINT = 12;
    public static final int NUMERIC = 13;
    public static final int REAL = 14;
    public static final int DOUBLE = 15;
    public static final int DECFLOAT = 16;
    public static final int DATE = 17;
    public static final int TIME = 18;
    public static final int TIME_TZ = 19;
    public static final int TIMESTAMP = 20;
    public static final int TIMESTAMP_TZ = 21;
    public static final int INTERVAL_YEAR = 22;
    public static final int INTERVAL_MONTH = 23;
    public static final int INTERVAL_DAY = 24;
    public static final int INTERVAL_HOUR = 25;
    public static final int INTERVAL_MINUTE = 26;
    public static final int INTERVAL_SECOND = 27;
    public static final int INTERVAL_YEAR_TO_MONTH = 28;
    public static final int INTERVAL_DAY_TO_HOUR = 29;
    public static final int INTERVAL_DAY_TO_MINUTE = 30;
    public static final int INTERVAL_DAY_TO_SECOND = 31;
    public static final int INTERVAL_HOUR_TO_MINUTE = 32;
    public static final int INTERVAL_HOUR_TO_SECOND = 33;
    public static final int INTERVAL_MINUTE_TO_SECOND = 34;
    public static final int JAVA_OBJECT = 35;
    public static final int ENUM = 36;
    public static final int GEOMETRY = 37;
    public static final int JSON = 38;
    public static final int UUID = 39;
    public static final int ARRAY = 40;
    public static final int ROW = 41;
    public static final int TYPE_COUNT = 42;
    static final int GROUP_NULL = 0;
    static final int GROUP_CHARACTER_STRING = 1;
    static final int GROUP_BINARY_STRING = 2;
    static final int GROUP_BOOLEAN = 3;
    static final int GROUP_NUMERIC = 4;
    static final int GROUP_DATETIME = 5;
    static final int GROUP_INTERVAL_YM = 6;
    static final int GROUP_INTERVAL_DT = 7;
    static final int GROUP_OTHER = 8;
    static final int GROUP_COLLECTION = 9;
    static final byte[] GROUPS;
    private static final String[] NAMES;
    public static final Value[] EMPTY_VALUES;
    private static SoftReference<Value[]> softCache;
    static final BigDecimal MAX_LONG_DECIMAL;
    public static final BigDecimal MIN_LONG_DECIMAL;
    static final int CONVERT_TO = 0;
    static final int CAST_TO = 1;
    static final int ASSIGN_TO = 2;
    
    public static String getTypeName(final int n) {
        return Value.NAMES[n + 1];
    }
    
    static void rangeCheck(final long n, final long l, final long n2) {
        if ((n | l) >= 0L && l <= n2 - n) {
            return;
        }
        if (n < 0L || n > n2) {
            throw DbException.getInvalidValueException("offset", n + 1L);
        }
        throw DbException.getInvalidValueException("length", l);
    }
    
    @Override
    public abstract TypeInfo getType();
    
    public abstract int getValueType();
    
    public int getMemory() {
        return 24;
    }
    
    @Override
    public abstract int hashCode();
    
    @Override
    public abstract boolean equals(final Object p0);
    
    public static int getHigherOrder(int n, int n2) {
        if (n == n2) {
            if (n == -1) {
                throw DbException.get(50004, "?, ?");
            }
            return n;
        }
        else {
            if (n < n2) {
                final int n3 = n;
                n = n2;
                n2 = n3;
            }
            if (n == -1) {
                if (n2 == 0) {
                    throw DbException.get(50004, "?, NULL");
                }
                return n2;
            }
            else if (n2 == -1) {
                if (n == 0) {
                    throw DbException.get(50004, "NULL, ?");
                }
                return n;
            }
            else {
                if (n2 == 0) {
                    return n;
                }
                return getHigherOrderKnown(n, n2);
            }
        }
    }
    
    static int getHigherOrderKnown(final int n, final int n2) {
        final byte b = Value.GROUPS[n];
        final byte b2 = Value.GROUPS[n2];
        switch (b) {
            case 3: {
                if (b2 == 2) {
                    throw getDataTypeCombinationException(8, n2);
                }
                break;
            }
            case 4: {
                return getHigherNumeric(n, n2, b2);
            }
            case 5: {
                return getHigherDateTime(n, n2, b2);
            }
            case 6: {
                return getHigherIntervalYearMonth(n, n2, b2);
            }
            case 7: {
                return getHigherIntervalDayTime(n, n2, b2);
            }
            case 8: {
                return getHigherOther(n, n2, b2);
            }
        }
        return n;
    }
    
    private static int getHigherNumeric(final int n, final int n2, final int n3) {
        if (n3 == 4) {
            Label_0099: {
                switch (n) {
                    case 14: {
                        switch (n2) {
                            case 11: {
                                return 15;
                            }
                            case 12:
                            case 13: {
                                return 16;
                            }
                            default: {
                                break Label_0099;
                            }
                        }
                        break;
                    }
                    case 15: {
                        switch (n2) {
                            case 12:
                            case 13: {
                                return 16;
                            }
                            default: {
                                break Label_0099;
                            }
                        }
                        break;
                    }
                }
            }
        }
        else if (n3 == 2) {
            throw getDataTypeCombinationException(n, n2);
        }
        return n;
    }
    
    private static int getHigherDateTime(final int n, final int n2, final int n3) {
        if (n3 == 1) {
            return n;
        }
        if (n3 != 5) {
            throw getDataTypeCombinationException(n, n2);
        }
        switch (n) {
            case 18: {
                if (n2 == 17) {
                    return 20;
                }
                break;
            }
            case 19: {
                if (n2 == 17) {
                    return 21;
                }
                break;
            }
            case 20: {
                if (n2 == 19) {
                    return 21;
                }
                break;
            }
        }
        return n;
    }
    
    private static int getHigherIntervalYearMonth(final int n, final int n2, final int n3) {
        switch (n3) {
            case 6: {
                if (n == 23 && n2 == 22) {
                    return 28;
                }
                return n;
            }
            case 1:
            case 4: {
                return n;
            }
            default: {
                throw getDataTypeCombinationException(n, n2);
            }
        }
    }
    
    private static int getHigherIntervalDayTime(final int n, final int n2, final int n3) {
        switch (n3) {
            case 7: {
                Label_0342: {
                    switch (n) {
                        case 25: {
                            return 29;
                        }
                        case 26: {
                            if (n2 == 24) {
                                return 30;
                            }
                            return 32;
                        }
                        case 27: {
                            if (n2 == 24) {
                                return 31;
                            }
                            if (n2 == 25) {
                                return 33;
                            }
                            return 34;
                        }
                        case 29: {
                            if (n2 == 26) {
                                return 30;
                            }
                            if (n2 == 27) {
                                return 31;
                            }
                            break;
                        }
                        case 30: {
                            if (n2 == 27) {
                                return 31;
                            }
                            break;
                        }
                        case 32: {
                            switch (n2) {
                                case 24:
                                case 29:
                                case 30: {
                                    return 30;
                                }
                                case 27: {
                                    return 33;
                                }
                                case 31: {
                                    return 31;
                                }
                                default: {
                                    break Label_0342;
                                }
                            }
                            break;
                        }
                        case 33: {
                            switch (n2) {
                                case 24:
                                case 29:
                                case 30:
                                case 31: {
                                    return 31;
                                }
                                default: {
                                    break Label_0342;
                                }
                            }
                            break;
                        }
                        case 34: {
                            switch (n2) {
                                case 24:
                                case 29:
                                case 30:
                                case 31: {
                                    return 31;
                                }
                                case 25:
                                case 32:
                                case 33: {
                                    return 33;
                                }
                                default: {
                                    break Label_0342;
                                }
                            }
                            break;
                        }
                    }
                }
                return n;
            }
            case 1:
            case 4: {
                return n;
            }
            default: {
                throw getDataTypeCombinationException(n, n2);
            }
        }
    }
    
    private static int getHigherOther(final int n, final int n2, final int n3) {
        Label_0178: {
            switch (n) {
                case 35: {
                    if (n3 != 2) {
                        throw getDataTypeCombinationException(n, n2);
                    }
                    break;
                }
                case 36: {
                    if (n3 != 1 && (n3 != 4 || n2 > 11)) {
                        throw getDataTypeCombinationException(n, n2);
                    }
                    break;
                }
                case 37: {
                    if (n3 != 1 && n3 != 2) {
                        throw getDataTypeCombinationException(n, n2);
                    }
                    break;
                }
                case 38: {
                    switch (n3) {
                        case 5:
                        case 6:
                        case 7:
                        case 8: {
                            throw getDataTypeCombinationException(n, n2);
                        }
                        default: {
                            break Label_0178;
                        }
                    }
                    break;
                }
                case 39: {
                    switch (n3) {
                        case 1:
                        case 2: {
                            break Label_0178;
                        }
                        case 8: {
                            if (n2 == 35) {
                                break Label_0178;
                            }
                            break;
                        }
                    }
                    throw getDataTypeCombinationException(n, n2);
                }
            }
        }
        return n;
    }
    
    private static DbException getDataTypeCombinationException(final int n, final int n2) {
        return DbException.get(22018, getTypeName(n) + ", " + getTypeName(n2));
    }
    
    static Value cache(final Value value) {
        if (SysProperties.OBJECT_CACHE) {
            final int hashCode = value.hashCode();
            Value[] referent;
            if (Value.softCache == null || (referent = Value.softCache.get()) == null) {
                referent = new Value[SysProperties.OBJECT_CACHE_SIZE];
                Value.softCache = new SoftReference<Value[]>(referent);
            }
            final int n = hashCode & SysProperties.OBJECT_CACHE_SIZE - 1;
            final Value value2 = referent[n];
            if (value2 != null && value2.getValueType() == value.getValueType() && value.equals(value2)) {
                return value2;
            }
            referent[n] = value;
        }
        return value;
    }
    
    public static void clearCache() {
        Value.softCache = null;
    }
    
    public abstract String getString();
    
    public Reader getReader() {
        return new StringReader(this.getString());
    }
    
    public Reader getReader(final long n, final long n2) {
        final String string = this.getString();
        final long n3 = n - 1L;
        rangeCheck(n3, n2, string.length());
        final int beginIndex = (int)n3;
        return new StringReader(string.substring(beginIndex, beginIndex + (int)n2));
    }
    
    public byte[] getBytes() {
        throw this.getDataConversionError(6);
    }
    
    public byte[] getBytesNoCopy() {
        return this.getBytes();
    }
    
    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.getBytesNoCopy());
    }
    
    public InputStream getInputStream(final long n, final long n2) {
        final byte[] bytesNoCopy = this.getBytesNoCopy();
        final long n3 = n - 1L;
        rangeCheck(n3, n2, bytesNoCopy.length);
        return new ByteArrayInputStream(bytesNoCopy, (int)n3, (int)n2);
    }
    
    public boolean getBoolean() {
        return this.convertToBoolean().getBoolean();
    }
    
    public byte getByte() {
        return this.convertToTinyint(null).getByte();
    }
    
    public short getShort() {
        return this.convertToSmallint(null).getShort();
    }
    
    public int getInt() {
        return this.convertToInt(null).getInt();
    }
    
    public long getLong() {
        return this.convertToBigint(null).getLong();
    }
    
    public BigDecimal getBigDecimal() {
        throw this.getDataConversionError(13);
    }
    
    public float getFloat() {
        throw this.getDataConversionError(14);
    }
    
    public double getDouble() {
        throw this.getDataConversionError(15);
    }
    
    public Value add(final Value value) {
        throw this.getUnsupportedExceptionForOperation("+");
    }
    
    public int getSignum() {
        throw this.getUnsupportedExceptionForOperation("SIGNUM");
    }
    
    public Value negate() {
        throw this.getUnsupportedExceptionForOperation("NEG");
    }
    
    public Value subtract(final Value value) {
        throw this.getUnsupportedExceptionForOperation("-");
    }
    
    public Value divide(final Value value, final TypeInfo typeInfo) {
        throw this.getUnsupportedExceptionForOperation("/");
    }
    
    public Value multiply(final Value value) {
        throw this.getUnsupportedExceptionForOperation("*");
    }
    
    public Value modulus(final Value value) {
        throw this.getUnsupportedExceptionForOperation("%");
    }
    
    public final Value convertTo(final int n) {
        return this.convertTo(n, null);
    }
    
    public final Value convertTo(final TypeInfo typeInfo) {
        return this.convertTo(typeInfo, null, 0, null);
    }
    
    public final Value convertTo(final int n, final CastDataProvider castDataProvider) {
        switch (n) {
            case 40: {
                return this.convertToAnyArray(castDataProvider);
            }
            case 41: {
                return this.convertToAnyRow();
            }
            default: {
                return this.convertTo(TypeInfo.getTypeInfo(n), castDataProvider, 0, null);
            }
        }
    }
    
    public final Value convertTo(final TypeInfo typeInfo, final CastDataProvider castDataProvider) {
        return this.convertTo(typeInfo, castDataProvider, 0, null);
    }
    
    public final Value convertTo(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final Object o) {
        return this.convertTo(typeInfo, castDataProvider, 0, o);
    }
    
    public final ValueArray convertToAnyArray(final CastDataProvider castDataProvider) {
        if (this.getValueType() == 40) {
            return (ValueArray)this;
        }
        return ValueArray.get(this.getType(), new Value[] { this }, castDataProvider);
    }
    
    public final ValueRow convertToAnyRow() {
        if (this.getValueType() == 41) {
            return (ValueRow)this;
        }
        return ValueRow.get(new Value[] { this });
    }
    
    public final Value castTo(final TypeInfo typeInfo, final CastDataProvider castDataProvider) {
        return this.convertTo(typeInfo, castDataProvider, 1, null);
    }
    
    public final Value convertForAssignTo(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final Object o) {
        return this.convertTo(typeInfo, castDataProvider, 2, o);
    }
    
    private Value convertTo(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n, final Object o) {
        final int valueType = this.getValueType();
        final int valueType2;
        if (valueType == 0 || (valueType == (valueType2 = typeInfo.getValueType()) && n == 0 && typeInfo.getExtTypeInfo() == null && valueType != 1)) {
            return this;
        }
        switch (valueType2) {
            case 0: {
                return ValueNull.INSTANCE;
            }
            case 1: {
                return this.convertToChar(typeInfo, castDataProvider, n, o);
            }
            case 2: {
                return this.convertToVarchar(typeInfo, castDataProvider, n, o);
            }
            case 3: {
                return this.convertToClob(typeInfo, n, o);
            }
            case 4: {
                return this.convertToVarcharIgnoreCase(typeInfo, n, o);
            }
            case 5: {
                return this.convertToBinary(typeInfo, n, o);
            }
            case 6: {
                return this.convertToVarbinary(typeInfo, n, o);
            }
            case 7: {
                return this.convertToBlob(typeInfo, n, o);
            }
            case 8: {
                return this.convertToBoolean();
            }
            case 9: {
                return this.convertToTinyint(o);
            }
            case 10: {
                return this.convertToSmallint(o);
            }
            case 11: {
                return this.convertToInt(o);
            }
            case 12: {
                return this.convertToBigint(o);
            }
            case 13: {
                return this.convertToNumeric(typeInfo, castDataProvider, n, o);
            }
            case 14: {
                return this.convertToReal();
            }
            case 15: {
                return this.convertToDouble();
            }
            case 16: {
                return this.convertToDecfloat(typeInfo, n);
            }
            case 17: {
                return this.convertToDate(castDataProvider);
            }
            case 18: {
                return this.convertToTime(typeInfo, castDataProvider, n);
            }
            case 19: {
                return this.convertToTimeTimeZone(typeInfo, castDataProvider, n);
            }
            case 20: {
                return this.convertToTimestamp(typeInfo, castDataProvider, n);
            }
            case 21: {
                return this.convertToTimestampTimeZone(typeInfo, castDataProvider, n);
            }
            case 22:
            case 23:
            case 28: {
                return this.convertToIntervalYearMonth(typeInfo, n, o);
            }
            case 24:
            case 25:
            case 26:
            case 27:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return this.convertToIntervalDayTime(typeInfo, n, o);
            }
            case 35: {
                return this.convertToJavaObject(typeInfo, n, o);
            }
            case 36: {
                return this.convertToEnum((ExtTypeInfoEnum)typeInfo.getExtTypeInfo(), castDataProvider);
            }
            case 37: {
                return this.convertToGeometry((ExtTypeInfoGeometry)typeInfo.getExtTypeInfo());
            }
            case 38: {
                return this.convertToJson(typeInfo, n, o);
            }
            case 39: {
                return this.convertToUuid();
            }
            case 40: {
                return this.convertToArray(typeInfo, castDataProvider, n, o);
            }
            case 41: {
                return this.convertToRow(typeInfo, castDataProvider, n, o);
            }
            default: {
                throw this.getDataConversionError(valueType2);
            }
        }
    }
    
    public ValueChar convertToChar() {
        return this.convertToChar(TypeInfo.getTypeInfo(1), null, 0, null);
    }
    
    private ValueChar convertToChar(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n, final Object o) {
        final int valueType = this.getValueType();
        switch (valueType) {
            case 7:
            case 35: {
                throw this.getDataConversionError(typeInfo.getValueType());
            }
            default: {
                String s = this.getString();
                int length;
                final int n2 = length = s.length();
                Label_0252: {
                    if (n == 0) {
                        while (length > 0 && s.charAt(length - 1) == ' ') {
                            --length;
                        }
                    }
                    else {
                        final int convertLongToInt = MathUtils.convertLongToInt(typeInfo.getPrecision());
                        if (castDataProvider == null || castDataProvider.getMode().charPadding == Mode.CharPadding.ALWAYS) {
                            if (length != convertLongToInt) {
                                if (length < convertLongToInt) {
                                    return ValueChar.get(StringUtils.pad(s, convertLongToInt, null, true));
                                }
                                if (n != 1) {
                                    while (s.charAt(--length) == ' ') {
                                        if (length <= convertLongToInt) {
                                            break Label_0252;
                                        }
                                    }
                                    throw this.getValueTooLongException(typeInfo, o);
                                }
                                length = convertLongToInt;
                            }
                        }
                        else {
                            if (n == 1 && length > convertLongToInt) {
                                length = convertLongToInt;
                            }
                            while (length > 0 && s.charAt(length - 1) == ' ') {
                                --length;
                            }
                            if (n == 2 && length > convertLongToInt) {
                                throw this.getValueTooLongException(typeInfo, o);
                            }
                        }
                    }
                }
                if (n2 != length) {
                    s = s.substring(0, length);
                }
                else if (valueType == 1) {
                    return (ValueChar)this;
                }
                return ValueChar.get(s);
            }
        }
    }
    
    private Value convertToVarchar(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n, final Object o) {
        final int valueType = this.getValueType();
        switch (valueType) {
            case 7:
            case 35: {
                throw this.getDataConversionError(typeInfo.getValueType());
            }
            default: {
                if (n != 0) {
                    final String string = this.getString();
                    final int convertLongToInt = MathUtils.convertLongToInt(typeInfo.getPrecision());
                    if (string.length() > convertLongToInt) {
                        if (n != 1) {
                            throw this.getValueTooLongException(typeInfo, o);
                        }
                        return ValueVarchar.get(string.substring(0, convertLongToInt), castDataProvider);
                    }
                }
                return (valueType == 2) ? this : ValueVarchar.get(this.getString(), castDataProvider);
            }
        }
    }
    
    private ValueClob convertToClob(final TypeInfo typeInfo, final int n, final Object o) {
        ValueClob valueClob = null;
        Label_0173: {
            switch (this.getValueType()) {
                case 3: {
                    valueClob = (ValueClob)this;
                    break Label_0173;
                }
                case 35: {
                    throw this.getDataConversionError(typeInfo.getValueType());
                }
                case 7: {
                    final LobData lobData = ((ValueBlob)this).lobData;
                    if (lobData instanceof LobDataInMemory) {
                        final byte[] small = ((LobDataInMemory)lobData).getSmall();
                        byte[] bytes = new String(small, StandardCharsets.UTF_8).getBytes(StandardCharsets.UTF_8);
                        if (Arrays.equals(bytes, small)) {
                            bytes = small;
                        }
                        valueClob = ValueClob.createSmall(bytes);
                        break Label_0173;
                    }
                    if (lobData instanceof LobDataDatabase) {
                        valueClob = lobData.getDataHandler().getLobStorage().createClob(this.getReader(), -1L);
                        break Label_0173;
                    }
                    break;
                }
            }
            valueClob = ValueClob.createSmall(this.getString());
        }
        if (n != 0) {
            if (n == 1) {
                valueClob = valueClob.convertPrecision(typeInfo.getPrecision());
            }
            else if (valueClob.charLength() > typeInfo.getPrecision()) {
                throw valueClob.getValueTooLongException(typeInfo, o);
            }
        }
        return valueClob;
    }
    
    private Value convertToVarcharIgnoreCase(final TypeInfo typeInfo, final int n, final Object o) {
        final int valueType = this.getValueType();
        switch (valueType) {
            case 7:
            case 35: {
                throw this.getDataConversionError(typeInfo.getValueType());
            }
            default: {
                if (n != 0) {
                    final String string = this.getString();
                    final int convertLongToInt = MathUtils.convertLongToInt(typeInfo.getPrecision());
                    if (string.length() > convertLongToInt) {
                        if (n != 1) {
                            throw this.getValueTooLongException(typeInfo, o);
                        }
                        return ValueVarcharIgnoreCase.get(string.substring(0, convertLongToInt));
                    }
                }
                return (valueType == 4) ? this : ValueVarcharIgnoreCase.get(this.getString());
            }
        }
    }
    
    private ValueBinary convertToBinary(final TypeInfo typeInfo, final int n, final Object o) {
        ValueBinary valueBinary;
        if (this.getValueType() == 5) {
            valueBinary = (ValueBinary)this;
        }
        else {
            try {
                valueBinary = ValueBinary.getNoCopy(this.getBytesNoCopy());
            }
            catch (final DbException ex) {
                if (ex.getErrorCode() == 22018) {
                    throw this.getDataConversionError(5);
                }
                throw ex;
            }
        }
        if (n != 0) {
            final byte[] bytesNoCopy = valueBinary.getBytesNoCopy();
            final int length = bytesNoCopy.length;
            final int convertLongToInt = MathUtils.convertLongToInt(typeInfo.getPrecision());
            if (length != convertLongToInt) {
                if (n == 2 && length > convertLongToInt) {
                    throw valueBinary.getValueTooLongException(typeInfo, o);
                }
                valueBinary = ValueBinary.getNoCopy(Arrays.copyOf(bytesNoCopy, convertLongToInt));
            }
        }
        return valueBinary;
    }
    
    private ValueVarbinary convertToVarbinary(final TypeInfo typeInfo, final int n, final Object o) {
        ValueVarbinary valueVarbinary;
        if (this.getValueType() == 6) {
            valueVarbinary = (ValueVarbinary)this;
        }
        else {
            valueVarbinary = ValueVarbinary.getNoCopy(this.getBytesNoCopy());
        }
        if (n != 0) {
            final byte[] bytesNoCopy = valueVarbinary.getBytesNoCopy();
            final int length = bytesNoCopy.length;
            final int convertLongToInt = MathUtils.convertLongToInt(typeInfo.getPrecision());
            if (n == 1) {
                if (length > convertLongToInt) {
                    valueVarbinary = ValueVarbinary.getNoCopy(Arrays.copyOf(bytesNoCopy, convertLongToInt));
                }
            }
            else if (length > convertLongToInt) {
                throw valueVarbinary.getValueTooLongException(typeInfo, o);
            }
        }
        return valueVarbinary;
    }
    
    private ValueBlob convertToBlob(final TypeInfo typeInfo, final int n, final Object o) {
        ValueBlob valueBlob = null;
        Label_0117: {
            switch (this.getValueType()) {
                case 7: {
                    valueBlob = (ValueBlob)this;
                    break Label_0117;
                }
                case 3: {
                    final DataHandler dataHandler = ((ValueLob)this).lobData.getDataHandler();
                    if (dataHandler != null) {
                        valueBlob = dataHandler.getLobStorage().createBlob(this.getInputStream(), -1L);
                        break Label_0117;
                    }
                    break;
                }
            }
            try {
                valueBlob = ValueBlob.createSmall(this.getBytesNoCopy());
            }
            catch (final DbException ex) {
                if (ex.getErrorCode() == 22018) {
                    throw this.getDataConversionError(7);
                }
                throw ex;
            }
        }
        if (n != 0) {
            if (n == 1) {
                valueBlob = valueBlob.convertPrecision(typeInfo.getPrecision());
            }
            else if (valueBlob.octetLength() > typeInfo.getPrecision()) {
                throw valueBlob.getValueTooLongException(typeInfo, o);
            }
        }
        return valueBlob;
    }
    
    public final ValueBoolean convertToBoolean() {
        switch (this.getValueType()) {
            case 8: {
                return (ValueBoolean)this;
            }
            case 1:
            case 2:
            case 4: {
                return ValueBoolean.get(this.getBoolean());
            }
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16: {
                return ValueBoolean.get(this.getSignum() != 0);
            }
            default: {
                throw this.getDataConversionError(8);
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
    }
    
    public final ValueTinyint convertToTinyint(final Object o) {
        switch (this.getValueType()) {
            case 9: {
                return (ValueTinyint)this;
            }
            case 1:
            case 2:
            case 4:
            case 8: {
                return ValueTinyint.get(this.getByte());
            }
            case 10:
            case 11:
            case 36: {
                return ValueTinyint.get(convertToByte(this.getInt(), o));
            }
            case 12:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return ValueTinyint.get(convertToByte(this.getLong(), o));
            }
            case 13:
            case 16: {
                return ValueTinyint.get(convertToByte(convertToLong(this.getBigDecimal(), o), o));
            }
            case 14:
            case 15: {
                return ValueTinyint.get(convertToByte(convertToLong(this.getDouble(), o), o));
            }
            case 5:
            case 6: {
                final byte[] bytesNoCopy = this.getBytesNoCopy();
                if (bytesNoCopy.length == 1) {
                    return ValueTinyint.get(bytesNoCopy[0]);
                }
                break;
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        throw this.getDataConversionError(9);
    }
    
    public final ValueSmallint convertToSmallint(final Object o) {
        switch (this.getValueType()) {
            case 10: {
                return (ValueSmallint)this;
            }
            case 1:
            case 2:
            case 4:
            case 8:
            case 9: {
                return ValueSmallint.get(this.getShort());
            }
            case 11:
            case 36: {
                return ValueSmallint.get(convertToShort(this.getInt(), o));
            }
            case 12:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return ValueSmallint.get(convertToShort(this.getLong(), o));
            }
            case 13:
            case 16: {
                return ValueSmallint.get(convertToShort(convertToLong(this.getBigDecimal(), o), o));
            }
            case 14:
            case 15: {
                return ValueSmallint.get(convertToShort(convertToLong(this.getDouble(), o), o));
            }
            case 5:
            case 6: {
                final byte[] bytesNoCopy = this.getBytesNoCopy();
                if (bytesNoCopy.length == 2) {
                    return ValueSmallint.get((short)((bytesNoCopy[0] << 8) + (bytesNoCopy[1] & 0xFF)));
                }
                break;
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        throw this.getDataConversionError(10);
    }
    
    public final ValueInteger convertToInt(final Object o) {
        switch (this.getValueType()) {
            case 11: {
                return (ValueInteger)this;
            }
            case 1:
            case 2:
            case 4:
            case 8:
            case 9:
            case 10:
            case 36: {
                return ValueInteger.get(this.getInt());
            }
            case 12:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return ValueInteger.get(convertToInt(this.getLong(), o));
            }
            case 13:
            case 16: {
                return ValueInteger.get(convertToInt(convertToLong(this.getBigDecimal(), o), o));
            }
            case 14:
            case 15: {
                return ValueInteger.get(convertToInt(convertToLong(this.getDouble(), o), o));
            }
            case 5:
            case 6: {
                final byte[] bytesNoCopy = this.getBytesNoCopy();
                if (bytesNoCopy.length == 4) {
                    return ValueInteger.get(Bits.readInt(bytesNoCopy, 0));
                }
                break;
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        throw this.getDataConversionError(11);
    }
    
    public final ValueBigint convertToBigint(final Object o) {
        switch (this.getValueType()) {
            case 12: {
                return (ValueBigint)this;
            }
            case 1:
            case 2:
            case 4:
            case 8:
            case 9:
            case 10:
            case 11:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36: {
                return ValueBigint.get(this.getLong());
            }
            case 13:
            case 16: {
                return ValueBigint.get(convertToLong(this.getBigDecimal(), o));
            }
            case 14:
            case 15: {
                return ValueBigint.get(convertToLong(this.getDouble(), o));
            }
            case 5:
            case 6: {
                final byte[] bytesNoCopy = this.getBytesNoCopy();
                if (bytesNoCopy.length == 8) {
                    return ValueBigint.get(Bits.readLong(bytesNoCopy, 0));
                }
                break;
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        throw this.getDataConversionError(12);
    }
    
    private ValueNumeric convertToNumeric(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n, final Object o) {
        ValueNumeric value = null;
        switch (this.getValueType()) {
            case 13: {
                value = (ValueNumeric)this;
                break;
            }
            case 8: {
                value = (this.getBoolean() ? ValueNumeric.ONE : ValueNumeric.ZERO);
                break;
            }
            default: {
                BigDecimal bigDecimal = this.getBigDecimal();
                final int scale = typeInfo.getScale();
                final int scale2 = bigDecimal.scale();
                if (scale2 < 0 || scale2 > 100000 || (n != 0 && scale2 != scale && (scale2 >= scale || !castDataProvider.getMode().convertOnlyToSmallerScale))) {
                    bigDecimal = ValueNumeric.setScale(bigDecimal, scale);
                }
                if (n != 0 && bigDecimal.precision() > typeInfo.getPrecision() - scale + bigDecimal.scale()) {
                    throw this.getValueTooLongException(typeInfo, o);
                }
                return ValueNumeric.get(bigDecimal);
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        if (n != 0) {
            final int scale3 = typeInfo.getScale();
            final BigDecimal bigDecimal2 = value.getBigDecimal();
            final int scale4 = bigDecimal2.scale();
            if (scale4 != scale3 && (scale4 >= scale3 || !castDataProvider.getMode().convertOnlyToSmallerScale)) {
                value = ValueNumeric.get(ValueNumeric.setScale(bigDecimal2, scale3));
            }
            final BigDecimal bigDecimal3 = value.getBigDecimal();
            if (bigDecimal3.precision() > typeInfo.getPrecision() - scale3 + bigDecimal3.scale()) {
                throw value.getValueTooLongException(typeInfo, o);
            }
        }
        return value;
    }
    
    public final ValueReal convertToReal() {
        switch (this.getValueType()) {
            case 14: {
                return (ValueReal)this;
            }
            case 8: {
                return this.getBoolean() ? ValueReal.ONE : ValueReal.ZERO;
            }
            default: {
                return ValueReal.get(this.getFloat());
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
    }
    
    public final ValueDouble convertToDouble() {
        switch (this.getValueType()) {
            case 15: {
                return (ValueDouble)this;
            }
            case 8: {
                return this.getBoolean() ? ValueDouble.ONE : ValueDouble.ZERO;
            }
            default: {
                return ValueDouble.get(this.getDouble());
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
    }
    
    private ValueDecfloat convertToDecfloat(final TypeInfo typeInfo, final int n) {
        ValueDecfloat valueDecfloat = null;
        switch (this.getValueType()) {
            case 16: {
                valueDecfloat = (ValueDecfloat)this;
                if (valueDecfloat.value == null) {
                    return valueDecfloat;
                }
                break;
            }
            case 1:
            case 2:
            case 4: {
                final String trim = this.getString().trim();
                try {
                    valueDecfloat = ValueDecfloat.get(new BigDecimal(trim));
                    break;
                }
                catch (final NumberFormatException ex) {
                    final String s = trim;
                    switch (s) {
                        case "-Infinity": {
                            return ValueDecfloat.NEGATIVE_INFINITY;
                        }
                        case "Infinity":
                        case "+Infinity": {
                            return ValueDecfloat.POSITIVE_INFINITY;
                        }
                        case "NaN":
                        case "-NaN":
                        case "+NaN": {
                            return ValueDecfloat.NAN;
                        }
                        default: {
                            throw this.getDataConversionError(16);
                        }
                    }
                }
            }
            case 8: {
                valueDecfloat = (this.getBoolean() ? ValueDecfloat.ONE : ValueDecfloat.ZERO);
                break;
            }
            case 14: {
                final float float1 = this.getFloat();
                if (Float.isFinite(float1)) {
                    valueDecfloat = ValueDecfloat.get(new BigDecimal(Float.toString(float1)));
                    break;
                }
                if (float1 == Float.POSITIVE_INFINITY) {
                    return ValueDecfloat.POSITIVE_INFINITY;
                }
                if (float1 == Float.NEGATIVE_INFINITY) {
                    return ValueDecfloat.NEGATIVE_INFINITY;
                }
                return ValueDecfloat.NAN;
            }
            case 15: {
                final double double1 = this.getDouble();
                if (Double.isFinite(double1)) {
                    valueDecfloat = ValueDecfloat.get(new BigDecimal(Double.toString(double1)));
                    break;
                }
                if (double1 == Double.POSITIVE_INFINITY) {
                    return ValueDecfloat.POSITIVE_INFINITY;
                }
                if (double1 == Double.NEGATIVE_INFINITY) {
                    return ValueDecfloat.NEGATIVE_INFINITY;
                }
                return ValueDecfloat.NAN;
            }
            default: {
                try {
                    valueDecfloat = ValueDecfloat.get(this.getBigDecimal());
                    break;
                }
                catch (final DbException ex2) {
                    if (ex2.getErrorCode() == 22018) {
                        throw this.getDataConversionError(16);
                    }
                    throw ex2;
                }
                throw DbException.getInternalError();
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        if (n != 0) {
            final BigDecimal value = valueDecfloat.value;
            final int precision = value.precision();
            final int n3 = (int)typeInfo.getPrecision();
            if (precision > n3) {
                valueDecfloat = ValueDecfloat.get(value.setScale(value.scale() - precision + n3, RoundingMode.HALF_UP));
            }
        }
        return valueDecfloat;
    }
    
    public final ValueDate convertToDate(final CastDataProvider castDataProvider) {
        switch (this.getValueType()) {
            case 17: {
                return (ValueDate)this;
            }
            case 20: {
                return ValueDate.fromDateValue(((ValueTimestamp)this).getDateValue());
            }
            case 21: {
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)this;
                final long epochSeconds = DateTimeUtils.getEpochSeconds(valueTimestampTimeZone.getDateValue(), valueTimestampTimeZone.getTimeNanos(), valueTimestampTimeZone.getTimeZoneOffsetSeconds());
                return ValueDate.fromDateValue(DateTimeUtils.dateValueFromLocalSeconds(epochSeconds + castDataProvider.currentTimeZone().getTimeZoneOffsetUTC(epochSeconds)));
            }
            case 1:
            case 2:
            case 4: {
                return ValueDate.parse(this.getString().trim());
            }
            default: {
                throw this.getDataConversionError(17);
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
    }
    
    private ValueTime convertToTime(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n) {
        ValueTime valueTime = null;
        switch (this.getValueType()) {
            case 18: {
                valueTime = (ValueTime)this;
                break;
            }
            case 19: {
                valueTime = ValueTime.fromNanos(this.getLocalTimeNanos(castDataProvider));
                break;
            }
            case 20: {
                valueTime = ValueTime.fromNanos(((ValueTimestamp)this).getTimeNanos());
                break;
            }
            case 21: {
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)this;
                final long timeNanos = valueTimestampTimeZone.getTimeNanos();
                final long epochSeconds = DateTimeUtils.getEpochSeconds(valueTimestampTimeZone.getDateValue(), timeNanos, valueTimestampTimeZone.getTimeZoneOffsetSeconds());
                valueTime = ValueTime.fromNanos(DateTimeUtils.nanosFromLocalSeconds(epochSeconds + castDataProvider.currentTimeZone().getTimeZoneOffsetUTC(epochSeconds)) + timeNanos % 1000000000L);
                break;
            }
            case 1:
            case 2:
            case 4: {
                valueTime = ValueTime.parse(this.getString().trim());
                break;
            }
            default: {
                throw this.getDataConversionError(18);
            }
        }
        if (n != 0) {
            final int scale = typeInfo.getScale();
            if (scale < 9) {
                final long nanos = valueTime.getNanos();
                final long convertScale = DateTimeUtils.convertScale(nanos, scale, 86400000000000L);
                if (convertScale != nanos) {
                    valueTime = ValueTime.fromNanos(convertScale);
                }
            }
        }
        return valueTime;
    }
    
    private ValueTimeTimeZone convertToTimeTimeZone(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n) {
        ValueTimeTimeZone valueTimeTimeZone = null;
        switch (this.getValueType()) {
            case 19: {
                valueTimeTimeZone = (ValueTimeTimeZone)this;
                break;
            }
            case 18: {
                valueTimeTimeZone = ValueTimeTimeZone.fromNanos(((ValueTime)this).getNanos(), castDataProvider.currentTimestamp().getTimeZoneOffsetSeconds());
                break;
            }
            case 20: {
                final ValueTimestamp valueTimestamp = (ValueTimestamp)this;
                final long timeNanos = valueTimestamp.getTimeNanos();
                valueTimeTimeZone = ValueTimeTimeZone.fromNanos(timeNanos, castDataProvider.currentTimeZone().getTimeZoneOffsetLocal(valueTimestamp.getDateValue(), timeNanos));
                break;
            }
            case 21: {
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)this;
                valueTimeTimeZone = ValueTimeTimeZone.fromNanos(valueTimestampTimeZone.getTimeNanos(), valueTimestampTimeZone.getTimeZoneOffsetSeconds());
                break;
            }
            case 1:
            case 2:
            case 4: {
                valueTimeTimeZone = ValueTimeTimeZone.parse(this.getString().trim());
                break;
            }
            default: {
                throw this.getDataConversionError(19);
            }
        }
        if (n != 0) {
            final int scale = typeInfo.getScale();
            if (scale < 9) {
                final long nanos = valueTimeTimeZone.getNanos();
                final long convertScale = DateTimeUtils.convertScale(nanos, scale, 86400000000000L);
                if (convertScale != nanos) {
                    valueTimeTimeZone = ValueTimeTimeZone.fromNanos(convertScale, valueTimeTimeZone.getTimeZoneOffsetSeconds());
                }
            }
        }
        return valueTimeTimeZone;
    }
    
    private ValueTimestamp convertToTimestamp(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n) {
        ValueTimestamp valueTimestamp = null;
        switch (this.getValueType()) {
            case 20: {
                valueTimestamp = (ValueTimestamp)this;
                break;
            }
            case 18: {
                valueTimestamp = ValueTimestamp.fromDateValueAndNanos(castDataProvider.currentTimestamp().getDateValue(), ((ValueTime)this).getNanos());
                break;
            }
            case 19: {
                valueTimestamp = ValueTimestamp.fromDateValueAndNanos(castDataProvider.currentTimestamp().getDateValue(), this.getLocalTimeNanos(castDataProvider));
                break;
            }
            case 17: {
                return ValueTimestamp.fromDateValueAndNanos(((ValueDate)this).getDateValue(), 0L);
            }
            case 21: {
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)this;
                final long timeNanos = valueTimestampTimeZone.getTimeNanos();
                final long epochSeconds = DateTimeUtils.getEpochSeconds(valueTimestampTimeZone.getDateValue(), timeNanos, valueTimestampTimeZone.getTimeZoneOffsetSeconds());
                final long n2 = epochSeconds + castDataProvider.currentTimeZone().getTimeZoneOffsetUTC(epochSeconds);
                valueTimestamp = ValueTimestamp.fromDateValueAndNanos(DateTimeUtils.dateValueFromLocalSeconds(n2), DateTimeUtils.nanosFromLocalSeconds(n2) + timeNanos % 1000000000L);
                break;
            }
            case 1:
            case 2:
            case 4: {
                valueTimestamp = ValueTimestamp.parse(this.getString().trim(), castDataProvider);
                break;
            }
            default: {
                throw this.getDataConversionError(20);
            }
        }
        if (n != 0) {
            final int scale = typeInfo.getScale();
            if (scale < 9) {
                long n3 = valueTimestamp.getDateValue();
                final long timeNanos2 = valueTimestamp.getTimeNanos();
                long convertScale = DateTimeUtils.convertScale(timeNanos2, scale, (n3 == 512000000415L) ? 86400000000000L : Long.MAX_VALUE);
                if (convertScale != timeNanos2) {
                    if (convertScale >= 86400000000000L) {
                        convertScale -= 86400000000000L;
                        n3 = DateTimeUtils.incrementDateValue(n3);
                    }
                    valueTimestamp = ValueTimestamp.fromDateValueAndNanos(n3, convertScale);
                }
            }
        }
        return valueTimestamp;
    }
    
    private long getLocalTimeNanos(final CastDataProvider castDataProvider) {
        final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)this;
        return DateTimeUtils.normalizeNanosOfDay(valueTimeTimeZone.getNanos() + (valueTimeTimeZone.getTimeZoneOffsetSeconds() - castDataProvider.currentTimestamp().getTimeZoneOffsetSeconds()) * 86400000000000L);
    }
    
    private ValueTimestampTimeZone convertToTimestampTimeZone(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n) {
        ValueTimestampTimeZone valueTimestampTimeZone = null;
        switch (this.getValueType()) {
            case 21: {
                valueTimestampTimeZone = (ValueTimestampTimeZone)this;
                break;
            }
            case 18: {
                final long dateValue = castDataProvider.currentTimestamp().getDateValue();
                final long nanos = ((ValueTime)this).getNanos();
                valueTimestampTimeZone = ValueTimestampTimeZone.fromDateValueAndNanos(dateValue, nanos, castDataProvider.currentTimeZone().getTimeZoneOffsetLocal(dateValue, nanos));
                break;
            }
            case 19: {
                final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)this;
                valueTimestampTimeZone = ValueTimestampTimeZone.fromDateValueAndNanos(castDataProvider.currentTimestamp().getDateValue(), valueTimeTimeZone.getNanos(), valueTimeTimeZone.getTimeZoneOffsetSeconds());
                break;
            }
            case 17: {
                final long dateValue2 = ((ValueDate)this).getDateValue();
                return ValueTimestampTimeZone.fromDateValueAndNanos(dateValue2, 0L, castDataProvider.currentTimeZone().getTimeZoneOffsetLocal(dateValue2, 0L));
            }
            case 20: {
                final ValueTimestamp valueTimestamp = (ValueTimestamp)this;
                final long dateValue3 = valueTimestamp.getDateValue();
                final long timeNanos = valueTimestamp.getTimeNanos();
                valueTimestampTimeZone = ValueTimestampTimeZone.fromDateValueAndNanos(dateValue3, timeNanos, castDataProvider.currentTimeZone().getTimeZoneOffsetLocal(dateValue3, timeNanos));
                break;
            }
            case 1:
            case 2:
            case 4: {
                valueTimestampTimeZone = ValueTimestampTimeZone.parse(this.getString().trim(), castDataProvider);
                break;
            }
            default: {
                throw this.getDataConversionError(21);
            }
        }
        if (n != 0) {
            final int scale = typeInfo.getScale();
            if (scale < 9) {
                long n2 = valueTimestampTimeZone.getDateValue();
                final long timeNanos2 = valueTimestampTimeZone.getTimeNanos();
                long convertScale = DateTimeUtils.convertScale(timeNanos2, scale, (n2 == 512000000415L) ? 86400000000000L : Long.MAX_VALUE);
                if (convertScale != timeNanos2) {
                    if (convertScale >= 86400000000000L) {
                        convertScale -= 86400000000000L;
                        n2 = DateTimeUtils.incrementDateValue(n2);
                    }
                    valueTimestampTimeZone = ValueTimestampTimeZone.fromDateValueAndNanos(n2, convertScale, valueTimestampTimeZone.getTimeZoneOffsetSeconds());
                }
            }
        }
        return valueTimestampTimeZone;
    }
    
    private ValueInterval convertToIntervalYearMonth(final TypeInfo typeInfo, final int n, final Object o) {
        final ValueInterval convertToIntervalYearMonth = this.convertToIntervalYearMonth(typeInfo.getValueType(), o);
        if (n != 0 && !convertToIntervalYearMonth.checkPrecision(typeInfo.getPrecision())) {
            throw convertToIntervalYearMonth.getValueTooLongException(typeInfo, o);
        }
        return convertToIntervalYearMonth;
    }
    
    private ValueInterval convertToIntervalYearMonth(final int n, final Object o) {
        long n2 = 0L;
        switch (this.getValueType()) {
            case 9:
            case 10:
            case 11: {
                n2 = this.getInt();
                break;
            }
            case 12: {
                n2 = this.getLong();
                break;
            }
            case 14:
            case 15: {
                if (n == 28) {
                    return IntervalUtils.intervalFromAbsolute(IntervalQualifier.YEAR_TO_MONTH, this.getBigDecimal().multiply(BigDecimal.valueOf(12L)).setScale(0, RoundingMode.HALF_UP).toBigInteger());
                }
                n2 = convertToLong(this.getDouble(), o);
                break;
            }
            case 13:
            case 16: {
                if (n == 28) {
                    return IntervalUtils.intervalFromAbsolute(IntervalQualifier.YEAR_TO_MONTH, this.getBigDecimal().multiply(BigDecimal.valueOf(12L)).setScale(0, RoundingMode.HALF_UP).toBigInteger());
                }
                n2 = convertToLong(this.getBigDecimal(), o);
                break;
            }
            case 1:
            case 2:
            case 4: {
                final String string = this.getString();
                try {
                    return (ValueInterval)IntervalUtils.parseFormattedInterval(IntervalQualifier.valueOf(n - 22), string).convertTo(n);
                }
                catch (final Exception ex) {
                    throw DbException.get(22007, ex, "INTERVAL", string);
                }
            }
            case 22:
            case 23:
            case 28: {
                return IntervalUtils.intervalFromAbsolute(IntervalQualifier.valueOf(n - 22), IntervalUtils.intervalToAbsolute((ValueInterval)this));
            }
            default: {
                throw this.getDataConversionError(n);
            }
        }
        boolean b = false;
        if (n2 < 0L) {
            b = true;
            n2 = -n2;
        }
        return ValueInterval.from(IntervalQualifier.valueOf(n - 22), b, n2, 0L);
    }
    
    private ValueInterval convertToIntervalDayTime(final TypeInfo typeInfo, final int n, final Object o) {
        ValueInterval valueInterval = this.convertToIntervalDayTime(typeInfo.getValueType(), o);
        if (n != 0) {
            valueInterval = valueInterval.setPrecisionAndScale(typeInfo, o);
        }
        return valueInterval;
    }
    
    private ValueInterval convertToIntervalDayTime(final int n, final Object o) {
        long n2 = 0L;
        switch (this.getValueType()) {
            case 9:
            case 10:
            case 11: {
                n2 = this.getInt();
                break;
            }
            case 12: {
                n2 = this.getLong();
                break;
            }
            case 14:
            case 15: {
                if (n > 26) {
                    return this.convertToIntervalDayTime(this.getBigDecimal(), n);
                }
                n2 = convertToLong(this.getDouble(), o);
                break;
            }
            case 13:
            case 16: {
                if (n > 26) {
                    return this.convertToIntervalDayTime(this.getBigDecimal(), n);
                }
                n2 = convertToLong(this.getBigDecimal(), o);
                break;
            }
            case 1:
            case 2:
            case 4: {
                final String string = this.getString();
                try {
                    return (ValueInterval)IntervalUtils.parseFormattedInterval(IntervalQualifier.valueOf(n - 22), string).convertTo(n);
                }
                catch (final Exception ex) {
                    throw DbException.get(22007, ex, "INTERVAL", string);
                }
            }
            case 24:
            case 25:
            case 26:
            case 27:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                return IntervalUtils.intervalFromAbsolute(IntervalQualifier.valueOf(n - 22), IntervalUtils.intervalToAbsolute((ValueInterval)this));
            }
            default: {
                throw this.getDataConversionError(n);
            }
        }
        boolean b = false;
        if (n2 < 0L) {
            b = true;
            n2 = -n2;
        }
        return ValueInterval.from(IntervalQualifier.valueOf(n - 22), b, n2, 0L);
    }
    
    private ValueInterval convertToIntervalDayTime(final BigDecimal bigDecimal, final int n) {
        long val = 0L;
        switch (n) {
            case 27: {
                val = 1000000000L;
                break;
            }
            case 29:
            case 30:
            case 31: {
                val = 86400000000000L;
                break;
            }
            case 32:
            case 33: {
                val = 3600000000000L;
                break;
            }
            case 34: {
                val = 60000000000L;
                break;
            }
            default: {
                throw this.getDataConversionError(n);
            }
        }
        return IntervalUtils.intervalFromAbsolute(IntervalQualifier.valueOf(n - 22), bigDecimal.multiply(BigDecimal.valueOf(val)).setScale(0, RoundingMode.HALF_UP).toBigInteger());
    }
    
    public final ValueJavaObject convertToJavaObject(final TypeInfo typeInfo, final int n, final Object o) {
        ValueJavaObject noCopy = null;
        switch (this.getValueType()) {
            case 35: {
                noCopy = (ValueJavaObject)this;
                break;
            }
            case 5:
            case 6:
            case 7: {
                noCopy = ValueJavaObject.getNoCopy(this.getBytesNoCopy());
                break;
            }
            default: {
                throw this.getDataConversionError(35);
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        if (n != 0 && noCopy.getBytesNoCopy().length > typeInfo.getPrecision()) {
            throw noCopy.getValueTooLongException(typeInfo, o);
        }
        return noCopy;
    }
    
    public final ValueEnum convertToEnum(final ExtTypeInfoEnum extTypeInfoEnum, final CastDataProvider castDataProvider) {
        switch (this.getValueType()) {
            case 36: {
                final ValueEnum valueEnum = (ValueEnum)this;
                if (extTypeInfoEnum.equals(valueEnum.getEnumerators())) {
                    return valueEnum;
                }
                return extTypeInfoEnum.getValue(valueEnum.getString(), castDataProvider);
            }
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 16: {
                return extTypeInfoEnum.getValue(this.getInt(), castDataProvider);
            }
            case 1:
            case 2:
            case 4: {
                return extTypeInfoEnum.getValue(this.getString(), castDataProvider);
            }
            default: {
                throw this.getDataConversionError(36);
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
    }
    
    public final ValueGeometry convertToGeometry(final ExtTypeInfoGeometry extTypeInfoGeometry) {
        ValueGeometry valueGeometry = null;
        switch (this.getValueType()) {
            case 37: {
                valueGeometry = (ValueGeometry)this;
                break;
            }
            case 5:
            case 6:
            case 7: {
                valueGeometry = ValueGeometry.getFromEWKB(this.getBytesNoCopy());
                break;
            }
            case 38: {
                int intValue = 0;
                if (extTypeInfoGeometry != null) {
                    final Integer srid = extTypeInfoGeometry.getSrid();
                    if (srid != null) {
                        intValue = srid;
                    }
                }
                try {
                    valueGeometry = ValueGeometry.get(GeoJsonUtils.geoJsonToEwkb(this.getBytesNoCopy(), intValue));
                    break;
                }
                catch (final RuntimeException ex) {
                    throw DbException.get(22018, this.getTraceSQL());
                }
            }
            case 1:
            case 2:
            case 3:
            case 4: {
                valueGeometry = ValueGeometry.get(this.getString());
                break;
            }
            default: {
                throw this.getDataConversionError(37);
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
        if (extTypeInfoGeometry != null) {
            final int type = extTypeInfoGeometry.getType();
            final Integer srid2 = extTypeInfoGeometry.getSrid();
            if ((type != 0 && valueGeometry.getTypeAndDimensionSystem() != type) || (srid2 != null && valueGeometry.getSRID() != srid2)) {
                final StringBuilder append = ExtTypeInfoGeometry.toSQL(new StringBuilder(), valueGeometry.getTypeAndDimensionSystem(), valueGeometry.getSRID()).append(" -> ");
                extTypeInfoGeometry.getSQL(append, 3);
                throw DbException.get(22018, append.toString());
            }
        }
        return valueGeometry;
    }
    
    private ValueJson convertToJson(final TypeInfo typeInfo, final int n, final Object o) {
        ValueJson valueJson = null;
        switch (this.getValueType()) {
            case 38: {
                valueJson = (ValueJson)this;
                break;
            }
            case 8: {
                valueJson = ValueJson.get(this.getBoolean());
                break;
            }
            case 9:
            case 10:
            case 11: {
                valueJson = ValueJson.get(this.getInt());
                break;
            }
            case 12: {
                valueJson = ValueJson.get(this.getLong());
                break;
            }
            case 13:
            case 14:
            case 15:
            case 16: {
                valueJson = ValueJson.get(this.getBigDecimal());
                break;
            }
            case 5:
            case 6:
            case 7: {
                valueJson = ValueJson.fromJson(this.getBytesNoCopy());
                break;
            }
            case 1:
            case 2:
            case 3:
            case 4:
            case 17:
            case 18:
            case 19:
            case 36:
            case 39: {
                valueJson = ValueJson.get(this.getString());
                break;
            }
            case 20: {
                valueJson = ValueJson.get(((ValueTimestamp)this).getISOString());
                break;
            }
            case 21: {
                valueJson = ValueJson.get(((ValueTimestampTimeZone)this).getISOString());
                break;
            }
            case 37: {
                final ValueGeometry valueGeometry = (ValueGeometry)this;
                valueJson = ValueJson.getInternal(GeoJsonUtils.ewkbToGeoJson(valueGeometry.getBytesNoCopy(), valueGeometry.getDimensionSystem()));
                break;
            }
            case 40: {
                final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(91);
                final Value[] list = ((ValueArray)this).getList();
                for (int length = list.length, i = 0; i < length; ++i) {
                    JsonConstructorUtils.jsonArrayAppend(byteArrayOutputStream, list[i], 0);
                }
                byteArrayOutputStream.write(93);
                valueJson = ValueJson.getInternal(byteArrayOutputStream.toByteArray());
                break;
            }
            default: {
                throw this.getDataConversionError(38);
            }
        }
        if (n != 0 && valueJson.getBytesNoCopy().length > typeInfo.getPrecision()) {
            throw valueJson.getValueTooLongException(typeInfo, o);
        }
        return valueJson;
    }
    
    public final ValueUuid convertToUuid() {
        switch (this.getValueType()) {
            case 39: {
                return (ValueUuid)this;
            }
            case 5:
            case 6: {
                return ValueUuid.get(this.getBytesNoCopy());
            }
            case 35: {
                return JdbcUtils.deserializeUuid(this.getBytesNoCopy());
            }
            case 1:
            case 2:
            case 4: {
                return ValueUuid.get(this.getString());
            }
            default: {
                throw this.getDataConversionError(39);
            }
            case 0: {
                throw DbException.getInternalError();
            }
        }
    }
    
    private ValueArray convertToArray(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n, final Object o) {
        final TypeInfo typeInfo2 = (TypeInfo)typeInfo.getExtTypeInfo();
        final int valueType = this.getValueType();
        ValueArray valueArray;
        if (valueType == 40) {
            valueArray = (ValueArray)this;
        }
        else {
            Value[] array = null;
            switch (valueType) {
                case 7: {
                    array = new Value[] { ValueVarbinary.get(this.getBytesNoCopy()) };
                    break;
                }
                case 3: {
                    array = new Value[] { ValueVarchar.get(this.getString()) };
                    break;
                }
                default: {
                    array = new Value[] { this };
                    break;
                }
            }
            valueArray = ValueArray.get(array, castDataProvider);
        }
        if (typeInfo2 != null) {
            final Value[] list = valueArray.getList();
            for (int length = list.length, i = 0; i < length; ++i) {
                final Value value = list[i];
                final Value convertTo = value.convertTo(typeInfo2, castDataProvider, n, o);
                if (value != convertTo) {
                    final Value[] array2 = new Value[length];
                    System.arraycopy(list, 0, array2, 0, i);
                    array2[i] = convertTo;
                    while (++i < length) {
                        array2[i] = list[i].convertTo(typeInfo2, castDataProvider, n, o);
                    }
                    valueArray = ValueArray.get(typeInfo2, array2, castDataProvider);
                    break;
                }
            }
        }
        if (n != 0) {
            final Value[] list2 = valueArray.getList();
            final int length2 = list2.length;
            if (n == 1) {
                final int convertLongToInt = MathUtils.convertLongToInt(typeInfo.getPrecision());
                if (length2 > convertLongToInt) {
                    valueArray = ValueArray.get(valueArray.getComponentType(), Arrays.copyOf(list2, convertLongToInt), castDataProvider);
                }
            }
            else if (length2 > typeInfo.getPrecision()) {
                throw valueArray.getValueTooLongException(typeInfo, o);
            }
        }
        return valueArray;
    }
    
    private Value convertToRow(final TypeInfo typeInfo, final CastDataProvider castDataProvider, final int n, final Object o) {
        ValueRow valueRow;
        if (this.getValueType() == 41) {
            valueRow = (ValueRow)this;
        }
        else {
            valueRow = ValueRow.get(new Value[] { this });
        }
        final ExtTypeInfoRow extTypeInfoRow = (ExtTypeInfoRow)typeInfo.getExtTypeInfo();
        if (extTypeInfoRow != null) {
            final Value[] list = valueRow.getList();
            final int length = list.length;
            final Set<Map.Entry<String, TypeInfo>> fields = extTypeInfoRow.getFields();
            if (length != fields.size()) {
                throw this.getDataConversionError(typeInfo);
            }
            final Iterator<Map.Entry<String, TypeInfo>> iterator = fields.iterator();
            for (int i = 0; i < length; ++i) {
                final Value value = list[i];
                final TypeInfo typeInfo2 = ((Map.Entry<K, TypeInfo>)iterator.next()).getValue();
                final Value convertTo = value.convertTo(typeInfo2, castDataProvider, n, o);
                if (value != convertTo) {
                    final Value[] array = new Value[length];
                    System.arraycopy(list, 0, array, 0, i);
                    array[i] = convertTo;
                    while (++i < length) {
                        array[i] = list[i].convertTo(typeInfo2, castDataProvider, n, o);
                    }
                    valueRow = ValueRow.get(typeInfo, array);
                    break;
                }
            }
        }
        return valueRow;
    }
    
    final DbException getDataConversionError(final int n) {
        throw DbException.get(22018, getTypeName(this.getValueType()) + " to " + getTypeName(n));
    }
    
    final DbException getDataConversionError(final TypeInfo typeInfo) {
        throw DbException.get(22018, getTypeName(this.getValueType()) + " to " + typeInfo.getTraceSQL());
    }
    
    final DbException getValueTooLongException(final TypeInfo typeInfo, final Object obj) {
        final StringBuilder sb = new StringBuilder();
        if (obj != null) {
            sb.append(obj).append(' ');
        }
        typeInfo.getSQL(sb, 3);
        return DbException.getValueTooLongException(sb.toString(), this.getTraceSQL(), this.getType().getPrecision());
    }
    
    public abstract int compareTypeSafe(final Value p0, final CompareMode p1, final CastDataProvider p2);
    
    public final int compareTo(final Value value, final CastDataProvider castDataProvider, final CompareMode compareMode) {
        if (this == value) {
            return 0;
        }
        if (this == ValueNull.INSTANCE) {
            return -1;
        }
        if (value == ValueNull.INSTANCE) {
            return 1;
        }
        return this.compareToNotNullable(value, castDataProvider, compareMode);
    }
    
    private int compareToNotNullable(Value value, final CastDataProvider castDataProvider, final CompareMode compareMode) {
        Value value2 = this;
        final int valueType = value2.getValueType();
        final int valueType2 = value.getValueType();
        if (valueType != valueType2 || valueType == 36) {
            int higherOrder = getHigherOrder(valueType, valueType2);
            if (higherOrder == 36) {
                final ExtTypeInfoEnum enumeratorsForBinaryOperation = ExtTypeInfoEnum.getEnumeratorsForBinaryOperation(value2, value);
                value2 = value2.convertToEnum(enumeratorsForBinaryOperation, castDataProvider);
                value = value.convertToEnum(enumeratorsForBinaryOperation, castDataProvider);
            }
            else {
                if (higherOrder <= 7) {
                    if (higherOrder <= 3) {
                        if (valueType == 1 || valueType2 == 1) {
                            higherOrder = 1;
                        }
                    }
                    else if (higherOrder >= 5 && (valueType == 5 || valueType2 == 5)) {
                        higherOrder = 5;
                    }
                }
                value2 = value2.convertTo(higherOrder, castDataProvider);
                value = value.convertTo(higherOrder, castDataProvider);
            }
        }
        return value2.compareTypeSafe(value, compareMode, castDataProvider);
    }
    
    public int compareWithNull(final Value value, final boolean b, final CastDataProvider castDataProvider, final CompareMode compareMode) {
        if (this == ValueNull.INSTANCE || value == ValueNull.INSTANCE) {
            return Integer.MIN_VALUE;
        }
        return this.compareToNotNullable(value, castDataProvider, compareMode);
    }
    
    public boolean containsNull() {
        return false;
    }
    
    private static byte convertToByte(final long i, final Object o) {
        if (i > 127L || i < -128L) {
            throw DbException.get(22004, Long.toString(i), getColumnName(o));
        }
        return (byte)i;
    }
    
    private static short convertToShort(final long i, final Object o) {
        if (i > 32767L || i < -32768L) {
            throw DbException.get(22004, Long.toString(i), getColumnName(o));
        }
        return (short)i;
    }
    
    public static int convertToInt(final long i, final Object o) {
        if (i > 2147483647L || i < -2147483648L) {
            throw DbException.get(22004, Long.toString(i), getColumnName(o));
        }
        return (int)i;
    }
    
    private static long convertToLong(final double n, final Object o) {
        if (n > 9.223372036854776E18 || n < -9.223372036854776E18) {
            throw DbException.get(22004, Double.toString(n), getColumnName(o));
        }
        return Math.round(n);
    }
    
    private static long convertToLong(final BigDecimal bigDecimal, final Object o) {
        if (bigDecimal.compareTo(Value.MAX_LONG_DECIMAL) > 0 || bigDecimal.compareTo(Value.MIN_LONG_DECIMAL) < 0) {
            throw DbException.get(22004, bigDecimal.toString(), getColumnName(o));
        }
        return bigDecimal.setScale(0, RoundingMode.HALF_UP).longValue();
    }
    
    private static String getColumnName(final Object o) {
        return (o == null) ? "" : o.toString();
    }
    
    @Override
    public String toString() {
        return this.getTraceSQL();
    }
    
    protected final DbException getUnsupportedExceptionForOperation(final String str) {
        return DbException.getUnsupportedException(getTypeName(this.getValueType()) + ' ' + str);
    }
    
    public long charLength() {
        return this.getString().length();
    }
    
    public long octetLength() {
        return this.getBytesNoCopy().length;
    }
    
    public final boolean isTrue() {
        return this != ValueNull.INSTANCE && this.getBoolean();
    }
    
    public final boolean isFalse() {
        return this != ValueNull.INSTANCE && !this.getBoolean();
    }
    
    static {
        GROUPS = new byte[] { 0, 1, 1, 1, 1, 2, 2, 2, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 7, 7, 7, 7, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9 };
        NAMES = new String[] { "UNKNOWN", "NULL", "CHARACTER", "CHARACTER VARYING", "CHARACTER LARGE OBJECT", "VARCHAR_IGNORECASE", "BINARY", "BINARY VARYING", "BINARY LARGE OBJECT", "BOOLEAN", "TINYINT", "SMALLINT", "INTEGER", "BIGINT", "NUMERIC", "REAL", "DOUBLE PRECISION", "DECFLOAT", "DATE", "TIME", "TIME WITH TIME ZONE", "TIMESTAMP", "TIMESTAMP WITH TIME ZONE", "INTERVAL YEAR", "INTERVAL MONTH", "INTERVAL DAY", "INTERVAL HOUR", "INTERVAL MINUTE", "INTERVAL SECOND", "INTERVAL YEAR TO MONTH", "INTERVAL DAY TO HOUR", "INTERVAL DAY TO MINUTE", "INTERVAL DAY TO SECOND", "INTERVAL HOUR TO MINUTE", "INTERVAL HOUR TO SECOND", "INTERVAL MINUTE TO SECOND", "JAVA_OBJECT", "ENUM", "GEOMETRY", "JSON", "UUID", "ARRAY", "ROW" };
        EMPTY_VALUES = new Value[0];
        MAX_LONG_DECIMAL = BigDecimal.valueOf(Long.MAX_VALUE);
        MIN_LONG_DECIMAL = BigDecimal.valueOf(Long.MIN_VALUE);
    }
}
