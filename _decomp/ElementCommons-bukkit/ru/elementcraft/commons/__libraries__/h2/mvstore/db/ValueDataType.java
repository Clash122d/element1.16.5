// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.MetaType;
import java.util.Arrays;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJson;
import ru.elementcraft.commons.__libraries__.h2.value.ValueGeometry;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueReal;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoEnum;
import ru.elementcraft.commons.__libraries__.h2.value.ValueChar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarcharIgnoreCase;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJavaObject;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBinary;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTinyint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.value.ValueClob;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataInMemory;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBlob;
import ru.elementcraft.commons.__libraries__.h2.value.ValueUuid;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDecfloat;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueCollectionBase;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.StatefulDataType;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.BasicDataType;

public final class ValueDataType extends BasicDataType<Value> implements StatefulDataType<Database>
{
    private static final byte NULL = 0;
    private static final byte TINYINT = 2;
    private static final byte SMALLINT = 3;
    private static final byte INTEGER = 4;
    private static final byte BIGINT = 5;
    private static final byte NUMERIC = 6;
    private static final byte DOUBLE = 7;
    private static final byte REAL = 8;
    private static final byte TIME = 9;
    private static final byte DATE = 10;
    private static final byte TIMESTAMP = 11;
    private static final byte VARBINARY = 12;
    private static final byte VARCHAR = 13;
    private static final byte VARCHAR_IGNORECASE = 14;
    private static final byte BLOB = 15;
    private static final byte CLOB = 16;
    private static final byte ARRAY = 17;
    private static final byte JAVA_OBJECT = 19;
    private static final byte UUID = 20;
    private static final byte CHAR = 21;
    private static final byte GEOMETRY = 22;
    private static final byte TIMESTAMP_TZ_OLD = 24;
    private static final byte ENUM = 25;
    private static final byte INTERVAL = 26;
    private static final byte ROW = 27;
    private static final byte INT_0_15 = 32;
    private static final byte BIGINT_0_7 = 48;
    private static final byte NUMERIC_0_1 = 56;
    private static final byte NUMERIC_SMALL_0 = 58;
    private static final byte NUMERIC_SMALL = 59;
    private static final byte DOUBLE_0_1 = 60;
    private static final byte REAL_0_1 = 62;
    private static final byte BOOLEAN_FALSE = 64;
    private static final byte BOOLEAN_TRUE = 65;
    private static final byte INT_NEG = 66;
    private static final byte BIGINT_NEG = 67;
    private static final byte VARCHAR_0_31 = 68;
    private static final int VARBINARY_0_31 = 100;
    private static final int JSON = 134;
    private static final int TIMESTAMP_TZ = 135;
    private static final int TIME_TZ = 136;
    private static final int BINARY = 137;
    private static final int DECFLOAT = 138;
    final DataHandler handler;
    final CastDataProvider provider;
    final CompareMode compareMode;
    final int[] sortTypes;
    private RowFactory rowFactory;
    private static final Factory FACTORY;
    
    public ValueDataType() {
        this(null, CompareMode.getInstance(null, 0), null, null);
    }
    
    public ValueDataType(final Database database, final int[] array) {
        this(database, database.getCompareMode(), database, array);
    }
    
    public ValueDataType(final CastDataProvider provider, final CompareMode compareMode, final DataHandler handler, final int[] sortTypes) {
        this.provider = provider;
        this.compareMode = compareMode;
        this.handler = handler;
        this.sortTypes = sortTypes;
    }
    
    public RowFactory getRowFactory() {
        return this.rowFactory;
    }
    
    public void setRowFactory(final RowFactory rowFactory) {
        this.rowFactory = rowFactory;
    }
    
    @Override
    public Value[] createStorage(final int n) {
        return new Value[n];
    }
    
