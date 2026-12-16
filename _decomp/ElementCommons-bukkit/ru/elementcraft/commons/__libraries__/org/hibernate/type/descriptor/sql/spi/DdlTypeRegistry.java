// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcTypeNameMapper;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;

public class DdlTypeRegistry implements Serializable
{
    private static final Logger log;
    private final Map<Integer, DdlType> ddlTypes;
    private final Map<String, Integer> sqlTypes;
    
    public DdlTypeRegistry(final TypeConfiguration typeConfiguration) {
        this.ddlTypes = new HashMap<Integer, DdlType>();
        this.sqlTypes = new TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER);
    }
    
    public void addDescriptor(final DdlType ddlType) {
        this.addDescriptor(ddlType.getSqlTypeCode(), ddlType);
    }
    
    public void addDescriptor(final int sqlTypeCode, final DdlType ddlType) {
        final DdlType previous = this.ddlTypes.put(sqlTypeCode, ddlType);
        if (previous != null && previous != ddlType) {
            for (final String rawTypeName : previous.getRawTypeNames()) {
                this.sqlTypes.remove(rawTypeName);
            }
            DdlTypeRegistry.log.debugf("addDescriptor(%d, %s) replaced previous registration(%s)", sqlTypeCode, ddlType, previous);
        }
        this.addSqlType(ddlType, sqlTypeCode);
    }
    
    public void addDescriptorIfAbsent(final DdlType ddlType) {
        this.addDescriptorIfAbsent(ddlType.getSqlTypeCode(), ddlType);
    }
    
    public void addDescriptorIfAbsent(final int sqlTypeCode, final DdlType ddlType) {
        if (this.ddlTypes.putIfAbsent(sqlTypeCode, ddlType) == null) {
            this.addSqlType(ddlType, sqlTypeCode);
        }
    }
    
    private void addSqlType(final DdlType ddlType, final int sqlTypeCode) {
        for (final String rawTypeName : ddlType.getRawTypeNames()) {
            final Integer previousSqlTypeCode = this.sqlTypes.put(rawTypeName, sqlTypeCode);
            if (previousSqlTypeCode != null && JdbcTypeNameMapper.isStandardTypeCode(previousSqlTypeCode)) {
                this.sqlTypes.put(rawTypeName, previousSqlTypeCode);
            }
        }
    }
    
    public Integer getSqlTypeCode(final String rawTypeName) {
        return this.sqlTypes.get(rawTypeName);
    }
    
    public DdlType getDescriptor(final int sqlTypeCode) {
        final DdlType ddlType = this.ddlTypes.get(sqlTypeCode);
        if (ddlType == null) {
            switch (sqlTypeCode) {
                case -1: {
                    return this.ddlTypes.get(12);
                }
                case -16: {
                    return this.ddlTypes.get(-9);
                }
                case -4: {
                    return this.ddlTypes.get(-3);
                }
            }
        }
        return ddlType;
    }
    
    public String getTypeName(final int typeCode, final Dialect dialect) {
        switch (typeCode) {
            case -15:
            case -9:
            case -3:
            case 1:
            case 12: {
                return this.getTypeName(typeCode, Size.length(255L));
            }
            case 2:
            case 3: {
                return this.getTypeName(typeCode, Size.precision(dialect.getDefaultDecimalPrecision()));
            }
            case 6:
            case 7: {
                return this.getTypeName(typeCode, Size.precision(dialect.getFloatPrecision()));
            }
            case 8: {
                return this.getTypeName(typeCode, Size.precision(dialect.getDoublePrecision()));
            }
            case 92:
            case 93:
            case 2013:
            case 2014:
            case 3003:
            case 3007: {
                return this.getTypeName(typeCode, Size.precision(dialect.getDefaultTimestampPrecision()));
            }
            default: {
                return this.getTypeName(typeCode, Size.nil());
            }
        }
    }
    
    @Deprecated(since = "6.3")
    public String getTypeName(final int typeCode, final Size size) {
        return this.getTypeName(typeCode, size.getLength(), size.getPrecision(), size.getScale());
    }
    
    public String getTypeName(final int typeCode, final Size columnSize, final Type type) {
        final DdlType descriptor = this.getDescriptor(typeCode);
        if (descriptor == null) {
            throw new HibernateException(String.format("No type mapping for org.hibernate.type.SqlTypes code: %s (%s)", typeCode, JdbcTypeNameMapper.getTypeName(typeCode)));
        }
        return descriptor.getTypeName(columnSize, type, this);
    }
    
    @Deprecated(since = "6.3")
    public String getTypeName(final int typeCode, final Long size, final Integer precision, final Integer scale) {
        final DdlType descriptor = this.getDescriptor(typeCode);
        if (descriptor == null) {
            throw new HibernateException(String.format("No type mapping for org.hibernate.type.SqlTypes code: %s (%s)", typeCode, JdbcTypeNameMapper.getTypeName(typeCode)));
        }
        return descriptor.getTypeName(size, precision, scale);
    }
    
    public boolean isTypeNameRegistered(final String typeName) {
        for (final DdlType value : this.ddlTypes.values()) {
            if (value.getRawTypeName().equals(typeName)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        log = Logger.getLogger(DdlTypeRegistry.class);
    }
}
