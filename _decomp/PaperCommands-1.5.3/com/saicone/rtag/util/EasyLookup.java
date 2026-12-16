// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

import org.bukkit.Bukkit;
import java.util.HashMap;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.lang.invoke.MethodHandle;
import java.util.Map;
import java.lang.invoke.MethodHandles;

public class EasyLookup
{
    private static final boolean DEBUG;
    private static final MethodHandles.Lookup lookup;
    private static final Map<Class<?>, MethodHandles.Lookup> privateLookups;
    private static final Map<String, Class<?>> classes;
    private static final MethodPredicate[] methodPredicates;
    private static final String nmsPackage;
    private static final String obcPackage;
    
    EasyLookup() {
    }
    
    public static boolean testClass(final String name) {
        boolean test = false;
        try {
            Class.forName(name);
            test = true;
        }
        catch (final Throwable t) {}
        return test;
    }
    
    public static Class<?> classById(final String id) {
        return EasyLookup.classes.get(id);
    }
    
    public static Class<?> classOf(final Object object) {
        if (object instanceof Class) {
            return (Class)object;
        }
        return classById(String.valueOf(object));
    }
    
    public static Class<?>[] classesOf(final Object... classes) {
        final Class<?>[] array = new Class[classes.length];
        for (int i = 0; i < classes.length; ++i) {
            array[i] = classOf(classes[i]);
        }
        return array;
    }
    
    public static Class<?> addClass(final String name) throws ClassNotFoundException {
        return addClass(name, new String[0]);
    }
    
    public static Class<?> addClass(final String name, final String... aliases) throws ClassNotFoundException {
        return addClassId(name.contains(".") ? name.substring(name.lastIndexOf(46) + 1) : name, name, aliases);
    }
    
    public static Class<?> addClassId(final String id, final String name, final String... aliases) throws ClassNotFoundException {
        String finalName = null;
        if (testClass(name)) {
            finalName = name;
        }
        else if (aliases.length > 0) {
            final String pkg = name.contains(".") ? name.substring(0, name.lastIndexOf(46) + 1) : "";
            for (int length = aliases.length, i = 0; i < length; ++i) {
                final String alias = aliases[i];
                final String aliasName = (alias.contains(".") ? "" : pkg) + alias;
                if (testClass(aliasName)) {
                    finalName = aliasName;
                    break;
                }
            }
        }
        if (finalName == null) {
            throw new ClassNotFoundException(name);
        }
        return addClassId(id, Class.forName(finalName));
    }
    
    public static Class<?> addClassId(final String id, final Class<?> clazz) {
        if (!EasyLookup.classes.containsKey(id)) {
            EasyLookup.classes.put(id, clazz);
        }
        return clazz;
    }
    
    public static Class<?> addNMSClass(final String name) throws ClassNotFoundException {
        return addNMSClass(name, new String[0]);
    }
    
    public static Class<?> addNMSClass(final String name, final String... aliases) throws ClassNotFoundException {
        return addClass(nmsClass(name, aliases), aliases);
    }
    
    public static Class<?> addNMSClassId(final String id, final String name, final String... aliases) throws ClassNotFoundException {
        return addClassId(id, nmsClass(name, aliases), aliases);
    }
    
    private static String nmsClass(final String name, final String... aliases) {
        for (int i = 0; i < aliases.length; ++i) {
            final String alias = aliases[i];
            if (alias.contains(".")) {
                aliases[i] = EasyLookup.nmsPackage + alias;
            }
        }
        if (ServerInstance.Release.UNIVERSAL) {
            return EasyLookup.nmsPackage + name;
        }
        return EasyLookup.nmsPackage + (name.contains(".") ? name.substring(name.lastIndexOf(46) + 1) : name);
    }
    
    public static Class<?> addOBCClass(final String name) throws ClassNotFoundException {
        return addOBCClass(name, new String[0]);
    }
    
    public static Class<?> addOBCClass(final String name, final String... aliases) throws ClassNotFoundException {
        return addClass(obcClass(name, aliases), aliases);
    }
    
    public static Class<?> addOBCClassId(final String id, final String name, final String... aliases) throws ClassNotFoundException {
        return addClassId(id, obcClass(name, aliases), aliases);
    }
    