    @Override
    public int compare(final Value value, final Value value2) {
        if (value == value2) {
            return 0;
        }
        if (value instanceof SearchRow && value2 instanceof SearchRow) {
            return this.compare((SearchRow)value, (SearchRow)value2);
        }
        if (!(value instanceof ValueCollectionBase) || !(value2 instanceof ValueCollectionBase)) {
            return this.compareValues(value, value2, 0);
        }
        final Value[] list = ((ValueCollectionBase)value).getList();
        final Value[] list2 = ((ValueCollectionBase)value2).getList();
        final int length = list.length;
        final int length2 = list2.length;
        final int min = Math.min(length, length2);
        for (int i = 0; i < min; ++i) {
            final int n = (this.sortTypes == null) ? 0 : this.sortTypes[i];
            final Value value3 = list[i];
            final Value value4 = list2[i];
            if (value3 == null || value4 == null) {
                return this.compareValues(list[min - 1], list2[min - 1], 0);
            }
            final int compareValues = this.compareValues(value3, value4, n);
            if (compareValues != 0) {
                return compareValues;
            }
        }
        if (min < length) {
            return -1;
        }
        if (min < length2) {
            return 1;
        }
        return 0;
    }
    
    private int compare(final SearchRow searchRow, final SearchRow searchRow2) {
        if (searchRow == searchRow2) {
            return 0;
        }
        final int[] indexes = this.rowFactory.getIndexes();
        if (indexes == null) {
            final int columnCount = searchRow.getColumnCount();
            assert columnCount == searchRow2.getColumnCount() : columnCount + " != " + searchRow2.getColumnCount();
            for (int i = 0; i < columnCount; ++i) {
                final int compareValues = this.compareValues(searchRow.getValue(i), searchRow2.getValue(i), this.sortTypes[i]);
                if (compareValues != 0) {
                    return compareValues;
                }
            }
            return 0;
        }
        else {
            assert this.sortTypes.length == indexes.length;
            for (int j = 0; j < indexes.length; ++j) {
                final int n = indexes[j];
                final Value value = searchRow.getValue(n);
                final Value value2 = searchRow2.getValue(n);
                if (value == null) {
                    break;
                }
                if (value2 == null) {
                    break;
                }
                final int compareValues2 = this.compareValues(searchRow.getValue(n), searchRow2.getValue(n), this.sortTypes[j]);
                if (compareValues2 != 0) {
                    return compareValues2;
                }
            }
            final long key = searchRow.getKey();
            final long key2 = searchRow2.getKey();
            return (key == SearchRow.MATCH_ALL_ROW_KEY || key2 == SearchRow.MATCH_ALL_ROW_KEY) ? 0 : Long.compare(key, key2);
        }
    }
    
    public int compareValues(final Value value, final Value value2, final int n) {
        if (value == value2) {
            return 0;
        }
        final boolean b = value == ValueNull.INSTANCE;
        if (b || value2 == ValueNull.INSTANCE) {
            return DefaultNullOrdering.LOW.compareNull(b, n);
        }
        int compareTo = value.compareTo(value2, this.provider, this.compareMode);
        if ((n & 0x1) != 0x0) {
            compareTo = -compareTo;
        }
        return compareTo;
    }
    
    @Override
    public int getMemory(final Value value) {
        return (value == null) ? 0 : value.getMemory();
    }
    
    @Override
    public Value read(final ByteBuffer byteBuffer) {
        return this.readValue(byteBuffer, null);
    }
    
