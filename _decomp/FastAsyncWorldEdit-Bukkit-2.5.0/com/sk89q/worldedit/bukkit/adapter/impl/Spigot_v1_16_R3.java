// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl;

import org.spigotmc.WatchdogThread;
import net.minecraft.server.v1_16_R3.SystemUtils;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import net.minecraft.server.v1_16_R3.DedicatedServer;
import com.google.common.collect.Sets;
import com.mojang.serialization.DataResult;
import com.mojang.datafixers.util.Pair;
import com.mojang.datafixers.util.Either;
import com.sk89q.worldedit.util.nbt.EndBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagEnd;
import com.sk89q.worldedit.util.nbt.StringBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagString;
import com.sk89q.worldedit.util.nbt.ShortBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagShort;
import com.sk89q.worldedit.util.nbt.LongBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagLong;
import com.sk89q.worldedit.util.nbt.ListBinaryTag;
import java.util.logging.Level;
import com.sk89q.worldedit.util.nbt.LongArrayBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagLongArray;
import com.sk89q.worldedit.util.nbt.IntArrayBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagIntArray;
import com.sk89q.worldedit.util.nbt.IntBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagInt;
import com.sk89q.worldedit.util.nbt.FloatBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagFloat;
import com.sk89q.worldedit.util.nbt.DoubleBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagDouble;
import com.sk89q.worldedit.util.nbt.ByteArrayBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagByteArray;
import com.sk89q.worldedit.util.nbt.ByteBinaryTag;
import net.minecraft.server.v1_16_R3.NBTTagByte;
import net.minecraft.server.v1_16_R3.Clearable;
import java.lang.reflect.InvocationTargetException;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.ArrayList;
import com.sk89q.worldedit.WorldEditException;
import net.minecraft.server.v1_16_R3.BiomeStorage;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import net.minecraft.server.v1_16_R3.IChunkAccess;
import net.minecraft.server.v1_16_R3.ChunkCoordIntPair;
import java.util.HashMap;
import java.util.function.Predicate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import com.google.common.util.concurrent.Futures;
import net.minecraft.server.v1_16_R3.IAsyncTaskHandler;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.server.v1_16_R3.BiomeBase;
import java.util.HashSet;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.server.v1_16_R3.RegistryReadOps;
import net.minecraft.server.v1_16_R3.IRegistryCustom;
import net.minecraft.server.v1_16_R3.DynamicOpsNBT;
import net.minecraft.server.v1_16_R3.GeneratorSettings;
import java.nio.file.Path;
import org.bukkit.generator.ChunkGenerator;
import com.sk89q.worldedit.util.io.file.SafeFiles;
import net.minecraft.server.v1_16_R3.WorldLoadListener;
import net.minecraft.server.v1_16_R3.IWorldDataServer;
import net.minecraft.server.v1_16_R3.WorldDimension;
import net.minecraft.server.v1_16_R3.WorldDataServer;
import com.mojang.serialization.Lifecycle;
import net.minecraft.server.v1_16_R3.WorldSettings;
import net.minecraft.server.v1_16_R3.ResourceKey;
import net.minecraft.server.v1_16_R3.Convertable;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import net.minecraft.server.v1_16_R3.IWorldReader;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import net.minecraft.server.v1_16_R3.EnumInteractionResult;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.ItemActionContext;
import net.minecraft.server.v1_16_R3.MovingObjectPositionBlock;
import net.minecraft.server.v1_16_R3.BaseBlockPosition;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.EnumHand;
import java.util.concurrent.ExecutionException;
import java.util.Objects;
import com.sk89q.worldedit.blocks.BaseItem;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_16_R3.block.CraftBlockState;
import org.bukkit.TreeType;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.TreeGenerator;
import net.minecraft.server.v1_16_R3.IMaterial;
import org.bukkit.inventory.ItemStack;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityStatus;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.PacketPlayOutTileEntityData;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.registry.state.IntegerProperty;
import net.minecraft.server.v1_16_R3.BlockStateInteger;
import com.sk89q.worldedit.registry.state.EnumProperty;
import com.sk89q.worldedit.registry.state.DirectionalProperty;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.server.v1_16_R3.INamable;
import java.util.List;
import com.sk89q.worldedit.registry.state.BooleanProperty;
import com.google.common.collect.ImmutableList;
import net.minecraft.server.v1_16_R3.BlockStateBoolean;
import com.google.common.collect.Maps;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.bukkit.event.entity.CreatureSpawnEvent;
import com.sk89q.worldedit.internal.Constants;
import com.sk89q.worldedit.util.concurrency.LazyReference;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import com.sk89q.worldedit.entity.BaseEntity;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.IBlockState;
import net.minecraft.server.v1_16_R3.BlockStateEnum;
import net.minecraft.server.v1_16_R3.BlockStateDirection;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.world.block.BaseBlock;
import net.minecraft.server.v1_16_R3.Chunk;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import com.google.common.base.Preconditions;
import org.bukkit.Location;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import net.minecraft.server.v1_16_R3.BlockStateList;
import com.sk89q.worldedit.world.block.BlockState;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.Blocks;
import org.bukkit.craftbukkit.v1_16_R3.block.data.CraftBlockData;
import java.util.OptionalInt;
import org.bukkit.block.data.BlockData;
import com.sk89q.worldedit.world.DataFixer;
import net.minecraft.server.v1_16_R3.EnumDirection;
import com.sk89q.worldedit.util.Direction;
import net.minecraft.server.v1_16_R3.Item;
import com.sk89q.worldedit.world.item.ItemType;
import net.minecraft.server.v1_16_R3.IRegistry;
import net.minecraft.server.v1_16_R3.Block;
import com.sk89q.worldedit.world.block.BlockType;
import net.minecraft.server.v1_16_R3.World;
import javax.annotation.Nullable;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.minecraft.server.v1_16_R3.Entity;
import net.minecraft.server.v1_16_R3.TileEntity;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import org.spigotmc.SpigotConfig;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import net.minecraft.server.v1_16_R3.ChunkStatus;
import net.minecraft.server.v1_16_R3.ChunkProviderServer;
import net.minecraft.server.v1_16_R3.NBTTagList;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftMagicNumbers;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import net.minecraft.server.v1_16_R3.WorldServer;
import com.google.common.cache.LoadingCache;
import com.sk89q.worldedit.extension.platform.Watchdog;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.util.logging.Logger;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import net.minecraft.server.v1_16_R3.NBTBase;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;

