// 
// Decompiled by Procyon v0.6.0
// 

package fr.mrmicky.fastparticle;

import org.bukkit.Bukkit;
import java.util.Optional;

public final class FastReflection
{
    public static final String OBC_PACKAGE = "org.bukkit.craftbukkit";
    public static final String NMS_PACKAGE = "net.minecraft.server";
    public static final String VERSION;
    
    private FastReflection() {
        throw new UnsupportedOperationException();
    }
    
    public static String nmsClassName(final String className) {
        return "net.minecraft.server." + FastReflection.VERSION + '.' + className;
    }
    
    public static Class<?> nmsClass(final String className) throws ClassNotFoundException {
        return Class.forName(nmsClassName(className));
    }
    
    public static Optional<Class<?>> nmsOptionalClass(final String className) {
        return optionalClass(nmsClassName(className));
    }
    
    public static String obcClassName(final String className) {
        return "org.bukkit.craftbukkit." + FastReflection.VERSION + '.' + className;
    }
    
    public static Class<?> obcClass(final String className) throws ClassNotFoundException {
        return Class.forName(obcClassName(className));
    }
    
    public static Optional<Class<?>> obcOptionalClass(final String className) {
        return optionalClass(obcClassName(className));
    }
    
    public static Optional<Class<?>> optionalClass(final String className) {
        try {
            return Optional.of(Class.forName(className));
        }
        catch (final ClassNotFoundException e) {
            return Optional.empty();
        }
    }
    
    public static Object enumValueOf(final Class<?> enumClass, final String enumName) {
        return Enum.valueOf(enumClass, enumName.toUpperCase());
    }
    
    static {
        VERSION = Bukkit.getServer().getClass().getPackage().getName().substring("org.bukkit.craftbukkit".length() + 1);
    }
}
