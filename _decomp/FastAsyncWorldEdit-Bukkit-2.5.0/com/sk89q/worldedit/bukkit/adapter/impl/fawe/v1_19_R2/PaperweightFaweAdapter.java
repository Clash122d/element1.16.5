// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.lang.reflect.InvocationTargetException;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.bukkit.adapter.NMSRelighterFactory;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;
import org.bukkit.craftbukkit.v1_19_R2.util.CraftNamespacedKey;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_19_R2.CraftServer;
import net.minecraft.core.IRegistryWritable;
import org.bukkit.NamespacedKey;
import net.minecraft.core.IRegistry;
import net.minecraft.world.level.biome.BiomeBase;
import net.minecraft.server.MinecraftServer;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2.regen.PaperweightRegen;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.v1_19_R2.nbt.PaperweightLazyCompoundTag;
import java.util.Iterator;
import org.bukkit.Material;
import com.fastasyncworldedit.core.util.TaskManager;
import org.bukkit.craftbukkit.v1_19_R2.block.CraftBlockState;
import org.bukkit.TreeType;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.TreeGenerator;
import org.bukkit.craftbukkit.v1_19_R2.inventory.CraftItemStack;
import com.sk89q.jnbt.Tag;
import net.minecraft.world.level.IMaterial;
import org.bukkit.inventory.ItemStack;
import net.minecraft.world.level.IBlockAccess;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.math.BlockVector3;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.network.protocol.Packet;
import com.fastasyncworldedit.core.FaweCache;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftPlayer;
import java.util.stream.Stream;
import com.fastasyncworldedit.core.queue.implementation.packet.ChunkPacket;
import org.bukkit.entity.Player;
import org.bukkit.block.data.BlockData;
import java.util.OptionalInt;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.function.Supplier;
import com.sk89q.worldedit.world.entity.EntityType;
import com.fastasyncworldedit.core.entity.LazyBaseEntity;
import com.sk89q.worldedit.util.nbt.StringBinaryTag;
import com.fastasyncworldedit.core.util.NbtUtils;
import org.bukkit.craftbukkit.v1_19_R2.entity.CraftEntity;
import com.sk89q.worldedit.entity.BaseEntity;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import net.minecraft.world.level.chunk.ChunkSection;
import net.minecraft.world.level.World;
import net.minecraft.nbt.NBTTagInt;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.blocks.TileEntityBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.craftbukkit.v1_19_R2.CraftChunk;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import net.minecraft.world.level.block.entity.TileEntity;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.world.block.BaseBlock;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.server.level.WorldServer;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import net.minecraft.core.BlockPosition;
import org.bukkit.craftbukkit.v1_19_R2.CraftWorld;
import com.google.common.base.Preconditions;
import org.bukkit.Location;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.world.level.block.state.IBlockData;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_19_R2.block.data.CraftBlockData;
import com.sk89q.worldedit.world.registry.BlockMaterial;
import com.sk89q.worldedit.world.block.BlockType;
import java.lang.reflect.Field;
import com.sk89q.worldedit.world.block.BlockState;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import com.sk89q.worldedit.registry.state.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BlockStateInteger;
import com.sk89q.worldedit.registry.state.EnumProperty;
import net.minecraft.world.level.block.state.properties.BlockStateEnum;
import com.sk89q.worldedit.registry.state.DirectionalProperty;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.util.Direction;
import net.minecraft.util.INamable;
import net.minecraft.world.level.block.state.properties.BlockStateDirection;
import com.sk89q.worldedit.registry.state.BooleanProperty;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.level.block.state.properties.BlockStateBoolean;
import net.minecraft.world.level.block.state.properties.IBlockState;
import net.minecraft.world.level.block.state.properties.BlockProperties;
import java.util.HashMap;
import net.minecraft.world.level.block.Block;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Entity;
import com.sk89q.worldedit.registry.state.Property;
import java.util.List;
import java.util.Map;
import com.sk89q.worldedit.bukkit.adapter.ext.fawe.v1_19_R2.PaperweightAdapter;
import java.lang.reflect.Method;
import org.apache.logging.log4j.Logger;
import net.minecraft.nbt.NBTBase;
import com.fastasyncworldedit.bukkit.adapter.IDelegateBukkitImplAdapter;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;

