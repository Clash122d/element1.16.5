// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.ConstantBindingBuilder;
import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedConstantBindingBuilder;

public final class ConstantBindingBuilderImpl<T> extends AbstractBindingBuilder<T> implements AnnotatedConstantBindingBuilder, ConstantBindingBuilder
{
    public ConstantBindingBuilderImpl(final Binder binder, final List<Element> elements, final Object source) {
        super(binder, elements, source, ConstantBindingBuilderImpl.NULL_KEY);
    }
    
    @Override
    public ConstantBindingBuilder annotatedWith(final Class<? extends Annotation> annotationType) {
        this.annotatedWithInternal(annotationType);
        return this;
    }
    
    @Override
    public ConstantBindingBuilder annotatedWith(final Annotation annotation) {
        this.annotatedWithInternal(annotation);
        return this;
    }
    
    @Override
    public void to(final String value) {
        this.toConstant(String.class, value);
    }
    
    @Override
    public void to(final int value) {
        this.toConstant(Integer.class, value);
    }
    
    @Override
    public void to(final long value) {
        this.toConstant(Long.class, value);
    }
    
    @Override
    public void to(final boolean value) {
        this.toConstant(Boolean.class, value);
    }
    
    @Override
    public void to(final double value) {
        this.toConstant(Double.class, value);
    }
    
    @Override
    public void to(final float value) {
        this.toConstant(Float.class, value);
    }
    
    @Override
    public void to(final short value) {
        this.toConstant(Short.class, value);
    }
    
    @Override
    public void to(final char value) {
        this.toConstant(Character.class, value);
    }
    
    @Override
    public void to(final byte value) {
        this.toConstant(Byte.class, value);
    }
    
    @Override
    public void to(final Class<?> value) {
        this.toConstant(Class.class, value);
    }
    
    @Override
    public <E extends Enum<E>> void to(final E value) {
        this.toConstant(value.getDeclaringClass(), value);
    }
    
    private void toConstant(final Class<?> type, final Object instance) {
        final Class<T> typeAsClassT = (Class<T>)type;
        final T instanceAsT = (T)instance;
        if (this.keyTypeIsSet()) {
            this.binder.addError("Constant value is set more than once.", new Object[0]);
            return;
        }
        final BindingImpl<T> base = this.getBinding();
        final Key<T> key = base.getKey().ofType(typeAsClassT);
        if (instanceAsT == null) {
            this.binder.addError("Binding to null instances is not allowed. Use toProvider(Providers.of(null)) if this is your intended behaviour.", new Object[0]);
        }
        this.setBinding(new InstanceBindingImpl<T>(base.getSource(), key, base.getScoping(), (Set<InjectionPoint>)ImmutableSet.of(), instanceAsT));
    }
    
    @Override
    public String toString() {
        return "ConstantBindingBuilder";
    }
}
