// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.util.TimeZone;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcStatement;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcResultSet;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcSQLXML;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcClob;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcBlob;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcLob;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcArray;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.sql.ResultSetMetaData;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.util.LegacyDateTimeUtils;
import java.sql.SQLXML;
import java.sql.Blob;
import java.io.InputStream;
import java.sql.Clob;
import java.io.BufferedReader;
import java.io.Reader;
import java.sql.ResultSet;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Duration;
import java.time.Period;
import ru.elementcraft.commons.__libraries__.h2.api.Interval;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.h2.util.JSR310Utils;
import java.time.LocalDate;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class ValueToObjectConverter extends TraceObject
{
    public static final Class<?> GEOMETRY_CLASS;
    private static final String GEOMETRY_CLASS_NAME = "org.locationtech.jts.geom.Geometry";
    
    public static Value objectToValue(final Session session, final Object o, final int n) {
        if (o == null) {
            return ValueNull.INSTANCE;
        }
        if (n == 35) {
            return ValueJavaObject.getNoCopy(JdbcUtils.serialize(o, session.getJavaObjectSerializer()));
        }
        if (o instanceof Value) {
            final Value value = (Value)o;
            if (value instanceof ValueLob) {
                session.addTemporaryLob((ValueLob)value);
            }
            return value;
        }
        final Class<?> class1 = o.getClass();
        if (class1 == String.class) {
            return ValueVarchar.get((String)o, session);
        }
        if (class1 == Long.class) {
            return ValueBigint.get((long)o);
        }
        if (class1 == Integer.class) {
            return ValueInteger.get((int)o);
        }
        if (class1 == Boolean.class) {
            return ValueBoolean.get((boolean)o);
        }
        if (class1 == Byte.class) {
            return ValueTinyint.get((byte)o);
        }
        if (class1 == Short.class) {
            return ValueSmallint.get((short)o);
        }
        if (class1 == Float.class) {
            return ValueReal.get((float)o);
        }
        if (class1 == Double.class) {
            return ValueDouble.get((double)o);
        }
        if (class1 == byte[].class) {
            return ValueVarbinary.get((byte[])o);
        }
        if (class1 == UUID.class) {
            return ValueUuid.get((UUID)o);
        }
        if (class1 == Character.class) {
            return ValueChar.get(((Character)o).toString());
        }
        if (class1 == LocalDate.class) {
            return JSR310Utils.localDateToValue((LocalDate)o);
        }
        if (class1 == LocalTime.class) {
            return JSR310Utils.localTimeToValue((LocalTime)o);
        }
        if (class1 == LocalDateTime.class) {
            return JSR310Utils.localDateTimeToValue((LocalDateTime)o);
        }
        if (class1 == Instant.class) {
            return JSR310Utils.instantToValue((Instant)o);
        }
        if (class1 == OffsetTime.class) {
            return JSR310Utils.offsetTimeToValue((OffsetTime)o);
        }
        if (class1 == OffsetDateTime.class) {
            return JSR310Utils.offsetDateTimeToValue((OffsetDateTime)o);
        }
        if (class1 == ZonedDateTime.class) {
            return JSR310Utils.zonedDateTimeToValue((ZonedDateTime)o);
        }
        if (class1 == Interval.class) {
            final Interval interval = (Interval)o;
            return ValueInterval.from(interval.getQualifier(), interval.isNegative(), interval.getLeading(), interval.getRemaining());
        }
        if (class1 == Period.class) {
            return JSR310Utils.periodToValue((Period)o);
        }
        if (class1 == Duration.class) {
            return JSR310Utils.durationToValue((Duration)o);
        }
        if (o instanceof Object[]) {
            return arrayToValue(session, o);
        }
        if (ValueToObjectConverter.GEOMETRY_CLASS != null && ValueToObjectConverter.GEOMETRY_CLASS.isAssignableFrom(class1)) {
            return ValueGeometry.getFromGeometry(o);
        }
        if (o instanceof BigInteger) {
            return ValueNumeric.get((BigInteger)o);
        }
        if (o instanceof BigDecimal) {
            return ValueNumeric.getAnyScale((BigDecimal)o);
        }
        return otherToValue(session, o);
    }
    
    private static Value otherToValue(final Session session, final Object o) {
        if (o instanceof Array) {
            final Array array = (Array)o;
            try {
                return arrayToValue(session, array.getArray());
            }
            catch (final SQLException ex) {
                throw DbException.convert(ex);
            }
        }
        if (o instanceof ResultSet) {
            return resultSetToValue(session, (ResultSet)o);
        }
        ValueLob valueLob;
        if (o instanceof Reader) {
            Reader in = (Reader)o;
            if (!(in instanceof BufferedReader)) {
                in = new BufferedReader(in);
            }
            valueLob = session.getDataHandler().getLobStorage().createClob(in, -1L);
        }
        else {
            if (o instanceof Clob) {
                try {
                    final Clob clob = (Clob)o;
                    valueLob = session.getDataHandler().getLobStorage().createClob(new BufferedReader(clob.getCharacterStream()), clob.length());
                    return session.addTemporaryLob(valueLob);
                }
                catch (final SQLException ex2) {
                    throw DbException.convert(ex2);
                }
            }
            if (o instanceof InputStream) {
                valueLob = session.getDataHandler().getLobStorage().createBlob((InputStream)o, -1L);
            }
            else {
                if (o instanceof Blob) {
                    try {
                        final Blob blob = (Blob)o;
                        valueLob = session.getDataHandler().getLobStorage().createBlob(blob.getBinaryStream(), blob.length());
                        return session.addTemporaryLob(valueLob);
                    }
                    catch (final SQLException ex3) {
                        throw DbException.convert(ex3);
                    }
                }
                if (o instanceof SQLXML) {
                    try {
                        valueLob = session.getDataHandler().getLobStorage().createClob(new BufferedReader(((SQLXML)o).getCharacterStream()), -1L);
                        return session.addTemporaryLob(valueLob);
                    }
                    catch (final SQLException ex4) {
                        throw DbException.convert(ex4);
                    }
                }
                final Value legacyObjectToValue = LegacyDateTimeUtils.legacyObjectToValue(session, o);
                if (legacyObjectToValue != null) {
                    return legacyObjectToValue;
                }
                return ValueJavaObject.getNoCopy(JdbcUtils.serialize(o, session.getJavaObjectSerializer()));
            }
        }
        return session.addTemporaryLob(valueLob);
    }
    
    private static Value arrayToValue(final Session session, final Object o) {
        final Object[] array = (Object[])o;
        final int length = array.length;
        final Value[] array2 = new Value[length];
        for (int i = 0; i < length; ++i) {
            array2[i] = objectToValue(session, array[i], -1);
        }
        return ValueArray.get(array2, session);
    }
    
    static Value resultSetToValue(final Session session, final ResultSet set) {
        try {
            final ResultSetMetaData metaData = set.getMetaData();
            final int columnCount = metaData.getColumnCount();
            final LinkedHashMap<String, TypeInfo> resultSetMeta = readResultSetMeta(session, metaData, columnCount);
            if (!set.next()) {
                throw DbException.get(22018, "Empty ResultSet to ROW value");
            }
            final Value[] array = new Value[columnCount];
            final Iterator<Map.Entry<String, TypeInfo>> iterator = resultSetMeta.entrySet().iterator();
            for (int i = 0; i < columnCount; ++i) {
                array[i] = objectToValue(session, set.getObject(i + 1), ((Map.Entry<K, TypeInfo>)iterator.next()).getValue().getValueType());
            }
            if (set.next()) {
                throw DbException.get(22018, "Multi-row ResultSet to ROW value");
            }
            return ValueRow.get(new ExtTypeInfoRow(resultSetMeta), array);
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
    }
    
    private static LinkedHashMap<String, TypeInfo> readResultSetMeta(final Session session, final ResultSetMetaData resultSetMetaData, final int n) throws SQLException {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < n; ++i) {
            final String columnLabel = resultSetMetaData.getColumnLabel(i + 1);
            final String columnTypeName = resultSetMetaData.getColumnTypeName(i + 1);
            final int convertSQLTypeToValueType = DataType.convertSQLTypeToValueType(resultSetMetaData.getColumnType(i + 1), columnTypeName);
            final int precision = resultSetMetaData.getPrecision(i + 1);
            final int scale = resultSetMetaData.getScale(i + 1);
            TypeInfo value;
            if (convertSQLTypeToValueType == 40 && columnTypeName.endsWith(" ARRAY")) {
                value = TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.getTypeInfo(DataType.getTypeByName(columnTypeName.substring(0, columnTypeName.length() - 6), session.getMode()).type));
            }
            else {
                value = TypeInfo.getTypeInfo(convertSQLTypeToValueType, precision, scale, null);
            }
            linkedHashMap.put(columnLabel, value);
        }
        return linkedHashMap;
    }
    
    public static <T> T valueToObject(final Class<T> clazz, Value convertTo, final JdbcConnection jdbcConnection) {
        if (convertTo == ValueNull.INSTANCE) {
            return null;
        }
        if (clazz == BigDecimal.class) {
            return (T)convertTo.getBigDecimal();
        }
        if (clazz == BigInteger.class) {
            return (T)convertTo.getBigDecimal().toBigInteger();
        }
        if (clazz == String.class) {
            return (T)convertTo.getString();
        }
        if (clazz == Boolean.class) {
            return (T)Boolean.valueOf(convertTo.getBoolean());
        }
        if (clazz == Byte.class) {
            return (T)Byte.valueOf(convertTo.getByte());
        }
        if (clazz == Short.class) {
            return (T)Short.valueOf(convertTo.getShort());
        }
        if (clazz == Integer.class) {
            return (T)Integer.valueOf(convertTo.getInt());
        }
        if (clazz == Long.class) {
            return (T)Long.valueOf(convertTo.getLong());
        }
        if (clazz == Float.class) {
            return (T)Float.valueOf(convertTo.getFloat());
        }
        if (clazz == Double.class) {
            return (T)Double.valueOf(convertTo.getDouble());
        }
        if (clazz == UUID.class) {
            return (T)convertTo.convertToUuid().getUuid();
        }
        if (clazz == byte[].class) {
            return (T)(Object)convertTo.getBytes();
        }
        if (clazz == Character.class) {
            final String string = convertTo.getString();
            return (T)Character.valueOf(string.isEmpty() ? ' ' : string.charAt(0));
        }
        if (clazz == Interval.class) {
            if (!(convertTo instanceof ValueInterval)) {
                convertTo = convertTo.convertTo(TypeInfo.TYPE_INTERVAL_DAY_TO_SECOND);
            }
            final ValueInterval valueInterval = (ValueInterval)convertTo;
            return (T)new Interval(valueInterval.getQualifier(), false, valueInterval.getLeading(), valueInterval.getRemaining());
        }
        if (clazz == LocalDate.class) {
            return (T)JSR310Utils.valueToLocalDate(convertTo, jdbcConnection);
        }
        if (clazz == LocalTime.class) {
            return (T)JSR310Utils.valueToLocalTime(convertTo, jdbcConnection);
        }
        if (clazz == LocalDateTime.class) {
            return (T)JSR310Utils.valueToLocalDateTime(convertTo, jdbcConnection);
        }
        if (clazz == OffsetTime.class) {
            return (T)JSR310Utils.valueToOffsetTime(convertTo, jdbcConnection);
        }
        if (clazz == OffsetDateTime.class) {
            return (T)JSR310Utils.valueToOffsetDateTime(convertTo, jdbcConnection);
        }
        if (clazz == ZonedDateTime.class) {
            return (T)JSR310Utils.valueToZonedDateTime(convertTo, jdbcConnection);
        }
        if (clazz == Instant.class) {
            return (T)JSR310Utils.valueToInstant(convertTo, jdbcConnection);
        }
        if (clazz == Period.class) {
            return (T)JSR310Utils.valueToPeriod(convertTo);
        }
        if (clazz == Duration.class) {
            return (T)JSR310Utils.valueToDuration(convertTo);
        }
        if (clazz.isArray()) {
            return (T)valueToArray(clazz, convertTo, jdbcConnection);
        }
        if (ValueToObjectConverter.GEOMETRY_CLASS != null && ValueToObjectConverter.GEOMETRY_CLASS.isAssignableFrom(clazz)) {
            return (T)convertTo.convertToGeometry(null).getGeometry();
        }
        return (T)valueToOther(clazz, convertTo, jdbcConnection);
    }
    
    private static Object valueToArray(final Class<?> clazz, final Value value, final JdbcConnection jdbcConnection) {
        final Value[] list = ((ValueArray)value).getList();
        final Class<?> componentType = clazz.getComponentType();
        final int length = list.length;
        final Object[] array = (Object[])java.lang.reflect.Array.newInstance(componentType, length);
        for (int i = 0; i < length; ++i) {
            array[i] = valueToObject(componentType, list[i], jdbcConnection);
        }
        return array;
    }
    
    private static Object valueToOther(final Class<?> clazz, final Value value, final JdbcConnection jdbcConnection) {
        if (clazz == Object.class) {
            return JdbcUtils.deserialize(value.convertToJavaObject(TypeInfo.TYPE_JAVA_OBJECT, 0, null).getBytesNoCopy(), jdbcConnection.getJavaObjectSerializer());
        }
        if (clazz == InputStream.class) {
            return value.getInputStream();
        }
        if (clazz == Reader.class) {
            return value.getReader();
        }
        if (clazz == Array.class) {
            return new JdbcArray(jdbcConnection, value, TraceObject.getNextId(16));
        }
        if (clazz == Blob.class) {
            return new JdbcBlob(jdbcConnection, value, JdbcLob.State.WITH_VALUE, TraceObject.getNextId(9));
        }
        if (clazz == Clob.class) {
            return new JdbcClob(jdbcConnection, value, JdbcLob.State.WITH_VALUE, TraceObject.getNextId(10));
        }
        if (clazz == SQLXML.class) {
            return new JdbcSQLXML(jdbcConnection, value, JdbcLob.State.WITH_VALUE, TraceObject.getNextId(17));
        }
        if (clazz == ResultSet.class) {
            return new JdbcResultSet(jdbcConnection, null, null, value.convertToAnyRow().getResult(), TraceObject.getNextId(4), true, false, false);
        }
        final Object valueToLegacyType = LegacyDateTimeUtils.valueToLegacyType(clazz, value, jdbcConnection);
        if (valueToLegacyType != null) {
            return valueToLegacyType;
        }
        if (value.getValueType() == 35) {
            final Object deserialize = JdbcUtils.deserialize(value.getBytesNoCopy(), jdbcConnection.getJavaObjectSerializer());
            if (clazz.isAssignableFrom(deserialize.getClass())) {
                return deserialize;
            }
        }
        throw DbException.getUnsupportedException("converting to class " + clazz.getName());
    }
    
    public static Class<?> getDefaultClass(final int i, final boolean b) {
        switch (i) {
            case 0: {
                return Void.class;
            }
            case 1:
            case 2:
            case 4:
            case 36: {
                return String.class;
            }
            case 3: {
                return Clob.class;
            }
            case 5:
            case 6:
            case 38: {
                return byte[].class;
            }
            case 7: {
                return Blob.class;
            }
            case 8: {
                return Boolean.class;
            }
            case 9: {
                if (b) {
                    return Integer.class;
                }
                return Byte.class;
            }
            case 10: {
                if (b) {
                    return Integer.class;
                }
                return Short.class;
            }
            case 11: {
                return Integer.class;
            }
            case 12: {
                return Long.class;
            }
            case 13:
            case 16: {
                return BigDecimal.class;
            }
            case 14: {
                return Float.class;
            }
            case 15: {
                return Double.class;
            }
            case 17: {
                return (Class<?>)(b ? Date.class : LocalDate.class);
            }
            case 18: {
                return (Class<?>)(b ? Time.class : LocalTime.class);
            }
            case 19: {
                return OffsetTime.class;
            }
            case 20: {
                return (Class<?>)(b ? Timestamp.class : LocalDateTime.class);
            }
            case 21: {
                return OffsetDateTime.class;
            }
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
                return Interval.class;
            }
            case 35: {
                return (Class<?>)(b ? Object.class : byte[].class);
            }
            case 37: {
                final Class<?> geometry_CLASS = ValueToObjectConverter.GEOMETRY_CLASS;
                return (geometry_CLASS != null) ? geometry_CLASS : String.class;
            }
            case 39: {
                return UUID.class;
            }
            case 40: {
                if (b) {
                    return Array.class;
                }
                return Object[].class;
            }
            case 41: {
                if (b) {
                    return ResultSet.class;
                }
                return Object[].class;
            }
            default: {
                throw DbException.getUnsupportedException("data type " + i);
            }
        }
    }
    
    public static Object valueToDefaultObject(final Value value, final JdbcConnection jdbcConnection, final boolean b) {
        switch (value.getValueType()) {
            case 0: {
                return null;
            }
            case 1:
            case 2:
            case 4:
            case 36: {
                return value.getString();
            }
            case 3: {
                return new JdbcClob(jdbcConnection, value, JdbcLob.State.WITH_VALUE, TraceObject.getNextId(10));
            }
            case 5:
            case 6:
            case 38: {
                return value.getBytes();
            }
            case 7: {
                return new JdbcBlob(jdbcConnection, value, JdbcLob.State.WITH_VALUE, TraceObject.getNextId(9));
            }
            case 8: {
                return value.getBoolean();
            }
            case 9: {
                if (b) {
                    return value.getInt();
                }
                return value.getByte();
            }
            case 10: {
                if (b) {
                    return value.getInt();
                }
                return value.getShort();
            }
            case 11: {
                return value.getInt();
            }
            case 12: {
                return value.getLong();
            }
            case 13:
            case 16: {
                return value.getBigDecimal();
            }
            case 14: {
                return value.getFloat();
            }
            case 15: {
                return value.getDouble();
            }
            case 17: {
                return b ? LegacyDateTimeUtils.toDate(jdbcConnection, null, value) : JSR310Utils.valueToLocalDate(value, null);
            }
            case 18: {
                return b ? LegacyDateTimeUtils.toTime(jdbcConnection, null, value) : JSR310Utils.valueToLocalTime(value, null);
            }
            case 19: {
                return JSR310Utils.valueToOffsetTime(value, null);
            }
            case 20: {
                return b ? LegacyDateTimeUtils.toTimestamp(jdbcConnection, null, value) : JSR310Utils.valueToLocalDateTime(value, null);
            }
            case 21: {
                return JSR310Utils.valueToOffsetDateTime(value, null);
            }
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
                return ((ValueInterval)value).getInterval();
            }
            case 35: {
                return b ? JdbcUtils.deserialize(value.getBytesNoCopy(), jdbcConnection.getJavaObjectSerializer()) : value.getBytes();
            }
            case 37: {
                return (ValueToObjectConverter.GEOMETRY_CLASS != null) ? ((ValueGeometry)value).getGeometry() : value.getString();
            }
            case 39: {
                return ((ValueUuid)value).getUuid();
            }
            case 40: {
                if (b) {
                    return new JdbcArray(jdbcConnection, value, TraceObject.getNextId(16));
                }
                return valueToDefaultArray(value, jdbcConnection, b);
            }
            case 41: {
                if (b) {
                    return new JdbcResultSet(jdbcConnection, null, null, ((ValueRow)value).getResult(), TraceObject.getNextId(4), true, false, false);
                }
                return valueToDefaultArray(value, jdbcConnection, b);
            }
            default: {
                throw DbException.getUnsupportedException("data type " + value.getValueType());
            }
        }
    }
    
    public static Object valueToDefaultArray(final Value value, final JdbcConnection jdbcConnection, final boolean b) {
        final Value[] list = ((ValueCollectionBase)value).getList();
        final int length = list.length;
        final Object[] array = new Object[length];
        for (int i = 0; i < length; ++i) {
            array[i] = valueToDefaultObject(list[i], jdbcConnection, b);
        }
        return array;
    }
    
    public static Value readValue(final Session session, final JdbcResultSet set, final int n) {
        Value value = set.getInternal(n);
        switch (value.getValueType()) {
            case 3: {
                value = session.addTemporaryLob(session.getDataHandler().getLobStorage().createClob(new BufferedReader(value.getReader()), -1L));
                break;
            }
            case 7: {
                value = session.addTemporaryLob(session.getDataHandler().getLobStorage().createBlob(value.getInputStream(), -1L));
                break;
            }
        }
        return value;
    }
    
    private ValueToObjectConverter() {
    }
    
    static {
        Class<Object> loadUserClass;
        try {
            loadUserClass = JdbcUtils.loadUserClass("org.locationtech.jts.geom.Geometry");
        }
        catch (final Exception ex) {
            loadUserClass = null;
        }
        GEOMETRY_CLASS = loadUserClass;
    }
}
