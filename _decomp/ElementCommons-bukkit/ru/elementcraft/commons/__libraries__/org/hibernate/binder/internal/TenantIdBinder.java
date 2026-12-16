// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Formula;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TenantId;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;

public class TenantIdBinder implements AttributeBinder<TenantId>
{
    public static final String FILTER_NAME = "_tenantId";
    public static final String PARAMETER_NAME = "tenantId";
    
    @Override
    public void bind(final TenantId tenantId, final MetadataBuildingContext buildingContext, final PersistentClass persistentClass, final Property property) {
        final InFlightMetadataCollector collector = buildingContext.getMetadataCollector();
        final TypeConfiguration typeConfiguration = collector.getTypeConfiguration();
        final String returnedClassName = property.getReturnedClassName();
        final BasicType<Object> tenantIdType = typeConfiguration.getBasicTypeRegistry().getRegisteredType(returnedClassName);
        final FilterDefinition filterDefinition = collector.getFilterDefinition("_tenantId");
        if (filterDefinition == null) {
            collector.addFilterDefinition(new FilterDefinition("_tenantId", "", (Map<String, JdbcMapping>)Collections.singletonMap("tenantId", tenantIdType), Collections.emptyMap(), false, true));
        }
        else {
            final JavaType<?> tenantIdTypeJtd = tenantIdType.getJavaTypeDescriptor();
            final JavaType<?> parameterJtd = filterDefinition.getParameterJdbcMapping("tenantId").getJavaTypeDescriptor();
            if (!parameterJtd.getJavaTypeClass().equals(tenantIdTypeJtd.getJavaTypeClass())) {
                throw new MappingException("all @TenantId fields must have the same type: " + parameterJtd.getTypeName() + " differs from " + tenantIdTypeJtd.getTypeName());
            }
        }
        persistentClass.addFilter("_tenantId", this.columnNameOrFormula(property) + " = :tenantId", true, Collections.emptyMap(), Collections.emptyMap());
        property.resetUpdateable(false);
        property.resetOptional(false);
    }
    
    private String columnNameOrFormula(final Property property) {
        if (property.getColumnSpan() != 1) {
            throw new MappingException("@TenantId attribute must be mapped to a single column or formula");
        }
        final Selectable selectable = property.getSelectables().get(0);
        return selectable.isFormula() ? ((Formula)selectable).getFormula() : ((Column)selectable).getName();
    }
}
