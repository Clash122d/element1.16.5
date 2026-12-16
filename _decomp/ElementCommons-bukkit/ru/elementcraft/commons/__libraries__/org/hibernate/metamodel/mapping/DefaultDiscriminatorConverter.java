// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatorValueDetailsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;

public class DefaultDiscriminatorConverter<O, R> extends DiscriminatorConverter<O, R>
{
    private final MappingMetamodelImplementor mappingMetamodel;
    
    public static <O, R> DefaultDiscriminatorConverter<O, R> fromMappingMetamodel(final NavigableRole role, final JavaType<O> domainJavaType, final BasicType<R> underlyingJdbcMapping, final MappingMetamodelImplementor mappingMetamodel) {
        return new DefaultDiscriminatorConverter<O, R>(role, domainJavaType, underlyingJdbcMapping.getJavaTypeDescriptor(), mappingMetamodel);
    }
    
    public DefaultDiscriminatorConverter(final NavigableRole discriminatorRole, final JavaType<O> domainJavaType, final JavaType<R> relationalJavaType, final MappingMetamodelImplementor mappingMetamodel) {
        super(discriminatorRole.getFullPath(), domainJavaType, relationalJavaType);
        this.mappingMetamodel = mappingMetamodel;
    }
    
    @Override
    public DiscriminatorValueDetails getDetailsForRelationalForm(final R relationalForm) {
        return this.getDetailsForDiscriminatorValue(relationalForm);
    }
    
    @Override
    public DiscriminatorValueDetails getDetailsForEntityName(final String entityName) {
        final EntityPersister persister = this.mappingMetamodel.findEntityDescriptor(entityName);
        if (persister != null) {
            return new DiscriminatorValueDetailsImpl(entityName, persister);
        }
        throw new AssertionFailure("Unrecognized entity name: " + entityName);
    }
    
    @Override
    public DiscriminatorValueDetails getDetailsForDiscriminatorValue(final Object value) {
        if (value instanceof String) {
            final String entityName = this.mappingMetamodel.getImportedName((String)value);
            final EntityPersister persister = this.mappingMetamodel.findEntityDescriptor(entityName);
            if (persister != null) {
                return new DiscriminatorValueDetailsImpl(entityName, persister);
            }
        }
        throw new HibernateException("Unrecognized discriminator value: " + value);
    }
    
    @Override
    public void forEachValueDetail(final Consumer<DiscriminatorValueDetails> consumer) {
    }
    
    @Override
    public <X> X fromValueDetails(final Function<DiscriminatorValueDetails, X> handler) {
        return null;
    }
}
