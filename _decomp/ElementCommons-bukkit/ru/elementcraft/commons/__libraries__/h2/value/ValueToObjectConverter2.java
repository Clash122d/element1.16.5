// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.h2.util.JSR310Utils;
import java.io.BufferedReader;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcResultSet;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.util.LegacyDateTimeUtils;
import java.sql.ResultSet;
import java.sql.Array;
import java.math.BigDecimal;
import java.io.InputStream;
import java.sql.Blob;
import java.io.Reader;
import java.sql.Clob;
import java.util.UUID;
import java.time.Duration;
import java.time.Period;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import java.time.OffsetTime;
import java.time.LocalTime;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public final class ValueToObjectConverter2 extends TraceObject
{
    public static TypeInfo classToType(Class<?> nonPrimitiveClass) {
        if (nonPrimitiveClass == null) {
            return TypeInfo.TYPE_NULL;
        }
        if (nonPrimitiveClass.isPrimitive()) {
            nonPrimitiveClass = Utils.getNonPrimitiveClass(nonPrimitiveClass);
        }
        if (nonPrimitiveClass == Void.class) {
            return TypeInfo.TYPE_NULL;
        }
        if (nonPrimitiveClass == String.class || nonPrimitiveClass == Character.class) {
            return TypeInfo.TYPE_VARCHAR;
        }
        if (nonPrimitiveClass == byte[].class) {
            return TypeInfo.TYPE_VARBINARY;
        }
        if (nonPrimitiveClass == Boolean.class) {
            return TypeInfo.TYPE_BOOLEAN;
        }
        if (nonPrimitiveClass == Byte.class) {
            return TypeInfo.TYPE_TINYINT;
        }
        if (nonPrimitiveClass == Short.class) {
            return TypeInfo.TYPE_SMALLINT;
        }
        if (nonPrimitiveClass == Integer.class) {
            return TypeInfo.TYPE_INTEGER;
        }
        if (nonPrimitiveClass == Long.class) {
            return TypeInfo.TYPE_BIGINT;
        }
        if (nonPrimitiveClass == Float.class) {
            return TypeInfo.TYPE_REAL;
        }
        if (nonPrimitiveClass == Double.class) {
            return TypeInfo.TYPE_DOUBLE;
        }
        if (nonPrimitiveClass == LocalDate.class) {
            return TypeInfo.TYPE_DATE;
        }
        if (nonPrimitiveClass == LocalTime.class) {
            return TypeInfo.TYPE_TIME;
        }
        if (nonPrimitiveClass == OffsetTime.class) {
            return TypeInfo.TYPE_TIME_TZ;
        }
        if (nonPrimitiveClass == LocalDateTime.class) {
            return TypeInfo.TYPE_TIMESTAMP;
        }
        if (nonPrimitiveClass == OffsetDateTime.class || nonPrimitiveClass == ZonedDateTime.class || nonPrimitiveClass == Instant.class) {
            return TypeInfo.TYPE_TIMESTAMP_TZ;
        }
        if (nonPrimitiveClass == Period.class) {
            return TypeInfo.TYPE_INTERVAL_YEAR_TO_MONTH;
        }
        if (nonPrimitiveClass == Duration.class) {
            return TypeInfo.TYPE_INTERVAL_DAY_TO_SECOND;
        }
        if (UUID.class == nonPrimitiveClass) {
            return TypeInfo.TYPE_UUID;
        }
        if (nonPrimitiveClass.isArray()) {
            return TypeInfo.getTypeInfo(40, 2147483647L, 0, classToType(nonPrimitiveClass.getComponentType()));
        }
        if (Clob.class.isAssignableFrom(nonPrimitiveClass) || Reader.class.isAssignableFrom(nonPrimitiveClass)) {
            return TypeInfo.TYPE_CLOB;
        }
        if (Blob.class.isAssignableFrom(nonPrimitiveClass) || InputStream.class.isAssignableFrom(nonPrimitiveClass)) {
            return TypeInfo.TYPE_BLOB;
        }
        if (BigDecimal.class.isAssignableFrom(nonPrimitiveClass)) {
            return TypeInfo.TYPE_NUMERIC_FLOATING_POINT;
        }
        if (ValueToObjectConverter.GEOMETRY_CLASS != null && ValueToObjectConverter.GEOMETRY_CLASS.isAssignableFrom(nonPrimitiveClass)) {
            return TypeInfo.TYPE_GEOMETRY;
        }
        if (Array.class.isAssignableFrom(nonPrimitiveClass)) {
            return TypeInfo.TYPE_ARRAY_UNKNOWN;
        }
        if (ResultSet.class.isAssignableFrom(nonPrimitiveClass)) {
            return TypeInfo.TYPE_ROW_EMPTY;
        }
        final TypeInfo legacyClassToType = LegacyDateTimeUtils.legacyClassToType(nonPrimitiveClass);
        if (legacyClassToType != null) {
            return legacyClassToType;
        }
        return TypeInfo.TYPE_JAVA_OBJECT;
    }
    
    public static Value readValue(final Session session, final ResultSet set, final int n, final int n2) {
        Value value;
        if (set instanceof JdbcResultSet) {
            value = ValueToObjectConverter.readValue(session, (JdbcResultSet)set, n);
        }
        else {
            try {
                value = readValueOther(session, set, n, n2);
            }
            catch (final SQLException ex) {
                throw DbException.convert(ex);
            }
        }
        return value;
    }
    
    private static Value readValueOther(final Session session, final ResultSet set, final int n, final int i) throws SQLException {
        Value value = null;
        switch (i) {
            case 0: {
                value = ValueNull.INSTANCE;
                break;
            }
            case 1: {
                final String string = set.getString(n);
                value = ((string == null) ? ValueNull.INSTANCE : ValueChar.get(string));
                break;
            }
            case 2: {
                final String string2 = set.getString(n);
                value = ((string2 == null) ? ValueNull.INSTANCE : ValueVarchar.get(string2, session));
                break;
            }
            case 3: {
                if (session == null) {
                    final String string3 = set.getString(n);
                    value = ((string3 == null) ? ValueNull.INSTANCE : ValueClob.createSmall(string3));
                    break;
                }
                final Reader characterStream = set.getCharacterStream(n);
                value = ((characterStream == null) ? ValueNull.INSTANCE : session.addTemporaryLob(session.getDataHandler().getLobStorage().createClob(new BufferedReader(characterStream), -1L)));
                break;
            }
            case 4: {
                final String string4 = set.getString(n);
                value = ((string4 == null) ? ValueNull.INSTANCE : ValueVarcharIgnoreCase.get(string4));
                break;
            }
            case 5: {
                final byte[] bytes = set.getBytes(n);
                value = ((bytes == null) ? ValueNull.INSTANCE : ValueBinary.getNoCopy(bytes));
                break;
            }
            case 6: {
                final byte[] bytes2 = set.getBytes(n);
                value = ((bytes2 == null) ? ValueNull.INSTANCE : ValueVarbinary.getNoCopy(bytes2));
                break;
            }
            case 7: {
                if (session == null) {
                    final byte[] bytes3 = set.getBytes(n);
                    value = ((bytes3 == null) ? ValueNull.INSTANCE : ValueBlob.createSmall(bytes3));
                    break;
                }
                final InputStream binaryStream = set.getBinaryStream(n);
                value = ((binaryStream == null) ? ValueNull.INSTANCE : session.addTemporaryLob(session.getDataHandler().getLobStorage().createBlob(binaryStream, -1L)));
                break;
            }
            case 8: {
                final boolean boolean1 = set.getBoolean(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueBoolean.get(boolean1));
                break;
            }
            case 9: {
                final byte byte1 = set.getByte(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueTinyint.get(byte1));
                break;
            }
            case 10: {
                final short short1 = set.getShort(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueSmallint.get(short1));
                break;
            }
            case 11: {
                final int int1 = set.getInt(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueInteger.get(int1));
                break;
            }
            case 12: {
                final long long1 = set.getLong(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueBigint.get(long1));
                break;
            }
            case 13: {
                final BigDecimal bigDecimal = set.getBigDecimal(n);
                value = ((bigDecimal == null) ? ValueNull.INSTANCE : ValueNumeric.getAnyScale(bigDecimal));
                break;
            }
            case 14: {
                final float float1 = set.getFloat(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueReal.get(float1));
                break;
            }
            case 15: {
                final double double1 = set.getDouble(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueDouble.get(double1));
                break;
            }
            case 16: {
                final BigDecimal bigDecimal2 = set.getBigDecimal(n);
                value = ((bigDecimal2 == null) ? ValueNull.INSTANCE : ValueDecfloat.get(bigDecimal2));
                break;
            }
            case 17: {
                try {
                    final LocalDate localDate = set.getObject(n, LocalDate.class);
                    value = ((localDate == null) ? ValueNull.INSTANCE : JSR310Utils.localDateToValue(localDate));
                }
                catch (final SQLException ex) {
                    final Date date = set.getDate(n);
                    value = ((date == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromDate(session, null, date));
                }
                break;
            }
            case 18: {
                try {
                    final LocalTime localTime = set.getObject(n, LocalTime.class);
                    value = ((localTime == null) ? ValueNull.INSTANCE : JSR310Utils.localTimeToValue(localTime));
                }
                catch (final SQLException ex2) {
                    final Time time = set.getTime(n);
                    value = ((time == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTime(session, null, time));
                }
                break;
            }
            case 19: {
                try {
                    final OffsetTime offsetTime = set.getObject(n, OffsetTime.class);
                    value = ((offsetTime == null) ? ValueNull.INSTANCE : JSR310Utils.offsetTimeToValue(offsetTime));
                }
                catch (final SQLException ex3) {
                    final Object object = set.getObject(n);
                    if (object == null) {
                        value = ValueNull.INSTANCE;
                    }
                    else {
                        value = ValueTimeTimeZone.parse(object.toString());
                    }
                }
                break;
            }
            case 20: {
                try {
                    final LocalDateTime localDateTime = set.getObject(n, LocalDateTime.class);
                    value = ((localDateTime == null) ? ValueNull.INSTANCE : JSR310Utils.localDateTimeToValue(localDateTime));
                }
                catch (final SQLException ex4) {
                    final Timestamp timestamp = set.getTimestamp(n);
                    value = ((timestamp == null) ? ValueNull.INSTANCE : LegacyDateTimeUtils.fromTimestamp(session, null, timestamp));
                }
                break;
            }
            case 21: {
                try {
                    final OffsetDateTime offsetDateTime = set.getObject(n, OffsetDateTime.class);
                    value = ((offsetDateTime == null) ? ValueNull.INSTANCE : JSR310Utils.offsetDateTimeToValue(offsetDateTime));
                }
                catch (final SQLException ex5) {
                    final Object object2 = set.getObject(n);
                    if (object2 == null) {
                        value = ValueNull.INSTANCE;
                    }
                    else if (object2 instanceof ZonedDateTime) {
                        value = JSR310Utils.zonedDateTimeToValue((ZonedDateTime)object2);
                    }
                    else {
                        value = ValueTimestampTimeZone.parse(object2.toString(), session);
                    }
                }
                break;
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
                final String string5 = set.getString(n);
                value = ((string5 == null) ? ValueNull.INSTANCE : IntervalUtils.parseFormattedInterval(IntervalQualifier.valueOf(i - 22), string5));
                break;
            }
            case 35: {
                byte[] bytes4;
                try {
                    bytes4 = set.getBytes(n);
                }
                catch (final SQLException ex6) {
                    try {
                        final Object object3 = set.getObject(n);
                        bytes4 = (byte[])((object3 != null) ? JdbcUtils.serialize(object3, session.getJavaObjectSerializer()) : null);
                    }
                    catch (final Exception ex7) {
                        throw DbException.convert(ex7);
                    }
                }
                value = ((bytes4 == null) ? ValueNull.INSTANCE : ValueJavaObject.getNoCopy(bytes4));
                break;
            }
            case 36: {
                final int int2 = set.getInt(n);
                value = (set.wasNull() ? ValueNull.INSTANCE : ValueInteger.get(int2));
                break;
            }
            case 37: {
                final Object object4 = set.getObject(n);
                value = ((object4 == null) ? ValueNull.INSTANCE : ValueGeometry.getFromGeometry(object4));
                break;
            }
            case 38: {
                final Object object5 = set.getObject(n);
                if (object5 == null) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                final Class<? extends byte[]> class1 = ((byte[])object5).getClass();
                if (class1 == byte[].class) {
                    value = ValueJson.fromJson((byte[])object5);
                }
                else if (class1 == String.class) {
                    value = ValueJson.fromJson((String)object5);
                }
                else {
                    value = ValueJson.fromJson(object5.toString());
                }
                break;
            }
            case 39: {
                final Object object6 = set.getObject(n);
                if (object6 == null) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                if (object6 instanceof UUID) {
                    value = ValueUuid.get((UUID)object6);
                    break;
                }
                if (object6 instanceof byte[]) {
                    value = ValueUuid.get((byte[])object6);
                    break;
                }
                value = ValueUuid.get((String)object6);
                break;
            }
            case 40: {
                final Array array = set.getArray(n);
                if (array == null) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                final Object[] array2 = (Object[])array.getArray();
                if (array2 == null) {
                    value = ValueNull.INSTANCE;
                }
                else {
                    final int length = array2.length;
                    final Value[] array3 = new Value[length];
                    for (int j = 0; j < length; ++j) {
                        array3[j] = ValueToObjectConverter.objectToValue(session, array2[j], 0);
                    }
                    value = ValueArray.get(array3, session);
                }
                break;
            }
            case 41: {
                final Object object7 = set.getObject(n);
                if (object7 == null) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                if (object7 instanceof ResultSet) {
                    value = ValueToObjectConverter.resultSetToValue(session, (ResultSet)object7);
                    break;
                }
                final Object[] array4 = (Object[])object7;
                final int length2 = array4.length;
                final Value[] array5 = new Value[length2];
                for (int k = 0; k < length2; ++k) {
                    array5[k] = ValueToObjectConverter.objectToValue(session, array4[k], 0);
                }
                value = ValueRow.get(array5);
                break;
            }
            default: {
                throw DbException.getInternalError("data type " + i);
            }
        }
        return value;
    }
    
    private ValueToObjectConverter2() {
    }
}
