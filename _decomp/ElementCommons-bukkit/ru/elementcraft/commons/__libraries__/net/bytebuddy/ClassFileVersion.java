// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.io.Serializable;

public class ClassFileVersion implements Comparable<ClassFileVersion>, Serializable
{
    private static final long serialVersionUID = 1L;
    protected static final int BASE_VERSION = 44;
    public static final ClassFileVersion JAVA_V1;
    public static final ClassFileVersion JAVA_V2;
    public static final ClassFileVersion JAVA_V3;
    public static final ClassFileVersion JAVA_V4;
    public static final ClassFileVersion JAVA_V5;
    public static final ClassFileVersion JAVA_V6;
    public static final ClassFileVersion JAVA_V7;
    public static final ClassFileVersion JAVA_V8;
    public static final ClassFileVersion JAVA_V9;
    public static final ClassFileVersion JAVA_V10;
    public static final ClassFileVersion JAVA_V11;
    public static final ClassFileVersion JAVA_V12;
    public static final ClassFileVersion JAVA_V13;
    public static final ClassFileVersion JAVA_V14;
    public static final ClassFileVersion JAVA_V15;
    public static final ClassFileVersion JAVA_V16;
    public static final ClassFileVersion JAVA_V17;
    public static final ClassFileVersion JAVA_V18;
    public static final ClassFileVersion JAVA_V19;
    public static final ClassFileVersion JAVA_V20;
    public static final ClassFileVersion JAVA_V21;
    public static final ClassFileVersion JAVA_V22;
    public static final ClassFileVersion JAVA_V23;
    public static final ClassFileVersion JAVA_V24;
    private static final ClassFileVersion[] CLASS_FILE_VERSIONS;
    private static final VersionLocator VERSION_LOCATOR;
    private final int versionNumber;
    private static final boolean ACCESS_CONTROLLER;
    