public final class Spigot_v1_16_R3 implements BukkitImplAdapter<NBTBase>
{
    private static final Set<SideEffect> SUPPORTED_SIDE_EFFECTS;
    private final Logger logger;
    private final Field nbtListTagListField;
    private final Field serverWorldsField;
    private final Method getChunkFutureMethod;
    private final Field chunkProviderExecutorField;
    private final Watchdog watchdog;
    private final LoadingCache<WorldServer, FakePlayer_v1_16_R3> fakePlayers;
    
    public Spigot_v1_16_R3() throws NoSuchFieldException, NoSuchMethodException {
        this.logger = Logger.getLogger(this.getClass().getCanonicalName());
        this.fakePlayers = (LoadingCache<WorldServer, FakePlayer_v1_16_R3>)CacheBuilder.newBuilder().weakKeys().softValues().build(CacheLoader.from(FakePlayer_v1_16_R3::new));
        CraftServer.class.cast(Bukkit.getServer());
        final int dataVersion = CraftMagicNumbers.INSTANCE.getDataVersion();
        if (dataVersion != 2584 && dataVersion != 2586) {
            throw new UnsupportedClassVersionError("Not 1.16.4/1.16.5!");
        }
        (this.nbtListTagListField = NBTTagList.class.getDeclaredField("list")).setAccessible(true);
        (this.serverWorldsField = CraftServer.class.getDeclaredField("worlds")).setAccessible(true);
        (this.getChunkFutureMethod = ChunkProviderServer.class.getDeclaredMethod("getChunkFutureMainThread", Integer.TYPE, Integer.TYPE, ChunkStatus.class, Boolean.TYPE)).setAccessible(true);
        (this.chunkProviderExecutorField = ChunkProviderServer.class.getDeclaredField("serverThreadQueue")).setAccessible(true);
        new DataConverters_1_16_R3(CraftMagicNumbers.INSTANCE.getDataVersion(), this).build(ForkJoinPool.commonPool());
        Watchdog watchdog;
        try {
            Class.forName("org.spigotmc.WatchdogThread");
            watchdog = new SpigotWatchdog();
        }
        catch (final ClassNotFoundException | NoSuchFieldException e) {
            try {
                watchdog = new MojangWatchdog(((CraftServer)Bukkit.getServer()).getServer());
            }
            catch (final NoSuchFieldException ex) {
                watchdog = null;
            }
        }
        this.watchdog = watchdog;
        try {
            Class.forName("org.spigotmc.SpigotConfig");
            SpigotConfig.config.set("world-settings.faweregentempworld.verbose", (Object)false);
        }
        catch (final ClassNotFoundException ex2) {}
    }
    
    static void readTagIntoTileEntity(final NBTTagCompound tag, final TileEntity tileEntity) {
        tileEntity.load(tileEntity.getBlock(), tag);
    }
    
    private static void readTileEntityIntoTag(final TileEntity tileEntity, final NBTTagCompound tag) {
        tileEntity.save(tag);
    }
    
    @Nullable
    private static String getEntityId(final Entity entity) {
        final MinecraftKey minecraftkey = EntityTypes.getName(entity.getEntityType());
        return (minecraftkey == null) ? null : minecraftkey.toString();
    }
    
    @Nullable
    private static Entity createEntityFromId(final String id, final World world) {
        return EntityTypes.a(id).map(t -> t.a(world)).orElse(null);
    }
    
    private static void readTagIntoEntity(final NBTTagCompound tag, final Entity entity) {
        entity.load(tag);
    }
    
    private static void readEntityIntoTag(final Entity entity, final NBTTagCompound tag) {
        entity.save(tag);
    }
    
    private static Block getBlockFromType(final BlockType blockType) {
        return (Block)IRegistry.BLOCK.get(MinecraftKey.a(blockType.getId()));
    }
    
    private static Item getItemFromType(final ItemType itemType) {
        return (Item)IRegistry.ITEM.get(MinecraftKey.a(itemType.getId()));
    }
    
