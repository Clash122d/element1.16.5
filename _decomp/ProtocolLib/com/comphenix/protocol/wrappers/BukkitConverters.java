// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.inventory.MerchantRecipe;
import com.comphenix.protocol.reflect.fuzzy.FuzzyFieldContract;
import org.bukkit.Bukkit;
import com.comphenix.protocol.ProtocolLogger;
import java.util.Objects;
import com.google.common.collect.ImmutableMap;
import org.bukkit.advancement.Advancement;
import java.util.concurrent.ConcurrentHashMap;
import java.util.NoSuchElementException;
import com.comphenix.protocol.utility.MinecraftVersion;
import org.bukkit.util.Vector;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import java.util.Optional;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import org.bukkit.entity.EntityType;
import com.comphenix.protocol.ProtocolManager;
import java.lang.ref.WeakReference;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.entity.Entity;
import org.bukkit.World;
import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import com.comphenix.protocol.wrappers.nbt.NbtBase;
import com.comphenix.protocol.reflect.FieldAccessException;
import com.comphenix.protocol.reflect.FuzzyReflection;
import org.bukkit.WorldType;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.events.PacketContainer;
import org.jetbrains.annotations.NotNull;
import java.util.function.Function;
import java.lang.reflect.Array;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashMap;
import java.lang.reflect.Field;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import org.bukkit.Sound;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.util.function.Supplier;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.StructureModifier;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import com.comphenix.protocol.injector.PacketConstructor;
import java.util.List;
import com.comphenix.protocol.reflect.EquivalentConverter;
import java.util.Map;

public class BukkitConverters
{
    private static boolean hasWorldType;
    private static boolean hasAttributeSnapshot;
    private static Map<Class<?>, EquivalentConverter<Object>> genericConverters;
    private static List<PacketConstructor.Unwrapper> unwrappers;
    private static Method worldTypeName;
    private static Method worldTypeGetType;
    private static volatile Constructor<?> mobEffectConstructor;
    private static volatile StructureModifier<Object> mobEffectModifier;
    private static FieldAccessor craftWorldField;
    private static final Map<Class<?>, Supplier<List<Object>>> LIST_SUPPLIERS;
    private static MethodAccessor getEntityTypeName;
    private static MethodAccessor entityTypeFromName;
    private static MethodAccessor BLOCK_FROM_MATERIAL;
    private static MethodAccessor MATERIAL_FROM_BLOCK;
    private static Constructor<?> vec3dConstructor;
    private static StructureModifier<Object> vec3dModifier;
    static MethodAccessor getSound;
    static MethodAccessor getSoundEffect;
    static FieldAccessor soundKey;
    static MethodAccessor bukkitToMinecraft;
    static MethodAccessor minecraftToBukkit;
    static Map<String, Sound> soundIndex;
    private static MethodAccessor getMobEffectId;
    private static MethodAccessor getMobEffect;
    private static Class<?> dimensionManager;
    private static EnumWrappers.FauxEnumConverter<EnumWrappers.Dimension> dimensionConverter;
    private static EnumWrappers.FauxEnumConverter<DimensionImpl> dimensionImplConverter;
    private static MethodAccessor dimensionFromId;
    private static MethodAccessor idFromDimension;
    private static FieldAccessor worldKeyField;
    private static MethodAccessor getServer;
    private static MethodAccessor getWorldServer;
    private static MethodAccessor getWorld;
    private static FieldAccessor dimensionKey;
    private static MethodAccessor worldHandleAccessor;
    private static MethodAccessor worldHandleDimensionManagerAccessor;
    private static ConstructorAccessor merchantRecipeListConstructor;
    private static MethodAccessor bukkitMerchantRecipeToCraft;
    private static MethodAccessor craftMerchantRecipeToNMS;
    private static MethodAccessor nmsMerchantRecipeToBukkit;
    private static MethodAccessor sectionPositionCreate;
    private static Class<?> sectionPositionClass;
    private static Field gameStateMapField;
    private static Field gameStateIdField;
    
    public static <K, V> EquivalentConverter<Map<K, V>> getMapConverter(final EquivalentConverter<K> keyConverter, final EquivalentConverter<V> valConverter) {
        return new EquivalentConverter<Map<K, V>>() {
            @Override
            public Map<K, V> getSpecific(final Object generic) {
                final Map<Object, Object> genericMap = (Map<Object, Object>)generic;
                Map<K, V> newMap;
                try {
                    newMap = (Map)genericMap.getClass().newInstance();
                }
                catch (final ReflectiveOperationException ex) {
                    newMap = new HashMap<K, V>();
                }
                for (final Map.Entry<Object, Object> entry : genericMap.entrySet()) {
                    newMap.put(keyConverter.getSpecific(entry.getKey()), valConverter.getSpecific(entry.getValue()));
                }
                return newMap;
            }
            
            @Override
            public Object getGeneric(final Map<K, V> specific) {
                Map<Object, Object> newMap;
                try {
                    newMap = (Map)specific.getClass().newInstance();
                }
                catch (final ReflectiveOperationException ex) {
                    newMap = new HashMap<Object, Object>();
                }
                for (final Map.Entry<K, V> entry : specific.entrySet()) {
                    newMap.put(keyConverter.getGeneric(entry.getKey()), valConverter.getGeneric(entry.getValue()));
                }
                return newMap;
            }
            
            @Override
            public Class<Map<K, V>> getSpecificType() {
                return null;
            }
        };
    }
    
    private static <T> Object getGenericList(final Class<?> listClass, final List<T> specific, final EquivalentConverter<T> itemConverter) {
        Supplier<List<Object>> supplier = BukkitConverters.LIST_SUPPLIERS.get(listClass);
        List<Object> newList;
        if (supplier == null) {
            try {
                final Constructor<?> ctor = listClass.getConstructor((Class<?>[])new Class[0]);
                newList = (List)ctor.newInstance(new Object[0]);
                supplier = (Supplier<List<Object>>)(() -> {
                    try {
                        return ctor.newInstance(new Object[0]);
                    }
                    catch (final ReflectiveOperationException ex2) {
                        throw new RuntimeException(ex2);
                    }
                });
            }
            catch (final ReflectiveOperationException ex) {
                supplier = (Supplier<List<Object>>)ArrayList::new;
                newList = new ArrayList<Object>();
            }
            BukkitConverters.LIST_SUPPLIERS.put(listClass, supplier);
        }
        else {
            newList = supplier.get();
        }
        for (final T position : specific) {
            if (position != null) {
                final Object converted = itemConverter.getGeneric(position);
                if (converted == null) {
                    continue;
                }
                newList.add(converted);
            }
            else {
                newList.add(null);
            }
        }
        return newList;
    }
    
    private static <T> List<T> getSpecificList(final Object generic, final EquivalentConverter<T> itemConverter) {
        if (generic instanceof Collection) {
            final List<T> items = new ArrayList<T>();
            for (final Object item : (Collection)generic) {
                final T result = itemConverter.getSpecific(item);
                if (item != null) {
                    items.add(result);
                }
            }
            return items;
        }
        return null;
    }
    
    public static <T> EquivalentConverter<List<T>> getListConverter(final Class<?> listClass, final EquivalentConverter<T> itemConverter) {
        return Converters.ignoreNull((EquivalentConverter<List<T>>)new EquivalentConverter<List<T>>() {
            @Override
            public List<T> getSpecific(final Object generic) {
                return (List<T>)getSpecificList(generic, (EquivalentConverter<Object>)itemConverter);
            }
            
            @Override
            public Object getGeneric(final List<T> specific) {
                return getGenericList(listClass, specific, (EquivalentConverter<Object>)itemConverter);
            }
            
            @Override
            public Class<List<T>> getSpecificType() {
                final Class<?> dummy = List.class;
                return (Class<List<T>>)dummy;
            }
        });
    }
    
