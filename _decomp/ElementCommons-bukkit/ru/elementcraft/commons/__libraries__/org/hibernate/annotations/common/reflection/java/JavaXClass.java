// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionUtil;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.Filter;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.CompoundTypeEnvironment;
import java.lang.reflect.Type;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;

final class JavaXClass extends JavaXAnnotatedElement implements XClass
{
    private static final Class<?> RECORD_CLASS;
    private static final Method GET_RECORD_COMPONENTS;
    private static final Method GET_ACCESSOR;
    private final TypeEnvironment context;
    private final Class clazz;
    
    public JavaXClass(final Class clazz, final TypeEnvironment env, final JavaReflectionManager factory) {
        super(clazz, factory);
        this.clazz = clazz;
        this.context = env;
    }
    
    @Override
    public String getName() {
        return this.toClass().getName();
    }
    
    @Override
    public XClass getSuperclass() {
        return this.getFactory().toXClass(this.toClass().getSuperclass(), CompoundTypeEnvironment.create(this.getTypeEnvironment(), this.getFactory().getTypeEnvironment(this.toClass())));
    }
    
    @Override
    public XAnnotatedElement getContainingElement() {
        final Class<?> enclosingClass = this.toClass().getEnclosingClass();
        if (enclosingClass != null) {
            return this.getFactory().toXClass(enclosingClass, CompoundTypeEnvironment.create(this.getTypeEnvironment(), this.getFactory().getTypeEnvironment(this.toClass())));
        }
        return this.getFactory().toXPackage(this.toClass().getPackage());
    }
    
    @Override
    public XClass[] getInterfaces() {
        final Class[] classes = this.toClass().getInterfaces();
        final int length = classes.length;
        final XClass[] xClasses = new XClass[length];
        if (length != 0) {
            final TypeEnvironment environment = CompoundTypeEnvironment.create(this.getTypeEnvironment(), this.getFactory().getTypeEnvironment(this.toClass()));
            for (int index = 0; index < length; ++index) {
                xClasses[index] = this.getFactory().toXClass(classes[index], environment);
            }
        }
        return xClasses;
    }
    
    @Override
    public boolean isInterface() {
        return this.toClass().isInterface();
    }
    
    @Override
    public boolean isAbstract() {
        return Modifier.isAbstract(this.toClass().getModifiers());
    }
    
    @Override
    public boolean isPrimitive() {
        return this.toClass().isPrimitive();
    }
    
    @Override
    public boolean isEnum() {
        return this.toClass().isEnum();
    }
    
    private List<XProperty> getDeclaredFieldProperties(final Filter filter) {
        final Field[] declaredFields = this.toClass().getDeclaredFields();
        final ArrayList<XProperty> result = new ArrayList<XProperty>();
        for (final Field f : declaredFields) {
            if (ReflectionUtil.isProperty(f, this.getTypeEnvironment().bind(f.getGenericType()), filter)) {
                result.add(this.getFactory().getXProperty(f, this.getTypeEnvironment()));
            }
        }
        result.trimToSize();
        return result;
    }
    
    private List<XProperty> getDeclaredMethodProperties(final Filter filter) {
        final ArrayList<XProperty> result = new ArrayList<XProperty>();
        final Method[] declaredMethods2;
        final Method[] declaredMethods = declaredMethods2 = this.toClass().getDeclaredMethods();
        for (final Method m : declaredMethods2) {
            if (ReflectionUtil.isProperty(m, this.getTypeEnvironment().bind(m.getGenericReturnType()), filter)) {
                result.add(this.getFactory().getXProperty(m, this.getTypeEnvironment()));
            }
        }
        result.trimToSize();
        return result;
    }
    
    private List<XProperty> getDeclaredComponentProperties(final Filter filter) {
        final ArrayList<XProperty> result = new ArrayList<XProperty>();
        final Class<?> javaClass = this.toClass();
        if (JavaXClass.RECORD_CLASS == null || !JavaXClass.RECORD_CLASS.isAssignableFrom(javaClass)) {
            return result;
        }
        try {
            final Object[] array;
            final Object[] declaredComponents = array = (Object[])JavaXClass.GET_RECORD_COMPONENTS.invoke(javaClass, new Object[0]);
            for (final Object component : array) {
                final Method accessor = (Method)JavaXClass.GET_ACCESSOR.invoke(component, new Object[0]);
                result.add(this.getFactory().getXProperty(accessor, this.getTypeEnvironment()));
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("Could not access record components", e);
        }
        result.trimToSize();
        return result;
    }
    
    @Override
    public List<XProperty> getDeclaredProperties(final String accessType) {
        return this.getDeclaredProperties(accessType, XClass.DEFAULT_FILTER);
    }
    
    @Override
    public List<XProperty> getDeclaredProperties(final String accessType, final Filter filter) {
        if (accessType.equals("field")) {
            return this.getDeclaredFieldProperties(filter);
        }
        if (accessType.equals("property")) {
            return this.getDeclaredMethodProperties(filter);
        }
        if (accessType.equals("record")) {
            return this.getDeclaredComponentProperties(filter);
        }
        throw new IllegalArgumentException("Unknown access type " + accessType);
    }
    
    @Override
    public List<XMethod> getDeclaredMethods() {
        final Method[] declaredMethods = this.toClass().getDeclaredMethods();
        final List<XMethod> result = new ArrayList<XMethod>(declaredMethods.length);
        for (final Method m : declaredMethods) {
            result.add(this.getFactory().getXMethod(m, this.getTypeEnvironment()));
        }
        return result;
    }
    
    public Class<?> toClass() {
        return this.clazz;
    }
    
    @Override
    public boolean isAssignableFrom(final XClass c) {
        return this.toClass().isAssignableFrom(((JavaXClass)c).toClass());
    }
    
    boolean isArray() {
        return this.toClass().isArray();
    }
    
    TypeEnvironment getTypeEnvironment() {
        return this.context;
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    static {
        Class<?> recordClass = null;
        Method getRecordComponents = null;
        Method getAccessor = null;
        try {
            recordClass = Class.forName("java.lang.Record");
            getRecordComponents = Class.class.getMethod("getRecordComponents", (Class<?>[])new Class[0]);
            final Class<?> recordComponentClass = Class.forName("java.lang.reflect.RecordComponent");
            getAccessor = recordComponentClass.getMethod("getAccessor", (Class<?>[])new Class[0]);
        }
        catch (final Exception ex) {}
        RECORD_CLASS = recordClass;
        GET_RECORD_COMPONENTS = getRecordComponents;
        GET_ACCESSOR = getAccessor;
    }
}
