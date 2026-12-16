// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeFamilyInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcTypeNameMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.SqlTypedJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeConstructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcTypeBaseline;

public class JdbcTypeRegistry implements JdbcTypeBaseline.BaselineTarget, Serializable
{
    private static final Logger log;
    private final TypeConfiguration typeConfiguration;
    private final ConcurrentHashMap<Integer, JdbcType> descriptorMap;
    private final ConcurrentHashMap<Integer, JdbcTypeConstructor> descriptorConstructorMap;
    private final ConcurrentHashMap<String, AggregateJdbcType> aggregateDescriptorMap;
    private final ConcurrentHashMap<TypeConstructedJdbcTypeKey, JdbcType> typeConstructorDescriptorMap;
    private final ConcurrentHashMap<String, SqlTypedJdbcType> sqlTypedDescriptorMap;
    
    public JdbcTypeRegistry(final TypeConfiguration typeConfiguration) {
        this.descriptorMap = new ConcurrentHashMap<Integer, JdbcType>();
        this.descriptorConstructorMap = new ConcurrentHashMap<Integer, JdbcTypeConstructor>();
        this.aggregateDescriptorMap = new ConcurrentHashMap<String, AggregateJdbcType>();
        this.typeConstructorDescriptorMap = new ConcurrentHashMap<TypeConstructedJdbcTypeKey, JdbcType>();
        this.sqlTypedDescriptorMap = new ConcurrentHashMap<String, SqlTypedJdbcType>();
        this.typeConfiguration = typeConfiguration;
        JdbcTypeBaseline.prime(this);
    }
    
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public void addDescriptor(final JdbcType jdbcType) {
        final JdbcType previous = this.descriptorMap.put(jdbcType.getDefaultSqlTypeCode(), jdbcType);
        if (previous != null && previous != jdbcType) {
            JdbcTypeRegistry.log.debugf("addDescriptor(%s) replaced previous registration(%s)", jdbcType, previous);
        }
    }
    
    @Override
    public void addDescriptor(final int typeCode, final JdbcType jdbcType) {
        final JdbcType previous = this.descriptorMap.put(typeCode, jdbcType);
        if (previous != null && previous != jdbcType) {
            JdbcTypeRegistry.log.debugf("addDescriptor(%d, %s) replaced previous registration(%s)", typeCode, jdbcType, previous);
        }
    }
    
    public void addDescriptorIfAbsent(final JdbcType jdbcType) {
        this.descriptorMap.putIfAbsent(jdbcType.getDefaultSqlTypeCode(), jdbcType);
    }
    
    public void addDescriptorIfAbsent(final int typeCode, final JdbcType jdbcType) {
        this.descriptorMap.putIfAbsent(typeCode, jdbcType);
    }
    
    public JdbcType findDescriptor(final int jdbcTypeCode) {
        return this.descriptorMap.get(jdbcTypeCode);
    }
    
    public JdbcType getDescriptor(final int jdbcTypeCode) {
        final JdbcType descriptor = this.descriptorMap.get(jdbcTypeCode);
        if (descriptor != null) {
            return descriptor;
        }
        if (JdbcTypeNameMapper.isStandardTypeCode(jdbcTypeCode)) {
            JdbcTypeRegistry.log.debugf("A standard JDBC type code [%s] was not defined in SqlTypeDescriptorRegistry", jdbcTypeCode);
        }
        final JdbcTypeFamilyInformation.Family family = JdbcTypeFamilyInformation.INSTANCE.locateJdbcTypeFamilyByTypeCode(jdbcTypeCode);
        if (family != null) {
            for (final int potentialAlternateTypeCode : family.getTypeCodes()) {
                if (potentialAlternateTypeCode != jdbcTypeCode) {
                    final JdbcType potentialAlternateDescriptor = this.descriptorMap.get(potentialAlternateTypeCode);
                    if (potentialAlternateDescriptor != null) {
                        return potentialAlternateDescriptor;
                    }
                    if (JdbcTypeNameMapper.isStandardTypeCode(potentialAlternateTypeCode)) {
                        JdbcTypeRegistry.log.debugf("A standard JDBC type code [%s] was not defined in SqlTypeDescriptorRegistry", potentialAlternateTypeCode);
                    }
                }
            }
        }
        final ObjectJdbcType fallBackDescriptor = new ObjectJdbcType(jdbcTypeCode);
        this.addDescriptor(fallBackDescriptor);
        return fallBackDescriptor;
    }
    