    public static <T> EquivalentConverter<List<T>> getListConverter(final EquivalentConverter<T> itemConverter) {
        return Converters.ignoreNull((EquivalentConverter<List<T>>)new EquivalentConverter<List<T>>() {
            @Override
            public List<T> getSpecific(final Object generic) {
                return (List<T>)getSpecificList(generic, (EquivalentConverter<Object>)itemConverter);
            }
            
            @Override
            public Object getGeneric(final List<T> specific) {
                return getGenericList(specific.getClass(), specific, (EquivalentConverter<Object>)itemConverter);
            }
            
            @Override
            public Class<List<T>> getSpecificType() {
                final Class<?> dummy = List.class;
                return (Class<List<T>>)dummy;
            }
        });
    }
    
    public static <A, B> EquivalentConverter<Pair<A, B>> getPairConverter(final EquivalentConverter<A> firstConverter, final EquivalentConverter<B> secondConverter) {
        return Converters.ignoreNull((EquivalentConverter<Pair<A, B>>)new EquivalentConverter<Pair<A, B>>() {
            @Override
            public Object getGeneric(final Pair<A, B> specific) {
                final Object first = firstConverter.getGeneric(specific.getFirst());
                final Object second = secondConverter.getGeneric(specific.getSecond());
                return new com.mojang.datafixers.util.Pair(first, second);
            }
            
            @Override
            public Pair<A, B> getSpecific(final Object generic) {
                final com.mojang.datafixers.util.Pair mjPair = (com.mojang.datafixers.util.Pair)generic;
                final A first = firstConverter.getSpecific(mjPair.getFirst());
                final B second = secondConverter.getSpecific(mjPair.getSecond());
                return new Pair<A, B>(first, second);
            }
            
            @Override
            public Class<Pair<A, B>> getSpecificType() {
                final Class<?> dummy = Pair.class;
                return (Class<Pair<A, B>>)dummy;
            }
        });
    }
    
    public static <A, B> EquivalentConverter<Either<A, B>> getEitherConverter(final EquivalentConverter<A> leftConverter, final EquivalentConverter<B> rightConverter) {
        return Converters.ignoreNull((EquivalentConverter<Either<A, B>>)new EquivalentConverter<Either<A, B>>() {
            @Override
            public Object getGeneric(final Either<A, B> specific) {
                return specific.map(left -> {
                    final Object val$leftConverter = leftConverter;
                    return com.mojang.datafixers.util.Either.left(leftConverter.getGeneric(left));
                }, right -> {
                    final Object val$rightConverter = rightConverter;
                    return com.mojang.datafixers.util.Either.right(rightConverter.getGeneric(right));
                });
            }
            
            @Override
            public Either<A, B> getSpecific(final Object generic) {
                final com.mojang.datafixers.util.Either<A, B> mjEither = (com.mojang.datafixers.util.Either<A, B>)generic;
                return (Either)mjEither.map(left -> {
                    final Object val$leftConverter = leftConverter;
                    return new Either.Left(leftConverter.getSpecific(left));
                }, right -> {
                    final Object val$rightConverter = rightConverter;
                    return new Either.Right(rightConverter.getSpecific(right));
                });
            }
            
            @Override
            public Class<Either<A, B>> getSpecificType() {
                final Class<?> dummy = Either.class;
                return (Class<Either<A, B>>)dummy;
            }
        });
    }
    
    public static <T> EquivalentConverter<Set<T>> getSetConverter(final EquivalentConverter<T> itemConverter) {
        return Converters.ignoreNull((EquivalentConverter<Set<T>>)new EquivalentConverter<Set<T>>() {
            @Override
            public Set<T> getSpecific(final Object generic) {
                if (generic instanceof Collection) {
                    final Set<T> items = new HashSet<T>();
                    for (final Object item : (Collection)generic) {
                        final T result = itemConverter.getSpecific(item);
                        if (item != null) {
                            items.add(result);
                        }
                    }
                    return items;
                }
                return null;
            }
            
            @Override
            public Object getGeneric(final Set<T> specific) {
                Set<Object> newList;
                try {
                    newList = (Set)specific.getClass().newInstance();
                }
                catch (final ReflectiveOperationException ex) {
                    newList = new HashSet<Object>();
                }
                for (final T position : specific) {
                    if (position != null) {
                        final Object converted = itemConverter.getGeneric(position);
                        if (converted == null) {
                            continue;
                        }
                        newList.add(converted);
                    }
                    else {
                        newList.add(null);
                    }
                }
                return newList;
            }
            
            @Override
            public Class<Set<T>> getSpecificType() {
                final Class<?> dummy = Set.class;
                return (Class<Set<T>>)dummy;
            }
        });
    }
    
    public static <T> EquivalentConverter<Iterable<? extends T>> getArrayConverter(final Class<?> genericItemType, final EquivalentConverter<T> itemConverter) {
        return Converters.ignoreNull((EquivalentConverter<Iterable<? extends T>>)new EquivalentConverter<Iterable<? extends T>>() {
            @Override
            public List<T> getSpecific(final Object generic) {
                if (generic instanceof Object[]) {
                    final ImmutableList.Builder<T> builder = (ImmutableList.Builder<T>)ImmutableList.builder();
                    for (final Object item : (Object[])generic) {
                        final T result = itemConverter.getSpecific(item);
                        builder.add((Object)result);
                    }
                    return (List<T>)builder.build();
                }
                return null;
            }
            
            @Override
            public Object getGeneric(final Iterable<? extends T> specific) {
                final List<T> list = Lists.newArrayList((Iterable)specific);
                final Object[] output = (Object[])Array.newInstance(genericItemType, list.size());
                for (int i = 0; i < output.length; ++i) {
                    final Object converted = itemConverter.getGeneric(list.get(i));
                    output[i] = converted;
                }
                return output;
            }
            
            @Override
            public Class<Iterable<? extends T>> getSpecificType() {
                final Class<?> dummy = Iterable.class;
                return (Class<Iterable<? extends T>>)dummy;
            }
        });
    }
    
