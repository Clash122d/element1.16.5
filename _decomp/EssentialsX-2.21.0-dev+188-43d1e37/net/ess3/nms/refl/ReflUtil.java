// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl;

import com.google.common.base.Objects;
import java.util.regex.Matcher;
import com.google.common.base.Preconditions;
import java.util.regex.Pattern;
import java.util.Arrays;
import com.google.common.collect.HashBasedTable;
import java.util.HashMap;
import org.bukkit.Bukkit;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import com.google.common.collect.Table;
import java.util.Map;

public final class ReflUtil
{
    public static final NMSVersion V1_12_R1;
    public static final NMSVersion V1_11_R1;
    public static final NMSVersion V1_17_R1;
    public static final NMSVersion V1_18_R1;
    public static final NMSVersion V1_19_R1;
    public static final NMSVersion V1_19_R2;
    public static final NMSVersion V1_20_R4;
    private static final Map<String, Class<?>> classCache;
    private static final Table<Class<?>, String, Method> methodCache;
    private static final Table<Class<?>, MethodParams, Method> methodParamCache;
    private static final Table<Class<?>, String, Field> fieldCache;
    private static final Map<Class<?>, Constructor<?>> constructorCache;
    private static final Table<Class<?>, ConstructorParams, Constructor<?>> constructorParamCache;
    private static NMSVersion nmsVersionObject;
    private static String nmsVersion;
    
    private ReflUtil() {
    }
    
    public static String getNMSVersion() {
        if (ReflUtil.nmsVersion != null) {
            return ReflUtil.nmsVersion;
        }
        final String name = Bukkit.getServer().getClass().getName();
        final String[] parts = name.split("\\.");
        if (parts.length > 3) {
            return ReflUtil.nmsVersion = parts[3];
        }
        return ReflUtil.nmsVersion = "";
    }
    
    public static NMSVersion getNmsVersionObject() {
        if (ReflUtil.nmsVersionObject == null) {
            try {
                ReflUtil.nmsVersionObject = NMSVersion.fromString(getNMSVersion());
            }
            catch (final IllegalArgumentException e) {
                try {
                    Class.forName("org.bukkit.craftbukkit.CraftServer");
                    ReflUtil.nmsVersionObject = new NMSVersion(99, 99, 99);
                }
                catch (final ClassNotFoundException ignored) {
                    throw e;
                }
            }
        }
        return ReflUtil.nmsVersionObject;
    }
    
    public static boolean isMojMap() {
        return getNmsVersionObject().getMajor() == 99;
    }
    
    public static Class<?> getNMSClass(final String className) {
        return getClassCached("net.minecraft.server" + (getNmsVersionObject().isLowerThan(ReflUtil.V1_17_R1) ? ("." + getNMSVersion()) : "") + "." + className);
    }
    
    public static Class<?> getOBCClass(final String className) {
        return getClassCached("org.bukkit.craftbukkit" + ((getNmsVersionObject().getMajor() == 99) ? "" : ("." + getNMSVersion())) + "." + className);
    }
    
