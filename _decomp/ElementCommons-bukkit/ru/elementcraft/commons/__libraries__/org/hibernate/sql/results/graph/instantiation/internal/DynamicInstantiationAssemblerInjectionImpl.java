// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.function.BiConsumer;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.beans.PropertyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.InstantiationException;
import java.beans.BeanInfo;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.beans.BeanInfoHelper;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class DynamicInstantiationAssemblerInjectionImpl<T> implements DomainResultAssembler<T>
{
    private final JavaType<T> target;
    private final List<BeanInjection> beanInjections;
    
    public DynamicInstantiationAssemblerInjectionImpl(final JavaType<T> target, final List<ArgumentReader<?>> argumentReaders) {
        this.target = target;
        final Class<?> targetJavaType = target.getJavaTypeClass();
        final List<BeanInjection> beanInjections = new ArrayList<BeanInjection>(argumentReaders.size());
        BeanInfoHelper.visitBeanInfo(targetJavaType, beanInfo -> {
            argumentReaders.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ArgumentReader<?> argumentReader = iterator.next();
                beanInjections.add(injection(beanInfo, argumentReader, targetJavaType));
            }
            return;
        });
        if (argumentReaders.size() != beanInjections.size()) {
            throw new IllegalStateException("The number of readers did not match the number of injections");
        }
        this.beanInjections = beanInjections;
    }
    
    private DynamicInstantiationAssemblerInjectionImpl(final List<BeanInjection> beanInjections, final JavaType<T> target) {
        this.target = target;
        this.beanInjections = beanInjections;
    }
    
    private static BeanInjection injection(final BeanInfo beanInfo, final ArgumentReader<?> argument, final Class<?> targetJavaType) {
        final Class<?> argType = argument.getAssembledJavaType().getJavaTypeClass();
        final String alias = argument.getAlias();
        for (final PropertyDescriptor propertyDescriptor : beanInfo.getPropertyDescriptors()) {
            if (InstantiationHelper.propertyMatches(alias, argType, propertyDescriptor)) {
                final Method setter = propertyDescriptor.getWriteMethod();
                setter.setAccessible(true);
                return new BeanInjection(new BeanInjectorSetter(setter), argument);
            }
        }
        final Field field = InstantiationHelper.findField(targetJavaType, alias, argType);
        if (field != null) {
            return new BeanInjection(new BeanInjectorField(field), argument);
        }
        throw new InstantiationException("Cannot set field '" + alias + "' to instantiate '" + targetJavaType.getName());
    }
    
    @Override
    public JavaType<T> getAssembledJavaType() {
        return this.target;
    }
    
    @Override
    public T assemble(final RowProcessingState rowProcessingState) {
        T result;
        try {
            final Constructor<T> constructor = this.target.getJavaTypeClass().getDeclaredConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
            result = constructor.newInstance(new Object[0]);
        }
        catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException | InstantiationException | java.lang.InstantiationException e) {
            throw new InstantiationException("Error instantiating class '" + this.target.getTypeName() + "' using default constructor: " + e.getMessage(), (Throwable)e);
        }
        for (final BeanInjection beanInjection : this.beanInjections) {
            final Object assembled = beanInjection.getValueAssembler().assemble(rowProcessingState);
            beanInjection.getBeanInjector().inject(result, assembled);
        }
        return result;
    }
    
    @Override
    public void resolveState(final RowProcessingState rowProcessingState) {
        for (final BeanInjection beanInjection : this.beanInjections) {
            beanInjection.getValueAssembler().resolveState(rowProcessingState);
        }
    }
    
    @Override
    public <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
        for (final BeanInjection beanInjection : this.beanInjections) {
            beanInjection.getValueAssembler().forEachResultAssembler(consumer, arg);
        }
    }
}