public final class PaperweightFaweAdapter extends CachedBukkitAdapter implements IDelegateBukkitImplAdapter<NBTBase>
{
    private static final Logger LOGGER;
    private static Method CHUNK_HOLDER_WAS_ACCESSIBLE_SINCE_LAST_SAVE;
    private final PaperweightAdapter parent;
    private final PaperweightMapChunkUtil mapUtil;
    private char[] ibdToStateOrdinal;
    private int[] ordinalToIbdID;
    private boolean initialised;
    private Map<String, List<Property<?>>> allBlockProperties;
    
    public PaperweightFaweAdapter() throws NoSuchFieldException, NoSuchMethodException {
        this.mapUtil = new PaperweightMapChunkUtil();
        this.ibdToStateOrdinal = null;
        this.ordinalToIbdID = null;
        this.initialised = false;
        this.allBlockProperties = null;
        this.parent = new PaperweightAdapter();
    }
    
    @Nullable
    private static String getEntityId(final Entity entity) {
        final MinecraftKey resourceLocation = EntityTypes.a(entity.ag());
        return (resourceLocation == null) ? null : resourceLocation.toString();
    }
    
    private static void readEntityIntoTag(final Entity entity, final NBTTagCompound compoundTag) {
        entity.e(compoundTag);
    }
    
    @Override
    public BukkitImplAdapter<NBTBase> getParent() {
        return this.parent;
    }
    