    public AggregateJdbcType resolveAggregateDescriptor(final int jdbcTypeCode, final String typeName, final EmbeddableMappingType embeddableMappingType, final RuntimeModelCreationContext creationContext) {
        String registrationKey;
        if (typeName != null) {
            registrationKey = typeName.toLowerCase(Locale.ROOT);
            final AggregateJdbcType aggregateJdbcType = this.aggregateDescriptorMap.get(registrationKey);
            if (aggregateJdbcType != null) {
                if (aggregateJdbcType.getEmbeddableMappingType() != embeddableMappingType) {
                    return aggregateJdbcType.resolveAggregateJdbcType(embeddableMappingType, typeName, creationContext);
                }
                return aggregateJdbcType;
            }
        }
        else {
            registrationKey = null;
        }
        final JdbcType descriptor = this.getDescriptor(jdbcTypeCode);
        if (!(descriptor instanceof AggregateJdbcType)) {
            throw new IllegalArgumentException(String.format("Tried to resolve the JdbcType [%s] as AggregateJdbcType but it does not implement that interface!", descriptor.getClass().getName()));
        }
        final AggregateJdbcType aggregateJdbcType2 = (AggregateJdbcType)descriptor;
        final AggregateJdbcType resolvedJdbcType = aggregateJdbcType2.resolveAggregateJdbcType(embeddableMappingType, typeName, creationContext);
        if (registrationKey != null) {
            this.aggregateDescriptorMap.put(registrationKey, resolvedJdbcType);
            if (resolvedJdbcType instanceof SqlTypedJdbcType) {
                final SqlTypedJdbcType sqlTypedJdbcType = (SqlTypedJdbcType)resolvedJdbcType;
                this.sqlTypedDescriptorMap.put(sqlTypedJdbcType.getSqlTypeName().toLowerCase(Locale.ROOT), sqlTypedJdbcType);
            }
        }
        return resolvedJdbcType;
    }
    
    public AggregateJdbcType findAggregateDescriptor(final String typeName) {
        return this.aggregateDescriptorMap.get(typeName.toLowerCase(Locale.ROOT));
    }
    
    public SqlTypedJdbcType findSqlTypedDescriptor(final String sqlTypeName) {
        return this.sqlTypedDescriptorMap.get(sqlTypeName.toLowerCase(Locale.ROOT));
    }
    
    public JdbcType resolveTypeConstructorDescriptor(final int jdbcTypeConstructorCode, final BasicType<?> elementType, final ColumnTypeInformation columnTypeInformation) {
        return this.resolveTypeConstructorDescriptor(jdbcTypeConstructorCode, (Object)elementType, columnTypeInformation);
    }
    
    public JdbcType resolveTypeConstructorDescriptor(final int jdbcTypeConstructorCode, final JdbcType elementType, final ColumnTypeInformation columnTypeInformation) {
        return this.resolveTypeConstructorDescriptor(jdbcTypeConstructorCode, (Object)elementType, columnTypeInformation);
    }
    
    private JdbcType resolveTypeConstructorDescriptor(final int jdbcTypeConstructorCode, final Object elementType, final ColumnTypeInformation columnTypeInformation) {
        final TypeConstructedJdbcTypeKey key = new TypeConstructedJdbcTypeKey(jdbcTypeConstructorCode, elementType, columnTypeInformation);
        final JdbcType descriptor = this.typeConstructorDescriptorMap.get(key);
        if (descriptor != null) {
            return descriptor;
        }
        final JdbcTypeConstructor jdbcTypeConstructor = this.getConstructor(jdbcTypeConstructorCode);
        if (jdbcTypeConstructor == null) {
            return this.getDescriptor(jdbcTypeConstructorCode);
        }
        JdbcType jdbcType;
        if (elementType instanceof BasicType) {
            jdbcType = jdbcTypeConstructor.resolveType(this.typeConfiguration, this.typeConfiguration.getCurrentBaseSqlTypeIndicators().getDialect(), (BasicType<?>)elementType, columnTypeInformation);
        }
        else {
            jdbcType = jdbcTypeConstructor.resolveType(this.typeConfiguration, this.typeConfiguration.getCurrentBaseSqlTypeIndicators().getDialect(), (JdbcType)elementType, columnTypeInformation);
        }
        final JdbcType existingType = this.typeConstructorDescriptorMap.putIfAbsent(key, jdbcType);
        if (existingType != null) {
            return existingType;
        }
        if (jdbcType instanceof SqlTypedJdbcType) {
            final SqlTypedJdbcType sqlTypedJdbcType = (SqlTypedJdbcType)jdbcType;
            this.sqlTypedDescriptorMap.put(sqlTypedJdbcType.getSqlTypeName().toLowerCase(Locale.ROOT), sqlTypedJdbcType);
        }
        return jdbcType;
    }
    
