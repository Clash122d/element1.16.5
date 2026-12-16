// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import java.sql.JDBCType;
import ru.elementcraft.commons.__libraries__.h2.api.H2Type;
import java.sql.SQLType;
import java.sql.SQLException;
import java.sql.ResultSetMetaData;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import java.util.HashMap;

public class DataType
{
    private static final HashMap<String, DataType> TYPES_BY_NAME;
    static final DataType[] TYPES_BY_VALUE_TYPE;
    public int type;
    public int sqlType;
    public long minPrecision;
    public long maxPrecision;
    public int minScale;
    public int maxScale;
    public String prefix;
    public String suffix;
    public String params;
    public boolean caseSensitive;
    public boolean supportsPrecision;
    public boolean supportsScale;
    public long defaultPrecision;
    public int defaultScale;
    public boolean specialPrecisionScale;
    
    private static void addInterval(final int n) {
        final IntervalQualifier value = IntervalQualifier.valueOf(n - 22);
        final String string = value.toString();
        final DataType dataType = new DataType();
        dataType.prefix = "INTERVAL '";
        dataType.suffix = "' " + string;
        dataType.supportsPrecision = true;
        dataType.defaultPrecision = 2L;
        dataType.minPrecision = 1L;
        dataType.maxPrecision = 18L;
        if (value.hasSeconds()) {
            dataType.supportsScale = true;
            dataType.defaultScale = 6;
            dataType.maxScale = 9;
            dataType.params = "PRECISION,SCALE";
        }
        else {
            dataType.params = "PRECISION";
        }
        add(n, 1111, dataType, ("INTERVAL " + string).intern());
    }
    
    private static void add(final int type, final int sqlType, final DataType value, final String... array) {
        value.type = type;
        value.sqlType = sqlType;
        if (DataType.TYPES_BY_VALUE_TYPE[type] == null) {
            DataType.TYPES_BY_VALUE_TYPE[type] = value;
        }
        for (int length = array.length, i = 0; i < length; ++i) {
            DataType.TYPES_BY_NAME.put(array[i], value);
        }
    }
    
    public static DataType createNumeric(final int n, final int defaultScale) {
        final DataType dataType4;
        final DataType dataType3;
        final DataType dataType2;
        final DataType dataType = dataType2 = (dataType3 = (dataType4 = new DataType()));
        final long defaultPrecision = n;
        dataType2.minPrecision = defaultPrecision;
        dataType3.maxPrecision = defaultPrecision;
        dataType4.defaultPrecision = defaultPrecision;
        final DataType dataType5 = dataType;
        final DataType dataType6 = dataType;
        dataType.minScale = defaultScale;
        dataType6.maxScale = defaultScale;
        dataType5.defaultScale = defaultScale;
        return dataType;
    }
    
    public static DataType createDate(final int n, final int n2, final String str, final boolean b, final int defaultScale, final int maxScale) {
        final DataType dataType = new DataType();
        dataType.prefix = str + " '";
        dataType.suffix = "'";
        dataType.maxPrecision = n;
        final DataType dataType2 = dataType;
        final DataType dataType3 = dataType;
        final long n3 = n2;
        dataType3.minPrecision = n3;
        dataType2.defaultPrecision = n3;
        if (b) {
            dataType.params = "SCALE";
            dataType.supportsScale = true;
            dataType.maxScale = maxScale;
            dataType.defaultScale = defaultScale;
        }
        return dataType;
    }
    
    private static DataType createString(final boolean b, final boolean b2) {
        return createString(b, b2, "'", "'");
    }
    
    private static DataType createBinary(final boolean b) {
        return createString(false, b, "X'", "'");
    }
    
    private static DataType createString(final boolean caseSensitive, final boolean b, final String prefix, final String suffix) {
        final DataType dataType = new DataType();
        dataType.prefix = prefix;
        dataType.suffix = suffix;
        dataType.params = "LENGTH";
        dataType.caseSensitive = caseSensitive;
        dataType.supportsPrecision = true;
        dataType.minPrecision = 1L;
        dataType.maxPrecision = 1000000000L;
        dataType.defaultPrecision = (b ? 1L : 1000000000L);
        return dataType;
    }
    
