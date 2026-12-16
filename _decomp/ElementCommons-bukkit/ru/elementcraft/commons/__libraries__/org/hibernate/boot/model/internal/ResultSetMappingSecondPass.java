// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.SqlResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMapping;

public class ResultSetMappingSecondPass implements QuerySecondPass
{
    private final SqlResultSetMapping annotation;
    private final MetadataBuildingContext context;
    private final boolean isDefault;
    
    public ResultSetMappingSecondPass(final SqlResultSetMapping annotation, final MetadataBuildingContext context, final boolean isDefault) {
        this.annotation = annotation;
        this.context = context;
        this.isDefault = isDefault;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        if (this.annotation == null) {
            return;
        }
        final SqlResultSetMappingDescriptor mappingDefinition = SqlResultSetMappingDescriptor.from(this.annotation);
        if (this.isDefault) {
            this.context.getMetadataCollector().addDefaultResultSetMapping(mappingDefinition);
        }
        else {
            this.context.getMetadataCollector().addResultSetMapping(mappingDefinition);
        }
    }
}
