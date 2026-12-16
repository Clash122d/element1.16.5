// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.EmbeddableInstantiatorPojoStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.EmbeddableInstantiatorRecordIndirecting;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.EmbeddableInstantiatorRecordStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;

public class IdClassRepresentationStrategy implements EmbeddableRepresentationStrategy
{
    private final JavaType<?> idClassType;
    private final EmbeddableInstantiator instantiator;
    
    public IdClassRepresentationStrategy(final IdClassEmbeddable idClassEmbeddable, final boolean simplePropertyOrder, final Supplier<String[]> attributeNamesAccess) {
        this.idClassType = idClassEmbeddable.getMappedJavaType();
        final Class<?> javaTypeClass = this.idClassType.getJavaTypeClass();
        if (ReflectHelper.isRecord(javaTypeClass)) {
            if (simplePropertyOrder) {
                this.instantiator = new EmbeddableInstantiatorRecordStandard(javaTypeClass);
            }
            else {
                this.instantiator = EmbeddableInstantiatorRecordIndirecting.of(javaTypeClass, attributeNamesAccess.get());
            }
        }
        else {
            this.instantiator = new EmbeddableInstantiatorPojoStandard(this.idClassType.getJavaTypeClass(), () -> idClassEmbeddable);
        }
    }
    
    @Override
    public EmbeddableInstantiator getInstantiator() {
        return this.instantiator;
    }
    
    @Override
    public RepresentationMode getMode() {
        return RepresentationMode.POJO;
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer() {
        return null;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.idClassType;
    }
    
    @Override
    public PropertyAccess resolvePropertyAccess(final Property bootAttributeDescriptor) {
        final PropertyAccessStrategy strategy = bootAttributeDescriptor.getPropertyAccessStrategy(this.idClassType.getJavaTypeClass());
        if (strategy == null) {
            throw new HibernateException(String.format(Locale.ROOT, "Could not resolve PropertyAccess for attribute `%s#%s`", this.idClassType.getTypeName(), bootAttributeDescriptor.getName()));
        }
        return strategy.buildPropertyAccess(this.idClassType.getJavaTypeClass(), bootAttributeDescriptor.getName(), false);
    }
}
