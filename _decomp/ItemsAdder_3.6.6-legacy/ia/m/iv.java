// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.plugin.Plugin;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import org.bukkit.Bukkit;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;

public class iV
{
    public static boolean FG;
    public static final String FH = "net.minecraft.world.entity.";
    public static boolean FI;
    public static boolean FJ;
    
    public static void init() {
        iY.init();
    }
    
    public static boolean S(final boolean b) {
        try {
            String s = null;
            boolean b2 = false;
            if (MinecraftVersion.getVersion() == MinecraftVersion.MC1_17_R1 && !Bukkit.getBukkitVersion().contains("1.17.1")) {
                if (b) {
                    s = "1.17.1";
                }
                b2 = true;
            }
            if (b2 && b) {
                for (int i = 0; i < 20; ++i) {
                    ru.dU("PLEASE UPDATE YOUR SERVER TO " + s);
                }
            }
            return b2;
        }
        catch (final Error error) {
            if (error instanceof NoSuchMethodError) {
                return false;
            }
            throw error;
        }
    }
    
    public static int jH() {
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R3)) {
            return 22;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R2)) {
            return 18;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R1)) {
            return 15;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R3)) {
            return 13;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R2)) {
            return 12;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R1)) {
            return 9;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_18_R1)) {
            return 8;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1)) {
            return 7;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R2)) {
            return 6;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_15_R1)) {
            return 5;
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_13_R1)) {
            return 4;
        }
        return 3;
    }
    
    public static int jI() {
        int n = 50;
        if (iY.Ge) {
            n = 250;
        }
        else if (iY.FZ) {
            n = 100;
        }
        return n;
    }
    
    public static String jJ() {
        return Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
    }
    
    public static Class<?> bK(final String className) {
        try {
            return Class.forName(className);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static <T> Constructor<T> b(final Class<?> clazz, final Class<?>... array) {
        try {
            return (Constructor<T>)clazz.getConstructor(array);
        }
        catch (final NoSuchMethodException ex) {
            try {
                final Constructor<?> declaredConstructor = clazz.getDeclaredConstructor(array);
                declaredConstructor.setAccessible(true);
                return (Constructor<T>)declaredConstructor;
            }
            catch (final NoSuchMethodException ex2) {
                return null;
            }
        }
    }
    
    public static <T, V> boolean a(final Class<T> clazz, final Class<V> clazz2, final T obj, final V value) {
        for (final Field field : clazz.getDeclaredFields()) {
            if (field.getType() == clazz2) {
                field.setAccessible(true);
                field.set(obj, value);
                return true;
            }
        }
        return false;
    }
    
    public static boolean a(final Class<?> clazz, final Class<?> clazz2) {
        for (final Field field : clazz.getDeclaredFields()) {
            if (field.getType() == clazz2) {
                return field.isAccessible();
            }
        }
        return false;
    }
    
    public static Field b(final Class<?> clazz, final Class<?> clazz2) {
        for (final Field field : clazz.getDeclaredFields()) {
            if (field.getType() == clazz2) {
                field.setAccessible(true);
                return field;
            }
        }
        return null;
    }
    
    public static Field b(final Class<?> clazz, final String name) {
        Field declaredField;
        try {
            declaredField = clazz.getDeclaredField(name);
            declaredField.setAccessible(true);
        }
        catch (final NoSuchFieldException ex) {
            return null;
        }
        return declaredField;
    }
    
    public static Field c(final Class<?> clazz, final String name) {
        final Field declaredField = clazz.getDeclaredField(name);
        declaredField.setAccessible(true);
        return declaredField;
    }
    
    public static <T> T a(final Class<?> clazz, final Class<T> clazz2, final int n) {
        final Field b = b(clazz, clazz2, n);
        if (b == null) {
            return null;
        }
        return (T)a(b, null);
    }
    
    public static Field b(final Class<?> clazz, final Class<?> clazz2, final int n) {
        final Field[] declaredFields = clazz.getDeclaredFields();
        int n2 = 0;
        for (final Field field : declaredFields) {
            if (field.getType() == clazz2) {
                if (n2 == n) {
                    field.setAccessible(true);
                    return field;
                }
                ++n2;
            }
        }
        return null;
    }
    
    public static Field a(final Class<?> clazz, final int n) {
        final Field[] declaredFields = clazz.getDeclaredFields();
        if (n > declaredFields.length - 1) {
            return null;
        }
        declaredFields[n].setAccessible(true);
        return declaredFields[n];
    }
    
    public static Method c(final Class<?> clazz, final Class<?> clazz2, final int n) {
        final Method[] declaredMethods = clazz.getDeclaredMethods();
        int n2 = 0;
        for (final Method method : declaredMethods) {
            if (method.getReturnType() == clazz2) {
                if (n2 == n) {
                    method.setAccessible(true);
                    return method;
                }
                ++n2;
            }
        }
        return null;
    }
    
    public static <T> T a(final Class<?> clazz, final String s, final Object obj) {
        final Field c = c(clazz, s);
        try {
            return (T)c.get(obj);
        }
        catch (final IllegalAccessException cause) {
            throw new RuntimeException("Failed to read field " + c.getName(), (Throwable)cause);
        }
    }
    
    public static <T> T a(final Field field, final Object obj) {
        try {
            return (T)field.get(obj);
        }
        catch (final IllegalAccessException cause) {
            throw new RuntimeException("Failed to read field " + field.getName(), (Throwable)cause);
        }
    }
    
    public static <T> void a(final Field field, final Object obj, final T value) {
        try {
            field.setAccessible(true);
            field.set(obj, value);
        }
        catch (final IllegalAccessException cause) {
            throw new RuntimeException("Failed to write field " + field.getName(), (Throwable)cause);
        }
    }
    
    public static <T> void b(final Field field, final Object obj, final T value) {
        try {
            field.set(obj, value);
        }
        catch (final IllegalAccessException cause) {
            throw new RuntimeException("Failed to write field " + field.getName(), (Throwable)cause);
        }
    }
    
    public static boolean h(final Plugin plugin) {
        for (final StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (stackTraceElement.getClassName().equals(plugin.getClass().getName()) && (stackTraceElement.getMethodName().equals("onLoad") || stackTraceElement.getMethodName().equals("onEnable"))) {
                return true;
            }
        }
        return false;
    }
    
    public static String jK() {
        return ProtocolLibrary.getProtocolManager().getMinecraftVersion().getVersion();
    }
    
    public static boolean bt(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static iW bL(final String className) {
        try {
            return Class.forName(className).getClassLoader().equals(Bukkit.class.getClassLoader()) ? iW.SERVER_JAR : iW.ANOTHER_JAR;
        }
        catch (final ClassNotFoundException ex) {
            return iW.NOT_FOUND;
        }
    }
    
    public static Class<?> bM(final String className) {
        try {
            return Class.forName(className);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    static {
        iV.FG = false;
    }
}