    private synchronized boolean init() {
        if (this.ibdToStateOrdinal != null && this.ibdToStateOrdinal[1] != '\0') {
            return false;
        }
        this.ibdToStateOrdinal = new char[BlockTypesCache.states.length];
        this.ordinalToIbdID = new int[this.ibdToStateOrdinal.length];
        for (int i = 0; i < this.ibdToStateOrdinal.length; ++i) {
            final BlockState blockState = BlockTypesCache.states[i];
            final PaperweightBlockMaterial material = (PaperweightBlockMaterial)blockState.getMaterial();
            final int id = Block.o.a((Object)material.getState());
            final char ordinal = blockState.getOrdinalChar();
            this.ibdToStateOrdinal[id] = ordinal;
            this.ordinalToIbdID[ordinal] = id;
        }
        final Map<String, List<Property<?>>> properties = new HashMap<String, List<Property<?>>>();
        try {
            for (final Field field : BlockProperties.class.getDeclaredFields()) {
                final Object obj = field.get(null);
                if (obj instanceof IBlockState) {
                    final IBlockState<?> state = (IBlockState<?>)obj;
                    Property<?> property;
                    if (state instanceof BlockStateBoolean) {
                        property = new BooleanProperty(state.f(), (List<Boolean>)ImmutableList.copyOf(state.a()));
                    }
                    else if (state instanceof BlockStateDirection) {
                        final IllegalAccessException e;
                        property = new DirectionalProperty(state.f(), (List<Direction>)state.a().stream().map(e -> Direction.valueOf(((INamable)e).c().toUpperCase())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                    }
                    else if (state instanceof BlockStateEnum) {
                        final IllegalAccessException e;
                        property = new EnumProperty(state.f(), (List<String>)state.a().stream().map(e -> ((INamable)e).c()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                    }
                    else {
                        if (!(state instanceof BlockStateInteger)) {
                            throw new IllegalArgumentException("FastAsyncWorldEdit needs an update to support " + state.getClass().getSimpleName());
                        }
                        property = new IntegerProperty(state.f(), (List<Integer>)ImmutableList.copyOf(state.a()));
                    }
                    properties.compute(property.getName().toLowerCase(Locale.ROOT), (k, v) -> {
                        if (v == null) {
                            v = new ArrayList((Collection<? extends E>)Collections.singletonList(property));
                        }
                        else {
                            v.add(property);
                        }
                        return v;
                    });
                }
            }
        }
        catch (final IllegalAccessException e) {
            e.printStackTrace();
        }
        finally {
            this.allBlockProperties = (Map<String, List<Property<?>>>)ImmutableMap.copyOf((Map)properties);
        }
        return this.initialised = true;
    }
    
    @Override
    public BlockMaterial getMaterial(final BlockType blockType) {
        final Block block = this.getBlock(blockType);
        return new PaperweightBlockMaterial(block);
    }
    
    @Override
    public synchronized BlockMaterial getMaterial(final BlockState state) {
        final IBlockData blockState = ((CraftBlockData)Bukkit.createBlockData(state.getAsString())).getState();
        return new PaperweightBlockMaterial(blockState.b(), blockState);
    }
    
    public Block getBlock(final BlockType blockType) {
        return (Block)DedicatedServer.getServer().aW().d(Registries.e).a(new MinecraftKey(blockType.getNamespace(), blockType.getResource()));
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
        final Chunk chunk = handle.d(x >> 4, z >> 4);
        final BlockPosition blockPos = new BlockPosition(x, y, z);
        final IBlockData blockData = chunk.a_(blockPos);
        BlockState state = this.adapt(blockData);
        if (state == null) {
            final org.bukkit.block.Block bukkitBlock = location.getBlock();
            state = BukkitAdapter.adapt(bukkitBlock.getBlockData());
        }
        return state;
    }
    
    @Override
    public BaseBlock getFullBlock(final Location location) {
        Preconditions.checkNotNull((Object)location);
        final CraftWorld craftWorld = (CraftWorld)location.getWorld();
        final int x = location.getBlockX();
        final int y = location.getBlockY();
        final int z = location.getBlockZ();
        final WorldServer handle = craftWorld.getHandle();
        final Chunk chunk = handle.d(x >> 4, z >> 4);
        final BlockPosition blockPos = new BlockPosition(x, y, z);
        final IBlockData blockData = chunk.a_(blockPos);
        BlockState state = this.adapt(blockData);
        if (state == null) {
            final org.bukkit.block.Block bukkitBlock = location.getBlock();
            state = BukkitAdapter.adapt(bukkitBlock.getBlockData());
        }
        if (state.getBlockType().getMaterial().hasContainer()) {
            final TileEntity blockEntity = chunk.a(blockPos, Chunk.EnumTileEntityState.c);
            if (blockEntity != null) {
                final NBTTagCompound tag = blockEntity.n();
                return state.toBaseBlock((CompoundBinaryTag)this.toNativeBinary((NBTBase)tag));
            }
        }
        return state.toBaseBlock();
    }
    
    @Override
    public Set<SideEffect> getSupportedSideEffects() {
        return SideEffectSet.defaults().getSideEffectsToApply();
    }
    
    public boolean setBlock(final org.bukkit.Chunk chunk, final int x, final int y, final int z, final BlockStateHolder state, final boolean update) {
        final CraftChunk craftChunk = (CraftChunk)chunk;
        final Chunk levelChunk = craftChunk.getHandle();
        final World level = levelChunk.D();
        final BlockPosition blockPos = new BlockPosition(x, y, z);
        final IBlockData blockState = ((PaperweightBlockMaterial)state.getMaterial()).getState();
        final ChunkSection[] levelChunkSections = levelChunk.d();
        final int y2 = y >> 4;
        final ChunkSection section = levelChunkSections[y2];
        IBlockData existing;
        if (section == null) {
            existing = ((PaperweightBlockMaterial)BlockTypes.AIR.getDefaultState().getMaterial()).getState();
        }
        else {
            existing = section.a(x & 0xF, y & 0xF, z & 0xF);
        }
        levelChunk.d(blockPos);
        final CompoundBinaryTag compoundTag = (state instanceof BaseBlock) ? state.getNbt() : null;
        if (compoundTag != null || existing instanceof TileEntityBlock) {
            level.a(blockPos, blockState, 0);
            if (compoundTag != null) {
                final TileEntity blockEntity = level.c_(blockPos);
                if (blockEntity != null) {
                    final NBTTagCompound tag = ((IDelegateBukkitImplAdapter<NBTTagCompound>)this).fromNativeBinary(compoundTag);
                    tag.a("x", (NBTBase)NBTTagInt.a(x));
                    tag.a("y", (NBTBase)NBTTagInt.a(y));
                    tag.a("z", (NBTBase)NBTTagInt.a(z));
                    blockEntity.a(tag);
                }
            }
        }
        else {
            if (existing == blockState) {
                return true;
            }
            levelChunk.a(blockPos, blockState, false);
        }
        if (update) {
            level.getMinecraftWorld().a(blockPos, existing, blockState, 0);
        }
        return true;
    }
    
    @Override
    public WorldNativeAccess<?, ?, ?> createWorldNativeAccess(final org.bukkit.World world) {
        return new PaperweightFaweWorldNativeAccess(this, new WeakReference<World>((World)((CraftWorld)world).getHandle()));
    }
    
    @Override
    public BaseEntity getEntity(final org.bukkit.entity.Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        final CraftEntity craftEntity = (CraftEntity)entity;
        final Entity mcEntity = craftEntity.getHandle();
        final String id = getEntityId(mcEntity);
        if (id != null) {
            final EntityType type = com.sk89q.worldedit.world.entity.EntityTypes.get(id);
            final Supplier<CompoundBinaryTag> saveTag = () -> {
                final NBTTagCompound minecraftTag = new NBTTagCompound();
                readEntityIntoTag(mcEntity, minecraftTag);
                final CompoundBinaryTag tag = (CompoundBinaryTag)this.toNativeBinary((NBTBase)minecraftTag);
                final Map<String, BinaryTag> tags = NbtUtils.getCompoundBinaryTagValues(tag);
                tags.put("Id", StringBinaryTag.of(id));
                return CompoundBinaryTag.from(tags);
            };
            return new LazyBaseEntity(type, saveTag);
        }
        return null;
    }
    
    @Override
    public Component getRichBlockName(final BlockType blockType) {
        return this.parent.getRichBlockName(blockType);
    }
    
    @Override
    public Component getRichItemName(final ItemType itemType) {
        return this.parent.getRichItemName(itemType);
    }
    
    @Override
    public Component getRichItemName(final BaseItemStack itemStack) {
        return this.parent.getRichItemName(itemStack);
    }
    
    @Override
    public OptionalInt getInternalBlockStateId(final BlockState state) {
        final PaperweightBlockMaterial material = (PaperweightBlockMaterial)state.getMaterial();
        final IBlockData mcState = material.getCraftBlockData().getState();
        return OptionalInt.of(Block.o.a((Object)mcState));
    }
    
    @Override
    public BlockState adapt(final BlockData blockData) {
        final CraftBlockData cbd = (CraftBlockData)blockData;
        final IBlockData ibd = cbd.getState();
        return this.adapt(ibd);
    }
    
    public BlockState adapt(final IBlockData blockState) {
        return BlockTypesCache.states[this.adaptToChar(blockState)];
    }
    
    public char adaptToChar(final IBlockData blockState) {
        final int id = Block.o.a((Object)blockState);
        if (this.initialised) {
            return this.ibdToStateOrdinal[id];
        }
        synchronized (this) {
            if (this.initialised) {
                return this.ibdToStateOrdinal[id];
            }
            try {
                this.init();
                return this.ibdToStateOrdinal[id];
            }
            catch (final ArrayIndexOutOfBoundsException e1) {
                PaperweightFaweAdapter.LOGGER.error("Attempted to convert {} with ID {} to char. ibdToStateOrdinal length: {}. Defaulting to air!", (Object)blockState.b(), (Object)Block.o.a((Object)blockState), (Object)this.ibdToStateOrdinal.length, (Object)e1);
                return '\u0001';
            }
        }
    }
    
    public char ibdIDToOrdinal(final int id) {
        if (this.initialised) {
            return this.ibdToStateOrdinal[id];
        }
        synchronized (this) {
            if (this.initialised) {
                return this.ibdToStateOrdinal[id];
            }
            this.init();
            return this.ibdToStateOrdinal[id];
        }
    }
    
    public char[] getIbdToStateOrdinal() {
        if (this.initialised) {
            return this.ibdToStateOrdinal;
        }
        synchronized (this) {
            if (this.initialised) {
                return this.ibdToStateOrdinal;
            }
            this.init();
            return this.ibdToStateOrdinal;
        }
    }
    
    public int ordinalToIbdID(final char ordinal) {
        if (this.initialised) {
            return this.ordinalToIbdID[ordinal];
        }
        synchronized (this) {
            if (this.initialised) {
                return this.ordinalToIbdID[ordinal];
            }
            this.init();
            return this.ordinalToIbdID[ordinal];
        }
    }
    
    public int[] getOrdinalToIbdID() {
        if (this.initialised) {
            return this.ordinalToIbdID;
        }
        synchronized (this) {
            if (this.initialised) {
                return this.ordinalToIbdID;
            }
            this.init();
            return this.ordinalToIbdID;
        }
    }
    
    @Override
    public <B extends BlockStateHolder<B>> BlockData adapt(final B state) {
        final PaperweightBlockMaterial material = (PaperweightBlockMaterial)state.getMaterial();
        return (BlockData)material.getCraftBlockData();
    }
    
    @Override
    public void sendFakeChunk(final org.bukkit.World world, final Player player, final ChunkPacket chunkPacket) {
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final PlayerChunk map = PaperweightPlatformAdapter.getPlayerChunk(nmsWorld, chunkPacket.getChunkX(), chunkPacket.getChunkZ());
        if (map != null && this.wasAccessibleSinceLastSave(map)) {
            final boolean flag = false;
            final Stream<EntityPlayer> stream = Stream.empty();
            final EntityPlayer checkPlayer = (player == null) ? null : ((CraftPlayer)player).getHandle();
            stream.filter(entityPlayer -> checkPlayer == null || entityPlayer == checkPlayer).forEach(entityPlayer -> {
                synchronized (chunkPacket) {
                    ClientboundLevelChunkWithLightPacket nmsPacket = (ClientboundLevelChunkWithLightPacket)chunkPacket.getNativePacket();
                    if (nmsPacket == null) {
                        nmsPacket = this.mapUtil.create(this, chunkPacket);
                        chunkPacket.setNativePacket(nmsPacket);
                    }
                    try {
                        FaweCache.INSTANCE.CHUNK_FLAG.get().set(true);
                        entityPlayer.b.a((Packet)nmsPacket);
                    }
                    finally {
                        FaweCache.INSTANCE.CHUNK_FLAG.get().set(false);
                    }
                }
            });
        }
    }
    
    @Override
    public Map<String, ? extends Property<?>> getProperties(final BlockType blockType) {
        return this.getParent().getProperties(blockType);
    }
    
    @Override
    public boolean canPlaceAt(final org.bukkit.World world, final BlockVector3 blockVector3, final BlockState blockState) {
        final int internalId = BlockStateIdAccess.getBlockStateId(blockState);
        final IBlockData blockState2 = Block.a(internalId);
        return blockState2.q((IBlockAccess)((CraftWorld)world).getHandle(), new BlockPosition(blockVector3.getX(), blockVector3.getY(), blockVector3.getZ()));
    }
    
    @Override
    public ItemStack adapt(final BaseItemStack baseItemStack) {
        final net.minecraft.world.item.ItemStack stack = new net.minecraft.world.item.ItemStack((IMaterial)DedicatedServer.getServer().aW().d(Registries.B).a(MinecraftKey.a(baseItemStack.getType().getId())), baseItemStack.getAmount());
        stack.c((NBTTagCompound)this.fromNative(baseItemStack.getNbtData()));
        return (ItemStack)CraftItemStack.asCraftMirror(stack);
    }
    
    @Override
    public boolean generateTree(final TreeGenerator.TreeType treeType, final EditSession editSession, BlockVector3 blockVector3, final org.bukkit.World bukkitWorld) {
        final TreeType bukkitType = BukkitWorld.toBukkitTreeType(treeType);
        if (bukkitType == TreeType.CHORUS_PLANT) {
            blockVector3 = blockVector3.add(0, 1, 0);
        }
        final WorldServer serverLevel = ((CraftWorld)bukkitWorld).getHandle();
        final BlockVector3 finalBlockVector = blockVector3;
        final Map<BlockPosition, CraftBlockState> placed = TaskManager.taskManager().sync(() -> {
            serverLevel.captureTreeGeneration = true;
            serverLevel.captureBlockStates = true;
            try {
                if (!bukkitWorld.generateTree(BukkitAdapter.adapt(bukkitWorld, finalBlockVector), bukkitType)) {
                    return null;
                }
                else {
                    return (Map<BlockPosition, CraftBlockState>)ImmutableMap.copyOf(serverLevel.capturedBlockStates);
                }
            }
            finally {
                serverLevel.captureBlockStates = false;
                serverLevel.captureTreeGeneration = false;
                serverLevel.capturedBlockStates.clear();
            }
        });
        if (placed == null || placed.isEmpty()) {
            return false;
        }
        for (final CraftBlockState craftBlockState : placed.values()) {
            if (craftBlockState != null) {
                if (craftBlockState.getType() == Material.AIR) {
                    continue;
                }
                editSession.setBlock(craftBlockState.getX(), craftBlockState.getY(), craftBlockState.getZ(), BukkitAdapter.adapt(((org.bukkit.block.BlockState)craftBlockState).getBlockData()));
            }
        }
        return true;
    }
    
    @Override
    public BaseItemStack adapt(final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack nmsStack = CraftItemStack.asNMSCopy(itemStack);
        final BaseItemStack weStack = new BaseItemStack(BukkitAdapter.asItemType(itemStack.getType()), itemStack.getAmount());
        weStack.setNbt((CompoundBinaryTag)this.toNativeBinary((NBTBase)nmsStack.u()));
        return weStack;
    }
    
    @Override
    public Tag toNative(final NBTBase foreign) {
        return this.parent.toNative(foreign);
    }
    
    @Override
    public NBTBase fromNative(final Tag foreign) {
        if (foreign instanceof final PaperweightLazyCompoundTag paperweightLazyCompoundTag) {
            return (NBTBase)paperweightLazyCompoundTag.get();
        }
        return this.parent.fromNative(foreign);
    }
    
    @Override
    public boolean regenerate(final org.bukkit.World bukkitWorld, final Region region, final Extent target, final RegenOptions options) throws Exception {
        return new PaperweightRegen(bukkitWorld, region, target, options).regenerate();
    }
    
    @Override
    public IChunkGet get(final org.bukkit.World world, final int chunkX, final int chunkZ) {
        return new PaperweightGetBlocks(world, chunkX, chunkZ);
    }
    
    @Override
    public int getInternalBiomeId(final BiomeType biomeType) {
        final IRegistry<BiomeBase> registry = (IRegistry<BiomeBase>)MinecraftServer.getServer().aW().d(Registries.al);
        final MinecraftKey resourceLocation = MinecraftKey.a(biomeType.getId());
        final BiomeBase biome = (BiomeBase)registry.a(resourceLocation);
        return registry.a((Object)biome);
    }
    
    @Override
    public Iterable<NamespacedKey> getRegisteredBiomes() {
        final IRegistryWritable<BiomeBase> biomeRegistry = (IRegistryWritable<BiomeBase>)((CraftServer)Bukkit.getServer()).getServer().aW().d(Registries.al);
        final Stream s = biomeRegistry.s();
        final IRegistryWritable<BiomeBase> obj = biomeRegistry;
        Objects.requireNonNull(obj);
        return s.map(obj::b).filter(Objects::nonNull).map((Function<? super Object, ?>)CraftNamespacedKey::fromMinecraft).collect((Collector<? super Object, ?, Iterable<NamespacedKey>>)Collectors.toList());
    }
    
    @Override
    public RelighterFactory getRelighterFactory() {
        if (PaperLib.isPaper()) {
            return new PaperweightStarlightRelighterFactory();
        }
        return new NMSRelighterFactory();
    }
    
    @Override
    public Map<String, List<Property<?>>> getAllProperties() {
        if (this.initialised) {
            return this.allBlockProperties;
        }
        synchronized (this) {
            if (this.initialised) {
                return this.allBlockProperties;
            }
            this.init();
            return this.allBlockProperties;
        }
    }
    
    @Override
    public IBatchProcessor getTickingPostProcessor() {
        return new PaperweightPostProcessor();
    }
    
    private boolean wasAccessibleSinceLastSave(final PlayerChunk holder) {
        if (PaperLib.isPaper()) {
            if (PaperweightPlatformAdapter.POST_CHUNK_REWRITE) {
                return true;
            }
        }
        try {
            return (boolean)PaperweightFaweAdapter.CHUNK_HOLDER_WAS_ACCESSIBLE_SINCE_LAST_SAVE.invoke(holder, new Object[0]);
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
        return true;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        try {
            PaperweightFaweAdapter.CHUNK_HOLDER_WAS_ACCESSIBLE_SINCE_LAST_SAVE = PlayerChunk.class.getDeclaredMethod("wasAccessibleSinceLastSave", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException ex) {}
    }
}
