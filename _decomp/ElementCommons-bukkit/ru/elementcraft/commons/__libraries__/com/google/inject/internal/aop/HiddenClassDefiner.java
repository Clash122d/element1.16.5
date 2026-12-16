// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import java.lang.reflect.Field;
import java.lang.reflect.Array;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import sun.misc.Unsafe;

final class HiddenClassDefiner implements ClassDefiner
{
    private static final Unsafe THE_UNSAFE;
    private static final Object TRUSTED_LOOKUP_BASE;
    private static final long TRUSTED_LOOKUP_OFFSET;
    private static final Object HIDDEN_CLASS_OPTIONS;
    private static final Method HIDDEN_DEFINE_METHOD;
    
    @Override
    public Class<?> define(final Class<?> hostClass, final byte[] bytecode) throws Exception {
        final MethodHandles.Lookup trustedLookup = (MethodHandles.Lookup)HiddenClassDefiner.THE_UNSAFE.getObject(HiddenClassDefiner.TRUSTED_LOOKUP_BASE, HiddenClassDefiner.TRUSTED_LOOKUP_OFFSET);
        final MethodHandles.Lookup definedLookup = (MethodHandles.Lookup)HiddenClassDefiner.HIDDEN_DEFINE_METHOD.invoke(trustedLookup.in(hostClass), bytecode, false, HiddenClassDefiner.HIDDEN_CLASS_OPTIONS);
        return definedLookup.lookupClass();
    }
    
    private static Object classOptions(final String... options) throws ClassNotFoundException {
        final Class optionClass = Class.forName(MethodHandles.Lookup.class.getName() + "$ClassOption");
        final Object classOptions = Array.newInstance(optionClass, options.length);
        for (int i = 0; i < options.length; ++i) {
            Array.set(classOptions, i, Enum.valueOf((Class<Object>)optionClass, options[i]));
        }
        return classOptions;
    }
    
    static {
        try {
            THE_UNSAFE = UnsafeGetter.getUnsafe();
            final Field trustedLookupField = MethodHandles.Lookup.class.getDeclaredField("IMPL_LOOKUP");
            TRUSTED_LOOKUP_BASE = HiddenClassDefiner.THE_UNSAFE.staticFieldBase(trustedLookupField);
            TRUSTED_LOOKUP_OFFSET = HiddenClassDefiner.THE_UNSAFE.staticFieldOffset(trustedLookupField);
            HIDDEN_CLASS_OPTIONS = classOptions("NESTMATE");
            HIDDEN_DEFINE_METHOD = MethodHandles.Lookup.class.getMethod("defineHiddenClass", byte[].class, Boolean.TYPE, HiddenClassDefiner.HIDDEN_CLASS_OPTIONS.getClass());
        }
        catch (final ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
