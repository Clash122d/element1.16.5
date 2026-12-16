// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.SqlTypes;
import java.sql.Types;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.lang.reflect.Field;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class JdbcTypeNameMapper
{
    private static final CoreMessageLogger LOG;
    private static final Map<Integer, String> JDBC_TYPE_MAP;
    private static final Map<Integer, String> SQL_TYPE_MAP;
    private static final Map<String, Integer> SQL_TYPE_NAME_MAP;
    
    private static Map<Integer, String> buildJdbcTypeMap(final Class<?> typesClass) {
        final HashMap<Integer, String> map = new HashMap<Integer, String>();
        for (final Field field : typesClass.getFields()) {
            try {
                final int code = field.getInt(null);
                final String old = map.put(code, field.getName());
                if (old != null) {
                    JdbcTypeNameMapper.LOG.JavaSqlTypesMappedSameCodeMultipleTimes(code, old, field.getName());
                }
            }
            catch (final IllegalAccessException e) {
                throw new HibernateException("Unable to access JDBC type mapping [" + field.getName(), (Throwable)e);
            }
        }
        return Collections.unmodifiableMap((Map<? extends Integer, ? extends String>)map);
    }
    
    private static Map<String, Integer> buildJdbcTypeNameMap(final Class<?> typesClass) {
        final HashMap<String, Integer> map = new HashMap<String, Integer>();
        for (final Field field : typesClass.getFields()) {
            try {
                final int code = field.getInt(null);
                map.put(field.getName(), code);
            }
            catch (final IllegalAccessException e) {
                throw new HibernateException("Unable to access JDBC type mapping [" + field.getName(), (Throwable)e);
            }
        }
        return Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)map);
    }
    
    public static boolean isStandardTypeCode(final int typeCode) {
        return isStandardTypeCode(Integer.valueOf(typeCode));
    }
    
    public static boolean isStandardTypeCode(final Integer typeCode) {
        return JdbcTypeNameMapper.JDBC_TYPE_MAP.containsKey(typeCode);
    }
    
    public static String getTypeName(final Integer typeCode) {
        final String name = JdbcTypeNameMapper.SQL_TYPE_MAP.get(typeCode);
        if (name == null) {
            return "UNKNOWN(" + typeCode;
        }
        return name;
    }
    
    public static Integer getTypeCode(final String typeName) {
        return JdbcTypeNameMapper.SQL_TYPE_NAME_MAP.get(typeName);
    }
    
    private JdbcTypeNameMapper() {
    }
    
    static {
        LOG = CoreLogging.messageLogger(JdbcTypeNameMapper.class);
        JDBC_TYPE_MAP = buildJdbcTypeMap(Types.class);
        SQL_TYPE_MAP = buildJdbcTypeMap(SqlTypes.class);
        SQL_TYPE_NAME_MAP = buildJdbcTypeNameMap(SqlTypes.class);
    }
}