    public boolean hasRegisteredDescriptor(final int jdbcTypeCode) {
        return this.descriptorMap.containsKey(jdbcTypeCode) || JdbcTypeNameMapper.isStandardTypeCode(jdbcTypeCode) || JdbcTypeFamilyInformation.INSTANCE.locateJdbcTypeFamilyByTypeCode(jdbcTypeCode) != null;
    }
    
    public JdbcTypeConstructor getConstructor(final int jdbcTypeCode) {
        return this.descriptorConstructorMap.get(jdbcTypeCode);
    }
    
    public void addTypeConstructor(final int jdbcTypeCode, final JdbcTypeConstructor jdbcTypeConstructor) {
        this.descriptorConstructorMap.put(jdbcTypeCode, jdbcTypeConstructor);
    }
    
    public void addTypeConstructor(final JdbcTypeConstructor jdbcTypeConstructor) {
        this.addTypeConstructor(jdbcTypeConstructor.getDefaultSqlTypeCode(), jdbcTypeConstructor);
    }
    
    static {
        log = Logger.getLogger(JdbcTypeRegistry.class);
    }
    
    private static final class TypeConstructedJdbcTypeKey
    {
        private final int typeConstructorTypeCode;
        private final Object jdbcTypeOrBasicType;
        private final TruthValue nullable;
        private final int typeCode;
        private final String typeName;
        private final int columnSize;
        private final int decimalDigits;
        
        public TypeConstructedJdbcTypeKey(final int typeConstructorTypeCode, final Object jdbcTypeOrBasicType, final ColumnTypeInformation columnTypeInformation) {
            this.typeConstructorTypeCode = typeConstructorTypeCode;
            this.jdbcTypeOrBasicType = jdbcTypeOrBasicType;
            if (columnTypeInformation == null) {
                this.nullable = TruthValue.UNKNOWN;
                this.typeCode = 1111;
                this.typeName = null;
                this.columnSize = 0;
                this.decimalDigits = 0;
            }
            else {
                this.nullable = columnTypeInformation.getNullable();
                this.typeCode = columnTypeInformation.getTypeCode();
                this.typeName = columnTypeInformation.getTypeName();
                this.columnSize = columnTypeInformation.getColumnSize();
                this.decimalDigits = columnTypeInformation.getDecimalDigits();
            }
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final TypeConstructedJdbcTypeKey that = (TypeConstructedJdbcTypeKey)o;
            return this.typeConstructorTypeCode == that.typeConstructorTypeCode && this.typeCode == that.typeCode && this.columnSize == that.columnSize && this.decimalDigits == that.decimalDigits && this.jdbcTypeOrBasicType.equals(that.jdbcTypeOrBasicType) && this.nullable == that.nullable && Objects.equals(this.typeName, that.typeName);
        }
        
        @Override
        public int hashCode() {
            int result = this.typeConstructorTypeCode;
            result = 31 * result + this.jdbcTypeOrBasicType.hashCode();
            result = 31 * result + ((this.nullable != null) ? this.nullable.hashCode() : 0);
            result = 31 * result + this.typeCode;
            result = 31 * result + ((this.typeName != null) ? this.typeName.hashCode() : 0);
            result = 31 * result + this.columnSize;
            result = 31 * result + this.decimalDigits;
            return result;
        }
    }
}