    private static DataType createLob(final boolean b) {
        final DataType dataType = b ? createString(true, false) : createBinary(false);
        dataType.maxPrecision = Long.MAX_VALUE;
        dataType.defaultPrecision = Long.MAX_VALUE;
        return dataType;
    }
    
    private static DataType createGeometry() {
        final DataType dataType = new DataType();
        dataType.prefix = "'";
        dataType.suffix = "'";
        dataType.params = "TYPE,SRID";
        dataType.maxPrecision = Long.MAX_VALUE;
        dataType.defaultPrecision = Long.MAX_VALUE;
        return dataType;
    }
    
    public static DataType getDataType(final int n) {
        if (n == -1) {
            throw DbException.get(50004, "?");
        }
        if (n >= 0 && n < 42) {
            return DataType.TYPES_BY_VALUE_TYPE[n];
        }
        return DataType.TYPES_BY_VALUE_TYPE[0];
    }
    
    public static int convertTypeToSQLType(final TypeInfo typeInfo) {
        final int valueType = typeInfo.getValueType();
        switch (valueType) {
            case 13: {
                return (typeInfo.getExtTypeInfo() != null) ? 3 : 2;
            }
            case 14:
            case 15: {
                if (typeInfo.getDeclaredPrecision() >= 0L) {
                    return 6;
                }
                break;
            }
        }
        return getDataType(valueType).sqlType;
    }
    
    public static int convertSQLTypeToValueType(final int n, final String s) {
        switch (n) {
            case -2: {
                if (s.equalsIgnoreCase("UUID")) {
                    return 39;
                }
                break;
            }
            case 1111: {
                final DataType dataType = DataType.TYPES_BY_NAME.get(StringUtils.toUpperEnglish(s));
                if (dataType != null) {
                    return dataType.type;
                }
                break;
            }
        }
        return convertSQLTypeToValueType(n);
    }
    
    public static int getValueTypeFromResultSet(final ResultSetMetaData resultSetMetaData, final int n) throws SQLException {
        return convertSQLTypeToValueType(resultSetMetaData.getColumnType(n), resultSetMetaData.getColumnTypeName(n));
    }
    
    public static boolean isBinaryColumn(final ResultSetMetaData resultSetMetaData, final int n) throws SQLException {
        switch (resultSetMetaData.getColumnType(n)) {
            case -2: {
                if (resultSetMetaData.getColumnTypeName(n).equals("UUID")) {
                    break;
                }
                return true;
            }
            case -4:
            case -3:
            case 2000:
            case 2004: {
                return true;
            }
        }
        return false;
    }
    
    public static int convertSQLTypeToValueType(final SQLType sqlType) {
        if (sqlType instanceof H2Type) {
            return sqlType.getVendorTypeNumber();
        }
        if (sqlType instanceof JDBCType) {
            return convertSQLTypeToValueType(sqlType.getVendorTypeNumber());
        }
        throw DbException.get(50004, (sqlType == null) ? "<null>" : unknownSqlTypeToString(new StringBuilder(), sqlType).toString());
    }
    
