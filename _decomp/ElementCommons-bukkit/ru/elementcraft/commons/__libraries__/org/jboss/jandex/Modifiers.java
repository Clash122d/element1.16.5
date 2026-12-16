// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

final class Modifiers
{
    static final int BRIDGE = 64;
    static final int SYNTHETIC = 4096;
    static final int ANNOTATION = 8192;
    static final int ENUM = 16384;
    static final int MANDATED = 32768;
    
    static boolean isAnnotation(final int mod) {
        return (mod & 0x2000) != 0x0;
    }
    
    static boolean isEnum(final int mod) {
        return (mod & 0x4000) != 0x0;
    }
    
    static boolean isSynthetic(final int mod) {
        return (mod & 0x1000) != 0x0;
    }
    
    static boolean isBridge(final int mod) {
        return (mod & 0x40) != 0x0;
    }
}
