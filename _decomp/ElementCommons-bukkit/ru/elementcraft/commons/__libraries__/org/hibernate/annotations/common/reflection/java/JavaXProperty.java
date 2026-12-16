// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;

final class JavaXProperty extends JavaXMember implements XProperty
{
    private static final Object[] EMPTY_ARRAY;
    private static final Class<?> RECORD_CLASS;
    
    static JavaXProperty create(final Member member, final TypeEnvironment context, final JavaReflectionManager factory) {
        final Type propType = JavaXMember.typeOf(member, context);
        final JavaXType xType = factory.toXType(context, propType);
        return new JavaXProperty(member, propType, context, factory, xType);
    }
    
    private JavaXProperty(final Member member, final Type type, final TypeEnvironment env, final JavaReflectionManager factory, final JavaXType xType) {
        super(member, type, env, factory, xType);
        assert member instanceof Field || member instanceof Method;
    }
    
    @Override
    public String getName() {
        final String fullName = this.getMember().getName();
        if (!(this.getMember() instanceof Method)) {
            return fullName;
        }
        if (fullName.startsWith("get")) {
            return decapitalize(fullName.substring("get".length()));
        }
        if (fullName.startsWith("is")) {
            return decapitalize(fullName.substring("is".length()));
        }
        if (JavaXProperty.RECORD_CLASS == null || !JavaXProperty.RECORD_CLASS.isAssignableFrom(this.getMember().getDeclaringClass())) {
            throw new RuntimeException("Method " + fullName + " is not a property getter");
        }
        return fullName;
    }
    
    private static String decapitalize(final String name) {
        if (name == null || name.length() == 0) {
            return name;
        }
        if (name.length() > 1 && Character.isUpperCase(name.charAt(1))) {
            return name;
        }
        final char[] chars = name.toCharArray();
        chars[0] = Character.toLowerCase(chars[0]);
        return new String(chars);
    }
    
    @Override
    public Object invoke(final Object target) {
        try {
            if (this.getMember() instanceof Method) {
                return ((Method)this.getMember()).invoke(target, JavaXProperty.EMPTY_ARRAY);
            }
            return ((Field)this.getMember()).get(target);
        }
        catch (final NullPointerException e) {
            throw new IllegalArgumentException("Invoking " + this.getName() + " on a  null object", (Throwable)e);
        }
        catch (final IllegalArgumentException e2) {
            throw new IllegalArgumentException("Invoking " + this.getName() + " with wrong parameters", (Throwable)e2);
        }
        catch (final Exception e3) {
            throw new IllegalStateException("Unable to invoke " + this.getName(), (Throwable)e3);
        }
    }
    
    @Override
    public Object invoke(final Object target, final Object... parameters) {
        if (parameters.length != 0) {
            throw new IllegalArgumentException("An XProperty cannot have invoke parameters");
        }
        return this.invoke(target);
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    static {
        EMPTY_ARRAY = new Object[0];
        Class<?> recordClass = null;
        try {
            recordClass = Class.forName("java.lang.Record");
        }
        catch (final Exception ex) {}
        RECORD_CLASS = recordClass;
    }
}