    private static EnumDirection adapt(final Direction face) {
        switch (face) {
            case NORTH: {
                return EnumDirection.NORTH;
            }
            case SOUTH: {
                return EnumDirection.SOUTH;
            }
            case WEST: {
                return EnumDirection.WEST;
            }
            case EAST: {
                return EnumDirection.EAST;
            }
            case DOWN: {
                return EnumDirection.DOWN;
            }
            default: {
                return EnumDirection.UP;
            }
        }
    }
    
    @Override
    public DataFixer getDataFixer() {
        return DataConverters_1_16_R3.INSTANCE;
    }
    
    @Override
    public OptionalInt getInternalBlockStateId(final BlockData data) {
        final IBlockData state = ((CraftBlockData)data).getState();
        final int combinedId = Block.getCombinedId(state);
        return (combinedId == 0 && state.getBlock() != Blocks.AIR) ? OptionalInt.empty() : OptionalInt.of(combinedId);
    }
    
    @Override
    public OptionalInt getInternalBlockStateId(final BlockState state) {
        final Block mcBlock = getBlockFromType(state.getBlockType());
        IBlockData newState = mcBlock.getBlockData();
        final Map<Property<?>, Object> states = state.getStates();
        newState = this.applyProperties((BlockStateList<Block, IBlockData>)mcBlock.getStates(), newState, states);
        final int combinedId = Block.getCombinedId(newState);
        return (combinedId == 0 && state.getBlockType() != BlockTypes.AIR) ? OptionalInt.empty() : OptionalInt.of(combinedId);
    }
    
    @Override
    public BlockState getBlock(final Location location) {
        Preconditions.checkNotNull((Object)location);
        final CraftWorld craftWorld = (CraftWorld)location.getWorld();
        final int x = location.getBlockX();
        final int y = location.getBlockY();
        final int z = location.getBlockZ();
        final WorldServer handle = craftWorld.getHandle();
        final Chunk chunk = handle.getChunkAt(x >> 4, z >> 4);
        final BlockPosition blockPos = new BlockPosition(x, y, z);
        final CraftBlockData blockData = chunk.getType(blockPos).createCraftBlockData();
        BlockState state = BukkitAdapter.adapt((BlockData)blockData);
        if (state == null) {
            final org.bukkit.block.Block bukkitBlock = location.getBlock();
            state = BukkitAdapter.adapt(bukkitBlock.getBlockData());
        }
        return state;
    }
    
    @Override
    public BaseBlock getFullBlock(final Location location) {
        final BlockState state = this.getBlock(location);
        final CraftWorld craftWorld = (CraftWorld)location.getWorld();
        final int x = location.getBlockX();
        final int y = location.getBlockY();
        final int z = location.getBlockZ();
        final WorldServer handle = craftWorld.getHandle();
        final Chunk chunk = handle.getChunkAt(x >> 4, z >> 4);
        final BlockPosition blockPos = new BlockPosition(x, y, z);
        final TileEntity te = chunk.a(blockPos, Chunk.EnumTileEntityState.CHECK);
        if (te != null) {
            final NBTTagCompound tag = new NBTTagCompound();
            readTileEntityIntoTag(te, tag);
            return state.toBaseBlock((CompoundBinaryTag)this.toNativeBinary((NBTBase)tag));
        }
        return state.toBaseBlock();
    }
    
    @Override
    public WorldNativeAccess<?, ?, ?> createWorldNativeAccess(final org.bukkit.World world) {
        return new WorldNativeAccess_v1_16_R3(this, new WeakReference<World>((World)((CraftWorld)world).getHandle()));
    }
    
    private IBlockData applyProperties(final BlockStateList<Block, IBlockData> stateContainer, IBlockData newState, final Map<Property<?>, Object> states) {
        for (final Map.Entry<Property<?>, Object> state : states.entrySet()) {
            final IBlockState<?> property = (IBlockState<?>)stateContainer.a(state.getKey().getName());
            Comparable<?> value = state.getValue();
            if (property instanceof BlockStateDirection) {
                final Direction dir = (Direction)value;
                value = (Comparable<?>)adapt(dir);
            }
            else if (property instanceof BlockStateEnum) {
                final String enumName = (String)value;
                value = ((BlockStateEnum)property).b((String)value).orElseGet(() -> {
                    throw new IllegalStateException("Enum property " + property.getName() + " does not contain " + enumName);
                });
            }
            newState = (IBlockData)newState.set((IBlockState)property, (Comparable)value);
        }
        return newState;
    }
    
    @Override
    public BaseEntity getEntity(final org.bukkit.entity.Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        final CraftEntity craftEntity = (CraftEntity)entity;
        final Entity mcEntity = craftEntity.getHandle();
        final String id = getEntityId(mcEntity);
        if (id != null) {
            final NBTTagCompound tag = new NBTTagCompound();
            readEntityIntoTag(mcEntity, tag);
            return new BaseEntity(com.sk89q.worldedit.world.entity.EntityTypes.get(id), LazyReference.from(() -> this.toNativeBinary((NBTBase)tag)));
        }
        return null;
    }
    
