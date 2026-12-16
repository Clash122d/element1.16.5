// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.util;

import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

public final class Classes
{
    public static boolean isInnerClass(final Class<?> clazz) {
        return !Modifier.isStatic(clazz.getModifiers()) && clazz.getEnclosingClass() != null;
    }
    
    public static boolean isConcrete(final Class<?> clazz) {
        final int modifiers = clazz.getModifiers();
        return !clazz.isInterface() && !Modifier.isAbstract(modifiers);
    }
    
    public static String toString(final Member member) {
        final Class<? extends Member> memberType = memberType(member);
        if (memberType == Method.class) {
            final String name = member.getDeclaringClass().getName();
            final String name2 = member.getName();
            return new StringBuilder(3 + String.valueOf(name).length() + String.valueOf(name2).length()).append(name).append(".").append(name2).append("()").toString();
        }
        if (memberType == Field.class) {
            final String name3 = member.getDeclaringClass().getName();
            final String name4 = member.getName();
            return new StringBuilder(1 + String.valueOf(name3).length() + String.valueOf(name4).length()).append(name3).append(".").append(name4).toString();
        }
        if (memberType == Constructor.class) {
            return String.valueOf(member.getDeclaringClass().getName()).concat(".<init>()");
        }
        throw new AssertionError();
    }
    
    public static Class<? extends Member> memberType(final Member member) {
        Preconditions.checkNotNull(member, (Object)"member");
        if (member instanceof Field) {
            return Field.class;
        }
        if (member instanceof Method) {
            return Method.class;
        }
        if (member instanceof Constructor) {
            return Constructor.class;
        }
        final String value = String.valueOf(member.getClass());
        throw new IllegalArgumentException(new StringBuilder(45 + String.valueOf(value).length()).append("Unsupported implementation class for Member, ").append(value).toString());
    }
}