    private static String obcClass(final String name, final String... aliases) {
        for (int i = 0; i < aliases.length; ++i) {
            final String alias = aliases[i];
            if (alias.contains(".")) {
                aliases[i] = EasyLookup.obcPackage + alias;
            }
        }
        return EasyLookup.obcPackage + name;
    }
    
    public static MethodHandles.Lookup privateLookup(final Class<?> clazz) {
        return EasyLookup.privateLookups.computeIfAbsent(clazz, c -> {
            try {
                return MethodHandles.privateLookupIn(clazz, EasyLookup.lookup);
            }
            catch (final IllegalAccessException e) {
                e.printStackTrace();
                return null;
            }
        });
    }
    
    public static MethodHandle constructor(final Object clazz, final Object... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        final Class<?> from = classOf(clazz);
        try {
            return EasyLookup.lookup.findConstructor(from, type((Object)Void.TYPE, parameterTypes));
        }
        catch (final IllegalAccessException e) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectConstructor = '" + from.getName() + "(" + String.join(", ", (CharSequence[])names(classesOf(parameterTypes))) + ")'");
            }
            return unreflectConstructor(from, parameterTypes);
        }
        catch (final NoSuchMethodException e2) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] findConstructor = '" + from.getName() + "(" + String.join(", ", (CharSequence[])names(classesOf(parameterTypes))) + ")'");
            }
            return unreflectConstructor(findConstructor(from, classesOf(parameterTypes)));
        }
    }
    
    public static MethodHandle unreflectConstructor(final Constructor<?> constructor) throws IllegalAccessException {
        try {
            return EasyLookup.lookup.unreflectConstructor(constructor);
        }
        catch (final IllegalAccessException e) {
            constructor.setAccessible(true);
            return EasyLookup.lookup.unreflectConstructor(constructor);
        }
    }
    
    public static MethodHandle unreflectConstructor(final Object clazz, final Object... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        final Constructor<?> c = classOf(clazz).getDeclaredConstructor(classesOf(parameterTypes));
        c.setAccessible(true);
        return EasyLookup.lookup.unreflectConstructor(c);
    }
    
    public static Constructor<?> findConstructor(final Class<?> from, final Class<?>... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        try {
            return from.getDeclaredConstructor(parameterTypes);
        }
        catch (final NoSuchMethodException ex) {
            for (final Constructor<?> constructor : from.getDeclaredConstructors()) {
                if (isAssignableFrom(parameterTypes, constructor.getParameterTypes())) {
                    return constructor;
                }
            }
            throw new NoSuchMethodException("Cannot find a constructor like '" + from.getName() + "(" + String.join(", ", (CharSequence[])names(parameterTypes)) + ")'");
        }
    }
    
    public static MethodHandle method(final Object clazz, final String name, final Object returnType, final Object... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        final Class<?> from = classOf(clazz);
        try {
            return EasyLookup.lookup.findVirtual(from, name, type(returnType, parameterTypes));
        }
        catch (final IllegalAccessException e) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectMethod = '" + classOf(returnType).getName() + " " + name + "(" + String.join(", ", (CharSequence[])names(classesOf(parameterTypes))) + ")' inside class " + from.getName());
            }
            return unreflectMethod(from, name, parameterTypes);
        }
        catch (final NoSuchMethodException e2) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] findMethod = '" + classOf(returnType).getName() + " " + name + "(" + String.join(", ", (CharSequence[])names(classesOf(parameterTypes))) + ")' inside class " + from.getName());
            }
            return unreflectMethod(findMethod(from, false, name, classOf(returnType), classesOf(parameterTypes)));
        }
    }
    
    public static MethodHandle unreflectMethod(final Method method) throws IllegalAccessException {
        try {
            return EasyLookup.lookup.unreflect(method);
        }
        catch (final IllegalAccessException e) {
            method.setAccessible(true);
            return EasyLookup.lookup.unreflect(method);
        }
    }
    
    public static MethodHandle unreflectMethod(final Object clazz, final String name, final Object... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        final Method m = classOf(clazz).getDeclaredMethod(name, classesOf(parameterTypes));
        m.setAccessible(true);
        return EasyLookup.lookup.unreflect(m);
    }
    
    public static MethodHandle staticMethod(final Object clazz, final String name, final Object returnType, final Object... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        final Class<?> from = classOf(clazz);
        try {
            return EasyLookup.lookup.findStatic(from, name, type(returnType, parameterTypes));
        }
        catch (final IllegalAccessException e) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectMethod = 'static " + classOf(returnType).getName() + " " + name + "(" + String.join(", ", (CharSequence[])names(classesOf(parameterTypes))) + ")' inside class " + from.getName());
            }
            return unreflectMethod(from, name, parameterTypes);
        }
        catch (final NoSuchMethodException e2) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] findMethod = 'static " + classOf(returnType).getName() + " " + name + "(" + String.join(", ", (CharSequence[])names(classesOf(parameterTypes))) + ")' inside class " + from.getName());
            }
            return unreflectMethod(findMethod(from, true, name, classOf(returnType), classesOf(parameterTypes)));
        }
    }
    
    public static Method findMethod(final Class<?> from, final boolean isStatic, final String name, final Class<?> returnType, final Class<?>... parameterTypes) throws NoSuchMethodException, IllegalAccessException {
        try {
            return from.getDeclaredMethod(name, parameterTypes);
        }
        catch (final NoSuchMethodException ex) {
            final Method[] declaredMethods = Arrays.stream(from.getDeclaredMethods()).filter(m -> Modifier.isStatic(m.getModifiers()) == isStatic).toArray(Method[]::new);
            Method foundMethod = null;
            for (final MethodPredicate predicate : EasyLookup.methodPredicates) {
                for (final Method method : declaredMethods) {
                    if (predicate.test(method, returnType, parameterTypes)) {
                        if (method.getName().equals(name)) {
                            return method;
                        }
                        if (foundMethod == null) {
                            foundMethod = method;
                        }
                    }
                }
                if (foundMethod != null) {
                    break;
                }
            }
            if (foundMethod != null) {
                return foundMethod;
            }
            throw new NoSuchMethodException("Cannot find a method like '" + (isStatic ? "static " : "") + returnType.getName() + " " + name + "(" + String.join(", ", (CharSequence[])names(parameterTypes)) + ")' inside class " + from.getName());
        }
    }
    
    public static boolean isAssignableFrom(final Class<?>[] baseTypes, final Class<?>[] checkedTypes) {
        if (baseTypes.length != checkedTypes.length) {
            return false;
        }
        for (int i = 0; i < baseTypes.length; ++i) {
            if (!baseTypes[i].isAssignableFrom(checkedTypes[i])) {
                return false;
            }
        }
        return true;
    }
    
    public static MethodHandle getter(final Object clazz, final String name, final Object returnType) throws NoSuchFieldException, IllegalAccessException {
        final Class<?> from = classOf(clazz);
        final Class<?> type = classOf(returnType);
        try {
            return EasyLookup.lookup.findGetter(from, name, type);
        }
        catch (final IllegalAccessException e) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectGetter = '" + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectGetter(from, name);
        }
        catch (final NoSuchFieldException e2) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] findGetter = '" + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectGetter(findField(from, false, name, type));
        }
    }
    
    public static MethodHandle unreflectGetter(final Field field) throws IllegalAccessException {
        try {
            return EasyLookup.lookup.unreflectGetter(field);
        }
        catch (final IllegalAccessException e) {
            field.setAccessible(true);
            return EasyLookup.lookup.unreflectGetter(field);
        }
    }
    
    public static MethodHandle unreflectGetter(final Object clazz, final String name) throws NoSuchFieldException, IllegalAccessException {
        return EasyLookup.lookup.unreflectGetter(field(classOf(clazz), name));
    }
    
    public static MethodHandle staticGetter(final Object clazz, final String name, final Object returnType) throws NoSuchFieldException, IllegalAccessException {
        final Class<?> from = classOf(clazz);
        final Class<?> type = classOf(returnType);
        try {
            return EasyLookup.lookup.findStaticGetter(from, name, type);
        }
        catch (final IllegalAccessException e) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectGetter = 'static " + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectGetter(from, name);
        }
        catch (final NoSuchFieldException e2) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectGetter = 'static " + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectGetter(findField(from, true, name, type));
        }
    }
    
    public static MethodHandle setter(final Object clazz, final String name, final Object returnType) throws NoSuchFieldException, IllegalAccessException {
        final Class<?> from = classOf(clazz);
        final Class<?> type = classOf(returnType);
        try {
            return EasyLookup.lookup.findSetter(from, name, type);
        }
        catch (final IllegalAccessException e) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectSetter = '" + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectSetter(from, name);
        }
        catch (final NoSuchFieldException e2) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] findSetter = '" + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectSetter(findField(from, false, name, type));
        }
    }
    
    public static MethodHandle unreflectSetter(final Field field) throws IllegalAccessException {
        try {
            return EasyLookup.lookup.unreflectSetter(field);
        }
        catch (final IllegalAccessException e) {
            field.setAccessible(true);
            return EasyLookup.lookup.unreflectSetter(field);
        }
    }
    
    public static MethodHandle unreflectSetter(final Object clazz, final String name) throws NoSuchFieldException, IllegalAccessException {
        return EasyLookup.lookup.unreflectSetter(field(classOf(clazz), name));
    }
    
    public static MethodHandle staticSetter(final Object clazz, final String name, final Object returnType) throws NoSuchFieldException, IllegalAccessException {
        final Class<?> from = classOf(clazz);
        final Class<?> type = classOf(returnType);
        try {
            return EasyLookup.lookup.findStaticSetter(from, name, type);
        }
        catch (final IllegalAccessException e) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] unreflectSetter = 'static " + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectSetter(from, name);
        }
        catch (final NoSuchFieldException e2) {
            if (EasyLookup.DEBUG) {
                System.out.println("[Rtag] findSetter = 'static " + type.getName() + " " + name + "' inside class " + from.getName());
            }
            return unreflectSetter(findField(from, true, name, type));
        }
    }
    
    public static Field findField(final Class<?> from, final boolean isStatic, final String name, final Class<?> type) throws NoSuchFieldException, IllegalAccessException {
        try {
            final Field field = from.getDeclaredField(name);
            if (Modifier.isStatic(field.getModifiers()) == isStatic && type.isAssignableFrom(field.getType())) {
                return field;
            }
        }
        catch (final NoSuchFieldException ex) {}
        for (final Field field2 : from.getDeclaredFields()) {
            if (field2.getType().equals(type)) {
                return field2;
            }
        }
        for (final Field field2 : from.getDeclaredFields()) {
            if (type.isAssignableFrom(field2.getType())) {
                return field2;
            }
        }
        throw new NoSuchFieldException("Cannot find a field like '" + (isStatic ? "static " : "") + type.getName() + " " + name + "' inside class " + from.getName());
    }
    
    public static Field field(final Object clazz, final String field) throws NoSuchFieldException {
        final Field f = classOf(clazz).getDeclaredField(field);
        f.setAccessible(true);
        return f;
    }
    
    private static MethodType type(final Object returnType, final Object... classes) {
        return type(classOf(returnType), classesOf(classes));
    }
    
    private static MethodType type(final Class<?> returnType, final Class<?>... classes) {
        switch (classes.length) {
            case 0: {
                return MethodType.methodType(returnType);
            }
            case 1: {
                return MethodType.methodType(returnType, classes[0]);
            }
            default: {
                return MethodType.methodType(returnType, classes[0], (Class<?>[])Arrays.copyOfRange(classes, 1, classes.length));
            }
        }
    }
    
    private static String[] names(final Class<?>[] classes) {
        final String[] names = new String[classes.length];
        for (int i = 0; i < classes.length; ++i) {
            names[i] = classes[i].getName();
        }
        return names;
    }
    
    static {
        DEBUG = "true".equals(System.getProperty("saicone.easylookup.debug"));
        lookup = MethodHandles.lookup();
        privateLookups = new HashMap<Class<?>, MethodHandles.Lookup>();
        classes = new HashMap<String, Class<?>>();
        methodPredicates = new MethodPredicate[] { (m, type, params) -> m.getReturnType().equals(type) && Arrays.equals(m.getParameterTypes(), params), (m, type, params) -> type.isAssignableFrom(m.getReturnType()) && Arrays.equals(m.getParameterTypes(), params), (m, type, params) -> m.getReturnType().equals(type) && isAssignableFrom(params, m.getParameterTypes()), (m, type, params) -> type.isAssignableFrom(m.getReturnType()) && isAssignableFrom(params, m.getParameterTypes()), (m, type, params) -> Arrays.equals(m.getParameterTypes(), params), (m, type, params) -> isAssignableFrom(params, m.getParameterTypes()) };
        nmsPackage = (ServerInstance.Release.UNIVERSAL ? "net.minecraft." : ("net.minecraft.server." + ServerInstance.PACKAGE_VERSION));
        obcPackage = Bukkit.getServer().getClass().getPackage().getName();
        try {
            addClassId("byte[]", "[B", new String[0]);
            addClassId("int[]", "[I", new String[0]);
            addClassId("long[]", "[J", new String[0]);
            addNMSClass("nbt.NBTBase", "Tag");
            addNMSClass("nbt.NBTTagByte", "ByteTag");
            addNMSClass("nbt.NBTTagByteArray", "ByteArrayTag");
            addNMSClass("nbt.NBTTagCompound", "CompoundTag");
            addNMSClass("nbt.NBTTagDouble", "DoubleTag");
            addNMSClass("nbt.NBTTagFloat", "FloatTag");
            addNMSClass("nbt.NBTTagInt", "IntTag");
            addNMSClass("nbt.NBTTagIntArray", "IntArrayTag");
            addNMSClass("nbt.NBTTagList", "ListTag");
            addNMSClass("nbt.NBTTagLong", "LongTag");
            if (ServerInstance.MAJOR_VERSION >= 12) {
                addNMSClass("nbt.NBTTagLongArray", "LongArrayTag");
            }
            addNMSClass("nbt.NBTTagShort", "ShortTag");
            addNMSClass("nbt.NBTTagString", "StringTag");
            if (ServerInstance.MAJOR_VERSION >= 13) {
                addNMSClass("nbt.DynamicOpsNBT", "NbtOps");
                if (ServerInstance.VERSION >= 18.02f) {
                    addNMSClass("resources.RegistryOps");
                    if (ServerInstance.VERSION >= 19.02f) {
                        addNMSClass("core.registries.BuiltInRegistries");
                        addNMSClass("resources.MinecraftKey", "ResourceLocation");
                    }
                }
            }
            if (ServerInstance.Release.COMPONENT) {
                addNMSClass("core.component.DataComponentHolder");
                addNMSClass("core.component.DataComponentMap");
                addNMSClassId("DataComponentMap.Builder", "core.component.DataComponentMap$a", "core.component.DataComponentMap$Builder");
                addNMSClassId("DataComponentMap.SimpleMap", "core.component.DataComponentMap$a$a", "core.component.DataComponentMap$Builder$SimpleMap");
                addNMSClass("core.component.DataComponentPatch");
                addNMSClassId("DataComponentPatch.Builder", "core.component.DataComponentPatch$a", "core.component.DataComponentPatch$Builder");
                addNMSClass("core.component.PatchedDataComponentMap");
                addNMSClass("core.component.TypedDataComponent");
                addNMSClass("core.component.DataComponentType");
            }
            addNMSClass("world.item.ItemStack");
            addNMSClass("world.entity.Entity");
            addNMSClass("world.level.block.entity.TileEntity", "BlockEntity");
            addNMSClass("world.level.block.state.IBlockData", "BlockState");
            addNMSClass("core.BlockPosition", "BlockPos");
            addNMSClass("world.level.World", "Level");
            addNMSClass("server.level.WorldServer", "ServerLevel");
            if (ServerInstance.MAJOR_VERSION >= 16) {
                addNMSClass("core.IRegistryCustom", "RegistryAccess");
                addNMSClass("world.level.IWorldReader", "LevelReader");
                if (ServerInstance.Release.COMPONENT) {
                    addNMSClassId("HolderLookup.Provider", "core.HolderLookup$a", "core.HolderLookup$Provider");
                }
                else if (ServerInstance.VERSION >= 19.02f) {
                    addNMSClassId("HolderLookup.Provider", "core.HolderLookup$b", "core.HolderLookup$Provider");
                }
            }
            addOBCClass("CraftServer");
            addOBCClass("inventory.CraftItemStack");
            addOBCClass("entity.CraftEntity");
            addOBCClass("block.CraftBlockState");
            addOBCClass("CraftWorld");
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    @FunctionalInterface
    public interface MethodPredicate
    {
        boolean test(final Method p0, final Class<?> p1, final Class<?>[] p2);
    }
}
