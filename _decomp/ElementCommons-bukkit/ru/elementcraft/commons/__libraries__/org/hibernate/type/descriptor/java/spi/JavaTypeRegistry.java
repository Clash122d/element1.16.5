// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ArrayJavaType;
import java.lang.reflect.ParameterizedType;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutableMutabilityPlan;
import java.util.function.Supplier;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfigurationAware;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;

public class JavaTypeRegistry implements JavaTypeBaseline.BaselineTarget, Serializable
{
    private static final Logger log;
    private final TypeConfiguration typeConfiguration;
    private final ConcurrentHashMap<Type, JavaType<?>> descriptorsByType;
    
    public JavaTypeRegistry(final TypeConfiguration typeConfiguration) {
        this.descriptorsByType = new ConcurrentHashMap<Type, JavaType<?>>();
        this.typeConfiguration = typeConfiguration;
        JavaTypeBaseline.prime(this);
    }
    
    @Override
    public void addBaselineDescriptor(final JavaType<?> descriptor) {
        if (descriptor.getJavaType() == null) {
            throw new IllegalStateException("Illegal to add BasicJavaType with null Java type");
        }
        this.addBaselineDescriptor(descriptor.getJavaType(), descriptor);
    }
    
    @Override
    public void addBaselineDescriptor(final Type describedJavaType, final JavaType<?> descriptor) {
        this.performInjections(descriptor);
        this.descriptorsByType.put(describedJavaType, descriptor);
    }
    
    private void performInjections(final JavaType<?> descriptor) {
        if (descriptor instanceof TypeConfigurationAware) {
            ((TypeConfigurationAware)descriptor).setTypeConfiguration(this.typeConfiguration);
        }
    }
    
    public void forEachDescriptor(final Consumer<JavaType<?>> consumer) {
        this.descriptorsByType.values().forEach(consumer);
    }
    
    public <T> JavaType<T> getDescriptor(final Type javaType) {
        return this.resolveDescriptor(javaType);
    }
    
    public void addDescriptor(final JavaType<?> descriptor) {
        final JavaType<?> old = this.descriptorsByType.put(descriptor.getJavaType(), descriptor);
        if (old != null) {
            JavaTypeRegistry.log.debugf("JavaTypeRegistry entry replaced : %s -> %s (was %s)", descriptor.getJavaType(), descriptor, old);
        }
        this.performInjections(descriptor);
    }
    
    public <J> JavaType<J> findDescriptor(final Type javaType) {
        return (JavaType)this.descriptorsByType.get(javaType);
    }
    
    public <J> JavaType<J> resolveDescriptor(final Type javaType, final Supplier<JavaType<J>> creator) {
        final JavaType<?> cached = this.descriptorsByType.get(javaType);
        if (cached != null) {
            return (JavaType<J>)cached;
        }
        final JavaType<J> created = creator.get();
        this.descriptorsByType.put(javaType, created);
        return created;
    }
    
    public <J> JavaType<J> resolveDescriptor(final Type javaType) {
        return this.resolveDescriptor(javaType, (elementJavaType, typeConfiguration) -> {
            final MutabilityPlan<Object> determinedPlan = RegistryHelper.INSTANCE.determineMutabilityPlan(elementJavaType, typeConfiguration);
            if (determinedPlan != null) {
                return determinedPlan;
            }
            else {
                return MutableMutabilityPlan.INSTANCE;
            }
        });
    }
    
    public <J> JavaType<J> resolveDescriptor(final Type javaType, final BiFunction<Type, TypeConfiguration, MutabilityPlan<?>> mutabilityPlanCreator) {
        return this.resolveDescriptor(javaType, () -> {
            if (javaType instanceof ParameterizedType) {
                final ParameterizedType parameterizedType = (ParameterizedType)javaType;
                final JavaType<Object> rawType = this.findDescriptor(parameterizedType.getRawType());
                if (rawType != null) {
                    return (JavaType<T>)rawType.createJavaType(parameterizedType, this.typeConfiguration);
                }
            }
            Type elementJavaType;
            JavaType<Object> elementTypeDescriptor;
            if (javaType instanceof Class && ((Class)javaType).isArray()) {
                elementJavaType = ((Class)javaType).getComponentType();
                elementTypeDescriptor = this.findDescriptor(elementJavaType);
            }
            else {
                elementJavaType = javaType;
                elementTypeDescriptor = null;
            }
            if (elementTypeDescriptor == null) {
                elementTypeDescriptor = RegistryHelper.INSTANCE.createTypeDescriptor(elementJavaType, () -> mutabilityPlanCreator.apply(elementJavaType, this.typeConfiguration), this.typeConfiguration);
            }
            if (javaType != elementJavaType) {
                return new ArrayJavaType(elementTypeDescriptor);
            }
            else {
                return (JavaType<T>)elementTypeDescriptor;
            }
        });
    }
    
    public <J> JavaType<J> resolveManagedTypeDescriptor(final Type javaType) {
        return this.resolveManagedTypeDescriptor(javaType, false);
    }
    
    public <J> JavaType<J> resolveEntityTypeDescriptor(final Type javaType) {
        return this.resolveManagedTypeDescriptor(javaType, true);
    }
    
    private <J> JavaType<J> resolveManagedTypeDescriptor(final Type javaType, final boolean entity) {
        return this.resolveDescriptor(javaType, () -> {
            Class javaTypeClass;
            if (javaType instanceof Class) {
                javaTypeClass = (Class)javaType;
            }
            else {
                final ParameterizedType parameterizedType = (ParameterizedType)javaType;
                javaTypeClass = (Class)parameterizedType.getRawType();
            }
            final MutabilityPlan<Object> determinedPlan = RegistryHelper.INSTANCE.determineMutabilityPlan(javaType, this.typeConfiguration);
            final MutableMutabilityPlan<Object> mutabilityPlan = (MutableMutabilityPlan<Object>)((determinedPlan != null) ? determinedPlan : MutableMutabilityPlan.INSTANCE);
            if (entity) {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EntityJavaType.class)();
                new EntityJavaType(javaTypeClass, mutabilityPlan);
            }
            else {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeBasicAdaptor.class)();
                new JavaTypeBasicAdaptor(javaTypeClass, mutabilityPlan);
            }
            return;
        });
    }
    
    static {
        log = Logger.getLogger(JavaTypeRegistry.class);
    }
}
