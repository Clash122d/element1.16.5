// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.NClob;
import java.util.Calendar;
import java.time.Duration;
import java.net.Inet6Address;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.UUID;
import java.sql.SQLXML;
import java.sql.RowId;
import java.sql.Ref;
import java.sql.Struct;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Array;
import java.sql.Clob;
import java.sql.Blob;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.OffsetTime;
import java.time.LocalTime;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.math.BigInteger;
import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class JdbcTypeJavaClassMappings
{
    private static final Logger log;
    public static final JdbcTypeJavaClassMappings INSTANCE;
    private final ConcurrentHashMap<Class<?>, Integer> javaClassToJdbcTypeCodeMap;
    private final ConcurrentHashMap<Integer, Class<?>> jdbcTypeCodeToJavaClassMap;
    
    private JdbcTypeJavaClassMappings() {
        this.javaClassToJdbcTypeCodeMap = buildJavaClassToJdbcTypeCodeMappings();
        this.jdbcTypeCodeToJavaClassMap = buildJdbcTypeCodeToJavaClassMappings();
    }
    
    public int determineJdbcTypeCodeForJavaClass(final Class<?> cls) {
        final Integer typeCode = this.javaClassToJdbcTypeCodeMap.get(cls);
        if (typeCode != null) {
            return typeCode;
        }
        final int specialCode = cls.hashCode();
        JdbcTypeJavaClassMappings.log.debug("JDBC type code mapping not known for class [" + cls.getName() + "]; using custom code [" + specialCode);
        return specialCode;
    }
    
    public Class<?> determineJavaClassForJdbcTypeCode(final Integer typeCode) {
        final Class<?> cls = this.jdbcTypeCodeToJavaClassMap.get(typeCode);
        if (cls != null) {
            return cls;
        }
        JdbcTypeJavaClassMappings.log.debugf("Java Class mapping not known for JDBC type code [%s]; using java.lang.Object", typeCode);
        return Object.class;
    }
    
    public Class<?> determineJavaClassForJdbcTypeCode(final int typeCode) {
        return this.determineJavaClassForJdbcTypeCode(Integer.valueOf(typeCode));
    }
    
    private static ConcurrentHashMap<Class<?>, Integer> buildJavaClassToJdbcTypeCodeMappings() {
        final ConcurrentHashMap<Class<?>, Integer> workMap = new ConcurrentHashMap<Class<?>, Integer>();
        workMap.put(String.class, 12);
        workMap.put(BigDecimal.class, 2);
        workMap.put(BigInteger.class, 2);
        workMap.put(Boolean.class, -7);
        workMap.put(Byte.class, -6);
        workMap.put(Short.class, 5);
        workMap.put(Integer.class, 4);
        workMap.put(Long.class, -5);
        workMap.put(Float.class, 7);
        workMap.put(Double.class, 8);
        workMap.put(byte[].class, -3);
        workMap.put(Date.class, 91);
        workMap.put(Time.class, 92);
        workMap.put(Timestamp.class, 93);
        workMap.put(LocalTime.class, 92);
        workMap.put(OffsetTime.class, 2013);
        workMap.put(LocalDate.class, 91);
        workMap.put(LocalDateTime.class, 93);
        workMap.put(OffsetDateTime.class, 2014);
        workMap.put(ZonedDateTime.class, 2014);
        workMap.put(Instant.class, 3003);
        workMap.put(Blob.class, 2004);
        workMap.put(Clob.class, 2005);
        workMap.put(Array.class, 2003);
        workMap.put(Struct.class, 2002);
        workMap.put(Ref.class, 2006);
        workMap.put(Class.class, 2000);
        workMap.put(RowId.class, -8);
        workMap.put(SQLXML.class, 2009);
        workMap.put(UUID.class, 3000);
        workMap.put(InetAddress.class, 3002);
        workMap.put(Inet4Address.class, 3002);
        workMap.put(Inet6Address.class, 3002);
        workMap.put(Duration.class, 3100);
        workMap.put(Character.class, 1);
        workMap.put(char[].class, 12);
        workMap.put(java.util.Date.class, 93);
        workMap.put(Calendar.class, 93);
        return workMap;
    }
    
    private static ConcurrentHashMap<Integer, Class<?>> buildJdbcTypeCodeToJavaClassMappings() {
        final ConcurrentHashMap<Integer, Class<?>> workMap = new ConcurrentHashMap<Integer, Class<?>>();
        workMap.put(1, String.class);
        workMap.put(12, String.class);
        workMap.put(-1, String.class);
        workMap.put(-15, String.class);
        workMap.put(-9, String.class);
        workMap.put(-16, String.class);
        workMap.put(2, BigDecimal.class);
        workMap.put(3, BigDecimal.class);
        workMap.put(-7, Boolean.class);
        workMap.put(16, Boolean.class);
        workMap.put(-6, Byte.class);
        workMap.put(5, Short.class);
        workMap.put(4, Integer.class);
        workMap.put(-5, Long.class);
        workMap.put(7, Float.class);
        workMap.put(8, Double.class);
        workMap.put(6, Double.class);
        workMap.put(-2, byte[].class);
        workMap.put(-3, byte[].class);
        workMap.put(-4, byte[].class);
        workMap.put(91, Date.class);
        workMap.put(92, Time.class);
        workMap.put(93, Timestamp.class);
        workMap.put(2013, OffsetTime.class);
        workMap.put(2014, OffsetDateTime.class);
        workMap.put(2004, Blob.class);
        workMap.put(2005, Clob.class);
        workMap.put(2011, NClob.class);
        workMap.put(2003, Array.class);
        workMap.put(2002, Struct.class);
        workMap.put(2006, Ref.class);
        workMap.put(2000, Object.class);
        workMap.put(-8, RowId.class);
        workMap.put(2009, SQLXML.class);
        workMap.put(3000, UUID.class);
        workMap.put(3001, String.class);
        workMap.put(3002, InetAddress.class);
        workMap.put(3003, Instant.class);
        workMap.put(3100, Duration.class);
        return workMap;
    }
    
    static {
        log = Logger.getLogger(JdbcTypeJavaClassMappings.class);
        INSTANCE = new JdbcTypeJavaClassMappings();
    }
}
