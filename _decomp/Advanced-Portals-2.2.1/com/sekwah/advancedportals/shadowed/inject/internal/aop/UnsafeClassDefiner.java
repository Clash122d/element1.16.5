// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.aop;

import com.sekwah.advancedportals.shadowed.guava.base.Function;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheLoader;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheBuilder;
import com.sekwah.advancedportals.shadowed.guava.cache.LoadingCache;
import com.sekwah.advancedportals.shadowed.inject.internal.InternalFlags;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$MethodVisitor;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$ClassWriter;
import java.util.logging.Level;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Logger;

final class UnsafeClassDefiner implements ClassDefiner
{
    private static final Logger logger;
    private static final Object THE_UNSAFE;
    private static final Method ANONYMOUS_DEFINE_METHOD;
    private static final boolean ALWAYS_DEFINE_ANONYMOUSLY;
    private static final String DEFINEACCESS_BY_GUICE_MARKER = "$$DefineAccessByGuice$$";
    
    public static boolean isAccessible() {
        return UnsafeClassDefiner.ANONYMOUS_DEFINE_METHOD != null;
    }
    
    public static boolean isAnonymousHost(final Class<?> hostClass) {
        return findDefineMethod(hostClass.getClassLoader()) == UnsafeClassDefiner.ANONYMOUS_DEFINE_METHOD;
    }
    
    @Override
    public Class<?> define(final Class<?> hostClass, final byte[] bytecode) throws Exception {
        final ClassLoader hostLoader = hostClass.getClassLoader();
        final Method defineMethod = findDefineMethod(hostLoader);
        if (defineMethod == UnsafeClassDefiner.ANONYMOUS_DEFINE_METHOD) {
            return defineAnonymously(hostClass, bytecode);
        }
        return (Class)defineMethod.invoke(null, hostLoader, bytecode);
    }
    
    private static Method findDefineMethod(final ClassLoader hostLoader) {
        if (hostLoader == null || UnsafeClassDefiner.ALWAYS_DEFINE_ANONYMOUSLY) {
            return UnsafeClassDefiner.ANONYMOUS_DEFINE_METHOD;
        }
        if (ClassLoaderDefineMethodHolder.CLASS_LOADER_DEFINE_METHOD != null) {
            return ClassLoaderDefineMethodHolder.CLASS_LOADER_DEFINE_METHOD;
        }
        return DefineMethodCacheHolder.DEFINE_METHOD_CACHE.getUnchecked(hostLoader.getClass());
    }
    
    private static Class<?> defineAnonymously(final Class<?> hostClass, final byte[] bytecode) throws Exception {
        return (Class)UnsafeClassDefiner.ANONYMOUS_DEFINE_METHOD.invoke(UnsafeClassDefiner.THE_UNSAFE, hostClass, bytecode, null);
    }
    
    private static Object bindTheUnsafe() throws Exception {
        final Class<?> unsafeType = Class.forName("sun.misc.Unsafe");
        final Field theUnsafeField = unsafeType.getDeclaredField("theUnsafe");
        theUnsafeField.setAccessible(true);
        return theUnsafeField.get(null);
    }
    
    private static Method bindAnonymousDefineMethod() throws Exception {
        final Class<?> unsafeType = UnsafeClassDefiner.THE_UNSAFE.getClass();
        return unsafeType.getMethod("defineAnonymousClass", Class.class, byte[].class, Object[].class);
    }
    
    static <T> T tryPrivileged(final PrivilegedExceptionAction<T> action, final String errorMessage) {
        try {
            return AccessController.doPrivileged(action);
        }
        catch (final Throwable e) {
            UnsafeClassDefiner.logger.log(Level.FINE, errorMessage, e);
            return null;
        }
    }
    
    static Method tryAccessDefineMethod(final Class<?> loaderClass) {
        try {
            UnsafeClassDefiner.logger.log(Level.FINE, "Accessing defineClass method in %s", loaderClass);
            return AccessController.doPrivileged(() -> accessDefineMethod(loaderClass));
        }
        catch (final Throwable e) {
            final Logger logger = UnsafeClassDefiner.logger;
            final Level fine = Level.FINE;
            final String value = String.valueOf(loaderClass);
            logger.log(fine, new StringBuilder(36 + String.valueOf(value).length()).append("Cannot access defineClass method in ").append(value).toString(), e);
            return UnsafeClassDefiner.ANONYMOUS_DEFINE_METHOD;
        }
    }
    
    static Method accessDefineMethod(final Class<?> loaderClass) throws Exception {
        final byte[] bytecode = buildDefineClassAccess(loaderClass);
        final Class<?> accessClass = defineAnonymously(loaderClass, bytecode);
        return accessClass.getMethod("defineClass", ClassLoader.class, byte[].class);
    }
    
    private static byte[] buildDefineClassAccess(final Class<?> loaderClass) {
        final $ClassWriter $ClassWriter;
        final $ClassWriter cw = $ClassWriter = new $ClassWriter(1);
        final int version = 52;
        final int access = 33;
        final String value = String.valueOf(loaderClass.getName().replace('.', '/'));
        final String value2 = String.valueOf("$$DefineAccessByGuice$$");
        $ClassWriter.visit(version, access, (value2.length() != 0) ? value.concat(value2) : new String(value), null, "java/lang/Object", null);
        final $MethodVisitor mv = cw.visitMethod(9, "defineClass", "(Ljava/lang/ClassLoader;[B)Ljava/lang/Class;", null, null);
        mv.visitCode();
        mv.visitVarInsn(25, 0);
        mv.visitInsn(1);
        mv.visitVarInsn(25, 1);
        mv.visitInsn(3);
        mv.visitVarInsn(25, 1);
        mv.visitInsn(190);
        mv.visitMethodInsn(182, "java/lang/ClassLoader", "defineClass", "(Ljava/lang/String;[BII)Ljava/lang/Class;", false);
        mv.visitInsn(176);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
        cw.visitEnd();
        return cw.toByteArray();
    }
    
    static {
        logger = Logger.getLogger(UnsafeClassDefiner.class.getName());
        THE_UNSAFE = tryPrivileged(UnsafeClassDefiner::bindTheUnsafe, "Cannot bind the Unsafe instance");
        ANONYMOUS_DEFINE_METHOD = tryPrivileged(UnsafeClassDefiner::bindAnonymousDefineMethod, "Cannot bind Unsafe.defineAnonymousClass");
        ALWAYS_DEFINE_ANONYMOUSLY = (InternalFlags.getCustomClassLoadingOption() == InternalFlags.CustomClassLoadingOption.ANONYMOUS);
    }
    
    private static class ClassLoaderDefineMethodHolder
    {
        static final Method CLASS_LOADER_DEFINE_METHOD;
        
        static {
            CLASS_LOADER_DEFINE_METHOD = UnsafeClassDefiner.tryPrivileged(() -> UnsafeClassDefiner.accessDefineMethod(ClassLoader.class), "Cannot access ClassLoader.defineClass");
        }
    }
    
    private static class DefineMethodCacheHolder
    {
        static final LoadingCache<Class<?>, Method> DEFINE_METHOD_CACHE;
        
        static {
            DEFINE_METHOD_CACHE = CacheBuilder.newBuilder().weakKeys().weakValues().build((CacheLoader<? super Class<?>, Method>)CacheLoader.from((Function<? super K1, V1>)UnsafeClassDefiner::tryAccessDefineMethod));
        }
    }
}
