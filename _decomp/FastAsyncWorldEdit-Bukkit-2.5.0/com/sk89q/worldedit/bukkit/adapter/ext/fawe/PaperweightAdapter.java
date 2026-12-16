// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.ext.fawe;

import net.minecraft.SystemUtils;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.dedicated.DedicatedServer;
import org.spigotmc.WatchdogThread;
import com.google.common.collect.Sets;
import com.sk89q.worldedit.registry.state.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BlockStateInteger;
import com.sk89q.worldedit.registry.state.EnumProperty;
import com.sk89q.worldedit.registry.state.DirectionalProperty;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import net.minecraft.util.INamable;
import com.sk89q.worldedit.registry.state.BooleanProperty;
import net.minecraft.world.level.block.state.properties.BlockStateBoolean;
import com.mojang.datafixers.util.Either;
import com.sk89q.worldedit.util.nbt.EndBinaryTag;
import net.minecraft.nbt.NBTTagEnd;
import com.sk89q.worldedit.util.nbt.StringBinaryTag;
import net.minecraft.nbt.NBTTagString;
import com.sk89q.worldedit.util.nbt.ShortBinaryTag;
import net.minecraft.nbt.NBTTagShort;
import com.sk89q.worldedit.util.nbt.LongBinaryTag;
import net.minecraft.nbt.NBTTagLong;
import com.sk89q.worldedit.util.nbt.ListBinaryTag;
import java.util.logging.Level;
import net.minecraft.nbt.NBTTagList;
import com.sk89q.worldedit.util.nbt.LongArrayBinaryTag;
import net.minecraft.nbt.NBTTagLongArray;
import com.sk89q.worldedit.util.nbt.IntArrayBinaryTag;
import net.minecraft.nbt.NBTTagIntArray;
import com.sk89q.worldedit.util.nbt.IntBinaryTag;
import net.minecraft.nbt.NBTTagInt;
import com.sk89q.worldedit.util.nbt.FloatBinaryTag;
import net.minecraft.nbt.NBTTagFloat;
import com.sk89q.worldedit.util.nbt.DoubleBinaryTag;
import net.minecraft.nbt.NBTTagDouble;
import com.sk89q.worldedit.util.nbt.ByteArrayBinaryTag;
import net.minecraft.nbt.NBTTagByteArray;
import com.sk89q.worldedit.util.nbt.ByteBinaryTag;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.world.Clearable;
import java.lang.reflect.InvocationTargetException;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.ArrayList;
import com.sk89q.worldedit.WorldEditException;
import net.minecraft.world.level.chunk.BiomeStorage;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import java.util.Objects;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_17_R1_2.PaperweightFaweAdapter;
import net.minecraft.world.level.chunk.IChunkAccess;
import net.minecraft.world.level.ChunkCoordIntPair;
import java.util.HashMap;
import java.util.function.Predicate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import com.google.common.util.concurrent.Futures;
import net.minecraft.util.thread.IAsyncTaskHandler;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.biome.BiomeType;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.world.level.levelgen.GeneratorSettings;
import java.nio.file.Path;
import org.bukkit.generator.ChunkGenerator;
import com.sk89q.worldedit.util.io.file.SafeFiles;
import java.util.List;
import net.minecraft.server.level.progress.WorldLoadListener;
import net.minecraft.world.level.storage.IWorldDataServer;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.level.dimension.WorldDimension;
import com.mojang.serialization.Lifecycle;
import net.minecraft.world.level.WorldSettings;
import java.util.OptionalLong;
import net.minecraft.world.level.storage.WorldDataServer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.Convertable;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import net.minecraft.world.level.IWorldReader;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.context.ItemActionContext;
import net.minecraft.world.phys.MovingObjectPositionBlock;
import net.minecraft.core.BaseBlockPosition;
import net.minecraft.world.phys.Vec3D;
import net.minecraft.world.EnumHand;
import java.util.concurrent.ExecutionException;
import com.sk89q.worldedit.blocks.BaseItem;
import net.minecraft.world.level.IMaterial;
import org.bukkit.inventory.ItemStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutEntityStatus;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.entity.Player;
import java.util.TreeMap;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.jnbt.CompoundTag;
import org.bukkit.event.entity.CreatureSpawnEvent;
import com.sk89q.worldedit.internal.Constants;
import com.sk89q.jnbt.Tag;
import com.sk89q.worldedit.util.concurrency.LazyReference;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import com.sk89q.worldedit.entity.BaseEntity;
import java.util.Iterator;
import net.minecraft.world.level.block.state.properties.BlockStateEnum;
import net.minecraft.world.level.block.state.properties.BlockStateDirection;
import net.minecraft.core.EnumDirection;
import com.sk89q.worldedit.util.Direction;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.world.block.BaseBlock;
import net.minecraft.world.level.chunk.Chunk;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import com.google.common.base.Preconditions;
import org.bukkit.Location;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockTypes;
import net.minecraft.world.level.block.state.BlockStateList;
import com.sk89q.worldedit.world.block.BlockState;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.block.Blocks;
import org.bukkit.craftbukkit.v1_17_R1.block.data.CraftBlockData;
import java.util.OptionalInt;
import org.bukkit.block.data.BlockData;
import net.minecraft.world.item.Item;
import com.sk89q.worldedit.world.item.ItemType;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.IRegistry;
import net.minecraft.world.level.block.Block;
import com.sk89q.worldedit.world.block.BlockType;
import javax.annotation.Nullable;
import net.minecraft.world.level.World;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import com.sk89q.worldedit.world.DataFixer;
import org.spigotmc.SpigotConfig;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import com.sk89q.worldedit.bukkit.adapter.Refraction;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.server.level.ChunkProviderServer;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftMagicNumbers;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_17_R1.CraftServer;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import net.minecraft.server.level.WorldServer;
import com.sk89q.worldedit.registry.state.Property;
import net.minecraft.world.level.block.state.properties.IBlockState;
import com.google.common.cache.LoadingCache;
import com.sk89q.worldedit.extension.platform.Watchdog;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.util.logging.Logger;
import net.minecraft.nbt.NBTBase;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;