    public static int convertSQLTypeToValueType(final int i) {
        switch (i) {
            case -15:
            case 1: {
                return 1;
            }
            case -16:
            case -9:
            case -1:
            case 12: {
                return 2;
            }
            case 2:
            case 3: {
                return 13;
            }
            case -7:
            case 16: {
                return 8;
            }
            case 4: {
                return 11;
            }
            case 5: {
                return 10;
            }
            case -6: {
                return 9;
            }
            case -5: {
                return 12;
            }
            case 7: {
                return 14;
            }
            case 6:
            case 8: {
                return 15;
            }
            case -2: {
                return 5;
            }
            case -4:
            case -3: {
                return 6;
            }
            case 1111: {
                return -1;
            }
            case 2000: {
                return 35;
            }
            case 91: {
                return 17;
            }
            case 92: {
                return 18;
            }
            case 93: {
                return 20;
            }
            case 2013: {
                return 19;
            }
            case 2014: {
                return 21;
            }
            case 2004: {
                return 7;
            }
            case 2005:
            case 2011: {
                return 3;
            }
            case 0: {
                return 0;
            }
            case 2003: {
                return 40;
            }
            default: {
                throw DbException.get(50004, Integer.toString(i));
            }
        }
    }
    
    public static String sqlTypeToString(final SQLType sqlType) {
        if (sqlType == null) {
            return "null";
        }
        if (sqlType instanceof JDBCType) {
            return "JDBCType." + sqlType.getName();
        }
        if (sqlType instanceof H2Type) {
            return sqlType.toString();
        }
        return unknownSqlTypeToString(new StringBuilder("/* "), sqlType).append(" */ null").toString();
    }
    
    private static StringBuilder unknownSqlTypeToString(final StringBuilder sb, final SQLType sqlType) {
        return sb.append(StringUtils.quoteJavaString(sqlType.getVendor())).append('/').append(StringUtils.quoteJavaString(sqlType.getName())).append(" [").append(sqlType.getVendorTypeNumber()).append(']');
    }
    
    public static DataType getTypeByName(final String s, final Mode mode) {
        DataType dataType = mode.typeByNameMap.get(s);
        if (dataType == null) {
            dataType = DataType.TYPES_BY_NAME.get(s);
        }
        return dataType;
    }
    
    public static boolean isIndexable(final TypeInfo typeInfo) {
        switch (typeInfo.getValueType()) {
            case -1:
            case 0:
            case 3:
            case 7: {
                return false;
            }
            case 40: {
                return isIndexable((TypeInfo)typeInfo.getExtTypeInfo());
            }
            case 41: {
                final Iterator<Map.Entry<String, TypeInfo>> iterator = ((ExtTypeInfoRow)typeInfo.getExtTypeInfo()).getFields().iterator();
                while (iterator.hasNext()) {
                    if (!isIndexable(((Map.Entry<K, TypeInfo>)iterator.next()).getValue())) {
                        return false;
                    }
                }
                break;
            }
        }
        return true;
    }
    
    public static boolean areStableComparable(final TypeInfo typeInfo, final TypeInfo typeInfo2) {
        final int valueType = typeInfo.getValueType();
        final int valueType2 = typeInfo2.getValueType();
        switch (valueType) {
            case -1:
            case 0:
            case 3:
            case 7:
            case 41: {
                return false;
            }
            case 17:
            case 20: {
                return valueType2 == 17 || valueType2 == 20;
            }
            case 18:
            case 19:
            case 21: {
                return valueType == valueType2;
            }
            case 40: {
                return valueType2 == 40 && areStableComparable((TypeInfo)typeInfo.getExtTypeInfo(), (TypeInfo)typeInfo2.getExtTypeInfo());
            }
            default: {
                switch (valueType2) {
                    case -1:
                    case 0:
                    case 3:
                    case 7:
                    case 41: {
                        return false;
                    }
                    default: {
                        return true;
                    }
                }
                break;
            }
        }
    }
    
    public static boolean isDateTimeType(final int n) {
        return n >= 17 && n <= 21;
    }
    
    public static boolean isIntervalType(final int n) {
        return n >= 22 && n <= 34;
    }
    
    public static boolean isYearMonthIntervalType(final int n) {
        return n == 22 || n == 23 || n == 28;
    }
    
    public static boolean isLargeObject(final int n) {
        return n == 7 || n == 3;
    }
    
    public static boolean isNumericType(final int n) {
        return n >= 9 && n <= 16;
    }
    
    public static boolean isBinaryStringType(final int n) {
        return n >= 5 && n <= 7;
    }
    
