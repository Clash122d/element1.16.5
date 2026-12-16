// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.strategy;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;

public final class PlatformDescription
{
    public static final String GNU = "GNU libgcj";
    public static final String HOTSPOT = "Java HotSpot";
    @Deprecated
    public static final String SUN = "Java HotSpot";
    public static final String OPENJDK = "OpenJDK";
    public static final String PERC = "PERC";
    public static final String DALVIK = "Dalvik";
    public static final String SPECIFICATION_VERSION;
    public static final String VM_VERSION;
    public static final String VM_INFO;
    public static final String VENDOR_VERSION;
    public static final String VENDOR;
    public static final String JVM_NAME;
    public static final int ANDROID_VERSION;
    public static final boolean IS_ANDROID_OPENJDK;
    @Deprecated
    public static final String GAE_VERSION;
    
    public static String describePlatform() {
        String desc = "Java " + PlatformDescription.SPECIFICATION_VERSION + " (VM vendor name=\"" + PlatformDescription.VENDOR + "\", VM vendor version=" + PlatformDescription.VENDOR_VERSION + ", JVM name=\"" + PlatformDescription.JVM_NAME + "\", JVM version=" + PlatformDescription.VM_VERSION + ", JVM info=" + PlatformDescription.VM_INFO;
        if (PlatformDescription.ANDROID_VERSION != 0) {
            desc = desc + ", API level=" + PlatformDescription.ANDROID_VERSION;
        }
        desc += ")";
        return desc;
    }
    
    public static boolean isThisJVM(final String name) {
        return PlatformDescription.JVM_NAME.startsWith(name);
    }
    
    public static boolean isAndroidOpenJDK() {
        return PlatformDescription.IS_ANDROID_OPENJDK;
    }
    
    private static boolean getIsAndroidOpenJDK() {
        if (getAndroidVersion() == 0) {
            return false;
        }
        final String bootClasspath = System.getProperty("java.boot.class.path");
        return bootClasspath != null && bootClasspath.toLowerCase().contains("core-oj.jar");
    }
    
    public static boolean isAfterJigsaw() {
        final String version = PlatformDescription.SPECIFICATION_VERSION;
        return version.indexOf(46) < 0;
    }
    
    public static boolean isAfterJava11() {
        if (!isAfterJigsaw()) {
            return false;
        }
        final int version = Integer.parseInt(PlatformDescription.SPECIFICATION_VERSION);
        return version >= 11;
    }
    
    @Deprecated
    public static boolean isGoogleAppEngine() {
        return PlatformDescription.GAE_VERSION != null;
    }
    
    @Deprecated
    private static String getGaeRuntimeVersion() {
        return System.getProperty("com.google.appengine.runtime.version");
    }
    
    private static int getAndroidVersion() {
        if (!isThisJVM("Dalvik")) {
            return 0;
        }
        return getAndroidVersion0();
    }
    
    private static int getAndroidVersion0() {
        Class<?> clazz;
        try {
            clazz = Class.forName("android.os.Build$VERSION");
        }
        catch (final ClassNotFoundException e) {
            throw new ObjenesisException(e);
        }
        Field field;
        try {
            field = clazz.getField("SDK_INT");
        }
        catch (final NoSuchFieldException e2) {
            return getOldAndroidVersion(clazz);
        }
        int version;
        try {
            version = (int)field.get(null);
        }
        catch (final IllegalAccessException e3) {
            throw new RuntimeException(e3);
        }
        return version;
    }
    
    private static int getOldAndroidVersion(final Class<?> versionClass) {
        Field field;
        try {
            field = versionClass.getField("SDK");
        }
        catch (final NoSuchFieldException e) {
            throw new ObjenesisException(e);
        }
        String version;
        try {
            version = (String)field.get(null);
        }
        catch (final IllegalAccessException e2) {
            throw new RuntimeException(e2);
        }
        return Integer.parseInt(version);
    }
    
    private PlatformDescription() {
    }
    
    static {
        SPECIFICATION_VERSION = System.getProperty("java.specification.version");
        VM_VERSION = System.getProperty("java.runtime.version");
        VM_INFO = System.getProperty("java.vm.info");
        VENDOR_VERSION = System.getProperty("java.vm.version");
        VENDOR = System.getProperty("java.vm.vendor");
        JVM_NAME = System.getProperty("java.vm.name");
        ANDROID_VERSION = getAndroidVersion();
        IS_ANDROID_OPENJDK = getIsAndroidOpenJDK();
        GAE_VERSION = getGaeRuntimeVersion();
    }
}
