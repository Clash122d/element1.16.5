// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XMethod;

public final class JavaXMethod extends JavaXMember implements XMethod
{
    private static final Object[] EMPTY_ARRAY;
    
    static JavaXMethod create(final Member member, final TypeEnvironment context, final JavaReflectionManager factory) {
        final Type propType = JavaXMember.typeOf(member, context);
        final JavaXType xType = factory.toXType(context, propType);
        return new JavaXMethod(member, propType, context, factory, xType);
    }
    
    private JavaXMethod(final Member member, final Type type, final TypeEnvironment env, final JavaReflectionManager factory, final JavaXType xType) {
        super(member, type, env, factory, xType);
        assert member instanceof Method;
    }
    
    @Override
    public String getName() {
        return this.getMember().getName();
    }
    
    @Override
    public Object invoke(final Object target) {
        return this.invoke(target, JavaXMethod.EMPTY_ARRAY);
    }
    
    @Override
    public Object invoke(final Object target, final Object... parameters) {
        try {
            return ((Method)this.getMember()).invoke(target, parameters);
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
    
    static {
        EMPTY_ARRAY = new Object[0];
    }
}