    public static boolean isCharacterStringType(final int n) {
        return n >= 1 && n <= 4;
    }
    
    public static boolean isStringType(final int n) {
        return n == 2 || n == 1 || n == 4;
    }
    
    public static boolean isBinaryStringOrSpecialBinaryType(final int n) {
        switch (n) {
            case 5:
            case 6:
            case 7:
            case 35:
            case 37:
            case 38:
            case 39: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static boolean hasTotalOrdering(final int n) {
        switch (n) {
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
            case 18:
            case 20:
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
            case 35:
            case 36:
            case 37:
            case 39: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static long addPrecision(final long n, final long n2) {
        final long n3 = n + n2;
        if ((n | n2 | n3) < 0L) {
            return Long.MAX_VALUE;
        }
        return n3;
    }
    
    public static Object getDefaultForPrimitiveType(final Class<?> clazz) {
        if (clazz == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (clazz == Byte.TYPE) {
            return 0;
        }
        if (clazz == Character.TYPE) {
            return '\0';
        }
        if (clazz == Short.TYPE) {
            return 0;
        }
        if (clazz == Integer.TYPE) {
            return 0;
        }
        if (clazz == Long.TYPE) {
            return 0L;
        }
        if (clazz == Float.TYPE) {
            return 0.0f;
        }
        if (clazz == Double.TYPE) {
            return 0.0;
        }
        throw DbException.getInternalError("primitive=" + clazz.toString());
    }
    
    static {
        TYPES_BY_NAME = new HashMap<String, DataType>(128);
        TYPES_BY_VALUE_TYPE = new DataType[42];
        final DataType dataType3;
        final DataType dataType2;
        final DataType dataType = dataType2 = (dataType3 = new DataType());
        final long defaultPrecision = 1L;
        dataType.minPrecision = defaultPrecision;
        dataType2.maxPrecision = defaultPrecision;
        dataType3.defaultPrecision = defaultPrecision;
        add(0, 0, dataType, "NULL");
        add(1, 1, createString(true, true), "CHARACTER", "CHAR", "NCHAR", "NATIONAL CHARACTER", "NATIONAL CHAR");
        add(2, 12, createString(true, false), "CHARACTER VARYING", "VARCHAR", "CHAR VARYING", "NCHAR VARYING", "NATIONAL CHARACTER VARYING", "NATIONAL CHAR VARYING", "VARCHAR2", "NVARCHAR", "NVARCHAR2", "VARCHAR_CASESENSITIVE", "TID", "LONGVARCHAR", "LONGNVARCHAR", "TINYTEXT", "TEXT", "MEDIUMTEXT", "LONGTEXT", "NTEXT");
        add(3, 2005, createLob(true), "CHARACTER LARGE OBJECT", "CLOB", "CHAR LARGE OBJECT", "NCLOB", "NCHAR LARGE OBJECT", "NATIONAL CHARACTER LARGE OBJECT");
        add(4, 12, createString(false, false), "VARCHAR_IGNORECASE");
        add(5, -2, createBinary(true), "BINARY");
        add(6, -3, createBinary(false), "BINARY VARYING", "VARBINARY", "RAW", "BYTEA", "LONG RAW", "LONGVARBINARY");
        add(7, 2004, createLob(false), "BINARY LARGE OBJECT", "BLOB", "TINYBLOB", "MEDIUMBLOB", "LONGBLOB", "IMAGE");
        add(8, 16, createNumeric(1, 0), "BOOLEAN", "BIT", "BOOL");
        add(9, -6, createNumeric(8, 0), "TINYINT");
        add(10, 5, createNumeric(16, 0), "SMALLINT", "INT2");
        add(11, 4, createNumeric(32, 0), "INTEGER", "INT", "MEDIUMINT", "INT4", "SIGNED");
        add(12, -5, createNumeric(64, 0), "BIGINT", "INT8", "LONG");
        final DataType dataType4 = new DataType();
        dataType4.minPrecision = 1L;
        final DataType dataType5 = dataType4;
        final DataType dataType6 = dataType4;
        final long n = 100000L;
        dataType6.maxPrecision = n;
        dataType5.defaultPrecision = n;
        dataType4.defaultScale = 0;
        dataType4.maxScale = 100000;
        dataType4.minScale = 0;
        dataType4.params = "PRECISION,SCALE";
        dataType4.supportsPrecision = true;
        dataType4.supportsScale = true;
        add(13, 2, dataType4, "NUMERIC", "DECIMAL", "DEC");
        add(14, 7, createNumeric(24, 0), "REAL", "FLOAT4");
        add(15, 8, createNumeric(53, 0), "DOUBLE PRECISION", "DOUBLE", "FLOAT8");
        add(15, 6, createNumeric(53, 0), "FLOAT");
        final DataType dataType7 = new DataType();
        dataType7.minPrecision = 1L;
        final DataType dataType8 = dataType7;
        final DataType dataType9 = dataType7;
        final long n2 = 100000L;
        dataType9.maxPrecision = n2;
        dataType8.defaultPrecision = n2;
        dataType7.params = "PRECISION";
        dataType7.supportsPrecision = true;
        add(16, 2, dataType7, "DECFLOAT");
        add(17, 91, createDate(10, 10, "DATE", false, 0, 0), "DATE");
        add(18, 92, createDate(18, 8, "TIME", true, 0, 9), "TIME", "TIME WITHOUT TIME ZONE");
        add(19, 2013, createDate(24, 14, "TIME WITH TIME ZONE", true, 0, 9), "TIME WITH TIME ZONE");
        add(20, 93, createDate(29, 26, "TIMESTAMP", true, 6, 9), "TIMESTAMP", "TIMESTAMP WITHOUT TIME ZONE", "DATETIME", "DATETIME2", "SMALLDATETIME");
        add(21, 2014, createDate(35, 32, "TIMESTAMP WITH TIME ZONE", true, 6, 9), "TIMESTAMP WITH TIME ZONE");
        for (int i = 22; i <= 34; ++i) {
            addInterval(i);
        }
        add(35, 2000, createBinary(false), "JAVA_OBJECT", "OBJECT", "OTHER");
        final DataType string = createString(false, false);
        string.supportsPrecision = false;
        string.params = "ELEMENT [,...]";
        add(36, 1111, string, "ENUM");
        add(37, 1111, createGeometry(), "GEOMETRY");
        add(38, 1111, createString(true, false, "JSON '", "'"), "JSON");
        final DataType dataType12;
        final DataType dataType11;
        final DataType dataType10 = dataType11 = (dataType12 = new DataType());
        final String s = "'";
        dataType11.suffix = s;
        dataType12.prefix = s;
        final DataType dataType13 = dataType10;
        final DataType dataType14 = dataType10;
        final DataType dataType15 = dataType10;
        final long defaultPrecision2 = 16L;
        dataType15.minPrecision = defaultPrecision2;
        dataType14.maxPrecision = defaultPrecision2;
        dataType13.defaultPrecision = defaultPrecision2;
        add(39, -2, dataType10, "UUID");
        final DataType dataType16 = new DataType();
        dataType16.prefix = "ARRAY[";
        dataType16.suffix = "]";
        dataType16.params = "CARDINALITY";
        dataType16.supportsPrecision = true;
        final DataType dataType17 = dataType16;
        final DataType dataType18 = dataType16;
        final long n3 = 65536L;
        dataType18.maxPrecision = n3;
        dataType17.defaultPrecision = n3;
        add(40, 2003, dataType16, "ARRAY");
        final DataType dataType19 = new DataType();
        dataType19.prefix = "ROW(";
        dataType19.suffix = ")";
        dataType19.params = "NAME DATA_TYPE [,...]";
        add(41, 1111, dataType19, "ROW");
    }
}
