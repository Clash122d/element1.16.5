// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;

public class OpenedClassReader implements AsmClassReader.Factory
{
    public static final String EXPERIMENTAL_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.experimental";
    public static final boolean EXPERIMENTAL;
    public static final int ASM_API;
    private static final boolean ACCESS_CONTROLLER;
    
    public AsmClassReader make(final byte[] binaryRepresentation) {
        return new AsmClassReader.Default(of(binaryRepresentation));
    }
    
    public AsmClassReader make(final byte[] binaryRepresentation, final boolean experimental) {
        return new AsmClassReader.Default(of(binaryRepresentation, experimental));
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (OpenedClassReader.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public static ClassReader of(final byte[] binaryRepresentation) {
        return of(binaryRepresentation, OpenedClassReader.EXPERIMENTAL);
    }
    
    public static ClassReader of(final byte[] binaryRepresentation, final boolean experimental) {
        final ClassFileVersion classFileVersion = ClassFileVersion.ofClassFile(binaryRepresentation);
        final ClassFileVersion latest = ClassFileVersion.latest();
        if (!classFileVersion.isGreaterThan(latest)) {
            return new ClassReader(binaryRepresentation);
        }
        if (experimental) {
            binaryRepresentation[4] = (byte)(latest.getMinorVersion() >>> 8);
            binaryRepresentation[5] = (byte)latest.getMinorVersion();
            binaryRepresentation[6] = (byte)(latest.getMajorVersion() >>> 8);
            binaryRepresentation[7] = (byte)latest.getMajorVersion();
            final ClassReader classReader = new ClassReader(binaryRepresentation);
            binaryRepresentation[4] = (byte)(classFileVersion.getMinorVersion() >>> 8);
            binaryRepresentation[5] = (byte)classFileVersion.getMinorVersion();
            binaryRepresentation[6] = (byte)(classFileVersion.getMajorVersion() >>> 8);
            binaryRepresentation[7] = (byte)classFileVersion.getMajorVersion();
            return classReader;
        }
        throw new IllegalArgumentException(classFileVersion + " is not supported by the current version of Byte Buddy which officially supports " + latest + " - update Byte Buddy or set " + "ru.elementcraft.commons.__libraries__.net.bytebuddy.experimental" + " as a VM property");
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
        boolean experimental;
        try {
            experimental = Boolean.parseBoolean(doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.experimental")));
        }
        catch (final Exception ignored) {
            experimental = false;
        }
        EXPERIMENTAL = experimental;
        ASM_API = 589824;
    }
}