    public static Class<?> getClassCached(final String className) {
        if (ReflUtil.classCache.containsKey(className)) {
            return ReflUtil.classCache.get(className);
        }
        try {
            final Class<?> classForName = Class.forName(className);
            ReflUtil.classCache.put(className, classForName);
            return classForName;
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    public static Method getMethodCached(final Class<?> clazz, final String methodName) {
        if (ReflUtil.methodCache.contains((Object)clazz, (Object)methodName)) {
            return (Method)ReflUtil.methodCache.get((Object)clazz, (Object)methodName);
        }
        try {
            final Method method = clazz.getDeclaredMethod(methodName, (Class<?>[])new Class[0]);
            method.setAccessible(true);
            ReflUtil.methodCache.put((Object)clazz, (Object)methodName, (Object)method);
            return method;
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    public static Method getMethodCached(final Class<?> clazz, final String methodName, final Class<?>... params) {
        final MethodParams methodParams = new MethodParams(methodName, params);
        if (ReflUtil.methodParamCache.contains((Object)clazz, (Object)methodParams)) {
            return (Method)ReflUtil.methodParamCache.get((Object)clazz, (Object)methodParams);
        }
        try {
            final Method method = clazz.getDeclaredMethod(methodName, params);
            method.setAccessible(true);
            ReflUtil.methodParamCache.put((Object)clazz, (Object)methodParams, (Object)method);
            return method;
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    public static Field getFieldCached(final Class<?> clazz, final String fieldName) {
        if (ReflUtil.fieldCache.contains((Object)clazz, (Object)fieldName)) {
            return (Field)ReflUtil.fieldCache.get((Object)clazz, (Object)fieldName);
        }
        try {
            final Field field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            ReflUtil.fieldCache.put((Object)clazz, (Object)fieldName, (Object)field);
            return field;
        }
        catch (final NoSuchFieldException e) {
            return null;
        }
    }
    
    public static Constructor<?> getConstructorCached(final Class<?> clazz) {
        if (ReflUtil.constructorCache.containsKey(clazz)) {
            return ReflUtil.constructorCache.get(clazz);
        }
        try {
            final Constructor<?> constructor = clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
            constructor.setAccessible(true);
            ReflUtil.constructorCache.put(clazz, constructor);
            return constructor;
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    public static Constructor<?> getConstructorCached(final Class<?> clazz, final Class<?>... params) {
        final ConstructorParams constructorParams = new ConstructorParams(params);
        if (ReflUtil.constructorParamCache.contains((Object)clazz, (Object)constructorParams)) {
            return (Constructor)ReflUtil.constructorParamCache.get((Object)clazz, (Object)constructorParams);
        }
        try {
            final Constructor<?> constructor = clazz.getDeclaredConstructor(params);
            constructor.setAccessible(true);
            ReflUtil.constructorParamCache.put((Object)clazz, (Object)constructorParams, (Object)constructor);
            return constructor;
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    static {
        V1_12_R1 = NMSVersion.fromString("v1_12_R1");
        V1_11_R1 = NMSVersion.fromString("v1_11_R1");
        V1_17_R1 = NMSVersion.fromString("v1_17_R1");
        V1_18_R1 = NMSVersion.fromString("v1_18_R1");
        V1_19_R1 = NMSVersion.fromString("v1_19_R1");
        V1_19_R2 = NMSVersion.fromString("v1_19_R2");
        V1_20_R4 = NMSVersion.fromString("v1_20_R4");
        classCache = new HashMap<String, Class<?>>();
        methodCache = (Table)HashBasedTable.create();
        methodParamCache = (Table)HashBasedTable.create();
        fieldCache = (Table)HashBasedTable.create();
        constructorCache = new HashMap<Class<?>, Constructor<?>>();
        constructorParamCache = (Table)HashBasedTable.create();
    }
    
    private static class MethodParams
    {
        private final String name;
        private final Class<?>[] params;
        
        MethodParams(final String name, final Class<?>[] params) {
            this.name = name;
            this.params = params;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof MethodParams)) {
                return false;
            }
            final MethodParams that = (MethodParams)o;
            if (!that.canEqual(this)) {
                return false;
            }
            final Object thisName = this.name;
            final Object thatName = that.name;
            if (thisName == null) {
                if (thatName == null) {
                    return Arrays.deepEquals(this.params, that.params);
                }
            }
            else if (thisName.equals(thatName)) {
                return Arrays.deepEquals(this.params, that.params);
            }
            return false;
        }
        
        boolean canEqual(final Object that) {
            return that instanceof MethodParams;
        }
        
        @Override
        public int hashCode() {
            int result = 1;
            final Object thisName = this.name;
            result = result * 31 + ((thisName == null) ? 0 : thisName.hashCode());
            result = result * 31 + Arrays.deepHashCode(this.params);
            return result;
        }
    }
    
    private static class ConstructorParams
    {
        private final Class<?>[] params;
        
        ConstructorParams(final Class<?>[] params) {
            this.params = params;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ConstructorParams that = (ConstructorParams)o;
            return Arrays.deepEquals(this.params, that.params);
        }
        
        @Override
        public int hashCode() {
            return Arrays.deepHashCode(this.params);
        }
    }
    
    public static final class NMSVersion implements Comparable<NMSVersion>
    {
        private static final Pattern VERSION_PATTERN;
        private final int major;
        private final int minor;
        private final int release;
        
        private NMSVersion(final int major, final int minor, final int release) {
            this.major = major;
            this.minor = minor;
            this.release = release;
        }
        
        public static NMSVersion fromString(final String string) {
            Preconditions.checkNotNull((Object)string, (Object)"string cannot be null.");
            Matcher matcher = NMSVersion.VERSION_PATTERN.matcher(string);
            if (!matcher.matches()) {
                if (!Bukkit.getName().equals("Essentials Fake Server")) {
                    throw new IllegalArgumentException(string + " is not in valid version format. e.g. v1_10_R1");
                }
                matcher = NMSVersion.VERSION_PATTERN.matcher(ReflUtil.V1_12_R1.toString());
                Preconditions.checkArgument(matcher.matches(), (Object)(string + " is not in valid version format. e.g. v1_10_R1"));
            }
            return new NMSVersion(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)));
        }
        
        public boolean isHigherThan(final NMSVersion o) {
            return this.compareTo(o) > 0;
        }
        
        public boolean isHigherThanOrEqualTo(final NMSVersion o) {
            return this.compareTo(o) >= 0;
        }
        
        public boolean isLowerThan(final NMSVersion o) {
            return this.compareTo(o) < 0;
        }
        
        public boolean isLowerThanOrEqualTo(final NMSVersion o) {
            return this.compareTo(o) <= 0;
        }
        
        public int getMajor() {
            return this.major;
        }
        
        public int getMinor() {
            return this.minor;
        }
        
        public int getRelease() {
            return this.release;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final NMSVersion that = (NMSVersion)o;
            return this.major == that.major && this.minor == that.minor && this.release == that.release;
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(new Object[] { this.major, this.minor, this.release });
        }
        
        @Override
        public String toString() {
            return "v" + this.major + "_" + this.minor + "_R" + this.release;
        }
        
        @Override
        public int compareTo(final NMSVersion o) {
            if (this.major < o.major) {
                return -1;
            }
            if (this.major > o.major) {
                return 1;
            }
            if (this.minor < o.minor) {
                return -1;
            }
            if (this.minor > o.minor) {
                return 1;
            }
            return Integer.compare(this.release, o.release);
        }
        
        static {
            VERSION_PATTERN = Pattern.compile("^v(\\d+)_(\\d+)_R(\\d+)");
        }
    }
}
