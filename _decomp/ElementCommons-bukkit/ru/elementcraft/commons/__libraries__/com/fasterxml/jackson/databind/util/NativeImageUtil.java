// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util;

import java.lang.reflect.InvocationTargetException;

public class NativeImageUtil
{
    private static final boolean RUNNING_IN_SVM;
    
    private NativeImageUtil() {
    }
    
    public static boolean isInNativeImageAndIsAtRuntime() {
        return NativeImageUtil.RUNNING_IN_SVM && "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode"));
    }
    
    public static boolean isInNativeImage() {
        return NativeImageUtil.RUNNING_IN_SVM;
    }
    
    public static boolean isUnsupportedFeatureError(Throwable e) {
        if (!isInNativeImageAndIsAtRuntime()) {
            return false;
        }
        if (e instanceof InvocationTargetException) {
            e = e.getCause();
        }
        return e.getClass().getName().equals("com.oracle.svm.core.jdk.UnsupportedFeatureError");
    }
    
    public static boolean needsReflectionConfiguration(final Class<?> cl) {
        return isInNativeImageAndIsAtRuntime() && (cl.getDeclaredFields().length == 0 || ClassUtil.isRecordType(cl)) && cl.getDeclaredMethods().length == 0 && cl.getDeclaredConstructors().length == 0;
    }
    
    static {
        RUNNING_IN_SVM = (System.getProperty("org.graalvm.nativeimage.imagecode") != null);
    }
}