    @Override
    public void write(final WriteBuffer writeBuffer, final Value value) {
        if (value == ValueNull.INSTANCE) {
            writeBuffer.put((byte)0);
            return;
        }
        final int valueType = value.getValueType();
        switch (valueType) {
            case 8: {
                writeBuffer.put((byte)(value.getBoolean() ? 65 : 64));
                break;
            }
            case 9: {
                writeBuffer.put((byte)2).put(value.getByte());
                break;
            }
            case 10: {
                writeBuffer.put((byte)3).putShort(value.getShort());
                break;
            }
            case 11:
            case 36: {
                final int int1 = value.getInt();
                if (int1 < 0) {
                    writeBuffer.put((byte)66).putVarInt(-int1);
                    break;
                }
                if (int1 < 16) {
                    writeBuffer.put((byte)(32 + int1));
                    break;
                }
                writeBuffer.put((byte)((valueType == 11) ? 4 : 25)).putVarInt(int1);
                break;
            }
            case 12: {
                writeLong(writeBuffer, value.getLong());
                break;
            }
            case 13: {
                final BigDecimal bigDecimal = value.getBigDecimal();
                if (BigDecimal.ZERO.equals(bigDecimal)) {
                    writeBuffer.put((byte)56);
                    break;
                }
                if (BigDecimal.ONE.equals(bigDecimal)) {
                    writeBuffer.put((byte)57);
                    break;
                }
                final int scale = bigDecimal.scale();
                final BigInteger unscaledValue = bigDecimal.unscaledValue();
                if (unscaledValue.bitLength() <= 63) {
                    if (scale == 0) {
                        writeBuffer.put((byte)58).putVarLong(unscaledValue.longValue());
                    }
                    else {
                        writeBuffer.put((byte)59).putVarInt(scale).putVarLong(unscaledValue.longValue());
                    }
                }
                else {
                    final byte[] byteArray = unscaledValue.toByteArray();
                    writeBuffer.put((byte)6).putVarInt(scale).putVarInt(byteArray.length).put(byteArray);
                }
                break;
            }
            case 16: {
                final ValueDecfloat valueDecfloat = (ValueDecfloat)value;
                writeBuffer.put((byte)(-118));
                if (valueDecfloat.isFinite()) {
                    final BigDecimal bigDecimal2 = valueDecfloat.getBigDecimal();
                    final byte[] byteArray2 = bigDecimal2.unscaledValue().toByteArray();
                    writeBuffer.putVarInt(bigDecimal2.scale()).putVarInt(byteArray2.length).put(byteArray2);
                    break;
                }
                int n;
                if (valueDecfloat == ValueDecfloat.NEGATIVE_INFINITY) {
                    n = -3;
                }
                else if (valueDecfloat == ValueDecfloat.POSITIVE_INFINITY) {
                    n = -2;
                }
                else {
                    n = -1;
                }
                writeBuffer.putVarInt(0).putVarInt(n);
                break;
            }
            case 18: {
                writeTimestampTime(writeBuffer.put((byte)9), ((ValueTime)value).getNanos());
                break;
            }
            case 19: {
                final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value;
                final long nanos = valueTimeTimeZone.getNanos();
                writeBuffer.put((byte)(-120)).putVarInt((int)(nanos / 1000000000L)).putVarInt((int)(nanos % 1000000000L));
                writeTimeZone(writeBuffer, valueTimeTimeZone.getTimeZoneOffsetSeconds());
                break;
            }
            case 17: {
                writeBuffer.put((byte)10).putVarLong(((ValueDate)value).getDateValue());
                break;
            }
            case 20: {
                final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
                writeBuffer.put((byte)11).putVarLong(valueTimestamp.getDateValue());
                writeTimestampTime(writeBuffer, valueTimestamp.getTimeNanos());
                break;
            }
            case 21: {
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value;
                writeBuffer.put((byte)(-121)).putVarLong(valueTimestampTimeZone.getDateValue());
                writeTimestampTime(writeBuffer, valueTimestampTimeZone.getTimeNanos());
                writeTimeZone(writeBuffer, valueTimestampTimeZone.getTimeZoneOffsetSeconds());
                break;
            }
            case 35: {
                writeBinary((byte)19, writeBuffer, value);
                break;
            }
            case 6: {
                final byte[] bytesNoCopy = value.getBytesNoCopy();
                final int length = bytesNoCopy.length;
                if (length < 32) {
                    writeBuffer.put((byte)(100 + length)).put(bytesNoCopy);
                    break;
                }
                writeBuffer.put((byte)12).putVarInt(length).put(bytesNoCopy);
                break;
            }
            case 5: {
                writeBinary((byte)(-119), writeBuffer, value);
                break;
            }
            case 39: {
                final ValueUuid valueUuid = (ValueUuid)value;
                writeBuffer.put((byte)20).putLong(valueUuid.getHigh()).putLong(valueUuid.getLow());
                break;
            }
            case 2: {
                final String string = value.getString();
                final int length2 = string.length();
                if (length2 < 32) {
                    writeBuffer.put((byte)(68 + length2)).putStringData(string, length2);
                    break;
                }
                writeString(writeBuffer.put((byte)13), string);
                break;
            }
            case 4: {
                writeString(writeBuffer.put((byte)14), value.getString());
                break;
            }
            case 1: {
                writeString(writeBuffer.put((byte)21), value.getString());
                break;
            }
            case 15: {
                final double double1 = value.getDouble();
                if (double1 == 1.0) {
                    writeBuffer.put((byte)61);
                    break;
                }
                final long doubleToLongBits = Double.doubleToLongBits(double1);
                if (doubleToLongBits == 0L) {
                    writeBuffer.put((byte)60);
                }
                else {
                    writeBuffer.put((byte)7).putVarLong(Long.reverse(doubleToLongBits));
                }
                break;
            }
            case 14: {
                final float float1 = value.getFloat();
                if (float1 == 1.0f) {
                    writeBuffer.put((byte)63);
                    break;
                }
                final int floatToIntBits = Float.floatToIntBits(float1);
                if (floatToIntBits == 0) {
                    writeBuffer.put((byte)62);
                }
                else {
                    writeBuffer.put((byte)8).putVarInt(Integer.reverse(floatToIntBits));
                }
                break;
            }
            case 7: {
                writeBuffer.put((byte)15);
                final ValueBlob valueBlob = (ValueBlob)value;
                final LobData lobData = valueBlob.getLobData();
                if (lobData instanceof LobDataDatabase) {
                    final LobDataDatabase lobDataDatabase = (LobDataDatabase)lobData;
                    writeBuffer.putVarInt(-3).putVarInt(lobDataDatabase.getTableId()).putVarLong(lobDataDatabase.getLobId()).putVarLong(valueBlob.octetLength());
                    break;
                }
                final byte[] small = ((LobDataInMemory)lobData).getSmall();
                writeBuffer.putVarInt(small.length).put(small);
                break;
            }
            case 3: {
                writeBuffer.put((byte)16);
                final ValueClob valueClob = (ValueClob)value;
                final LobData lobData2 = valueClob.getLobData();
                if (lobData2 instanceof LobDataDatabase) {
                    final LobDataDatabase lobDataDatabase2 = (LobDataDatabase)lobData2;
                    writeBuffer.putVarInt(-3).putVarInt(lobDataDatabase2.getTableId()).putVarLong(lobDataDatabase2.getLobId()).putVarLong(valueClob.octetLength()).putVarLong(valueClob.charLength());
                    break;
                }
                final byte[] small2 = ((LobDataInMemory)lobData2).getSmall();
                writeBuffer.putVarInt(small2.length).put(small2).putVarLong(valueClob.charLength());
                break;
            }
            case 40:
            case 41: {
                final Value[] list = ((ValueCollectionBase)value).getList();
                writeBuffer.put((byte)((valueType == 40) ? 17 : 27)).putVarInt(list.length);
                final Value[] array = list;
                for (int length3 = array.length, i = 0; i < length3; ++i) {
                    this.write(writeBuffer, array[i]);
                }
                break;
            }
            case 37: {
                writeBinary((byte)22, writeBuffer, value);
                break;
            }
            case 22:
            case 23:
            case 24:
            case 25:
            case 26: {
                final ValueInterval valueInterval = (ValueInterval)value;
                int n2 = valueType - 22;
                if (valueInterval.isNegative()) {
                    n2 ^= -1;
                }
                writeBuffer.put((byte)26).put((byte)n2).putVarLong(valueInterval.getLeading());
                break;
            }
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                final ValueInterval valueInterval2 = (ValueInterval)value;
                int n3 = valueType - 22;
                if (valueInterval2.isNegative()) {
                    n3 ^= -1;
                }
                writeBuffer.put((byte)26).put((byte)n3).putVarLong(valueInterval2.getLeading()).putVarLong(valueInterval2.getRemaining());
                break;
            }
            case 38: {
                writeBinary((byte)(-122), writeBuffer, value);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + value.getValueType());
            }
        }
    }
    
    private static void writeBinary(final byte b, final WriteBuffer writeBuffer, final Value value) {
        final byte[] bytesNoCopy = value.getBytesNoCopy();
        writeBuffer.put(b).putVarInt(bytesNoCopy.length).put(bytesNoCopy);
    }
    
    public static void writeLong(final WriteBuffer writeBuffer, final long n) {
        if (n < 0L) {
            writeBuffer.put((byte)67).putVarLong(-n);
        }
        else if (n < 8L) {
            writeBuffer.put((byte)(48L + n));
        }
        else {
            writeBuffer.put((byte)5).putVarLong(n);
        }
    }
    
    private static void writeString(final WriteBuffer writeBuffer, final String s) {
        final int length = s.length();
        writeBuffer.putVarInt(length).putStringData(s, length);
    }
    
    private static void writeTimestampTime(final WriteBuffer writeBuffer, final long n) {
        final long n2 = n / 1000000L;
        writeBuffer.putVarLong(n2).putVarInt((int)(n - n2 * 1000000L));
    }
    
    private static void writeTimeZone(final WriteBuffer writeBuffer, final int n) {
        if (n % 900 == 0) {
            writeBuffer.put((byte)(n / 900));
        }
        else if (n > 0) {
            writeBuffer.put((byte)127).putVarInt(n);
        }
        else {
            writeBuffer.put((byte)(-128)).putVarInt(-n);
        }
    }
    
    Value readValue(final ByteBuffer byteBuffer, final TypeInfo typeInfo) {
        final int i = byteBuffer.get() & 0xFF;
        switch (i) {
            case 0: {
                return ValueNull.INSTANCE;
            }
            case 65: {
                return ValueBoolean.TRUE;
            }
            case 64: {
                return ValueBoolean.FALSE;
            }
            case 66: {
                return ValueInteger.get(-DataUtils.readVarInt(byteBuffer));
            }
            case 4: {
                return ValueInteger.get(DataUtils.readVarInt(byteBuffer));
            }
            case 67: {
                return ValueBigint.get(-DataUtils.readVarLong(byteBuffer));
            }
            case 5: {
                return ValueBigint.get(DataUtils.readVarLong(byteBuffer));
            }
            case 2: {
                return ValueTinyint.get(byteBuffer.get());
            }
            case 3: {
                return ValueSmallint.get(byteBuffer.getShort());
            }
            case 56: {
                return ValueNumeric.ZERO;
            }
            case 57: {
                return ValueNumeric.ONE;
            }
            case 58: {
                return ValueNumeric.get(BigDecimal.valueOf(DataUtils.readVarLong(byteBuffer)));
            }
            case 59: {
                return ValueNumeric.get(BigDecimal.valueOf(DataUtils.readVarLong(byteBuffer), DataUtils.readVarInt(byteBuffer)));
            }
            case 6: {
                return ValueNumeric.get(new BigDecimal(new BigInteger(readVarBytes(byteBuffer)), DataUtils.readVarInt(byteBuffer)));
            }
            case 138: {
                final int varInt = DataUtils.readVarInt(byteBuffer);
                final int varInt2 = DataUtils.readVarInt(byteBuffer);
                switch (varInt2) {
                    case -3: {
                        return ValueDecfloat.NEGATIVE_INFINITY;
                    }
                    case -2: {
                        return ValueDecfloat.POSITIVE_INFINITY;
                    }
                    case -1: {
                        return ValueDecfloat.NAN;
                    }
                    default: {
                        final byte[] bytes = Utils.newBytes(varInt2);
                        byteBuffer.get(bytes, 0, varInt2);
                        return ValueDecfloat.get(new BigDecimal(new BigInteger(bytes), varInt));
                    }
                }
                break;
            }
            case 10: {
                return ValueDate.fromDateValue(DataUtils.readVarLong(byteBuffer));
            }
            case 9: {
                return ValueTime.fromNanos(readTimestampTime(byteBuffer));
            }
            case 136: {
                return ValueTimeTimeZone.fromNanos(DataUtils.readVarInt(byteBuffer) * 1000000000L + DataUtils.readVarInt(byteBuffer), readTimeZone(byteBuffer));
            }
            case 11: {
                return ValueTimestamp.fromDateValueAndNanos(DataUtils.readVarLong(byteBuffer), readTimestampTime(byteBuffer));
            }
            case 24: {
                return ValueTimestampTimeZone.fromDateValueAndNanos(DataUtils.readVarLong(byteBuffer), readTimestampTime(byteBuffer), DataUtils.readVarInt(byteBuffer) * 60);
            }
            case 135: {
                return ValueTimestampTimeZone.fromDateValueAndNanos(DataUtils.readVarLong(byteBuffer), readTimestampTime(byteBuffer), readTimeZone(byteBuffer));
            }
            case 12: {
                return ValueVarbinary.getNoCopy(readVarBytes(byteBuffer));
            }
            case 137: {
                return ValueBinary.getNoCopy(readVarBytes(byteBuffer));
            }
            case 19: {
                return ValueJavaObject.getNoCopy(readVarBytes(byteBuffer));
            }
            case 20: {
                return ValueUuid.get(byteBuffer.getLong(), byteBuffer.getLong());
            }
            case 13: {
                return ValueVarchar.get(DataUtils.readString(byteBuffer));
            }
            case 14: {
                return ValueVarcharIgnoreCase.get(DataUtils.readString(byteBuffer));
            }
            case 21: {
                return ValueChar.get(DataUtils.readString(byteBuffer));
            }
            case 25: {
                final int varInt3 = DataUtils.readVarInt(byteBuffer);
                if (typeInfo != null) {
                    return ((ExtTypeInfoEnum)typeInfo.getExtTypeInfo()).getValue(varInt3, this.provider);
                }
                return ValueInteger.get(varInt3);
            }
            case 26: {
                int value = byteBuffer.get();
                final boolean b = value < 0;
                if (b) {
                    value ^= -1;
                }
                return ValueInterval.from(IntervalQualifier.valueOf(value), b, DataUtils.readVarLong(byteBuffer), (value < 5) ? 0L : DataUtils.readVarLong(byteBuffer));
            }
            case 62: {
                return ValueReal.ZERO;
            }
            case 63: {
                return ValueReal.ONE;
            }
            case 60: {
                return ValueDouble.ZERO;
            }
            case 61: {
                return ValueDouble.ONE;
            }
            case 7: {
                return ValueDouble.get(Double.longBitsToDouble(Long.reverse(DataUtils.readVarLong(byteBuffer))));
            }
            case 8: {
                return ValueReal.get(Float.intBitsToFloat(Integer.reverse(DataUtils.readVarInt(byteBuffer))));
            }
            case 15: {
                final int varInt4 = DataUtils.readVarInt(byteBuffer);
                if (varInt4 >= 0) {
                    final byte[] bytes2 = Utils.newBytes(varInt4);
                    byteBuffer.get(bytes2, 0, varInt4);
                    return ValueBlob.createSmall(bytes2);
                }
                if (varInt4 == -3) {
                    return new ValueBlob(this.readLobDataDatabase(byteBuffer), DataUtils.readVarLong(byteBuffer));
                }
                throw DbException.get(90030, "lob type: " + varInt4);
            }
            case 16: {
                final int varInt5 = DataUtils.readVarInt(byteBuffer);
                if (varInt5 >= 0) {
                    final byte[] bytes3 = Utils.newBytes(varInt5);
                    byteBuffer.get(bytes3, 0, varInt5);
                    return ValueClob.createSmall(bytes3, DataUtils.readVarLong(byteBuffer));
                }
                if (varInt5 == -3) {
                    return new ValueClob(this.readLobDataDatabase(byteBuffer), DataUtils.readVarLong(byteBuffer), DataUtils.readVarLong(byteBuffer));
                }
                throw DbException.get(90030, "lob type: " + varInt5);
            }
            case 17: {
                if (typeInfo != null) {
                    final TypeInfo typeInfo2 = (TypeInfo)typeInfo.getExtTypeInfo();
                    return ValueArray.get(typeInfo2, this.readArrayElements(byteBuffer, typeInfo2), this.provider);
                }
                return ValueArray.get(this.readArrayElements(byteBuffer, null), this.provider);
            }
            case 27: {
                final int varInt6 = DataUtils.readVarInt(byteBuffer);
                final Value[] array = new Value[varInt6];
                if (typeInfo != null) {
                    final Iterator<Map.Entry<String, TypeInfo>> iterator = ((ExtTypeInfoRow)typeInfo.getExtTypeInfo()).getFields().iterator();
                    for (int j = 0; j < varInt6; ++j) {
                        array[j] = this.readValue(byteBuffer, ((Map.Entry<K, TypeInfo>)iterator.next()).getValue());
                    }
                    return ValueRow.get(typeInfo, array);
                }
                final TypeInfo[] columnTypes = this.rowFactory.getColumnTypes();
                for (int k = 0; k < varInt6; ++k) {
                    array[k] = this.readValue(byteBuffer, columnTypes[k]);
                }
                return ValueRow.get(array);
            }
            case 22: {
                return ValueGeometry.get(readVarBytes(byteBuffer));
            }
            case 134: {
                return ValueJson.getInternal(readVarBytes(byteBuffer));
            }
            default: {
                if (i >= 32 && i < 48) {
                    final int n = i - 32;
                    if (typeInfo != null && typeInfo.getValueType() == 36) {
                        return ((ExtTypeInfoEnum)typeInfo.getExtTypeInfo()).getValue(n, this.provider);
                    }
                    return ValueInteger.get(n);
                }
                else {
                    if (i >= 48 && i < 56) {
                        return ValueBigint.get(i - 48);
                    }
                    if (i >= 100 && i < 132) {
                        final int length = i - 100;
                        final byte[] bytes4 = Utils.newBytes(length);
                        byteBuffer.get(bytes4, 0, length);
                        return ValueVarbinary.getNoCopy(bytes4);
                    }
                    if (i >= 68 && i < 100) {
                        return ValueVarchar.get(DataUtils.readString(byteBuffer, i - 68));
                    }
                    throw DbException.get(90030, "type: " + i);
                }
                break;
            }
        }
    }
    
    private LobDataDatabase readLobDataDatabase(final ByteBuffer byteBuffer) {
        return new LobDataDatabase(this.handler, DataUtils.readVarInt(byteBuffer), DataUtils.readVarLong(byteBuffer));
    }
    
    private Value[] readArrayElements(final ByteBuffer byteBuffer, final TypeInfo typeInfo) {
        final int varInt = DataUtils.readVarInt(byteBuffer);
        final Value[] array = new Value[varInt];
        for (int i = 0; i < varInt; ++i) {
            array[i] = this.readValue(byteBuffer, typeInfo);
        }
        return array;
    }
    
    private static byte[] readVarBytes(final ByteBuffer byteBuffer) {
        final int varInt = DataUtils.readVarInt(byteBuffer);
        final byte[] bytes = Utils.newBytes(varInt);
        byteBuffer.get(bytes, 0, varInt);
        return bytes;
    }
    
    private static long readTimestampTime(final ByteBuffer byteBuffer) {
        return DataUtils.readVarLong(byteBuffer) * 1000000L + DataUtils.readVarInt(byteBuffer);
    }
    
    private static int readTimeZone(final ByteBuffer byteBuffer) {
        final byte value = byteBuffer.get();
        if (value == 127) {
            return DataUtils.readVarInt(byteBuffer);
        }
        if (value == -128) {
            return -DataUtils.readVarInt(byteBuffer);
        }
        return value * 900;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ValueDataType)) {
            return false;
        }
        final ValueDataType valueDataType = (ValueDataType)o;
        if (!this.compareMode.equals(valueDataType.compareMode)) {
            return false;
        }
        final int[] a = (int[])((this.rowFactory == null) ? null : this.rowFactory.getIndexes());
        final int[] a2 = (int[])((valueDataType.rowFactory == null) ? null : valueDataType.rowFactory.getIndexes());
        return Arrays.equals(this.sortTypes, valueDataType.sortTypes) && Arrays.equals(a, a2);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ Arrays.hashCode((int[])((this.rowFactory == null) ? null : this.rowFactory.getIndexes())) ^ this.compareMode.hashCode() ^ Arrays.hashCode(this.sortTypes);
    }
    
    @Override
    public void save(final WriteBuffer writeBuffer, final MetaType<Database> metaType) {
        writeIntArray(writeBuffer, this.sortTypes);
        writeBuffer.putVarInt((this.rowFactory == null) ? 0 : this.rowFactory.getColumnCount());
        writeIntArray(writeBuffer, (int[])((this.rowFactory == null) ? null : this.rowFactory.getIndexes()));
        writeBuffer.put((byte)((this.rowFactory == null || this.rowFactory.getRowDataType().isStoreKeys()) ? 1 : 0));
    }
    
    private static void writeIntArray(final WriteBuffer writeBuffer, final int[] array) {
        if (array == null) {
            writeBuffer.putVarInt(0);
        }
        else {
            writeBuffer.putVarInt(array.length + 1);
            for (int length = array.length, i = 0; i < length; ++i) {
                writeBuffer.putVarInt(array[i]);
            }
        }
    }
    
    @Override
    public Factory getFactory() {
        return ValueDataType.FACTORY;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static final class Factory implements StatefulDataType.Factory<Database>
    {
        @Override
        public DataType<?> create(final ByteBuffer byteBuffer, final MetaType<Database> metaType, final Database database) {
            final int[] intArray = readIntArray(byteBuffer);
            final int varInt = DataUtils.readVarInt(byteBuffer);
            final int[] intArray2 = readIntArray(byteBuffer);
            final boolean b = byteBuffer.get() != 0;
            final CompareMode compareMode = (database == null) ? CompareMode.getInstance(null, 0) : database.getCompareMode();
            if (database == null) {
                return new ValueDataType();
            }
            if (intArray == null) {
                return new ValueDataType(database, null);
            }
            return RowFactory.getDefaultRowFactory().createRowFactory(database, compareMode, database, intArray, intArray2, null, varInt, b).getRowDataType();
        }
        
        private static int[] readIntArray(final ByteBuffer byteBuffer) {
            final int n = DataUtils.readVarInt(byteBuffer) - 1;
            if (n < 0) {
                return null;
            }
            final int[] array = new int[n];
            for (int i = 0; i < array.length; ++i) {
                array[i] = DataUtils.readVarInt(byteBuffer);
            }
            return array;
        }
    }
}
