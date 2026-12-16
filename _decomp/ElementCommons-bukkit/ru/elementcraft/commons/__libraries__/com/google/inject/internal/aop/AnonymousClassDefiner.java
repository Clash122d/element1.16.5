// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import java.lang.reflect.Method;
import sun.misc.Unsafe;

final class AnonymousClassDefiner implements ClassDefiner
{
    private static final Unsafe THE_UNSAFE;
    private static final Method ANONYMOUS_DEFINE_METHOD;
    
    @Override
    public Class<?> define(final Class<?> hostClass, final byte[] bytecode) throws Exception {
        return (Class)AnonymousClassDefiner.ANONYMOUS_DEFINE_METHOD.invoke(AnonymousClassDefiner.THE_UNSAFE, hostClass, bytecode, null);
    }
    
    static {
        try {
            THE_UNSAFE = UnsafeGetter.getUnsafe();
            ANONYMOUS_DEFINE_METHOD = Unsafe.class.getMethod("defineAnonymousClass", Class.class, byte[].class, Object[].class);
        }
        catch (final ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
