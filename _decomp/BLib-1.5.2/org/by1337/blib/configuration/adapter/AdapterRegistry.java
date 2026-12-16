// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter;

import org.by1337.blib.configuration.adapter.impl.MemorySectionAdapter;
import org.by1337.blib.configuration.adapter.impl.YamlContextAdapter;
import org.by1337.blib.configuration.adapter.impl.AdapterVector2D;
import org.by1337.blib.world.Vector2D;
import org.by1337.blib.configuration.adapter.impl.AdapterBlockPosition;
import org.by1337.blib.world.BlockPosition;
import org.by1337.blib.configuration.adapter.impl.AdapterVector;
import org.bukkit.util.Vector;
import org.by1337.blib.configuration.adapter.impl.AdapterBLocation;
import org.by1337.blib.world.BLocation;
import org.by1337.blib.configuration.serialization.BukkitCodecs;
import org.bukkit.Color;
import org.by1337.blib.geom.AABB;
import org.by1337.blib.geom.IntAABB;
import org.by1337.blib.geom.Vec2d;
import org.by1337.blib.geom.Vec2i;
import org.by1337.blib.geom.Vec3i;
import blib.com.mojang.serialization.Codec;
import org.by1337.blib.geom.Vec3d;
import org.by1337.blib.configuration.adapter.impl.AdapterItemStack;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterUUID;
import java.util.UUID;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterClass;
import org.by1337.blib.configuration.adapter.impl.primitive.SpacedNameKeyAdapter;
import org.by1337.blib.util.SpacedNameKey;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterBoolean;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterNameKey;
import org.by1337.blib.util.NameKey;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterShort;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterLong;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterInteger;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterFloat;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterDouble;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterByte;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.Contract;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterOldEnum;
import org.by1337.blib.util.OldEnumFixer;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterEnum;
import org.by1337.blib.configuration.YamlValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.configuration.MemorySection;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.by1337.blib.configuration.adapter.codec.YamlCodec;
import java.util.HashMap;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class AdapterRegistry
{
    private static final HashMap<Class<?>, ClassAdapter<?>> adapters;
    private static final HashMap<Class<?>, PrimitiveAdapter<?>> primitiveAdapters;
    private static final HashMap<Class<?>, YamlCodec<?>> codecs;
    
    private static <T> void registerCodec(final Class<T> adapterClass, final YamlCodec<T> codec) {
        AdapterRegistry.codecs.put(adapterClass, codec);
    }
    
    @CanIgnoreReturnValue
    public static <T> boolean registerAdapter(final Class<T> adapterClass, final ClassAdapter<? extends T> adapter) throws AdapterAlreadyExistsException {
        if (hasAdapter(adapterClass)) {
            return false;
        }
        AdapterRegistry.adapters.put(adapterClass, adapter);
        return true;
    }
    
    @CanIgnoreReturnValue
    public static <T> boolean unregisterAdapter(final Class<T> adapterClass) throws AdapterNotFoundException {
        if (!hasAdapter(adapterClass)) {
            return false;
        }
        AdapterRegistry.adapters.remove(adapterClass);
        return true;
    }
    
    @CanIgnoreReturnValue
    public static <T> boolean registerPrimitiveAdapter(final Class<T> adapterClass, final PrimitiveAdapter<? extends T> adapter) throws AdapterAlreadyExistsException {
        if (hasPrimitiveAdapter(adapterClass)) {
            return false;
        }
        AdapterRegistry.primitiveAdapters.put(adapterClass, adapter);
        return true;
    }
    
    @CanIgnoreReturnValue
    public static <T> boolean unregisterPrimitiveAdapter(final Class<T> adapterClass) throws AdapterNotFoundException {
        if (!hasPrimitiveAdapter(adapterClass)) {
            return false;
        }
        AdapterRegistry.primitiveAdapters.remove(adapterClass);
        return true;
    }
    
    public static boolean hasAdapter(final Class<?> adapterClass) {
        return AdapterRegistry.adapters.containsKey(adapterClass);
    }
    
    public static boolean hasPrimitiveAdapter(final Class<?> adapterClass) {
        return AdapterRegistry.primitiveAdapters.containsKey(adapterClass);
    }
    
    private static <T> T getAs(final MemorySection memorySection, final Class<T> clazz) {
        if (!hasAdapter(clazz)) {
            throw new AdapterAlreadyExistsException("The adapter with class " + clazz.getName() + " does not exist in the registry.");
        }
        final ClassAdapter<T> adapter = (ClassAdapter<T>)AdapterRegistry.adapters.get(clazz);
        return adapter.deserialize(new YamlContext(memorySection));
    }
    
    private static <T> T getPrimitiveAs(final Object src, final Class<T> clazz) {
        if (!hasPrimitiveAdapter(clazz)) {
            throw new AdapterAlreadyExistsException("The adapter with class " + clazz.getName() + " does not exist in the registry.");
        }
        final PrimitiveAdapter<T> adapter = (PrimitiveAdapter<T>)AdapterRegistry.primitiveAdapters.get(clazz);
        return adapter.deserialize(src);
    }
    
    @Contract("null, _ -> null")
    public static <T> T getAs(@Nullable Object src, @NotNull final Class<T> clazz) {
        if (src == null) {
            return null;
        }
        if (src instanceof final YamlValue v) {
            src = v.unpack();
        }
        if (clazz.isAssignableFrom(src.getClass())) {
            return clazz.cast(src);
        }
        if (AdapterRegistry.codecs.containsKey(clazz)) {
            final YamlCodec<T> codec = (YamlCodec<T>)AdapterRegistry.codecs.get(clazz);
            return codec.decode(YamlValue.wrap(src));
        }
        if (hasPrimitiveAdapter(clazz)) {
            return (T)getPrimitiveAs(src, (Class<Object>)clazz);
        }
        if (hasAdapter(clazz)) {
            final MemorySection section = YamlContext.getMemorySection(src);
            return getAs(section, clazz);
        }
        if (clazz.isEnum()) {
            final AdapterEnum adapterEnum = new AdapterEnum((Class<T>)clazz);
            registerPrimitiveAdapter(clazz, adapterEnum);
            return adapterEnum.deserialize(src);
        }
        if (OldEnumFixer.isOldEnum(clazz)) {
            final AdapterOldEnum oldEnum = new AdapterOldEnum((Class<T>)clazz);
            registerPrimitiveAdapter(clazz, oldEnum);
            return oldEnum.deserialize(src);
        }
        throw new IllegalStateException("class " + String.valueOf(src.getClass()) + " has no adapter");
    }
    
    public static <T> Object serialize(@NotNull final T src0) {
        T src;
        if (src0 instanceof final YamlValue v) {
            src = (T)v.unpack();
        }
        else {
            src = src0;
        }
        final Class<?> srcClass = src.getClass();
        if (AdapterRegistry.codecs.containsKey(srcClass)) {
            final YamlCodec<T> codec = (YamlCodec<T>)AdapterRegistry.codecs.get(srcClass);
            return codec.encode(src);
        }
        if (hasPrimitiveAdapter(srcClass)) {
            final PrimitiveAdapter<T> adapter = (PrimitiveAdapter<T>)AdapterRegistry.primitiveAdapters.get(srcClass);
            return adapter.serialize(src);
        }
        if (hasAdapter(srcClass)) {
            final ClassAdapter<T> classAdapter = (ClassAdapter<T>)AdapterRegistry.adapters.get(srcClass);
            return classAdapter.serialize(src, new YamlContext((MemorySection)new YamlConfiguration()));
        }
        if (srcClass.isEnum()) {
            final AdapterEnum adapterEnum = new AdapterEnum((Class<T>)srcClass);
            registerPrimitiveAdapter(srcClass, adapterEnum);
            return adapterEnum.serialize((Enum)src);
        }
        if (OldEnumFixer.isOldEnum(srcClass)) {
            final AdapterOldEnum oldEnum = new AdapterOldEnum((Class<T>)srcClass);
            registerPrimitiveAdapter(srcClass, oldEnum);
            return oldEnum.serialize(src);
        }
        return src;
    }
    
    static {
        adapters = new HashMap<Class<?>, ClassAdapter<?>>();
        primitiveAdapters = new HashMap<Class<?>, PrimitiveAdapter<?>>();
        codecs = new HashMap<Class<?>, YamlCodec<?>>();
        registerPrimitiveAdapter(Byte.class, new AdapterByte());
        registerPrimitiveAdapter(Double.class, new AdapterDouble());
        registerPrimitiveAdapter(Float.class, new AdapterFloat());
        registerPrimitiveAdapter(Integer.class, new AdapterInteger());
        registerPrimitiveAdapter(Long.class, new AdapterLong());
        registerPrimitiveAdapter(Short.class, new AdapterShort());
        registerPrimitiveAdapter(NameKey.class, new AdapterNameKey());
        registerPrimitiveAdapter(Boolean.class, new AdapterBoolean());
        registerPrimitiveAdapter(SpacedNameKey.class, new SpacedNameKeyAdapter());
        registerPrimitiveAdapter(String.class, String::valueOf);
        registerPrimitiveAdapter(Object.class, obj -> obj);
        registerPrimitiveAdapter(Class.class, new AdapterClass());
        registerPrimitiveAdapter(UUID.class, new AdapterUUID());
        registerAdapter(ItemStack.class, new AdapterItemStack());
        registerCodec(Vec3d.class, (YamlCodec<Vec3d>)YamlCodec.codecOf((Codec<T>)Vec3d.CODEC));
        registerCodec(Vec3i.class, (YamlCodec<Vec3i>)YamlCodec.codecOf((Codec<T>)Vec3i.CODEC));
        registerCodec(Vec2i.class, (YamlCodec<Vec2i>)YamlCodec.codecOf((Codec<T>)Vec2i.CODEC));
        registerCodec(Vec2d.class, (YamlCodec<Vec2d>)YamlCodec.codecOf((Codec<T>)Vec2d.CODEC));
        registerCodec(IntAABB.class, (YamlCodec<IntAABB>)YamlCodec.codecOf((Codec<T>)IntAABB.CODEC));
        registerCodec(AABB.class, (YamlCodec<AABB>)YamlCodec.codecOf((Codec<T>)AABB.CODEC));
        registerCodec(Color.class, (YamlCodec<Color>)YamlCodec.codecOf((Codec<T>)BukkitCodecs.COLOR));
        registerAdapter(BLocation.class, new AdapterBLocation());
        registerAdapter(Vector.class, new AdapterVector());
        registerAdapter(BlockPosition.class, new AdapterBlockPosition());
        registerAdapter(Vector2D.class, new AdapterVector2D());
        registerAdapter(YamlContext.class, new YamlContextAdapter());
        registerAdapter(MemorySection.class, new MemorySectionAdapter());
    }
    
    public static class AdapterAlreadyExistsException extends IllegalArgumentException
    {
        public AdapterAlreadyExistsException(final String message) {
            super(message);
        }
    }
    
    public static class AdapterNotFoundException extends IllegalArgumentException
    {
        public AdapterNotFoundException(final String message) {
            super(message);
        }
    }
}
