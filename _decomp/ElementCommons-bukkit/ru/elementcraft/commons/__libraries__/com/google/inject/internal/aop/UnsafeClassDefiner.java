// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Function;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheLoader;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.LoadingCache;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.InternalFlags;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$MethodVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.asm.$ClassWriter;
import java.util.function.BiFunction;
import java.util.logging.Level;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Logger;

final class UnsafeClassDefiner implements ClassDefiner
{
    private static final Logger logger;
    private static final ClassDefiner UNSAFE_DEFINER;
    private static final boolean ALWAYS_DEFINE_ANONYMOUSLY;
    private static final String DEFINEACCESS_BY_GUICE_MARKER = "$$DefineAccessByGuice$$";
    private static final String[] DEFINEACCESS_API;
    private static final String CLASS_LOADER_TYPE;
    private static final String BYTE_ARRAY_TYPE;
    
    public static boolean isAccessible() {
        return UnsafeClassDefiner.UNSAFE_DEFINER != null;
    }
    
    public static boolean canLoadProxyByName(final Class<?> hostClass) {
        return findClassDefiner(hostClass.getClassLoader()) != UnsafeClassDefiner.UNSAFE_DEFINER;
    }
    
    public static boolean canDowncastToProxy(final Class<?> hostClass) {
        return !(findClassDefiner(hostClass.getClassLoader()) instanceof AnonymousClassDefiner);
    }
    
    @Override
    public Class<?> define(final Class<?> hostClass, final byte[] bytecode) throws Exception {
        return findClassDefiner(hostClass.getClassLoader()).define(hostClass, bytecode);
    }
    
    private static ClassDefiner findClassDefiner(final ClassLoader hostLoader) {
        if (hostLoader == null || UnsafeClassDefiner.ALWAYS_DEFINE_ANONYMOUSLY) {
            return UnsafeClassDefiner.UNSAFE_DEFINER;
        }
        if (ClassLoaderDefineClassHolder.CLASS_LOADER_DEFINE_CLASS != null) {
            return ClassLoaderDefineClassHolder.CLASS_LOADER_DEFINE_CLASS;
        }
        return DefineClassCacheHolder.DEFINE_CLASS_CACHE.getUnchecked(hostLoader.getClass());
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
    
    static ClassDefiner tryAccessDefineClass(final Class<?> loaderClass) {
        try {
            UnsafeClassDefiner.logger.log(Level.FINE, "Accessing defineClass method in %s", loaderClass);
            return AccessController.doPrivileged(() -> accessDefineClass(loaderClass));
        }
        catch (final Throwable e) {
            UnsafeClassDefiner.logger.log(Level.FINE, "Cannot access defineClass method in " + loaderClass, e);
            return UnsafeClassDefiner.UNSAFE_DEFINER;
        }
    }
    
    static ClassDefiner accessDefineClass(final Class<?> loaderClass) throws Exception {
        final byte[] bytecode = buildDefineClassAccess(loaderClass);
        final Class<?> accessClass = UnsafeClassDefiner.UNSAFE_DEFINER.define(loaderClass, bytecode);
        return new GeneratedClassDefiner((BiFunction<ClassLoader, byte[], Class<?>>)accessClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
    }
    
    private static byte[] buildDefineClassAccess(final Class<?> loaderClass) {
        final $ClassWriter cw = new $ClassWriter(1);
        cw.visit(52, 33, loaderClass.getName().replace('.', '/') + "$$DefineAccessByGuice$$", null, "java/lang/Object", UnsafeClassDefiner.DEFINEACCESS_API);
        $MethodVisitor mv = cw.visitMethod(1, "<init>", "()V", null, null);
        mv.visitCode();
        mv.visitVarInsn(25, 0);
        mv.visitMethodInsn(183, "java/lang/Object", "<init>", "()V", false);
        mv.visitInsn(177);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
        mv = cw.visitMethod(1, "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", null, null);
        mv.visitCode();
        mv.visitVarInsn(25, 1);
        mv.visitTypeInsn(192, UnsafeClassDefiner.CLASS_LOADER_TYPE);
        mv.visitInsn(1);
        mv.visitVarInsn(25, 2);
        mv.visitTypeInsn(192, UnsafeClassDefiner.BYTE_ARRAY_TYPE);
        mv.visitInsn(3);
        mv.visitVarInsn(25, 2);
        mv.visitTypeInsn(192, UnsafeClassDefiner.BYTE_ARRAY_TYPE);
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
        ClassDefiner unsafeDefiner = tryPrivileged(AnonymousClassDefiner::new, "Cannot bind Unsafe.defineAnonymousClass");
        if (unsafeDefiner == null) {
            unsafeDefiner = tryPrivileged(HiddenClassDefiner::new, "Cannot bind MethodHandles.Lookup.defineHiddenClass");
        }
        UNSAFE_DEFINER = unsafeDefiner;
        ALWAYS_DEFINE_ANONYMOUSLY = (InternalFlags.getCustomClassLoadingOption() == InternalFlags.CustomClassLoadingOption.ANONYMOUS);
        DEFINEACCESS_API = new String[] { "java/util/function/BiFunction" };
        CLASS_LOADER_TYPE = $Type.getInternalName(ClassLoader.class);
        BYTE_ARRAY_TYPE = $Type.getInternalName(byte[].class);
    }
    
    private static class ClassLoaderDefineClassHolder
    {
        static final ClassDefiner CLASS_LOADER_DEFINE_CLASS;
        
        static {
            CLASS_LOADER_DEFINE_CLASS = UnsafeClassDefiner.tryPrivileged(() -> UnsafeClassDefiner.accessDefineClass(ClassLoader.class), "Cannot access ClassLoader.defineClass");
        }
    }
    
    private static class DefineClassCacheHolder
    {
        static final LoadingCache<Class<?>, ClassDefiner> DEFINE_CLASS_CACHE;
        
        static {
            DEFINE_CLASS_CACHE = CacheBuilder.newBuilder().weakKeys().build((CacheLoader<? super Class<?>, ClassDefiner>)CacheLoader.from((Function<? super K1, V1>)UnsafeClassDefiner::tryAccessDefineClass));
        }
    }
}
