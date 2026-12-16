// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ConvertedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappedDiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DefaultDiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ClassJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.MetaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AnyMappingDomainType;

public class AnyMappingDomainTypeImpl<T> implements AnyMappingDomainType<T>
{
    private final AnyType anyType;
    private final JavaType<T> baseJtd;
    private final BasicType<Class<?>> anyDiscriminatorType;
    
    public AnyMappingDomainTypeImpl(final Any bootAnyMapping, final AnyType anyType, final JavaType<T> baseJtd, final MappingMetamodelImplementor mappingMetamodel) {
        this.anyType = anyType;
        this.baseJtd = baseJtd;
        final MetaType discriminatorType = (MetaType)anyType.getDiscriminatorType();
        final BasicType discriminatorBaseType = (BasicType)discriminatorType.getBaseType();
        final NavigableRole navigableRole = this.resolveNavigableRole(bootAnyMapping);
        this.anyDiscriminatorType = new ConvertedBasicTypeImpl<Class<?>>(navigableRole.getFullPath(), discriminatorBaseType.getJdbcType(), (BasicValueConverter<Class<?>, ?>)(bootAnyMapping.getMetaValues().isEmpty() ? DefaultDiscriminatorConverter.fromMappingMetamodel(navigableRole, (JavaType<Object>)ClassJavaType.INSTANCE, (BasicType<Object>)discriminatorBaseType, mappingMetamodel) : MappedDiscriminatorConverter.fromValueMappings(navigableRole, (JavaType<Object>)ClassJavaType.INSTANCE, (BasicType<Object>)discriminatorBaseType, bootAnyMapping.getMetaValues(), mappingMetamodel)));
    }
    
    private NavigableRole resolveNavigableRole(final Any bootAnyMapping) {
        final StringBuilder buffer = new StringBuilder();
        if (bootAnyMapping.getTable() != null) {
            buffer.append(bootAnyMapping.getTable().getName());
        }
        buffer.append("(");
        final List<Column> columns = bootAnyMapping.getColumns();
        for (int i = 0; i < columns.size(); ++i) {
            buffer.append(columns.get(i).getName());
            if (i + 1 < columns.size()) {
                buffer.append(",");
            }
        }
        buffer.append(")");
        return new NavigableRole(buffer.toString());
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.ENTITY;
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.baseJtd.getJavaTypeClass();
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        return this.baseJtd;
    }
    
    @Override
    public BasicType<Class<?>> getDiscriminatorType() {
        return this.anyDiscriminatorType;
    }
    
    @Override
    public SimpleDomainType<?> getKeyType() {
        return (BasicType)this.anyType.getIdentifierType();
    }
}
