// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import ru.elementcraft.commons.__libraries__.com.google.inject.internal.InternalFlags;
import java.util.logging.Logger;

public final class ClassDefining
{
    private static final Logger logger;
    private static final String CLASS_DEFINING_UNSUPPORTED = "Unsafe is not accessible and custom classloading is turned OFF.";
    
    private ClassDefining() {
    }
    
    public static Class<?> define(final Class<?> hostClass, final byte[] bytecode) throws Exception {
        return ClassDefinerHolder.INSTANCE.define(hostClass, bytecode);
    }
    
    public static boolean hasPackageAccess() {
        return ClassDefinerHolder.IS_UNSAFE;
    }
    
    public static boolean canLoadProxyByName(final Class<?> hostClass) {
        return !ClassDefinerHolder.IS_UNSAFE || UnsafeClassDefiner.canLoadProxyByName(hostClass);
    }
    
    public static boolean canDowncastToProxy(final Class<?> hostClass) {
        return !ClassDefinerHolder.IS_UNSAFE || UnsafeClassDefiner.canDowncastToProxy(hostClass);
    }
    
    static ClassDefiner bindClassDefiner() {
        final InternalFlags.CustomClassLoadingOption loadingOption = InternalFlags.getCustomClassLoadingOption();
        if (loadingOption == InternalFlags.CustomClassLoadingOption.CHILD) {
            return new ChildClassDefiner();
        }
        if (UnsafeClassDefiner.isAccessible()) {
            return new UnsafeClassDefiner();
        }
        if (loadingOption != InternalFlags.CustomClassLoadingOption.OFF) {
            return new ChildClassDefiner();
        }
        ClassDefining.logger.warning("Unsafe is not accessible and custom classloading is turned OFF.");
        return (hostClass, bytecode) -> {
            throw new UnsupportedOperationException("Cannot define class, Unsafe is not accessible and custom classloading is turned OFF.");
        };
    }
    
    static {
        logger = Logger.getLogger(ClassDefining.class.getName());
    }
    
    private static class ClassDefinerHolder
    {
        static final ClassDefiner INSTANCE;
        static final boolean IS_UNSAFE;
        
        static {
            INSTANCE = ClassDefining.bindClassDefiner();
            IS_UNSAFE = (ClassDefinerHolder.INSTANCE instanceof UnsafeClassDefiner);
        }
    }
}
