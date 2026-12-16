// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.SerializableJavaType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Mutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import java.util.function.Supplier;
import java.lang.reflect.Type;

public class RegistryHelper
{
    public static final RegistryHelper INSTANCE;
    
    private RegistryHelper() {
    }
    
    public <J> JavaType<J> createTypeDescriptor(final Type javaType, final Supplier<MutabilityPlan<J>> fallbackMutabilityPlanResolver, final TypeConfiguration typeConfiguration) {
        return this.createTypeDescriptor(javaType, javaTypeClass -> {
            MutabilityPlan<Object> mutabilityPlan = this.determineMutabilityPlan(javaType, typeConfiguration);
            if (mutabilityPlan == null) {
                mutabilityPlan = fallbackMutabilityPlanResolver.get();
            }
            return mutabilityPlan;
        });
    }
    
    public <J> MutabilityPlan<J> determineMutabilityPlan(final Type javaType, final TypeConfiguration typeConfiguration) {
        final Class<J> javaTypeClass = this.determineJavaTypeClass(javaType);
        if (javaTypeClass.isAnnotationPresent(Immutable.class)) {
            return (MutabilityPlan<J>)ImmutableMutabilityPlan.instance();
        }
        if (javaTypeClass.isAnnotationPresent(Mutability.class)) {
            final Mutability annotation = javaTypeClass.getAnnotation(Mutability.class);
            return typeConfiguration.createMutabilityPlan(annotation.value());
        }
        if (javaTypeClass.isEnum() || javaTypeClass.isPrimitive() || ReflectHelper.isRecord(javaTypeClass)) {
            return (MutabilityPlan<J>)ImmutableMutabilityPlan.instance();
        }
        if (Serializable.class.isAssignableFrom(javaTypeClass)) {
            return (MutabilityPlan<J>)SerializableJavaType.SerializableMutabilityPlan.INSTANCE;
        }
        return null;
    }
    
    private <J> JavaType<J> createTypeDescriptor(final Type javaType, final Function<Class<J>, MutabilityPlan<J>> mutabilityPlanResolver) {
        final Class<J> javaTypeClass = this.determineJavaTypeClass(javaType);
        if (javaTypeClass.isEnum()) {
            return new EnumJavaType<J>(javaTypeClass);
        }
        final MutabilityPlan<J> plan = mutabilityPlanResolver.apply(javaTypeClass);
        if (Serializable.class.isAssignableFrom(javaTypeClass)) {
            return new SerializableJavaType<J>(javaTypeClass, plan);
        }
        return new UnknownBasicJavaType<J>(javaType, plan);
    }
    
    private <J> Class<J> determineJavaTypeClass(final Type javaType) {
        return ReflectHelper.getClass(javaType);
    }
    
    static {
        INSTANCE = new RegistryHelper();
    }
}