    protected ClassFileVersion(final int versionNumber) {
        this.versionNumber = versionNumber;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (ClassFileVersion.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public static ClassFileVersion ofMinorMajor(final int versionNumber) {
        final ClassFileVersion classFileVersion = new ClassFileVersion(versionNumber);
        if (classFileVersion.getMajorVersion() > 0 && classFileVersion.getMajorVersion() <= 44) {
            throw new IllegalArgumentException("Class version " + versionNumber + " is not valid");
        }
        return classFileVersion;
    }
    
    public static ClassFileVersion ofJavaVersionString(final String javaVersionString) {
        final int index = javaVersionString.indexOf(46);
        try {
            int javaVersion;
            if (index == -1) {
                javaVersion = Integer.parseInt(javaVersionString);
            }
            else {
                javaVersion = Integer.parseInt(javaVersionString.substring(index + 1));
                if (Integer.parseInt(javaVersionString.substring(0, index)) != 1 || javaVersion > 8) {
                    throw new IllegalArgumentException("Java versions with minor version must be of format 1.[1-7]: " + javaVersionString);
                }
            }
            return ofJavaVersion(javaVersion);
        }
        catch (final NumberFormatException exception) {
            throw new IllegalStateException("Failed to read Java version from: " + javaVersionString, exception);
        }
    }
    
    public static ClassFileVersion ofJavaVersion(final int javaVersion) {
        if (javaVersion < 1) {
            throw new IllegalArgumentException("Java version must be positive: " + javaVersion);
        }
        if (javaVersion - 1 < ClassFileVersion.CLASS_FILE_VERSIONS.length) {
            return ClassFileVersion.CLASS_FILE_VERSIONS[javaVersion - 1];
        }
        return new ClassFileVersion(44 + javaVersion);
    }
    
    public static ClassFileVersion latest() {
        return ClassFileVersion.JAVA_V24;
    }
    
    public static ClassFileVersion ofThisVm() {
        return ClassFileVersion.VERSION_LOCATOR.resolve();
    }
    
    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
    public static ClassFileVersion ofThisVm(final ClassFileVersion fallback) {
        try {
            return ofThisVm();
        }
        catch (final Exception ignored) {
            return fallback;
        }
    }
    
    public static ClassFileVersion of(final Class<?> type) throws IOException {
        return of(type, ClassFileLocator.ForClassLoader.of(type.getClassLoader()));
    }
    
    public static ClassFileVersion of(final Class<?> type, final ClassFileLocator classFileLocator) throws IOException {
        return of(TypeDescription.ForLoadedType.of(type), classFileLocator);
    }
    
    public static ClassFileVersion of(final TypeDescription typeDescription, final ClassFileLocator classFileLocator) throws IOException {
        return ofClassFile(classFileLocator.locate(typeDescription.getName()).resolve());
    }
    
    public static ClassFileVersion ofClassFile(final byte[] binaryRepresentation) {
        if (binaryRepresentation.length < 7) {
            throw new IllegalArgumentException("Supplied byte array is too short to be a class file with " + binaryRepresentation.length + " byte");
        }
        return ofMinorMajor(binaryRepresentation[4] << 24 | binaryRepresentation[5] << 16 | binaryRepresentation[6] << 8 | binaryRepresentation[7]);
    }
    
    public int getMinorMajorVersion() {
        return this.versionNumber;
    }
    
    public short getMajorVersion() {
        return (short)(this.versionNumber & 0xFFFF);
    }
    
    public short getMinorVersion() {
        return (short)(this.versionNumber >>> 16);
    }
    
    public int getJavaVersion() {
        return this.getMajorVersion() - 44;
    }
    
    public boolean isAtLeast(final ClassFileVersion classFileVersion) {
        return this.compareTo(classFileVersion) > -1;
    }
    
    public boolean isGreaterThan(final ClassFileVersion classFileVersion) {
        return this.compareTo(classFileVersion) > 0;
    }
    
    public boolean isAtMost(final ClassFileVersion classFileVersion) {
        return this.compareTo(classFileVersion) < 1;
    }
    
    public boolean isLessThan(final ClassFileVersion classFileVersion) {
        return this.compareTo(classFileVersion) < 0;
    }
    
    public ClassFileVersion asPreviewVersion() {
        return new ClassFileVersion(this.versionNumber | 0xFFFF0000);
    }
    
    public boolean isPreviewVersion() {
        return (this.versionNumber & 0xFFFF0000) == 0xFFFF0000;
    }
    
    public int compareTo(final ClassFileVersion other) {
        return Integer.signum((this.getMajorVersion() == other.getMajorVersion()) ? (this.getMinorVersion() - other.getMinorVersion()) : (this.getMajorVersion() - other.getMajorVersion()));
    }
    
    @Override
    public int hashCode() {
        return this.versionNumber;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object other) {
        return this == other || (other != null && this.getClass() == other.getClass() && this.versionNumber == ((ClassFileVersion)other).versionNumber);
    }
    
    @Override
    public String toString() {
        return "Java " + this.getJavaVersion() + " (" + this.getMinorMajorVersion() + ")";
    }
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
        JAVA_V1 = new ClassFileVersion(196653);
        JAVA_V2 = new ClassFileVersion(46);
        JAVA_V3 = new ClassFileVersion(47);
        JAVA_V4 = new ClassFileVersion(48);
        JAVA_V5 = new ClassFileVersion(49);
        JAVA_V6 = new ClassFileVersion(50);
        JAVA_V7 = new ClassFileVersion(51);
        JAVA_V8 = new ClassFileVersion(52);
        JAVA_V9 = new ClassFileVersion(53);
        JAVA_V10 = new ClassFileVersion(54);
        JAVA_V11 = new ClassFileVersion(55);
        JAVA_V12 = new ClassFileVersion(56);
        JAVA_V13 = new ClassFileVersion(57);
        JAVA_V14 = new ClassFileVersion(58);
        JAVA_V15 = new ClassFileVersion(59);
        JAVA_V16 = new ClassFileVersion(60);
        JAVA_V17 = new ClassFileVersion(61);
        JAVA_V18 = new ClassFileVersion(62);
        JAVA_V19 = new ClassFileVersion(63);
        JAVA_V20 = new ClassFileVersion(64);
        JAVA_V21 = new ClassFileVersion(65);
        JAVA_V22 = new ClassFileVersion(66);
        JAVA_V23 = new ClassFileVersion(67);
        JAVA_V24 = new ClassFileVersion(68);
        CLASS_FILE_VERSIONS = new ClassFileVersion[] { ClassFileVersion.JAVA_V1, ClassFileVersion.JAVA_V2, ClassFileVersion.JAVA_V3, ClassFileVersion.JAVA_V4, ClassFileVersion.JAVA_V5, ClassFileVersion.JAVA_V6, ClassFileVersion.JAVA_V7, ClassFileVersion.JAVA_V8, ClassFileVersion.JAVA_V9, ClassFileVersion.JAVA_V10, ClassFileVersion.JAVA_V11, ClassFileVersion.JAVA_V12, ClassFileVersion.JAVA_V13, ClassFileVersion.JAVA_V14, ClassFileVersion.JAVA_V15, ClassFileVersion.JAVA_V16, ClassFileVersion.JAVA_V17, ClassFileVersion.JAVA_V18, ClassFileVersion.JAVA_V19, ClassFileVersion.JAVA_V20, ClassFileVersion.JAVA_V21, ClassFileVersion.JAVA_V22, ClassFileVersion.JAVA_V23, ClassFileVersion.JAVA_V24 };
        VERSION_LOCATOR = doPrivileged((PrivilegedAction<VersionLocator>)VersionLocator.Resolver.INSTANCE);
    }
    
    protected interface VersionLocator
    {
        public static final String EARLY_ACCESS = "-ea";
        public static final String INTERNAL = "-internal";
        public static final String JAVA_VERSION = "java.version";
        
        ClassFileVersion resolve();
        
        public enum Resolver implements PrivilegedAction<VersionLocator>
        {
            INSTANCE;
            
            @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
            public VersionLocator run() {
                try {
                    final Class<?> type = Class.forName(Runtime.class.getName() + "$Version");
                    Method method;
                    try {
                        method = type.getMethod("feature", (Class<?>[])new Class[0]);
                    }
                    catch (final NoSuchMethodException ignored) {
                        method = type.getMethod("major", (Class<?>[])new Class[0]);
                    }
                    return new Resolved(ClassFileVersion.ofJavaVersion((int)method.invoke(Runtime.class.getMethod("version", (Class<?>[])new Class[0]).invoke(null, new Object[0]), new Object[0])));
                }
                catch (final Throwable ignored2) {
                    try {
                        String versionString = System.getProperty("java.version");
                        if (versionString == null) {
                            throw new IllegalStateException("Java version property is not set");
                        }
                        if (versionString.equals("0")) {
                            return new Resolved(ClassFileVersion.JAVA_V6);
                        }
                        if (versionString.endsWith("-ea")) {
                            versionString = versionString.substring(0, versionString.length() - "-ea".length());
                        }
                        else if (versionString.endsWith("-internal")) {
                            versionString = versionString.substring(0, versionString.length() - "-internal".length());
                        }
                        final int[] versionIndex = { -1, 0, 0 };
                        for (int index = 1; index < 3; ++index) {
                            versionIndex[index] = versionString.indexOf(46, versionIndex[index - 1] + 1);
                            if (versionIndex[index] == -1) {
                                throw new IllegalStateException("This JVM's version string does not seem to be valid: " + versionString);
                            }
                        }
                        return new Resolved(ClassFileVersion.ofJavaVersion(Integer.parseInt(versionString.substring(versionIndex[1] + 1, versionIndex[2]))));
                    }
                    catch (final Throwable throwable) {
                        return new Unresolved(throwable.getMessage());
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Resolved implements VersionLocator
        {
            private final ClassFileVersion classFileVersion;
            
            protected Resolved(final ClassFileVersion classFileVersion) {
                this.classFileVersion = classFileVersion;
            }
            
            public ClassFileVersion resolve() {
                return this.classFileVersion;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.classFileVersion.equals(((Resolved)o).classFileVersion));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.classFileVersion.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Unresolved implements VersionLocator
        {
            private final String message;
            
            protected Unresolved(final String message) {
                this.message = message;
            }
            
            public ClassFileVersion resolve() {
                throw new IllegalStateException("Failed to resolve the class file version of the current VM: " + this.message);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((Unresolved)o).message));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.message.hashCode();
            }
        }
    }
}