    @Nullable
    @Override
    public org.bukkit.entity.Entity createEntity(final Location location, final BaseEntity state) {
        Preconditions.checkNotNull((Object)location);
        Preconditions.checkNotNull((Object)state);
        final CraftWorld craftWorld = (CraftWorld)location.getWorld();
        final WorldServer worldServer = craftWorld.getHandle();
        final Entity createdEntity = createEntityFromId(state.getType().getId(), (World)craftWorld.getHandle());
        if (createdEntity != null) {
            final CompoundBinaryTag nativeTag = state.getNbt();
            if (nativeTag != null) {
                final NBTTagCompound tag = (NBTTagCompound)this.fromNativeBinary((BinaryTag)nativeTag);
                for (final String name : Constants.NO_COPY_ENTITY_NBT_FIELDS) {
                    tag.remove(name);
                }
                readTagIntoEntity(tag, createdEntity);
            }
            createdEntity.setLocation(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
            worldServer.addEntity(createdEntity, CreatureSpawnEvent.SpawnReason.CUSTOM);
            return (org.bukkit.entity.Entity)createdEntity.getBukkitEntity();
        }
        return null;
    }
    
    @Override
    public Component getRichBlockName(final BlockType blockType) {
        return TranslatableComponent.of(getBlockFromType(blockType).i());
    }
    
    @Override
    public Component getRichItemName(final ItemType itemType) {
        return TranslatableComponent.of(getItemFromType(itemType).getName());
    }
    
    @Override
    public Component getRichItemName(final BaseItemStack itemStack) {
        return TranslatableComponent.of(CraftItemStack.asNMSCopy(BukkitAdapter.adapt(itemStack)).j());
    }
    
    @Override
    public Map<String, ? extends Property<?>> getProperties(final BlockType blockType) {
        final Map<String, Property<?>> properties = Maps.newTreeMap(String::compareTo);
        final Block block = getBlockFromType(blockType);
        final BlockStateList<Block, IBlockData> blockStateList = (BlockStateList<Block, IBlockData>)block.getStates();
        for (final IBlockState state : blockStateList.d()) {
            Property property;
            if (state instanceof BlockStateBoolean) {
                property = new BooleanProperty(state.getName(), (List<Boolean>)ImmutableList.copyOf(state.getValues()));
            }
            else if (state instanceof BlockStateDirection) {
                property = new DirectionalProperty(state.getName(), (List<Direction>)state.getValues().stream().map(e -> Direction.valueOf(((INamable)e).getName().toUpperCase())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            }
            else if (state instanceof BlockStateEnum) {
                property = new EnumProperty(state.getName(), (List<String>)state.getValues().stream().map(e -> ((INamable)e).getName()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            }
            else {
                if (!(state instanceof BlockStateInteger)) {
                    throw new IllegalArgumentException("WorldEdit needs an update to support " + state.getClass().getSimpleName());
                }
                property = new IntegerProperty(state.getName(), (List<Integer>)ImmutableList.copyOf(state.getValues()));
            }
            properties.put(property.getName(), property);
        }
        return properties;
    }
    
    @Override
    public void sendFakeNBT(final Player player, final BlockVector3 pos, final CompoundBinaryTag nbtData) {
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutTileEntityData(new BlockPosition(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()), 7, (NBTTagCompound)this.fromNativeBinary((BinaryTag)nbtData)));
    }
    
    @Override
    public void sendFakeOP(final Player player) {
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutEntityStatus((Entity)((CraftPlayer)player).getHandle(), (byte)28));
    }
    
    @Override
    public ItemStack adapt(final BaseItemStack item) {
        final net.minecraft.server.v1_16_R3.ItemStack stack = new net.minecraft.server.v1_16_R3.ItemStack((IMaterial)IRegistry.ITEM.get(MinecraftKey.a(item.getType().getId())), item.getAmount());
        stack.setTag((NBTTagCompound)this.fromNativeBinary((BinaryTag)item.getNbt()));
        return (ItemStack)CraftItemStack.asCraftMirror(stack);
    }
    
    @Override
    public boolean generateTree(final TreeGenerator.TreeType type, final EditSession editSession, BlockVector3 pt, final org.bukkit.World bukkitWorld) {
        final TreeType bukkitType = BukkitWorld.toBukkitTreeType(type);
        if (bukkitType == TreeType.CHORUS_PLANT) {
            pt = pt.add(0, 1, 0);
        }
        final WorldServer world = ((CraftWorld)bukkitWorld).getHandle();
        world.captureTreeGeneration = true;
        world.captureBlockStates = true;
        final boolean grownTree = bukkitWorld.generateTree(BukkitAdapter.adapt(bukkitWorld, pt), bukkitType);
        world.captureBlockStates = false;
        world.captureTreeGeneration = false;
        if (!grownTree) {
            world.capturedBlockStates.clear();
            return false;
        }
        for (final CraftBlockState craftBlockState : world.capturedBlockStates.values()) {
            if (craftBlockState != null) {
                if (craftBlockState.getType() == Material.AIR) {
                    continue;
                }
                editSession.setBlock(craftBlockState.getX(), craftBlockState.getY(), craftBlockState.getZ(), BukkitAdapter.adapt(((org.bukkit.block.BlockState)craftBlockState).getBlockData()));
            }
        }
        world.capturedBlockStates.clear();
        return true;
    }
    
    @Override
    public BaseItemStack adapt(final ItemStack itemStack) {
        final net.minecraft.server.v1_16_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(itemStack);
        final BaseItemStack weStack = new BaseItemStack(BukkitAdapter.asItemType(itemStack.getType()), itemStack.getAmount());
        weStack.setNbt((CompoundBinaryTag)this.toNativeBinary((NBTBase)nmsStack.getTag()));
        return weStack;
    }
    
    @Override
    public boolean simulateItemUse(final org.bukkit.World world, final BlockVector3 position, final BaseItem item, final Direction face) {
        final CraftWorld craftWorld = (CraftWorld)world;
        final WorldServer worldServer = craftWorld.getHandle();
        BaseItemStack item2;
        if (item instanceof final BaseItemStack baseItemStack) {
            item2 = baseItemStack;
        }
        else {
            final ItemType type;
            item2 = new BaseItemStack(type, LazyReference.from(item::getNbt), 1);
            type = item.getType();
            Objects.requireNonNull(item);
        }
        final net.minecraft.server.v1_16_R3.ItemStack stack = CraftItemStack.asNMSCopy(BukkitAdapter.adapt(item2));
        stack.setTag((NBTTagCompound)this.fromNativeBinary((BinaryTag)item.getNbt()));
        FakePlayer_v1_16_R3 fakePlayer;
        try {
            fakePlayer = (FakePlayer_v1_16_R3)this.fakePlayers.get((Object)worldServer);
        }
        catch (final ExecutionException ignored) {
            return false;
        }
        fakePlayer.a(EnumHand.MAIN_HAND, stack);
        fakePlayer.setLocation((double)position.getBlockX(), (double)position.getBlockY(), (double)position.getBlockZ(), (float)face.toVector().toYaw(), (float)face.toVector().toPitch());
        final BlockPosition blockPos = new BlockPosition(position.getBlockX(), position.getBlockY(), position.getBlockZ());
        final Vec3D blockVec = Vec3D.b((BaseBlockPosition)blockPos);
        final EnumDirection enumFacing = adapt(face);
        final MovingObjectPositionBlock rayTrace = new MovingObjectPositionBlock(blockVec, enumFacing, blockPos, false);
        final ItemActionContext context = new ItemActionContext((EntityHuman)fakePlayer, EnumHand.MAIN_HAND, rayTrace);
        EnumInteractionResult result = stack.placeItem(context, EnumHand.MAIN_HAND);
        if (result != EnumInteractionResult.SUCCESS) {
            if (worldServer.getType(blockPos).interact((World)worldServer, (EntityHuman)fakePlayer, EnumHand.MAIN_HAND, rayTrace).a()) {
                result = EnumInteractionResult.SUCCESS;
            }
            else {
                result = stack.getItem().a((World)worldServer, (EntityHuman)fakePlayer, EnumHand.MAIN_HAND).a();
            }
        }
        return result == EnumInteractionResult.SUCCESS;
    }
    
    @Override
    public boolean canPlaceAt(final org.bukkit.World world, final BlockVector3 position, final BlockState blockState) {
        final int internalId = BlockStateIdAccess.getBlockStateId(blockState);
        final IBlockData blockData = Block.getByCombinedId(internalId);
        return blockData.canPlace((IWorldReader)((CraftWorld)world).getHandle(), new BlockPosition(position.getX(), position.getY(), position.getZ()));
    }
    
    @Override
    public boolean regenerate(final org.bukkit.World bukkitWorld, final Region region, final Extent extent, final RegenOptions options) {
        try {
            this.doRegen(bukkitWorld, region, extent, options);
        }
        catch (final Exception e) {
            throw new IllegalStateException("Regen failed.", e);
        }
        return true;
    }
    
    private void doRegen(final org.bukkit.World bukkitWorld, final Region region, final Extent extent, final RegenOptions options) throws Exception {
        final org.bukkit.World.Environment env = bukkitWorld.getEnvironment();
        final ChunkGenerator gen = bukkitWorld.getGenerator();
        final Path tempDir = Files.createTempDirectory("WorldEditWorldGen", (FileAttribute<?>[])new FileAttribute[0]);
        final Convertable convertable = Convertable.a(tempDir);
        final ResourceKey<WorldDimension> worldDimKey = this.getWorldDimKey(env);
        try (final Convertable.ConversionSession session = convertable.c("faweregentempworld", (ResourceKey)worldDimKey)) {
            final WorldServer originalWorld = ((CraftWorld)bukkitWorld).getHandle();
            final WorldDataServer originalSettings = originalWorld.worldDataServer;
            final GeneratorSettings originalOpts = originalSettings.getGeneratorSettings();
            final long seed = options.getSeed().orElse(originalWorld.getSeed());
            final GeneratorSettings newOpts = options.getSeed().isPresent() ? this.replaceSeed(originalWorld, seed, originalOpts) : originalOpts;
            final WorldSettings newWorldSettings = new WorldSettings("faweregentempworld", originalSettings.b.getGameType(), originalSettings.b.isHardcore(), originalSettings.b.getDifficulty(), originalSettings.b.e(), originalSettings.b.getGameRules(), originalSettings.b.g());
            final WorldDataServer newWorldData = new WorldDataServer(newWorldSettings, newOpts, Lifecycle.stable());
            final WorldServer freshWorld = new WorldServer(originalWorld.getMinecraftServer(), originalWorld.getMinecraftServer().executorService, session, (IWorldDataServer)newWorldData, originalWorld.getDimensionKey(), originalWorld.getDimensionManager(), (WorldLoadListener)new NoOpWorldLoadListener(), ((WorldDimension)newOpts.d().a((ResourceKey)worldDimKey)).c(), originalWorld.isDebugWorld(), seed, (List)ImmutableList.of(), false, env, gen);
            try {
                this.regenForWorld(region, extent, freshWorld, options);
            }
            finally {
                freshWorld.getChunkProvider().close(false);
            }
        }
        finally {
            try {
                final Map<String, org.bukkit.World> map = (Map<String, org.bukkit.World>)this.serverWorldsField.get(Bukkit.getServer());
                map.remove("faweregentempworld");
            }
            catch (final IllegalAccessException ex) {}
            SafeFiles.tryHardToDeleteDir(tempDir);
        }
    }
    
    private GeneratorSettings replaceSeed(final WorldServer originalWorld, final long seed, final GeneratorSettings originalOpts) {
        final RegistryReadOps<NBTBase> nbtRegOps = (RegistryReadOps<NBTBase>)RegistryReadOps.a((DynamicOps)DynamicOpsNBT.a, originalWorld.getServer().getServer().dataPackResources.h(), IRegistryCustom.b());
        return GeneratorSettings.a.encodeStart((DynamicOps)nbtRegOps, (Object)originalOpts).flatMap(tag -> GeneratorSettings.a.parse((Dynamic)this.recursivelySetSeed((Dynamic<NBTBase>)new Dynamic((DynamicOps)nbtRegOps, (Object)tag), seed, new HashSet<Dynamic<NBTBase>>()))).result().orElseThrow(() -> new IllegalStateException("Unable to map GeneratorOptions"));
    }
    
    private Dynamic<NBTBase> recursivelySetSeed(final Dynamic<NBTBase> dynamic, final long seed, final Set<Dynamic<NBTBase>> seen) {
        if (!seen.add(dynamic)) {
            return dynamic;
        }
        return (Dynamic<NBTBase>)dynamic.updateMapValues(pair -> {
            if (((Dynamic)pair.getFirst()).asString("").equals("seed")) {
                return pair.mapSecond(v -> v.createLong(seed));
            }
            else if (((Dynamic)pair.getSecond()).getValue() instanceof NBTTagCompound) {
                return pair.mapSecond(v -> this.recursivelySetSeed((Dynamic<NBTBase>)v, seed, seen));
            }
            else {
                return pair;
            }
        });
    }
    
    private BiomeType adapt(final WorldServer serverWorld, final BiomeBase origBiome) {
        final MinecraftKey key = serverWorld.r().b(IRegistry.ay).getKey((Object)origBiome);
        if (key == null) {
            return null;
        }
        return BiomeTypes.get(key.toString());
    }
    
    private void regenForWorld(final Region region, final Extent extent, final WorldServer serverWorld, final RegenOptions options) throws WorldEditException {
        final List<CompletableFuture<IChunkAccess>> chunkLoadings = this.submitChunkLoadTasks(region, serverWorld);
        IAsyncTaskHandler executor;
        try {
            executor = (IAsyncTaskHandler)this.chunkProviderExecutorField.get(serverWorld.getChunkProvider());
        }
        catch (final IllegalAccessException e) {
            throw new IllegalStateException("Couldn't get executor for chunk loading.", e);
        }
        executor.awaitTasks(() -> !chunkLoadings.stream().anyMatch(ftr -> ftr.isDone() && Futures.getUnchecked((Future)ftr) == null) && chunkLoadings.stream().allMatch(CompletableFuture::isDone));
        final Map<ChunkCoordIntPair, IChunkAccess> chunks = new HashMap<ChunkCoordIntPair, IChunkAccess>();
        for (final CompletableFuture<IChunkAccess> future : chunkLoadings) {
            final IChunkAccess chunk = future.getNow(null);
            Preconditions.checkState(chunk != null, (Object)"Failed to generate a chunk, regen failed.");
            chunks.put(chunk.getPos(), chunk);
        }
        for (final BlockVector3 vec : region) {
            final BlockPosition pos = new BlockPosition(vec.getBlockX(), vec.getBlockY(), vec.getBlockZ());
            final IChunkAccess chunk2 = chunks.get(new ChunkCoordIntPair(pos));
            final IBlockData blockData = chunk2.getType(pos);
            final int internalId = Block.getCombinedId(blockData);
            BlockStateHolder<?> state = BlockStateIdAccess.getBlockStateById(internalId);
            final TileEntity blockEntity = chunk2.getTileEntity(pos);
            if (blockEntity != null) {
                final NBTTagCompound tag = new NBTTagCompound();
                blockEntity.save(tag);
                state = state.toBaseBlock((CompoundBinaryTag)this.toNativeBinary((NBTBase)tag));
            }
            extent.setBlock(vec, state.toBaseBlock());
            if (options.shouldRegenBiomes()) {
                final BiomeStorage biomeIndex = chunk2.getBiomeIndex();
                if (biomeIndex == null) {
                    continue;
                }
                final BiomeBase origBiome = biomeIndex.getBiome(vec.getBlockX(), vec.getBlockY(), vec.getBlockZ());
                final BiomeType adaptedBiome = this.adapt(serverWorld, origBiome);
                if (adaptedBiome == null) {
                    continue;
                }
                extent.setBiome(vec, adaptedBiome);
            }
        }
    }
    
    private List<CompletableFuture<IChunkAccess>> submitChunkLoadTasks(final Region region, final WorldServer serverWorld) {
        final ChunkProviderServer chunkManager = serverWorld.getChunkProvider();
        final List<CompletableFuture<IChunkAccess>> chunkLoadings = new ArrayList<CompletableFuture<IChunkAccess>>();
        for (final BlockVector2 chunk : region.getChunks()) {
            try {
                chunkLoadings.add(((CompletableFuture)this.getChunkFutureMethod.invoke(chunkManager, chunk.getX(), chunk.getZ(), ChunkStatus.FEATURES, true)).thenApply(either -> either.left().orElse(null)));
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                throw new IllegalStateException("Couldn't load chunk for regen.", e);
            }
        }
        return chunkLoadings;
    }
    
    private ResourceKey<WorldDimension> getWorldDimKey(final org.bukkit.World.Environment env) {
        switch (env) {
            case NETHER: {
                return (ResourceKey<WorldDimension>)WorldDimension.THE_NETHER;
            }
            case THE_END: {
                return (ResourceKey<WorldDimension>)WorldDimension.THE_END;
            }
            default: {
                return (ResourceKey<WorldDimension>)WorldDimension.OVERWORLD;
            }
        }
    }
    
    @Override
    public boolean clearContainerBlockContents(final org.bukkit.World world, final BlockVector3 pt) {
        final WorldServer originalWorld = ((CraftWorld)world).getHandle();
        final TileEntity entity = originalWorld.getTileEntity(new BlockPosition(pt.getBlockX(), pt.getBlockY(), pt.getBlockZ()));
        if (entity instanceof final Clearable clearable) {
            clearable.clear();
            return true;
        }
        return false;
    }
    
    @Override
    public Set<SideEffect> getSupportedSideEffects() {
        return Spigot_v1_16_R3.SUPPORTED_SIDE_EFFECTS;
    }
    
    @Override
    public BinaryTag toNativeBinary(final NBTBase foreign) {
        if (foreign == null) {
            return null;
        }
        if (foreign instanceof NBTTagCompound) {
            final Map<String, BinaryTag> values = new HashMap<String, BinaryTag>();
            final Set<String> foreignKeys = ((NBTTagCompound)foreign).getKeys();
            for (final String str : foreignKeys) {
                final NBTBase base = ((NBTTagCompound)foreign).get(str);
                values.put(str, this.toNativeBinary(base));
            }
            return CompoundBinaryTag.from(values);
        }
        if (foreign instanceof final NBTTagByte nbtTagByte) {
            return ByteBinaryTag.of(nbtTagByte.asByte());
        }
        if (foreign instanceof final NBTTagByteArray nbtTagByteArray) {
            return ByteArrayBinaryTag.of(nbtTagByteArray.getBytes());
        }
        if (foreign instanceof final NBTTagDouble nbtTagDouble) {
            return DoubleBinaryTag.of(nbtTagDouble.asDouble());
        }
        if (foreign instanceof final NBTTagFloat nbtTagFloat) {
            return FloatBinaryTag.of(nbtTagFloat.asFloat());
        }
        if (foreign instanceof final NBTTagInt nbtTagInt) {
            return IntBinaryTag.of(nbtTagInt.asInt());
        }
        if (foreign instanceof final NBTTagIntArray nbtTagIntArray) {
            return IntArrayBinaryTag.of(nbtTagIntArray.getInts());
        }
        if (foreign instanceof final NBTTagLongArray nbtTagLongArray) {
            return LongArrayBinaryTag.of(nbtTagLongArray.getLongs());
        }
        if (foreign instanceof final NBTTagList list) {
            try {
                return this.toNativeList(list);
            }
            catch (final Throwable e) {
                this.logger.log(Level.WARNING, "Failed to convert NBTTagList", e);
                return ListBinaryTag.empty();
            }
        }
        if (foreign instanceof final NBTTagLong nbtTagLong) {
            return LongBinaryTag.of(nbtTagLong.asLong());
        }
        if (foreign instanceof final NBTTagShort nbtTagShort) {
            return ShortBinaryTag.of(nbtTagShort.asShort());
        }
        if (foreign instanceof NBTTagString) {
            return StringBinaryTag.of(foreign.asString());
        }
        if (foreign instanceof NBTTagEnd) {
            return EndBinaryTag.get();
        }
        throw new IllegalArgumentException("Don't know how to make native " + foreign.getClass().getCanonicalName());
    }
    
    private ListBinaryTag toNativeList(final NBTTagList foreign) throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        final ListBinaryTag.Builder values = ListBinaryTag.builder();
        final List foreignList = (List)this.nbtListTagListField.get(foreign);
        for (int i = 0; i < foreign.size(); ++i) {
            final NBTBase element = foreignList.get(i);
            values.add(this.toNativeBinary(element));
        }
        return values.build();
    }
    
    @Override
    public NBTBase fromNativeBinary(final BinaryTag foreign) {
        if (foreign == null) {
            return null;
        }
        if (foreign instanceof CompoundBinaryTag) {
            final NBTTagCompound tag = new NBTTagCompound();
            for (final String key : ((CompoundBinaryTag)foreign).keySet()) {
                tag.set(key, this.fromNativeBinary(((CompoundBinaryTag)foreign).get(key)));
            }
            return (NBTBase)tag;
        }
        if (foreign instanceof final ByteBinaryTag byteBinaryTag) {
            return (NBTBase)NBTTagByte.a(byteBinaryTag.value());
        }
        if (foreign instanceof final ByteArrayBinaryTag byteArrayBinaryTag) {
            return (NBTBase)new NBTTagByteArray(byteArrayBinaryTag.value());
        }
        if (foreign instanceof final DoubleBinaryTag doubleBinaryTag) {
            return (NBTBase)NBTTagDouble.a(doubleBinaryTag.value());
        }
        if (foreign instanceof final FloatBinaryTag floatBinaryTag) {
            return (NBTBase)NBTTagFloat.a(floatBinaryTag.value());
        }
        if (foreign instanceof final IntBinaryTag intBinaryTag) {
            return (NBTBase)NBTTagInt.a(intBinaryTag.value());
        }
        if (foreign instanceof final IntArrayBinaryTag intArrayBinaryTag) {
            return (NBTBase)new NBTTagIntArray(intArrayBinaryTag.value());
        }
        if (foreign instanceof final LongArrayBinaryTag longArrayBinaryTag) {
            return (NBTBase)new NBTTagLongArray(longArrayBinaryTag.value());
        }
        if (foreign instanceof ListBinaryTag) {
            final NBTTagList tag2 = new NBTTagList();
            final ListBinaryTag foreignList = (ListBinaryTag)foreign;
            for (final BinaryTag t : foreignList) {
                tag2.add((Object)this.fromNativeBinary(t));
            }
            return (NBTBase)tag2;
        }
        if (foreign instanceof final LongBinaryTag longBinaryTag) {
            return (NBTBase)NBTTagLong.a(longBinaryTag.value());
        }
        if (foreign instanceof final ShortBinaryTag shortBinaryTag) {
            return (NBTBase)NBTTagShort.a(shortBinaryTag.value());
        }
        if (foreign instanceof final StringBinaryTag stringBinaryTag) {
            return (NBTBase)NBTTagString.a(stringBinaryTag.value());
        }
        if (foreign instanceof EndBinaryTag) {
            return (NBTBase)NBTTagEnd.b;
        }
        throw new IllegalArgumentException("Don't know how to make NMS " + foreign.getClass().getCanonicalName());
    }
    
    @Override
    public boolean supportsWatchdog() {
        return this.watchdog != null;
    }
    
    @Override
    public void tickWatchdog() {
        this.watchdog.tick();
    }
    
    static {
        SUPPORTED_SIDE_EFFECTS = (Set)Sets.immutableEnumSet((Enum)SideEffect.NEIGHBORS, (Enum[])new SideEffect[] { SideEffect.LIGHTING, SideEffect.VALIDATION, SideEffect.ENTITY_AI, SideEffect.EVENTS, SideEffect.UPDATE });
    }
    
    private static class MojangWatchdog implements Watchdog
    {
        private final DedicatedServer server;
        private final Field tickField;
        
        MojangWatchdog(final DedicatedServer server) throws NoSuchFieldException {
            this.server = server;
            final Field tickField = MinecraftServer.class.getDeclaredField("nextTick");
            tickField.setAccessible(true);
            this.tickField = tickField;
        }
        
        @Override
        public void tick() {
            try {
                this.tickField.set(this.server, SystemUtils.getMonotonicMillis());
            }
            catch (final IllegalAccessException ex) {}
        }
    }
    
    private static class NoOpWorldLoadListener implements WorldLoadListener
    {
        public void a(final ChunkCoordIntPair chunkCoordIntPair) {
        }
        
        public void a(final ChunkCoordIntPair chunkCoordIntPair, @Nullable final ChunkStatus chunkStatus) {
        }
        
        public void b() {
        }
        
        public void setChunkRadius(final int i) {
        }
    }
    
    private class SpigotWatchdog implements Watchdog
    {
        private final Field instanceField;
        private final Field lastTickField;
        
        SpigotWatchdog() throws NoSuchFieldException {
            final Field instanceField = WatchdogThread.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            this.instanceField = instanceField;
            final Field lastTickField = WatchdogThread.class.getDeclaredField("lastTick");
            lastTickField.setAccessible(true);
            this.lastTickField = lastTickField;
        }
        
        @Override
        public void tick() {
            try {
                final WatchdogThread instance = (WatchdogThread)this.instanceField.get(null);
                if ((long)this.lastTickField.get(instance) != 0L) {
                    WatchdogThread.tick();
                }
            }
            catch (final IllegalAccessException e) {
                Spigot_v1_16_R3.this.logger.log(Level.WARNING, "Failed to tick watchdog", e);
            }
        }
    }
}
