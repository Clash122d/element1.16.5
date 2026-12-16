// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc;

import java.util.HashMap;
import java.util.Iterator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import java.util.Map;

public class TypeValMapper
{
    private static final Map<SqlType, int[]> typeToValMap;
    
    public static int getTypeValForSqlType(final SqlType sqlType) throws SQLException {
        final int[] typeVals = TypeValMapper.typeToValMap.get(sqlType);
        if (typeVals == null) {
            throw new SQLException("SqlType is unknown to type val mapping: " + sqlType);
        }
        if (typeVals.length == 0) {
            throw new SQLException("SqlType does not have any JDBC type value mapping: " + sqlType);
        }
        return typeVals[0];
    }
    
    public static SqlType getSqlTypeForTypeVal(final int typeVal) {
        for (final Map.Entry<SqlType, int[]> entry : TypeValMapper.typeToValMap.entrySet()) {
            for (final int val : entry.getValue()) {
                if (val == typeVal) {
                    return entry.getKey();
                }
            }
        }
        return SqlType.UNKNOWN;
    }
    
    static {
        typeToValMap = new HashMap<SqlType, int[]>();
        for (final SqlType sqlType : SqlType.values()) {
            int[] values = null;
            switch (sqlType) {
                case STRING: {
                    values = new int[] { 12 };
                    break;
                }
                case LONG_STRING: {
                    values = new int[] { -1 };
                    break;
                }
                case DATE: {
                    values = new int[] { 93 };
                    break;
                }
                case BOOLEAN: {
                    values = new int[] { 16 };
                    break;
                }
                case CHAR: {
                    values = new int[] { 1 };
                    break;
                }
                case BYTE: {
                    values = new int[] { -6 };
                    break;
                }
                case BYTE_ARRAY: {
                    values = new int[] { -3 };
                    break;
                }
                case SHORT: {
                    values = new int[] { 5 };
                    break;
                }
                case INTEGER: {
                    values = new int[] { 4 };
                    break;
                }
                case LONG: {
                    values = new int[] { -5 };
                    break;
                }
                case FLOAT: {
                    values = new int[] { 6 };
                    break;
                }
                case DOUBLE: {
                    values = new int[] { 8 };
                    break;
                }
                case SERIALIZABLE: {
                    values = new int[] { -3 };
                    break;
                }
                case BLOB: {
                    values = new int[] { 2004 };
                    break;
                }
                case BIG_DECIMAL: {
                    values = new int[] { 3, 2 };
                    break;
                }
                case UUID: {
                    values = new int[] { 1111 };
                    break;
                }
                case OTHER: {
                    values = new int[] { 1111 };
                    break;
                }
                case UNKNOWN: {
                    values = new int[0];
                    break;
                }
                default: {
                    throw new IllegalArgumentException("No JDBC mapping for unknown SqlType " + sqlType);
                }
            }
            TypeValMapper.typeToValMap.put(sqlType, values);
        }
    }
}