public final class PaperweightAdapter implements BukkitImplAdapter<NBTBase>
{
    private final Logger LOGGER;
    private final Field worldsField;
    private final Method getChunkFutureMainThreadMethod;
    private final Field mainThreadProcessorField;
    private final Watchdog watchdog;
    private static final LoadingCache<IBlockState, Property<?>> PROPERTY_CACHE;
    private final LoadingCache<WorldServer, PaperweightFakePlayer> fakePlayers;
    private static final Set<SideEffect> SUPPORTED_SIDE_EFFECTS;
    
    public PaperweightAdapter() throws NoSuchFieldException, NoSuchMethodException {
        this.LOGGER = Logger.getLogger(this.getClass().getCanonicalName());
        this.fakePlayers = (LoadingCache<WorldServer, PaperweightFakePlayer>)CacheBuilder.newBuilder().weakKeys().softValues().build(CacheLoader.from(PaperweightFakePlayer::new));
        CraftServer.class.cast(Bukkit.getServer());
        final int dataVersion = CraftMagicNumbers.INSTANCE.getDataVersion();
        if (dataVersion != 2730) {
            throw new UnsupportedClassVersionError("Not 1.17.1!");
        }
        (this.worldsField = CraftServer.class.getDeclaredField("worlds")).setAccessible(true);
        (this.getChunkFutureMainThreadMethod = ChunkProviderServer.class.getDeclaredMethod("getChunkFutureMainThread", Integer.TYPE, Integer.TYPE, ChunkStatus.class, Boolean.TYPE)).setAccessible(true);
        (this.mainThreadProcessorField = ChunkProviderServer.class.getDeclaredField(Refraction.pickName("mainThreadProcessor", "h"))).setAccessible(true);
        new PaperweightDataConverters(CraftMagicNumbers.INSTANCE.getDataVersion(), this).build(ForkJoinPool.commonPool());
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
    
    @Override
    public DataFixer getDataFixer() {
        return PaperweightDataConverters.INSTANCE;
    }
    
    static void readTagIntoTileEntity(final NBTTagCompound tag, final TileEntity tileEntity) {
        tileEntity.load(tag);
        tileEntity.update();
    }
    
    private static void readTileEntityIntoTag(final TileEntity tileEntity, final NBTTagCompound tag) {
        tileEntity.save(tag);
    }
    
    private static String getEntityId(final Entity entity) {
        return EntityTypes.getName(entity.getEntityType()).toString();
    }
    
    @Nullable
    private static Entity createEntityFromId(final String id, final World world) {
        return EntityTypes.a(id).map(t -> t.a(world)).orElse(null);
    }
    
    private static void readTagIntoEntity(final NBTTagCompound tag, final Entity entity) {
        entity.load(tag);
    }
    
    private static void readEntityIntoTag(final Entity entity, final NBTTagCompound tag) {
        entity.e(tag);
    }
    
    private static Block getBlockFromType(final BlockType blockType) {
        return (Block)IRegistry.W.get(MinecraftKey.a(blockType.getId()));
    }
    
    private static Item getItemFromType(final ItemType itemType) {
        return (Item)IRegistry.Z.get(MinecraftKey.a(itemType.getId()));
    }
    
    @Override
    public OptionalInt getInternalBlockStateId(final BlockData data) {
        final IBlockData state = ((CraftBlockData)data).getState();
        final int combinedId = Block.getCombinedId(state);
        return (combinedId == 0 && state.getBlock() != Blocks.a) ? OptionalInt.empty() : OptionalInt.of(combinedId);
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
    
    @Deprecated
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
        final TileEntity te = chunk.getTileEntity(blockPos);
        if (te != null) {
            final NBTTagCompound tag = te.save(new NBTTagCompound());
            return state.toBaseBlock((CompoundBinaryTag)this.toNativeBinary((NBTBase)tag));
        }
        return state.toBaseBlock();
    }
    
    @Override
    public WorldNativeAccess<?, ?, ?> createWorldNativeAccess(final org.bukkit.World world) {
        return new PaperweightWorldNativeAccess(this, new WeakReference<WorldServer>(((CraftWorld)world).getHandle()));
    }
    
    private static EnumDirection adapt(final Direction face) {
        switch (face) {
            case NORTH: {
                return EnumDirection.c;
            }
            case SOUTH: {
                return EnumDirection.d;
            }
            case WEST: {
                return EnumDirection.e;
            }
            case EAST: {
                return EnumDirection.f;
            }
            case DOWN: {
                return EnumDirection.a;
            }
            default: {
                return EnumDirection.b;
            }
        }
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
                value = ((BlockStateEnum)property).b(enumName).orElseThrow(() -> new IllegalStateException("Enum property " + property.getName() + " does not contain " + enumName));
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
        final NBTTagCompound tag = new NBTTagCompound();
        readEntityIntoTag(mcEntity, tag);
        return new BaseEntity(com.sk89q.worldedit.world.entity.EntityTypes.get(id), LazyReference.from(() -> this.toNativeBinary((NBTBase)tag)));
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
            final CompoundTag nativeTag = state.getNbtData();
            if (nativeTag != null) {
                final NBTTagCompound tag = ((BukkitImplAdapter<NBTTagCompound>)this).fromNative(nativeTag);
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
        return TranslatableComponent.of(getBlockFromType(blockType).h());
    }
    
    @Override
    public Component getRichItemName(final ItemType itemType) {
        return TranslatableComponent.of(getItemFromType(itemType).getName());
    }
    
    @Override
    public Component getRichItemName(final BaseItemStack itemStack) {
        return TranslatableComponent.of(CraftItemStack.asNMSCopy(BukkitAdapter.adapt(itemStack)).n());
    }
    
    @Override
    public Map<String, ? extends Property<?>> getProperties(final BlockType blockType) {
        final Map<String, Property<?>> properties = new TreeMap<String, Property<?>>();
        final Block block = getBlockFromType(blockType);
        final BlockStateList<Block, IBlockData> blockStateList = (BlockStateList<Block, IBlockData>)block.getStates();
        for (final IBlockState state : blockStateList.d()) {
            final Property<?> property = (Property<?>)PaperweightAdapter.PROPERTY_CACHE.getUnchecked((Object)state);
            properties.put(property.getName(), property);
        }
        return properties;
    }
    
    @Override
    public void sendFakeNBT(final Player player, final BlockVector3 pos, final CompoundBinaryTag nbtData) {
    }
    
    @Override
    public void sendFakeOP(final Player player) {
        ((CraftPlayer)player).getHandle().networkManager.sendPacket((Packet)new PacketPlayOutEntityStatus((Entity)((CraftPlayer)player).getHandle(), (byte)28));
    }
    
    @Override
    public ItemStack adapt(final BaseItemStack item) {
        final net.minecraft.world.item.ItemStack stack = new net.minecraft.world.item.ItemStack((IMaterial)IRegistry.Z.get(MinecraftKey.a(item.getType().getId())), item.getAmount());
        stack.setTag((NBTTagCompound)((BukkitImplAdapter<NBTTagCompound>)this).fromNative(item.getNbtData()));
        return (ItemStack)CraftItemStack.asCraftMirror(stack);
    }
    
    @Override
    public BaseItemStack adapt(final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack nmsStack = CraftItemStack.asNMSCopy(itemStack);
        final BaseItemStack weStack = new BaseItemStack(BukkitAdapter.asItemType(itemStack.getType()), itemStack.getAmount());
        weStack.setNbtData((CompoundTag)this.toNative((NBTBase)nmsStack.getTag()));
        return weStack;
    }
    
    @Override
    public boolean simulateItemUse(final org.bukkit.World world, final BlockVector3 position, final BaseItem item, final Direction face) {
        final CraftWorld craftWorld = (CraftWorld)world;
        final WorldServer worldServer = craftWorld.getHandle();
        final net.minecraft.world.item.ItemStack stack = CraftItemStack.asNMSCopy(BukkitAdapter.adapt((item instanceof BaseItemStack) ? ((BaseItemStack)item) : new BaseItemStack(item.getType(), item.getNbtData(), 1)));
        stack.setTag((NBTTagCompound)((BukkitImplAdapter<NBTTagCompound>)this).fromNative(item.getNbtData()));
        PaperweightFakePlayer fakePlayer;
        try {
            fakePlayer = (PaperweightFakePlayer)this.fakePlayers.get((Object)worldServer);
        }
        catch (final ExecutionException ignored) {
            return false;
        }
        fakePlayer.a(EnumHand.a, stack);
        fakePlayer.setLocation((double)position.getBlockX(), (double)position.getBlockY(), (double)position.getBlockZ(), (float)face.toVector().toYaw(), (float)face.toVector().toPitch());
        final BlockPosition blockPos = new BlockPosition(position.getBlockX(), position.getBlockY(), position.getBlockZ());
        final Vec3D blockVec = Vec3D.b((BaseBlockPosition)blockPos);
        final EnumDirection enumFacing = adapt(face);
        final MovingObjectPositionBlock rayTrace = new MovingObjectPositionBlock(blockVec, enumFacing, blockPos, false);
        final ItemActionContext context = new ItemActionContext((EntityHuman)fakePlayer, EnumHand.a, rayTrace);
        EnumInteractionResult result = stack.placeItem(context, EnumHand.a);
        if (result != EnumInteractionResult.a) {
            if (worldServer.getType(blockPos).interact((World)worldServer, (EntityHuman)fakePlayer, EnumHand.a, rayTrace).a()) {
                result = EnumInteractionResult.a;
            }
            else {
                result = stack.getItem().a((World)worldServer, (EntityHuman)fakePlayer, EnumHand.a).a();
            }
        }
        return result == EnumInteractionResult.a;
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
        final Path tempDir = Files.createTempDirectory("FastAsyncWorldEditWorldGen", (FileAttribute<?>[])new FileAttribute[0]);
        final Convertable levelStorage = Convertable.a(tempDir);
        final ResourceKey<WorldDimension> worldDimKey = this.getWorldDimKey(env);
        try (final Convertable.ConversionSession session = levelStorage.c("faweregentempworld", (ResourceKey)worldDimKey)) {
            final WorldServer originalWorld = ((CraftWorld)bukkitWorld).getHandle();
            final WorldDataServer levelProperties = (WorldDataServer)originalWorld.getMinecraftServer().getSaveData().H();
            final GeneratorSettings originalOpts = levelProperties.getGeneratorSettings();
            final long seed = options.getSeed().orElse(originalWorld.getSeed());
            final GeneratorSettings newOpts = options.getSeed().isPresent() ? originalOpts.a(levelProperties.isHardcore(), OptionalLong.of(seed)) : originalOpts;
            final WorldSettings newWorldSettings = new WorldSettings("faweregentempworld", levelProperties.e.getGameType(), levelProperties.e.isHardcore(), levelProperties.e.getDifficulty(), levelProperties.e.e(), levelProperties.e.getGameRules(), levelProperties.e.g());
            final WorldDataServer newWorldData = new WorldDataServer(newWorldSettings, newOpts, Lifecycle.stable());
            final WorldServer freshWorld = new WorldServer(originalWorld.getMinecraftServer(), originalWorld.getMinecraftServer().az, session, (IWorldDataServer)newWorldData, originalWorld.getDimensionKey(), originalWorld.getDimensionManager(), (WorldLoadListener)new NoOpWorldLoadListener(), ((WorldDimension)newOpts.d().a((ResourceKey)worldDimKey)).c(), originalWorld.isDebugWorld(), seed, (List)ImmutableList.of(), false, env, gen, bukkitWorld.getBiomeProvider());
            try {
                this.regenForWorld(region, extent, freshWorld, options);
            }
            finally {
                freshWorld.getChunkProvider().close(false);
            }
        }
        finally {
            try {
                final Map<String, org.bukkit.World> map = (Map<String, org.bukkit.World>)this.worldsField.get(Bukkit.getServer());
                map.remove("faweregentempworld");
            }
            catch (final IllegalAccessException ex) {}
            SafeFiles.tryHardToDeleteDir(tempDir);
        }
    }
    
    private BiomeType adapt(final WorldServer serverWorld, final BiomeBase origBiome) {
        final MinecraftKey key = serverWorld.t().d(IRegistry.aO).getKey((Object)origBiome);
        if (key == null) {
            return null;
        }
        return BiomeTypes.get(key.toString());
    }
    
    private void regenForWorld(final Region region, final Extent extent, final WorldServer serverWorld, final RegenOptions options) throws WorldEditException {
        final List<CompletableFuture<IChunkAccess>> chunkLoadings = this.submitChunkLoadTasks(region, serverWorld);
        IAsyncTaskHandler<Runnable> executor;
        try {
            executor = (IAsyncTaskHandler<Runnable>)this.mainThreadProcessorField.get(serverWorld.getChunkProvider());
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
            BlockStateHolder<?> state = ((PaperweightFaweAdapter)WorldEditPlugin.getInstance().getBukkitImplAdapter()).adapt(blockData);
            Objects.requireNonNull(state);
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
                chunkLoadings.add(((CompletableFuture)this.getChunkFutureMainThreadMethod.invoke(chunkManager, chunk.getX(), chunk.getZ(), ChunkStatus.i, true)).thenApply(either -> either.left().orElse(null)));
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
                return (ResourceKey<WorldDimension>)WorldDimension.c;
            }
            case THE_END: {
                return (ResourceKey<WorldDimension>)WorldDimension.d;
            }
            default: {
                return (ResourceKey<WorldDimension>)WorldDimension.b;
            }
        }
    }
    
    @Override
    public Set<SideEffect> getSupportedSideEffects() {
        return PaperweightAdapter.SUPPORTED_SIDE_EFFECTS;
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
                this.LOGGER.log(Level.WARNING, "Failed to convert net.minecraft.nbt.ListTag", e);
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
    
    private ListBinaryTag toNativeList(final NBTTagList foreign) throws SecurityException, IllegalArgumentException {
        final ListBinaryTag.Builder<BinaryTag> values = ListBinaryTag.builder();
        for (final NBTBase tag : foreign) {
            values.add(this.toNativeBinary(tag));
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
        if (foreign instanceof final ListBinaryTag foreignList) {
            final NBTTagList tag2 = new NBTTagList();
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
        PROPERTY_CACHE = CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<IBlockState, Property<?>>() {
            public Property<?> load(final IBlockState state) throws Exception {
                if (state instanceof BlockStateBoolean) {
                    return new BooleanProperty(state.getName(), (List<Boolean>)ImmutableList.copyOf(state.getValues()));
                }
                if (state instanceof BlockStateDirection) {
                    return new DirectionalProperty(state.getName(), (List<Direction>)state.getValues().stream().map(e -> Direction.valueOf(((INamable)e).getName().toUpperCase(Locale.ROOT))).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
                }
                if (state instanceof BlockStateEnum) {
                    return new EnumProperty(state.getName(), (List<String>)state.getValues().stream().map(e -> ((INamable)e).getName()).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
                }
                if (state instanceof BlockStateInteger) {
                    return new IntegerProperty(state.getName(), (List<Integer>)ImmutableList.copyOf(state.getValues()));
                }
                throw new IllegalArgumentException("FastAsyncWorldEdit needs an update to support " + state.getClass().getSimpleName());
            }
        });
        SUPPORTED_SIDE_EFFECTS = (Set)Sets.immutableEnumSet((Enum)SideEffect.NEIGHBORS, (Enum[])new SideEffect[] { SideEffect.LIGHTING, SideEffect.VALIDATION, SideEffect.ENTITY_AI, SideEffect.EVENTS, SideEffect.UPDATE });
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
                PaperweightAdapter.this.LOGGER.log(Level.WARNING, "Failed to tick watchdog", e);
            }
        }
    }
    
    private static class MojangWatchdog implements Watchdog
    {
        private final DedicatedServer server;
        private final Field tickField;
        
        MojangWatchdog(final DedicatedServer server) throws NoSuchFieldException {
            this.server = server;
            final Field tickField = MinecraftServer.class.getDeclaredField(Refraction.pickName("nextTickTime", "ao"));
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
        public void a(final ChunkCoordIntPair spawnPos) {
        }
        
        public void a(final ChunkCoordIntPair pos, @Nullable final ChunkStatus status) {
        }
        
        public void a() {
        }
        
        public void b() {
        }
        
        public void setChunkRadius(final int radius) {
        }
    }
}
