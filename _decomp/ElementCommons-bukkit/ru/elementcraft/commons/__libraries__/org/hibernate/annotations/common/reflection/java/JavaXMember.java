// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XMember;

public abstract class JavaXMember extends JavaXAnnotatedElement implements XMember
{
    private final Type type;
    private final TypeEnvironment env;
    private final JavaXType xType;
    
    protected static Type typeOf(final Member member, final TypeEnvironment env) {
        if (member instanceof Field) {
            return env.bind(((Field)member).getGenericType());
        }
        if (member instanceof Method) {
            return env.bind(((Method)member).getGenericReturnType());
        }
        throw new IllegalArgumentException("Member " + member + " is neither a field nor a method");
    }
    
    protected JavaXMember(final Member member, final Type type, final TypeEnvironment env, final JavaReflectionManager factory, final JavaXType xType) {
        super((AnnotatedElement)member, factory);
        this.type = type;
        this.env = env;
        this.xType = xType;
    }
    
    @Override
    public XClass getType() {
        return this.xType.getType();
    }
    
    @Override
    public abstract String getName();
    
    public Type getJavaType() {
        return this.env.bind(this.type);
    }
    
    protected TypeEnvironment getTypeEnvironment() {
        return this.env;
    }
    
    public Member getMember() {
        return (Member)this.toAnnotatedElement();
    }
    
    @Override
    public XClass getDeclaringClass() {
        return this.getFactory().toXClass(this.getMember().getDeclaringClass());
    }
    
    @Override
    public Class<? extends Collection> getCollectionClass() {
        return this.xType.getCollectionClass();
    }
    
    @Override
    public XClass getClassOrElementClass() {
        return this.xType.getClassOrElementClass();
    }
    
    @Override
    public XClass getElementClass() {
        return this.xType.getElementClass();
    }
    
    @Override
    public XClass getMapKey() {
        return this.xType.getMapKey();
    }
    
    @Override
    public boolean isArray() {
        return this.xType.isArray();
    }
    
    @Override
    public boolean isCollection() {
        return this.xType.isCollection();
    }
    
    @Override
    public int getModifiers() {
        return this.getMember().getModifiers();
    }
    
    @Override
    public final boolean isTypeResolved() {
        return this.xType.isResolved();
    }
    
    @Override
    public void setAccessible(final boolean accessible) {
        ((AccessibleObject)this.getMember()).setAccessible(accessible);
    }
}