    public static EquivalentConverter<WrappedGameProfile> getWrappedGameProfileConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedGameProfile>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedGameProfile::fromHandle, (Class<T>)WrappedGameProfile.class));
    }
    
    public static EquivalentConverter<WrappedChatComponent> getWrappedChatComponentConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedChatComponent>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedChatComponent::fromHandle, (Class<T>)WrappedChatComponent.class));
    }
    
    public static EquivalentConverter<WrappedBlockData> getWrappedBlockDataConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedBlockData>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedBlockData::fromHandle, (Class<T>)WrappedBlockData.class));
    }
    
    public static EquivalentConverter<WrappedRegistrable> getWrappedRegistrable(@NotNull final Class<?> registrableClass) {
        return Converters.ignoreNull((EquivalentConverter<WrappedRegistrable>)Converters.handle(AbstractWrapper::getHandle, handle -> WrappedRegistrable.fromHandle(registrableClass, handle), (Class<T>)WrappedRegistrable.class));
    }
    
    public static EquivalentConverter<WrappedAttribute> getWrappedAttributeConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedAttribute>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedAttribute::fromHandle, (Class<T>)WrappedAttribute.class));
    }
    
    public static EquivalentConverter<WrappedProfilePublicKey> getWrappedProfilePublicKeyConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedProfilePublicKey>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedProfilePublicKey::new, (Class<T>)WrappedProfilePublicKey.class));
    }
    
    public static EquivalentConverter<WrappedProfilePublicKey.WrappedProfileKeyData> getWrappedPublicKeyDataConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedProfilePublicKey.WrappedProfileKeyData>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedProfilePublicKey.WrappedProfileKeyData::new, (Class<T>)WrappedProfilePublicKey.WrappedProfileKeyData.class));
    }
    
    public static EquivalentConverter<WrappedRemoteChatSessionData> getWrappedRemoteChatSessionDataConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedRemoteChatSessionData>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedRemoteChatSessionData::new, (Class<T>)WrappedRemoteChatSessionData.class));
    }
    
    public static EquivalentConverter<WrappedSaltedSignature> getWrappedSignatureConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedSaltedSignature>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedSaltedSignature::new, (Class<T>)WrappedSaltedSignature.class));
    }
    
    public static EquivalentConverter<WrappedMessageSignature> getWrappedMessageSignatureConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedMessageSignature>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedMessageSignature::new, (Class<T>)WrappedMessageSignature.class));
    }
    
    public static EquivalentConverter<WrappedLevelChunkData.ChunkData> getWrappedChunkDataConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedLevelChunkData.ChunkData>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedLevelChunkData.ChunkData::new, (Class<T>)WrappedLevelChunkData.ChunkData.class));
    }
    
    public static EquivalentConverter<WrappedLevelChunkData.LightData> getWrappedLightDataConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedLevelChunkData.LightData>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedLevelChunkData.LightData::new, (Class<T>)WrappedLevelChunkData.LightData.class));
    }
    
    public static EquivalentConverter<WrappedTeamParameters> getWrappedTeamParametersConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedTeamParameters>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedTeamParameters::new, (Class<T>)WrappedTeamParameters.class));
    }
    
    public static EquivalentConverter<WrappedNumberFormat> getWrappedNumberFormatConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedNumberFormat>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedNumberFormat::fromHandle, (Class<T>)WrappedNumberFormat.class));
    }
    
    public static EquivalentConverter<PacketContainer> getPacketContainerConverter() {
        return Converters.ignoreNull((EquivalentConverter<PacketContainer>)Converters.handle(PacketContainer::getHandle, (Function<Object, T>)PacketContainer::fromPacket, (Class<T>)PacketContainer.class));
    }
    
    public static EquivalentConverter<WrappedWatchableObject> getWatchableObjectConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedWatchableObject>)new EquivalentConverter<WrappedWatchableObject>() {
            @Override
            public Object getGeneric(final WrappedWatchableObject specific) {
                return specific.getHandle();
            }
            
            @Override
            public WrappedWatchableObject getSpecific(final Object generic) {
                if (MinecraftReflection.is(MinecraftReflection.getDataWatcherItemClass(), generic)) {
                    return new WrappedWatchableObject(generic);
                }
                if (generic instanceof WrappedWatchableObject) {
                    return (WrappedWatchableObject)generic;
                }
                throw new IllegalArgumentException("Unrecognized type " + generic.getClass());
            }
            
            @Override
            public Class<WrappedWatchableObject> getSpecificType() {
                return WrappedWatchableObject.class;
            }
        });
    }
    
    public static EquivalentConverter<WrappedDataValue> getDataValueConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedDataValue>)new EquivalentConverter<WrappedDataValue>() {
            @Override
            public Object getGeneric(final WrappedDataValue specific) {
                return specific.getHandle();
            }
            
            @Override
            public WrappedDataValue getSpecific(final Object generic) {
                return new WrappedDataValue(generic);
            }
            
            @Override
            public Class<WrappedDataValue> getSpecificType() {
                return WrappedDataValue.class;
            }
        });
    }
    
    public static EquivalentConverter<WrappedDataWatcher> getDataWatcherConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedDataWatcher>)new EquivalentConverter<WrappedDataWatcher>() {
            @Override
            public Object getGeneric(final WrappedDataWatcher specific) {
                return specific.getHandle();
            }
            
            @Override
            public WrappedDataWatcher getSpecific(final Object generic) {
                if (MinecraftReflection.isDataWatcher(generic)) {
                    return new WrappedDataWatcher(generic);
                }
                if (generic instanceof WrappedDataWatcher) {
                    return (WrappedDataWatcher)generic;
                }
                throw new IllegalArgumentException("Unrecognized type " + generic.getClass());
            }
            
            @Override
            public Class<WrappedDataWatcher> getSpecificType() {
                return WrappedDataWatcher.class;
            }
        });
    }
    
    public static EquivalentConverter<WorldType> getWorldTypeConverter() {
        if (!BukkitConverters.hasWorldType) {
            return null;
        }
        final Class<?> worldType = MinecraftReflection.getWorldTypeClass();
        return Converters.ignoreNull((EquivalentConverter<WorldType>)new EquivalentConverter<WorldType>() {
            @Override
            public Object getGeneric(final WorldType specific) {
                try {
                    if (BukkitConverters.worldTypeGetType == null) {
                        BukkitConverters.worldTypeGetType = FuzzyReflection.fromClass(worldType).getMethodByReturnTypeAndParameters("getType", worldType, String.class);
                    }
                    return BukkitConverters.worldTypeGetType.invoke(this, specific.getName());
                }
                catch (final Exception e) {
                    throw new FieldAccessException("Cannot find the WorldType.getType() method.", e);
                }
            }
            
            @Override
            public WorldType getSpecific(final Object generic) {
                try {
                    if (BukkitConverters.worldTypeName == null) {
                        try {
                            BukkitConverters.worldTypeName = worldType.getMethod("name", (Class[])new Class[0]);
                        }
                        catch (final Exception e) {
                            BukkitConverters.worldTypeName = FuzzyReflection.fromClass(worldType).getMethodByReturnTypeAndParameters("name", String.class, (Class<?>[])new Class[0]);
                        }
                    }
                    final String name = (String)BukkitConverters.worldTypeName.invoke(generic, new Object[0]);
                    return WorldType.getByName(name);
                }
                catch (final Exception e) {
                    throw new FieldAccessException("Cannot call the name method in WorldType.", e);
                }
            }
            
            @Override
            public Class<WorldType> getSpecificType() {
                return WorldType.class;
            }
        });
    }
    
    public static EquivalentConverter<NbtBase<?>> getNbtConverter() {
        return Converters.ignoreNull((EquivalentConverter<NbtBase<?>>)new EquivalentConverter<NbtBase<?>>() {
            @Override
            public Object getGeneric(final NbtBase<?> specific) {
                return NbtFactory.fromBase(specific).getHandle();
            }
            
            @Override
            public NbtBase<?> getSpecific(final Object generic) {
                return NbtFactory.fromNMS(generic, null);
            }
            
            @Override
            public Class<NbtBase<?>> getSpecificType() {
                final Class<?> dummy = NbtBase.class;
                return (Class<NbtBase<?>>)dummy;
            }
        });
    }
    
    public static EquivalentConverter<Entity> getEntityConverter(final World world) {
        final WeakReference<ProtocolManager> managerRef = new WeakReference<ProtocolManager>(ProtocolLibrary.getProtocolManager());
        return new WorldSpecificConverter<Entity>(world) {
            @Override
            public Object getGeneric(final Entity specific) {
                return specific.getEntityId();
            }
            
            @Override
            public Entity getSpecific(final Object generic) {
                try {
                    final Integer id = (Integer)generic;
                    final ProtocolManager manager = (ProtocolManager)managerRef.get();
                    if (id != null && id >= 0 && manager != null) {
                        return manager.getEntityFromID(this.world, id);
                    }
                    return null;
                }
                catch (final FieldAccessException e) {
                    throw new RuntimeException("Cannot retrieve entity from ID.", e);
                }
            }
            
            @Override
            public Class<Entity> getSpecificType() {
                return Entity.class;
            }
        };
    }
    
    public static EquivalentConverter<EntityType> getEntityTypeConverter() {
        return Converters.ignoreNull((EquivalentConverter<EntityType>)new EquivalentConverter<EntityType>() {
            @Override
            public Object getGeneric(final EntityType specific) {
                if (BukkitConverters.entityTypeFromName == null) {
                    final Class<?> entityTypesClass = MinecraftReflection.getEntityTypes();
                    BukkitConverters.entityTypeFromName = Accessors.getMethodAccessor(FuzzyReflection.fromClass(entityTypesClass, false).getMethod(FuzzyMethodContract.newBuilder().returnDerivedOf(Optional.class).parameterExactArray(String.class).build()));
                }
                final Optional<?> opt = (Optional<?>)BukkitConverters.entityTypeFromName.invoke(null, specific.getName());
                return opt.orElse(null);
            }
            
            @Override
            public EntityType getSpecific(final Object generic) {
                if (BukkitConverters.getEntityTypeName == null) {
                    final Class<?> entityTypesClass = MinecraftReflection.getEntityTypes();
                    BukkitConverters.getEntityTypeName = Accessors.getMethodAccessor(FuzzyReflection.fromClass(entityTypesClass, false).getMethod(FuzzyMethodContract.newBuilder().returnTypeExact(MinecraftReflection.getMinecraftKeyClass()).parameterExactArray(entityTypesClass).build()));
                }
                final MinecraftKey key = MinecraftKey.fromHandle(BukkitConverters.getEntityTypeName.invoke(null, generic));
                return EntityType.fromName(key.getKey());
            }
            
            @Override
            public Class<EntityType> getSpecificType() {
                return EntityType.class;
            }
        });
    }
    
    public static EquivalentConverter<ItemStack> getItemStackConverter() {
        return new EquivalentConverter<ItemStack>() {
            @Override
            public ItemStack getSpecific(final Object generic) {
                return MinecraftReflection.getBukkitItemStack(generic);
            }
            
            @Override
            public Object getGeneric(final ItemStack specific) {
                return MinecraftReflection.getMinecraftItemStack(specific);
            }
            
            @Override
            public Class<ItemStack> getSpecificType() {
                return ItemStack.class;
            }
        };
    }
    
    public static EquivalentConverter<WrappedServerPing> getWrappedServerPingConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedServerPing>)Converters.handle(WrappedServerPing::getHandle, (Function<Object, T>)WrappedServerPing::fromHandle, (Class<T>)WrappedServerPing.class));
    }
    
    public static EquivalentConverter<WrappedStatistic> getWrappedStatisticConverter() {
        return Converters.ignoreNull((EquivalentConverter<WrappedStatistic>)Converters.handle(AbstractWrapper::getHandle, (Function<Object, T>)WrappedStatistic::fromHandle, (Class<T>)WrappedStatistic.class));
    }
    
    public static EquivalentConverter<Material> getBlockConverter() {
        if (BukkitConverters.BLOCK_FROM_MATERIAL == null || BukkitConverters.MATERIAL_FROM_BLOCK == null) {
            final Class<?> magicNumbers = MinecraftReflection.getCraftBukkitClass("util.CraftMagicNumbers");
            final Class<?> block = MinecraftReflection.getBlockClass();
            final FuzzyReflection fuzzy = FuzzyReflection.fromClass(magicNumbers);
            FuzzyMethodContract.Builder builder = FuzzyMethodContract.newBuilder().requireModifier(8).returnTypeExact(Material.class).parameterExactArray(block);
            BukkitConverters.MATERIAL_FROM_BLOCK = Accessors.getMethodAccessor(fuzzy.getMethod(builder.build()));
            builder = FuzzyMethodContract.newBuilder().requireModifier(8).returnTypeExact(block).parameterExactArray(Material.class);
            BukkitConverters.BLOCK_FROM_MATERIAL = Accessors.getMethodAccessor(fuzzy.getMethod(builder.build()));
        }
        return Converters.ignoreNull((EquivalentConverter<Material>)new EquivalentConverter<Material>() {
            @Override
            public Object getGeneric(final Material specific) {
                return BukkitConverters.BLOCK_FROM_MATERIAL.invoke(null, specific);
            }
            
            @Override
            public Material getSpecific(final Object generic) {
                return (Material)BukkitConverters.MATERIAL_FROM_BLOCK.invoke(null, generic);
            }
            
            @Override
            public Class<Material> getSpecificType() {
                return Material.class;
            }
        });
    }
    
    public static EquivalentConverter<World> getWorldConverter() {
        return Converters.ignoreNull((EquivalentConverter<World>)new EquivalentConverter<World>() {
            @Override
            public Object getGeneric(final World specific) {
                return BukkitUnwrapper.getInstance().unwrapItem(specific);
            }
            
            @Override
            public World getSpecific(final Object generic) {
                return (World)BukkitConverters.craftWorldField.get(generic);
            }
            
            @Override
            public Class<World> getSpecificType() {
                return World.class;
            }
        });
    }
    
    public static EquivalentConverter<PotionEffect> getPotionEffectConverter() {
        return Converters.ignoreNull((EquivalentConverter<PotionEffect>)new EquivalentConverter<PotionEffect>() {
            @Override
            public Object getGeneric(final PotionEffect specific) {
                if (BukkitConverters.mobEffectConstructor == null) {
                    try {
                        BukkitConverters.mobEffectConstructor = MinecraftReflection.getMobEffectClass().getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
                    }
                    catch (final Exception e) {
                        throw new RuntimeException("Cannot find mob effect constructor (int, int, int, boolean).", e);
                    }
                }
                try {
                    return BukkitConverters.mobEffectConstructor.newInstance(specific.getType().getId(), specific.getDuration(), specific.getAmplifier(), specific.isAmbient());
                }
                catch (final Exception e) {
                    throw new RuntimeException("Cannot construct MobEffect.", e);
                }
            }
            
            @Override
            public PotionEffect getSpecific(final Object generic) {
                if (BukkitConverters.mobEffectModifier == null) {
                    BukkitConverters.mobEffectModifier = (StructureModifier<Object>)new StructureModifier(MinecraftReflection.getMobEffectClass());
                }
                final StructureModifier<Integer> ints = BukkitConverters.mobEffectModifier.withTarget(generic).withType(Integer.TYPE);
                final StructureModifier<Boolean> bools = BukkitConverters.mobEffectModifier.withTarget(generic).withType(Boolean.TYPE);
                return new PotionEffect(PotionEffectType.getById((int)ints.read(0)), (int)ints.read(1), (int)ints.read(2), (boolean)bools.read(1));
            }
            
            @Override
            public Class<PotionEffect> getSpecificType() {
                return PotionEffect.class;
            }
        });
    }
    
    public static EquivalentConverter<Vector> getVectorConverter() {
        return Converters.ignoreNull((EquivalentConverter<Vector>)new EquivalentConverter<Vector>() {
            @Override
            public Class<Vector> getSpecificType() {
                return Vector.class;
            }
            
            @Override
            public Object getGeneric(final Vector specific) {
                if (BukkitConverters.vec3dConstructor == null) {
                    try {
                        BukkitConverters.vec3dConstructor = MinecraftReflection.getVec3DClass().getConstructor(Double.TYPE, Double.TYPE, Double.TYPE);
                    }
                    catch (final Throwable ex) {
                        throw new RuntimeException("Could not find Vec3d constructor (double, double, double)");
                    }
                }
                try {
                    return BukkitConverters.vec3dConstructor.newInstance(specific.getX(), specific.getY(), specific.getZ());
                }
                catch (final Throwable ex) {
                    throw new RuntimeException("Could not construct Vec3d.", ex);
                }
            }
            
            @Override
            public Vector getSpecific(final Object generic) {
                if (BukkitConverters.vec3dModifier == null) {
                    BukkitConverters.vec3dModifier = (StructureModifier<Object>)new StructureModifier(MinecraftReflection.getVec3DClass());
                }
                final StructureModifier<Double> doubles = BukkitConverters.vec3dModifier.withTarget(generic).withType(Double.TYPE);
                return new Vector((double)doubles.read(0), (double)doubles.read(1), (double)doubles.read(2));
            }
        });
    }
    
    public static EquivalentConverter<Sound> getSoundConverter() {
        if (MinecraftVersion.NETHER_UPDATE_4.atOrAbove()) {
            if (BukkitConverters.bukkitToMinecraft == null && BukkitConverters.minecraftToBukkit == null) {
                final Class<?> craftSound = MinecraftReflection.getCraftSoundClass();
                final Class<?> soundEvent = MinecraftReflection.getSoundEffectClass();
                final FuzzyReflection fuzzy = FuzzyReflection.fromClass(craftSound, false);
                BukkitConverters.bukkitToMinecraft = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().returnTypeExact(soundEvent).parameterExactArray(Sound.class).requireModifier(8).build()));
                BukkitConverters.minecraftToBukkit = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().returnTypeExact(Sound.class).parameterExactArray(soundEvent).requireModifier(8).build()));
            }
            return Converters.ignoreNull((EquivalentConverter<Sound>)new EquivalentConverter<Sound>() {
                @Override
                public Class<Sound> getSpecificType() {
                    return Sound.class;
                }
                
                @Override
                public Object getGeneric(final Sound specific) {
                    return BukkitConverters.bukkitToMinecraft.invoke(null, specific);
                }
                
                @Override
                public Sound getSpecific(final Object generic) {
                    try {
                        return (Sound)BukkitConverters.minecraftToBukkit.invoke(null, generic);
                    }
                    catch (final IllegalStateException ex) {
                        if (ex.getCause() instanceof NullPointerException || ex.getCause() instanceof NoSuchElementException) {
                            return null;
                        }
                        throw ex;
                    }
                }
            });
        }
        if (BukkitConverters.getSound == null || BukkitConverters.getSoundEffect == null) {
            final Class<?> craftSound = MinecraftReflection.getCraftSoundClass();
            final FuzzyReflection fuzzy2 = FuzzyReflection.fromClass(craftSound, true);
            BukkitConverters.getSound = Accessors.getMethodAccessor(fuzzy2.getMethodByReturnTypeAndParameters("getSound", String.class, Sound.class));
            BukkitConverters.getSoundEffect = Accessors.getMethodAccessor(fuzzy2.getMethodByReturnTypeAndParameters("getSoundEffect", MinecraftReflection.getSoundEffectClass(), String.class));
        }
        return Converters.ignoreNull((EquivalentConverter<Sound>)new EquivalentConverter<Sound>() {
            @Override
            public Class<Sound> getSpecificType() {
                return Sound.class;
            }
            
            @Override
            public Object getGeneric(final Sound specific) {
                final String key = (String)BukkitConverters.getSound.invoke(null, specific);
                return BukkitConverters.getSoundEffect.invoke(null, key);
            }
            
            @Override
            public Sound getSpecific(final Object generic) {
                if (BukkitConverters.soundKey == null) {
                    final Class<?> soundEffect = generic.getClass();
                    final FuzzyReflection fuzzy = FuzzyReflection.fromClass(soundEffect, true);
                    BukkitConverters.soundKey = Accessors.getFieldAccessor(fuzzy.getFieldByType("key", MinecraftReflection.getMinecraftKeyClass()));
                }
                final MinecraftKey minecraftKey = MinecraftKey.fromHandle(BukkitConverters.soundKey.get(generic));
                final String key = minecraftKey.getKey();
                if (BukkitConverters.soundIndex != null) {
                    return BukkitConverters.soundIndex.get(key);
                }
                try {
                    return Sound.valueOf(minecraftKey.getEnumFormat());
                }
                catch (final IllegalArgumentException ex) {
                    BukkitConverters.soundIndex = new ConcurrentHashMap<String, Sound>();
                    for (final Sound sound : Sound.values()) {
                        final String index = (String)BukkitConverters.getSound.invoke(null, sound);
                        BukkitConverters.soundIndex.put(index, sound);
                    }
                    return BukkitConverters.soundIndex.get(key);
                }
            }
        });
    }
    
    public static EquivalentConverter<WrappedParticle> getParticleConverter() {
        return (EquivalentConverter<WrappedParticle>)Converters.ignoreNull((EquivalentConverter<WrappedParticle>)Converters.handle(WrappedParticle::getHandle, (Function<Object, T>)WrappedParticle::fromHandle, (Class<T>)WrappedParticle.class));
    }
    
    public static EquivalentConverter<Advancement> getAdvancementConverter() {
        return Converters.ignoreNull((EquivalentConverter<Advancement>)new EquivalentConverter<Advancement>() {
            @Override
            public Advancement getSpecific(final Object generic) {
                try {
                    return (Advancement)MinecraftReflection.getCraftBukkitClass("advancement.CraftAdvancement").getConstructor(MinecraftReflection.getMinecraftClass("advancements.Advancement", "Advancement")).newInstance(generic);
                }
                catch (final ReflectiveOperationException ex) {
                    throw new RuntimeException(ex);
                }
            }
            
            @Override
            public Object getGeneric(final Advancement specific) {
                return BukkitUnwrapper.getInstance().unwrapItem(specific);
            }
            
            @Override
            public Class<Advancement> getSpecificType() {
                return Advancement.class;
            }
        });
    }
    
    public static PacketConstructor.Unwrapper asUnwrapper(final Class<?> nativeType, final EquivalentConverter<Object> converter) {
        return wrappedObject -> {
            final Class<?> type = PacketConstructor.getClass(wrappedObject);
            if (converter.getSpecificType().isAssignableFrom(type)) {
                if (wrappedObject instanceof Class) {
                    return nativeType;
                }
                else {
                    return converter.getGeneric(wrappedObject);
                }
            }
            else {
                return null;
            }
        };
    }
    
    public static Map<Class<?>, EquivalentConverter<Object>> getConvertersForGeneric() {
        if (BukkitConverters.genericConverters == null) {
            final ImmutableMap.Builder<Class<?>, EquivalentConverter<Object>> builder = (ImmutableMap.Builder<Class<?>, EquivalentConverter<Object>>)ImmutableMap.builder();
            addConverter(builder, MinecraftReflection::getDataWatcherClass, BukkitConverters::getDataWatcherConverter);
            addConverter(builder, MinecraftReflection::getItemStackClass, BukkitConverters::getItemStackConverter);
            addConverter(builder, MinecraftReflection::getNBTBaseClass, BukkitConverters::getNbtConverter);
            addConverter(builder, MinecraftReflection::getNBTCompoundClass, BukkitConverters::getNbtConverter);
            addConverter(builder, MinecraftReflection::getDataWatcherItemClass, BukkitConverters::getWatchableObjectConverter);
            addConverter(builder, MinecraftReflection::getMobEffectClass, BukkitConverters::getPotionEffectConverter);
            addConverter(builder, MinecraftReflection::getNmsWorldClass, BukkitConverters::getWorldConverter);
            addConverter(builder, MinecraftReflection::getWorldTypeClass, BukkitConverters::getWorldTypeConverter);
            addConverter(builder, MinecraftReflection::getAttributeSnapshotClass, BukkitConverters::getWrappedAttributeConverter);
            addConverter(builder, MinecraftReflection::getBlockClass, BukkitConverters::getBlockConverter);
            addConverter(builder, MinecraftReflection::getGameProfileClass, BukkitConverters::getWrappedGameProfileConverter);
            addConverter(builder, MinecraftReflection::getServerPingClass, BukkitConverters::getWrappedServerPingConverter);
            addConverter(builder, MinecraftReflection::getStatisticClass, BukkitConverters::getWrappedStatisticConverter);
            addConverter(builder, MinecraftReflection::getIBlockDataClass, BukkitConverters::getWrappedBlockDataConverter);
            for (final Map.Entry<Class<?>, EquivalentConverter<?>> entry : EnumWrappers.getFromNativeMap().entrySet()) {
                final ImmutableMap.Builder<Class<?>, EquivalentConverter<Object>> builder2 = builder;
                final Map.Entry<Class<?>, EquivalentConverter<?>> obj = entry;
                Objects.requireNonNull(obj);
                final Supplier<Object> getClass = (Supplier<Object>)obj::getKey;
                final Map.Entry<Class<?>, EquivalentConverter<?>> obj2 = entry;
                Objects.requireNonNull(obj2);
                addConverter(builder2, (Supplier<Class<?>>)getClass, (Supplier<EquivalentConverter>)obj2::getValue);
            }
            BukkitConverters.genericConverters = (Map<Class<?>, EquivalentConverter<Object>>)builder.build();
        }
        return BukkitConverters.genericConverters;
    }
    
    private static void addConverter(final ImmutableMap.Builder<Class<?>, EquivalentConverter<Object>> builder, final Supplier<Class<?>> getClass, final Supplier<EquivalentConverter> getConverter) {
        try {
            final Class<?> clazz = getClass.get();
            if (clazz != null) {
                final EquivalentConverter converter = getConverter.get();
                if (converter != null) {
                    builder.put((Object)clazz, (Object)converter);
                }
            }
        }
        catch (final Exception ex) {
            ProtocolLogger.debug("Exception registering converter", ex);
        }
    }
    
    public static List<PacketConstructor.Unwrapper> getUnwrappers() {
        if (BukkitConverters.unwrappers == null) {
            final ImmutableList.Builder<PacketConstructor.Unwrapper> builder = (ImmutableList.Builder<PacketConstructor.Unwrapper>)ImmutableList.builder();
            for (final Map.Entry<Class<?>, EquivalentConverter<Object>> entry : getConvertersForGeneric().entrySet()) {
                builder.add((Object)asUnwrapper(entry.getKey(), entry.getValue()));
            }
            BukkitConverters.unwrappers = (List<PacketConstructor.Unwrapper>)builder.build();
        }
        return BukkitConverters.unwrappers;
    }
    
    public static EquivalentConverter<PotionEffectType> getEffectTypeConverter() {
        return Converters.ignoreNull((EquivalentConverter<PotionEffectType>)new EquivalentConverter<PotionEffectType>() {
            @Override
            public Class<PotionEffectType> getSpecificType() {
                return PotionEffectType.class;
            }
            
            @Override
            public Object getGeneric(final PotionEffectType specific) {
                if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                    if (BukkitConverters.getMobEffect == null) {
                        final Class<?> potionEffectTypeClass = MinecraftReflection.getCraftBukkitClass("potion.CraftPotionEffectType");
                        final FuzzyReflection fuzzy = FuzzyReflection.fromClass(potionEffectTypeClass, false);
                        BukkitConverters.getMobEffect = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactArray(PotionEffectType.class).returnTypeExact(MinecraftReflection.getMobEffectListClass()).requireModifier(8).build()));
                    }
                    return BukkitConverters.getMobEffect.invoke(null, specific);
                }
                if (BukkitConverters.getMobEffect == null) {
                    final Class<?> clazz = MinecraftReflection.getMobEffectListClass();
                    final FuzzyReflection fuzzy = FuzzyReflection.fromClass(clazz, false);
                    BukkitConverters.getMobEffect = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactArray(Integer.TYPE).returnTypeExact(clazz).requireModifier(8).build()));
                }
                final int id = specific.getId();
                return BukkitConverters.getMobEffect.invoke(null, id);
            }
            
            @Override
            public PotionEffectType getSpecific(final Object generic) {
                if (MinecraftVersion.CONFIG_PHASE_PROTOCOL_UPDATE.atOrAbove()) {
                    if (BukkitConverters.getMobEffectId == null) {
                        final Class<?> potionEffectTypeClass = MinecraftReflection.getCraftBukkitClass("potion.CraftPotionEffectType");
                        final FuzzyReflection fuzzy = FuzzyReflection.fromClass(potionEffectTypeClass, false);
                        BukkitConverters.getMobEffectId = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactArray(MinecraftReflection.getMobEffectListClass()).returnTypeExact(PotionEffectType.class).requireModifier(8).build()));
                    }
                    return (PotionEffectType)BukkitConverters.getMobEffectId.invoke(null, generic);
                }
                if (BukkitConverters.getMobEffectId == null) {
                    final Class<?> clazz = MinecraftReflection.getMobEffectListClass();
                    final FuzzyReflection fuzzy = FuzzyReflection.fromClass(clazz, false);
                    BukkitConverters.getMobEffectId = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactArray(clazz).returnTypeExact(Integer.TYPE).requireModifier(8).build()));
                }
                final int id = (int)BukkitConverters.getMobEffectId.invoke(null, generic);
                return PotionEffectType.getById(id);
            }
        });
    }
    
    public static EquivalentConverter<World> getWorldKeyConverter() {
        return Converters.ignoreNull((EquivalentConverter<World>)new EquivalentConverter<World>() {
            @Override
            public Object getGeneric(final World specific) {
                final Object nmsWorld = BukkitConverters.getWorldConverter().getGeneric(specific);
                if (BukkitConverters.worldKeyField == null) {
                    final Class<?> worldClass = MinecraftReflection.getNmsWorldClass();
                    final Class<?> resourceKeyClass = MinecraftReflection.getResourceKey();
                    final FuzzyReflection fuzzy = FuzzyReflection.fromClass(nmsWorld.getClass(), true);
                    BukkitConverters.worldKeyField = Accessors.getFieldAccessor(fuzzy.getParameterizedField(resourceKeyClass, worldClass));
                }
                return BukkitConverters.worldKeyField.get(nmsWorld);
            }
            
            @Override
            public World getSpecific(final Object generic) {
                if (BukkitConverters.getServer == null) {
                    BukkitConverters.getServer = Accessors.getMethodAccessor(Bukkit.getServer().getClass(), "getServer", (Class<?>[])new Class[0]);
                }
                final Object server = BukkitConverters.getServer.invoke(Bukkit.getServer(), new Object[0]);
                if (BukkitConverters.getWorldServer == null) {
                    final FuzzyReflection fuzzy = FuzzyReflection.fromClass(server.getClass(), false);
                    BukkitConverters.getWorldServer = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterExactArray(generic.getClass()).returnTypeExact(MinecraftReflection.getWorldServerClass()).build()));
                }
                final Object worldServer = BukkitConverters.getWorldServer.invoke(server, generic);
                if (BukkitConverters.getWorld == null) {
                    BukkitConverters.getWorld = Accessors.getMethodAccessor(worldServer.getClass(), "getWorld", (Class<?>[])new Class[0]);
                }
                return (World)BukkitConverters.getWorld.invoke(worldServer, new Object[0]);
            }
            
            @Override
            public Class<World> getSpecificType() {
                return World.class;
            }
        });
    }
    
    public static EquivalentConverter<World> getDimensionConverter() {
        return Converters.ignoreNull((EquivalentConverter<World>)new EquivalentConverter<World>() {
            @Override
            public Object getGeneric(final World specific) {
                return getWorldHandleDimensionManagerAccessor().invoke(getWorldHandleAccessor().invoke(specific, new Object[0]), new Object[0]);
            }
            
            @Override
            public World getSpecific(final Object generic) {
                for (final World world : Bukkit.getWorlds()) {
                    if (this.getGeneric(world) == generic) {
                        return world;
                    }
                }
                throw new IllegalArgumentException();
            }
            
            @Override
            public Class<World> getSpecificType() {
                return World.class;
            }
        });
    }
    
    private static MethodAccessor getWorldHandleAccessor() {
        if (BukkitConverters.worldHandleAccessor == null) {
            final Method handleMethod = FuzzyReflection.fromClass(MinecraftReflection.getCraftWorldClass()).getMethod(FuzzyMethodContract.newBuilder().nameExact("getHandle").returnTypeExact(MinecraftReflection.getWorldServerClass()).build());
            BukkitConverters.worldHandleAccessor = Accessors.getMethodAccessor(handleMethod);
        }
        return BukkitConverters.worldHandleAccessor;
    }
    
    private static MethodAccessor getWorldHandleDimensionManagerAccessor() {
        if (BukkitConverters.worldHandleDimensionManagerAccessor == null) {
            final Method dimensionGetter = FuzzyReflection.fromClass(MinecraftReflection.getWorldServerClass()).getMethod(FuzzyMethodContract.newBuilder().returnTypeExact(MinecraftReflection.getDimensionManager()).build());
            BukkitConverters.worldHandleDimensionManagerAccessor = Accessors.getMethodAccessor(dimensionGetter);
        }
        return BukkitConverters.worldHandleDimensionManagerAccessor;
    }
    
    public static EquivalentConverter<Integer> getDimensionIDConverter() {
        return Converters.ignoreNull((EquivalentConverter<Integer>)new EquivalentConverter<Integer>() {
            @Override
            public Object getGeneric(final Integer specific) {
                if (BukkitConverters.dimensionManager == null) {
                    BukkitConverters.dimensionManager = MinecraftReflection.getDimensionManager();
                }
                if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                    World world = null;
                    if (specific == 0) {
                        world = Bukkit.getWorlds().get(0);
                    }
                    else if (specific == -1) {
                        for (final World world2 : Bukkit.getWorlds()) {
                            if (world2.getEnvironment() == World.Environment.NETHER) {
                                world = world2;
                                break;
                            }
                        }
                    }
                    else if (specific == 1) {
                        for (final World world2 : Bukkit.getWorlds()) {
                            if (world2.getEnvironment() == World.Environment.THE_END) {
                                world = world2;
                                break;
                            }
                        }
                    }
                    if (world != null) {
                        try {
                            return getWorldHandleDimensionManagerAccessor().invoke(getWorldHandleAccessor().invoke(world, new Object[0]), new Object[0]);
                        }
                        catch (final Exception ex) {}
                    }
                    throw new IllegalArgumentException();
                }
                if (MinecraftVersion.NETHER_UPDATE_2.atOrAbove()) {
                    if (BukkitConverters.dimensionImplConverter == null) {
                        BukkitConverters.dimensionImplConverter = (EnumWrappers.FauxEnumConverter<DimensionImpl>)new EnumWrappers.FauxEnumConverter((Class<T>)DimensionImpl.class, BukkitConverters.dimensionManager);
                    }
                    final DimensionImpl dimension = DimensionImpl.fromId(specific);
                    return BukkitConverters.dimensionImplConverter.getGeneric(dimension);
                }
                if (MinecraftVersion.NETHER_UPDATE.atOrAbove()) {
                    if (BukkitConverters.dimensionConverter == null) {
                        BukkitConverters.dimensionConverter = (EnumWrappers.FauxEnumConverter<EnumWrappers.Dimension>)new EnumWrappers.FauxEnumConverter((Class<T>)EnumWrappers.Dimension.class, BukkitConverters.dimensionManager);
                    }
                    final EnumWrappers.Dimension dimension2 = EnumWrappers.Dimension.fromId(specific);
                    return BukkitConverters.dimensionConverter.getGeneric(dimension2);
                }
                if (BukkitConverters.dimensionFromId == null) {
                    final FuzzyReflection reflection = FuzzyReflection.fromClass(BukkitConverters.dimensionManager, false);
                    final FuzzyMethodContract contract = FuzzyMethodContract.newBuilder().requireModifier(8).parameterExactType(Integer.TYPE).returnTypeExact(BukkitConverters.dimensionManager).build();
                    BukkitConverters.dimensionFromId = Accessors.getMethodAccessor(reflection.getMethod(contract));
                }
                return BukkitConverters.dimensionFromId.invoke(null, specific);
            }
            
            @Override
            public Integer getSpecific(final Object generic) {
                if (BukkitConverters.dimensionManager == null) {
                    BukkitConverters.dimensionManager = MinecraftReflection.getDimensionManager();
                }
                if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                    if (BukkitConverters.dimensionKey == null) {
                        final FuzzyReflection fuzzy = FuzzyReflection.fromClass(BukkitConverters.dimensionManager, false);
                        BukkitConverters.dimensionKey = Accessors.getFieldAccessor(fuzzy.getField(FuzzyFieldContract.newBuilder().typeExact(MinecraftReflection.getMinecraftKeyClass()).banModifier(8).build()));
                    }
                    final MinecraftKey key = MinecraftKey.fromHandle(BukkitConverters.dimensionKey.get(generic));
                    final String key2 = key.getKey();
                    switch (key2) {
                        case "overworld": {
                            return EnumWrappers.Dimension.OVERWORLD.getId();
                        }
                        case "the_nether": {
                            return EnumWrappers.Dimension.THE_NETHER.getId();
                        }
                        case "the_end": {
                            return EnumWrappers.Dimension.THE_END.getId();
                        }
                        default: {
                            throw new IllegalArgumentException("id not supported for extra dimensions");
                        }
                    }
                }
                else {
                    if (MinecraftVersion.NETHER_UPDATE_2.atOrAbove()) {
                        if (BukkitConverters.dimensionImplConverter == null) {
                            BukkitConverters.dimensionImplConverter = (EnumWrappers.FauxEnumConverter<DimensionImpl>)new EnumWrappers.FauxEnumConverter((Class<T>)DimensionImpl.class, BukkitConverters.dimensionManager);
                        }
                        final DimensionImpl dimension = BukkitConverters.dimensionImplConverter.getSpecific(generic);
                        return dimension.id;
                    }
                    if (MinecraftVersion.NETHER_UPDATE.atOrAbove()) {
                        if (BukkitConverters.dimensionConverter == null) {
                            BukkitConverters.dimensionConverter = (EnumWrappers.FauxEnumConverter<EnumWrappers.Dimension>)new EnumWrappers.FauxEnumConverter((Class<T>)EnumWrappers.Dimension.class, BukkitConverters.dimensionManager);
                        }
                        final EnumWrappers.Dimension dimension2 = BukkitConverters.dimensionConverter.getSpecific(generic);
                        return dimension2.getId();
                    }
                    if (BukkitConverters.idFromDimension == null) {
                        final FuzzyReflection reflection = FuzzyReflection.fromClass(BukkitConverters.dimensionManager, false);
                        final FuzzyMethodContract contract = FuzzyMethodContract.newBuilder().banModifier(8).returnTypeExact(Integer.TYPE).parameterCount(0).build();
                        BukkitConverters.idFromDimension = Accessors.getMethodAccessor(reflection.getMethod(contract));
                    }
                    return (Integer)BukkitConverters.idFromDimension.invoke(generic, new Object[0]);
                }
            }
            
            @Override
            public Class<Integer> getSpecificType() {
                return Integer.class;
            }
        });
    }
    
    public static EquivalentConverter<List<MerchantRecipe>> getMerchantRecipeListConverter() {
        return Converters.ignoreNull((EquivalentConverter<List<MerchantRecipe>>)new EquivalentConverter<List<MerchantRecipe>>() {
            @Override
            public Object getGeneric(final List<MerchantRecipe> specific) {
                if (BukkitConverters.merchantRecipeListConstructor == null) {
                    final Class<?> merchantRecipeListClass = MinecraftReflection.getMerchantRecipeList();
                    BukkitConverters.merchantRecipeListConstructor = Accessors.getConstructorAccessor(merchantRecipeListClass, (Class<?>[])new Class[0]);
                    final Class<?> craftMerchantRecipeClass = MinecraftReflection.getCraftBukkitClass("inventory.CraftMerchantRecipe");
                    final FuzzyReflection reflection = FuzzyReflection.fromClass(craftMerchantRecipeClass, false);
                    BukkitConverters.bukkitMerchantRecipeToCraft = Accessors.getMethodAccessor(reflection.getMethodByName("fromBukkit"));
                    BukkitConverters.craftMerchantRecipeToNMS = Accessors.getMethodAccessor(reflection.getMethodByName("toMinecraft"));
                }
                return specific.stream().map(recipe -> BukkitConverters.craftMerchantRecipeToNMS.invoke(BukkitConverters.bukkitMerchantRecipeToCraft.invoke(null, recipe), new Object[0])).collect(() -> BukkitConverters.merchantRecipeListConstructor.invoke(new Object[0]), List::add, List::addAll);
            }
            
            @Override
            public List<MerchantRecipe> getSpecific(final Object generic) {
                if (BukkitConverters.nmsMerchantRecipeToBukkit == null) {
                    final Class<?> merchantRecipeClass = MinecraftReflection.getMinecraftClass("world.item.trading.MerchantRecipe", "world.item.trading.MerchantOffer", "MerchantRecipe");
                    final FuzzyReflection reflection = FuzzyReflection.fromClass(merchantRecipeClass, false);
                    BukkitConverters.nmsMerchantRecipeToBukkit = Accessors.getMethodAccessor(reflection.getMethodByName("asBukkit"));
                }
                return (List)((List)generic).stream().map(o -> BukkitConverters.nmsMerchantRecipeToBukkit.invoke(o, new Object[0])).collect(Collectors.toList());
            }
            
            @Override
            public Class<List<MerchantRecipe>> getSpecificType() {
                final Class<?> dummy = List.class;
                return (Class<List<MerchantRecipe>>)dummy;
            }
        });
    }
    
    public static EquivalentConverter<BlockPosition> getSectionPositionConverter() {
        return Converters.ignoreNull((EquivalentConverter<BlockPosition>)new EquivalentConverter<BlockPosition>() {
            @Override
            public Object getGeneric(final BlockPosition specific) {
                if (BukkitConverters.sectionPositionClass == null) {
                    BukkitConverters.sectionPositionClass = MinecraftReflection.getSectionPosition();
                }
                if (BukkitConverters.sectionPositionCreate == null) {
                    BukkitConverters.sectionPositionCreate = Accessors.getMethodAccessor(FuzzyReflection.fromClass(BukkitConverters.sectionPositionClass).getMethod(FuzzyMethodContract.newBuilder().requireModifier(8).returnTypeExact(BukkitConverters.sectionPositionClass).parameterExactArray(Integer.TYPE, Integer.TYPE, Integer.TYPE).build()));
                }
                return BukkitConverters.sectionPositionCreate.invoke(null, specific.x, specific.y, specific.z);
            }
            
            @Override
            public BlockPosition getSpecific(final Object generic) {
                final StructureModifier<Integer> modifier = new StructureModifier(generic.getClass()).withTarget(generic).withType(Integer.TYPE);
                return new BlockPosition(modifier.readSafely(0), modifier.readSafely(1), modifier.readSafely(2));
            }
            
            @Override
            public Class<BlockPosition> getSpecificType() {
                return BlockPosition.class;
            }
        });
    }
    
    public static EquivalentConverter<Integer> getGameStateConverter() {
        return new EquivalentConverter<Integer>() {
            @Override
            public Object getGeneric(Integer specific) {
                if (specific == null) {
                    specific = 0;
                }
                if (MinecraftVersion.NETHER_UPDATE.atOrAbove()) {
                    if (BukkitConverters.gameStateMapField == null) {
                        final Class<?> stateClass = MinecraftReflection.getGameStateClass();
                        BukkitConverters.gameStateMapField = FuzzyReflection.fromClass(stateClass, true).getField(FuzzyFieldContract.newBuilder().typeDerivedOf(Map.class).build());
                        BukkitConverters.gameStateMapField.setAccessible(true);
                    }
                    try {
                        final Map<Integer, Object> map = (Map<Integer, Object>)BukkitConverters.gameStateMapField.get(null);
                        return map.get(specific);
                    }
                    catch (final ReflectiveOperationException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                return specific;
            }
            
            @Override
            public Integer getSpecific(final Object generic) {
                if (generic == null) {
                    return 0;
                }
                if (MinecraftVersion.NETHER_UPDATE.atOrAbove()) {
                    if (BukkitConverters.gameStateIdField == null) {
                        final Class<?> stateClass = MinecraftReflection.getGameStateClass();
                        BukkitConverters.gameStateIdField = FuzzyReflection.fromClass(stateClass, true).getField(FuzzyFieldContract.newBuilder().typeExact(Integer.TYPE).build());
                        BukkitConverters.gameStateIdField.setAccessible(true);
                    }
                    try {
                        return (Integer)BukkitConverters.gameStateIdField.get(generic);
                    }
                    catch (final ReflectiveOperationException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                return (Integer)generic;
            }
            
            @Override
            public Class<Integer> getSpecificType() {
                return Integer.class;
            }
        };
    }
    
    static {
        BukkitConverters.hasWorldType = false;
        BukkitConverters.hasAttributeSnapshot = false;
        try {
            MinecraftReflection.getWorldTypeClass();
            BukkitConverters.hasWorldType = true;
        }
        catch (final Exception ex) {}
        try {
            MinecraftReflection.getAttributeSnapshotClass();
            BukkitConverters.hasAttributeSnapshot = true;
        }
        catch (final Exception ex2) {}
        try {
            BukkitConverters.craftWorldField = Accessors.getFieldAccessor(MinecraftReflection.getNmsWorldClass(), MinecraftReflection.getCraftWorldClass(), true);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        LIST_SUPPLIERS = new ConcurrentHashMap<Class<?>, Supplier<List<Object>>>();
        BukkitConverters.getSound = null;
        BukkitConverters.getSoundEffect = null;
        BukkitConverters.soundKey = null;
        BukkitConverters.bukkitToMinecraft = null;
        BukkitConverters.minecraftToBukkit = null;
        BukkitConverters.soundIndex = null;
        BukkitConverters.getMobEffectId = null;
        BukkitConverters.getMobEffect = null;
        BukkitConverters.dimensionFromId = null;
        BukkitConverters.idFromDimension = null;
        BukkitConverters.worldKeyField = null;
        BukkitConverters.getServer = null;
        BukkitConverters.getWorldServer = null;
        BukkitConverters.getWorld = null;
        BukkitConverters.merchantRecipeListConstructor = null;
        BukkitConverters.bukkitMerchantRecipeToCraft = null;
        BukkitConverters.craftMerchantRecipeToNMS = null;
        BukkitConverters.nmsMerchantRecipeToBukkit = null;
    }
    
    @Deprecated
    public abstract static class IgnoreNullConverter<TType> implements EquivalentConverter<TType>
    {
        @Override
        public final Object getGeneric(final TType specific) {
            if (specific != null) {
                return this.getGenericValue(specific);
            }
            return null;
        }
        
        public abstract Object getGenericValue(final TType p0);
        
        @Override
        public final TType getSpecific(final Object generic) {
            if (generic != null) {
                return this.getSpecificValue(generic);
            }
            return null;
        }
        
        public abstract TType getSpecificValue(final Object p0);
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EquivalentConverter) {
                final EquivalentConverter<?> that = (EquivalentConverter<?>)obj;
                return com.google.common.base.Objects.equal((Object)this.getSpecificType(), (Object)that.getSpecificType());
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return com.google.common.base.Objects.hashCode(new Object[] { this.getSpecificType() });
        }
    }
    
    private abstract static class WorldSpecificConverter<TType> implements EquivalentConverter<TType>
    {
        protected World world;
        
        WorldSpecificConverter(final World world) {
            this.world = world;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof WorldSpecificConverter && super.equals(obj)) {
                final WorldSpecificConverter<?> that = (WorldSpecificConverter<?>)obj;
                return com.google.common.base.Objects.equal((Object)this.world, (Object)that.world);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return com.google.common.base.Objects.hashCode(new Object[] { this.getSpecificType(), this.world });
        }
    }
    
    enum DimensionImpl
    {
        OVERWORLD_IMPL(0), 
        THE_NETHER_IMPL(-1), 
        THE_END_IMPL(1);
        
        int id;
        
        private DimensionImpl(final int id) {
            this.id = id;
        }
        
        static DimensionImpl fromId(final int id) {
            switch (id) {
                case 0: {
                    return DimensionImpl.OVERWORLD_IMPL;
                }
                case -1: {
                    return DimensionImpl.THE_NETHER_IMPL;
                }
                case 1: {
                    return DimensionImpl.THE_END_IMPL;
                }
                default: {
                    throw new IllegalArgumentException("Invalid dimension " + id);
                }
            }
        }
    }
}
