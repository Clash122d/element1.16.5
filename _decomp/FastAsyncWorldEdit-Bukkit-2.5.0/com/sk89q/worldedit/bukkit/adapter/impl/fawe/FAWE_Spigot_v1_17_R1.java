// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.bukkit.adapter.NMSRelighterFactory;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftNamespacedKey;
import java.util.function.Function;
import org.bukkit.craftbukkit.v1_17_R1.CraftServer;
import org.bukkit.NamespacedKey;
import net.minecraft.core.IRegistryWritable;
import net.minecraft.world.level.biome.BiomeBase;
import org.bukkit.craftbukkit.v1_17_R1.block.CraftBlock;
import net.minecraft.server.MinecraftServer;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.regen.Regen_v1_17_R1;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.nbt.LazyCompoundTag_1_17;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Iterator;
import org.bukkit.Material;
import com.fastasyncworldedit.core.util.TaskManager;
import org.bukkit.craftbukkit.v1_17_R1.block.CraftBlockState;
import org.bukkit.TreeType;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.TreeGenerator;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import com.sk89q.jnbt.Tag;
import net.minecraft.world.level.IMaterial;
import org.bukkit.inventory.ItemStack;
import net.minecraft.world.level.IWorldReader;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.math.BlockVector3;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.PlayerChunk;
import net.minecraft.network.protocol.Packet;
import com.fastasyncworldedit.core.FaweCache;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.network.protocol.game.PacketPlayOutMapChunk;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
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
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import com.sk89q.worldedit.entity.BaseEntity;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import net.minecraft.world.level.World;
import net.minecraft.world.level.chunk.ChunkSection;
import net.minecraft.nbt.NBTTagInt;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.blocks.TileEntityBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.craftbukkit.v1_17_R1.CraftChunk;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import net.minecraft.world.level.block.entity.TileEntity;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import net.minecraft.core.BlockPosition;
import com.sk89q.worldedit.world.block.BaseBlock;
import net.minecraft.world.level.chunk.Chunk;
import net.minecraft.server.level.WorldServer;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import com.google.common.base.Preconditions;
import org.bukkit.Location;
import net.minecraft.core.IRegistry;
import net.minecraft.world.level.block.state.IBlockData;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_17_R1.block.data.CraftBlockData;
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
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Entity;
import com.sk89q.worldedit.bukkit.adapter.impl.Spigot_v1_17_R1;
import com.sk89q.worldedit.registry.state.Property;
import java.util.List;
import java.util.Map;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import org.apache.logging.log4j.Logger;
import net.minecraft.nbt.NBTBase;
import com.fastasyncworldedit.bukkit.adapter.IDelegateBukkitImplAdapter;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;

public final class FAWE_Spigot_v1_17_R1 extends CachedBukkitAdapter implements IDelegateBukkitImplAdapter<NBTBase>
{
    private static final Logger LOGGER;
    private final BukkitImplAdapter<NBTBase> parent;
    private final MapChunkUtil_1_17 mapUtil;
    private char[] ibdToStateOrdinal;
    private int[] ordinalToIbdID;
    private boolean initialised;
    private Map<String, List<Property<?>>> allBlockProperties;
    
    public FAWE_Spigot_v1_17_R1() throws NoSuchFieldException, NoSuchMethodException {
        this.mapUtil = new MapChunkUtil_1_17();
        this.ibdToStateOrdinal = null;
        this.ordinalToIbdID = null;
        this.initialised = false;
        this.allBlockProperties = null;
        this.parent = new Spigot_v1_17_R1<Object>();
    }
    
    @Nullable
    private static String getEntityId(final Entity entity) {
        final MinecraftKey minecraftkey = EntityTypes.getName(entity.getEntityType());
        return (minecraftkey == null) ? null : minecraftkey.toString();
    }
    
    private static void readEntityIntoTag(final Entity entity, final NBTTagCompound tag) {
        entity.save(tag);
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
            final BlockState state = BlockTypesCache.states[i];
            final BlockMaterial_1_17 material = (BlockMaterial_1_17)state.getMaterial();
            final int id = Block.p.getId((Object)material.getState());
            final char ordinal = state.getOrdinalChar();
            this.ibdToStateOrdinal[id] = ordinal;
            this.ordinalToIbdID[ordinal] = id;
        }
        final Map<String, List<Property<?>>> properties = new HashMap<String, List<Property<?>>>();
        try {
            for (final Field field : BlockProperties.class.getDeclaredFields()) {
                final Object obj = field.get(null);
                if (obj instanceof IBlockState) {
                    final IBlockState<?> state2 = (IBlockState<?>)obj;
                    Property<?> property;
                    if (state2 instanceof BlockStateBoolean) {
                        property = new BooleanProperty(state2.getName(), (List<Boolean>)ImmutableList.copyOf(state2.getValues()));
                    }
                    else if (state2 instanceof BlockStateDirection) {
                        final IllegalAccessException e;
                        property = new DirectionalProperty(state2.getName(), (List<Direction>)state2.getValues().stream().map(e -> Direction.valueOf(((INamable)e).getName().toUpperCase())).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                    }
                    else if (state2 instanceof BlockStateEnum) {
                        final IllegalAccessException e;
                        property = new EnumProperty(state2.getName(), (List<String>)state2.getValues().stream().map(e -> ((INamable)e).getName()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                    }
                    else {
                        if (!(state2 instanceof BlockStateInteger)) {
                            throw new IllegalArgumentException("WorldEdit needs an update to support " + state2.getClass().getSimpleName());
                        }
                        property = new IntegerProperty(state2.getName(), (List<Integer>)ImmutableList.copyOf(state2.getValues()));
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
        return new BlockMaterial_1_17(block);
    }
    
    @Override
    public synchronized BlockMaterial getMaterial(final BlockState state) {
        final IBlockData bs = ((CraftBlockData)Bukkit.createBlockData(state.getAsString())).getState();
        return new BlockMaterial_1_17(bs.getBlock(), bs);
    }
    
    public Block getBlock(final BlockType blockType) {
        return (Block)IRegistry.W.get(new MinecraftKey(blockType.getNamespace(), blockType.getResource()));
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
        final IBlockData blockData = chunk.getBlockData(x, y, z);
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
        final Chunk chunk = handle.getChunkAt(x >> 4, z >> 4);
        final BlockPosition blockPos = new BlockPosition(x, y, z);
        final BlockState state = this.getBlock(location);
        if (state.getBlockType().getMaterial().hasContainer()) {
            final TileEntity te = chunk.a(blockPos, Chunk.EnumTileEntityState.c);
            if (te != null) {
                final NBTTagCompound tag = new NBTTagCompound();
                te.save(tag);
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
        final Chunk nmsChunk = craftChunk.getHandle();
        final World nmsWorld = nmsChunk.getWorld();
        final BlockPosition blockPos = new BlockPosition(x, y, z);
        final IBlockData blockData = ((BlockMaterial_1_17)state.getMaterial()).getState();
        final ChunkSection[] sections = nmsChunk.getSections();
        final int y2 = y >> 4;
        ChunkSection section = sections[y2];
        IBlockData existing;
        if (section == null) {
            existing = ((BlockMaterial_1_17)BlockTypes.AIR.getDefaultState().getMaterial()).getState();
        }
        else {
            existing = section.getType(x & 0xF, y & 0xF, z & 0xF);
        }
        nmsChunk.removeTileEntity(blockPos);
        final CompoundBinaryTag nativeTag = (state instanceof BaseBlock) ? state.getNbt() : null;
        if (nativeTag != null || existing instanceof TileEntityBlock) {
            nmsWorld.setTypeAndData(blockPos, blockData, 0);
            if (nativeTag != null) {
                final TileEntity tileEntity = nmsWorld.getTileEntity(blockPos);
                if (tileEntity != null) {
                    final NBTTagCompound tag = ((IDelegateBukkitImplAdapter<NBTTagCompound>)this).fromNativeBinary(nativeTag);
                    tag.set("x", (NBTBase)NBTTagInt.a(x));
                    tag.set("y", (NBTBase)NBTTagInt.a(y));
                    tag.set("z", (NBTBase)NBTTagInt.a(z));
                    tileEntity.load(tag);
                }
            }
        }
        else {
            if (existing == blockData) {
                return true;
            }
            if (section == null) {
                if (blockData.isAir()) {
                    return true;
                }
                section = (sections[y2] = new ChunkSection(y2 << 4));
            }
            nmsChunk.setType(blockPos, blockData, false);
        }
        if (update) {
            nmsWorld.getMinecraftWorld().notify(blockPos, existing, blockData, 0);
        }
        return true;
    }
    
    @Override
    public WorldNativeAccess<?, ?, ?> createWorldNativeAccess(final org.bukkit.World world) {
        return new FAWEWorldNativeAccess_1_17_R1(this, new WeakReference<World>((World)((CraftWorld)world).getHandle()));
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
                final Map<String, BinaryTag> tags = new HashMap<String, BinaryTag>();
                tag.keySet().forEach(key -> tags.put(key, tag.get(key)));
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
        final BlockMaterial_1_17 material = (BlockMaterial_1_17)state.getMaterial();
        final IBlockData mcState = material.getCraftBlockData().getState();
        return OptionalInt.of(Block.p.getId((Object)mcState));
    }
    
    @Override
    public BlockState adapt(final BlockData blockData) {
        final CraftBlockData cbd = (CraftBlockData)blockData;
        final IBlockData ibd = cbd.getState();
        return this.adapt(ibd);
    }
    
    public BlockState adapt(final IBlockData ibd) {
        return BlockTypesCache.states[this.adaptToChar(ibd)];
    }
    
    public char adaptToChar(final IBlockData ibd) {
        final int id = Block.p.getId((Object)ibd);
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
                FAWE_Spigot_v1_17_R1.LOGGER.error("Attempted to convert {} with ID {} to char. ibdToStateOrdinal length: {}. Defaulting to air!", (Object)ibd.getBlock(), (Object)Block.p.getId((Object)ibd), (Object)this.ibdToStateOrdinal.length, (Object)e1);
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
        final BlockMaterial_1_17 material = (BlockMaterial_1_17)state.getMaterial();
        return (BlockData)material.getCraftBlockData();
    }
    
    @Override
    public void sendFakeChunk(final org.bukkit.World world, final Player player, final ChunkPacket packet) {
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final PlayerChunk map = BukkitAdapter_1_17.getPlayerChunk(nmsWorld, packet.getChunkX(), packet.getChunkZ());
        if (map != null && map.hasBeenLoaded()) {
            final boolean flag = false;
            final Stream<EntityPlayer> stream = Stream.empty();
            final EntityPlayer checkPlayer = (player == null) ? null : ((CraftPlayer)player).getHandle();
            stream.filter(entityPlayer -> checkPlayer == null || entityPlayer == checkPlayer).forEach(entityPlayer -> {
                synchronized (packet) {
                    PacketPlayOutMapChunk nmsPacket = (PacketPlayOutMapChunk)packet.getNativePacket();
                    if (nmsPacket == null) {
                        nmsPacket = this.mapUtil.create(this, packet);
                        packet.setNativePacket(nmsPacket);
                    }
                    try {
                        FaweCache.INSTANCE.CHUNK_FLAG.get().set(true);
                        entityPlayer.b.sendPacket((Packet)nmsPacket);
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
    public boolean canPlaceAt(final org.bukkit.World world, final BlockVector3 position, final BlockState blockState) {
        final int internalId = BlockStateIdAccess.getBlockStateId(blockState);
        final IBlockData blockData = Block.getByCombinedId(internalId);
        return blockData.canPlace((IWorldReader)((CraftWorld)world).getHandle(), new BlockPosition(position.getX(), position.getY(), position.getZ()));
    }
    
    @Override
    public ItemStack adapt(final BaseItemStack item) {
        final net.minecraft.world.item.ItemStack stack = new net.minecraft.world.item.ItemStack((IMaterial)IRegistry.Z.get(MinecraftKey.a(item.getType().getId())), item.getAmount());
        stack.setTag((NBTTagCompound)this.fromNative(item.getNbtData()));
        return (ItemStack)CraftItemStack.asCraftMirror(stack);
    }
    
    @Override
    public boolean generateTree(final TreeGenerator.TreeType type, final EditSession editSession, BlockVector3 pt, final org.bukkit.World bukkitWorld) {
        final TreeType bukkitType = BukkitWorld.toBukkitTreeType(type);
        if (bukkitType == TreeType.CHORUS_PLANT) {
            pt = pt.add(0, 1, 0);
        }
        final WorldServer world = ((CraftWorld)bukkitWorld).getHandle();
        final BlockVector3 finalBlockVector = pt;
        final Map<BlockPosition, CraftBlockState> placed = TaskManager.taskManager().sync(() -> {
            world.captureTreeGeneration = true;
            world.captureBlockStates = true;
            try {
                if (!bukkitWorld.generateTree(BukkitAdapter.adapt(bukkitWorld, finalBlockVector), bukkitType)) {
                    return null;
                }
                else {
                    return (Map<BlockPosition, CraftBlockState>)ImmutableMap.copyOf(world.capturedBlockStates);
                }
            }
            finally {
                world.captureBlockStates = false;
                world.captureTreeGeneration = false;
                world.capturedBlockStates.clear();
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
    public List<org.bukkit.entity.Entity> getEntities(final org.bukkit.World world) {
        final List<Entity> mcEntities = new ArrayList<Entity>();
        final Iterable a = ((CraftWorld)world).getHandle().G.d().a();
        final List<Entity> obj = mcEntities;
        Objects.requireNonNull((ArrayList)obj);
        a.forEach(obj::add);
        final List<org.bukkit.entity.Entity> list = new ArrayList<org.bukkit.entity.Entity>();
        mcEntities.forEach(mcEnt -> {
            final org.bukkit.entity.Entity bukkitEntity = (org.bukkit.entity.Entity)mcEnt.getBukkitEntity();
            if (bukkitEntity.isValid()) {
                list.add(bukkitEntity);
            }
            return;
        });
        return list;
    }
    
    @Override
    public BaseItemStack adapt(final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack nmsStack = CraftItemStack.asNMSCopy(itemStack);
        final BaseItemStack weStack = new BaseItemStack(BukkitAdapter.asItemType(itemStack.getType()), itemStack.getAmount());
        weStack.setNbt((CompoundBinaryTag)this.toNativeBinary((NBTBase)nmsStack.getTag()));
        return weStack;
    }
    
    @Override
    public Tag toNative(final NBTBase foreign) {
        return this.parent.toNative(foreign);
    }
    
    @Override
    public NBTBase fromNative(final Tag foreign) {
        if (foreign instanceof final LazyCompoundTag_1_17 lazyCompoundTag_1_17) {
            return (NBTBase)lazyCompoundTag_1_17.get();
        }
        return this.parent.fromNative(foreign);
    }
    
    @Override
    public boolean regenerate(final org.bukkit.World bukkitWorld, final Region region, final Extent target, final RegenOptions options) throws Exception {
        return new Regen_v1_17_R1(bukkitWorld, region, target, options).regenerate();
    }
    
    @Override
    public IChunkGet get(final org.bukkit.World world, final int chunkX, final int chunkZ) {
        return new BukkitGetBlocks_1_17(world, chunkX, chunkZ);
    }
    
    @Override
    public int getInternalBiomeId(final BiomeType biome) {
        if (biome.getId().startsWith("minecraft:")) {
            final BiomeBase base = CraftBlock.biomeToBiomeBase((IRegistry)MinecraftServer.getServer().getCustomRegistry().b(IRegistry.aO), BukkitAdapter.adapt(biome));
            return MinecraftServer.getServer().getCustomRegistry().b(IRegistry.aO).getId((Object)base);
        }
        final IRegistryWritable<BiomeBase> biomeRegistry = (IRegistryWritable<BiomeBase>)MinecraftServer.getServer().getCustomRegistry().b(IRegistry.aO);
        final MinecraftKey resourceLocation = (MinecraftKey)biomeRegistry.keySet().stream().filter(resource -> resource.toString().equals(biome.getId())).findAny().orElse(null);
        return biomeRegistry.getId((Object)biomeRegistry.get(resourceLocation));
    }
    
    @Override
    public Iterable<NamespacedKey> getRegisteredBiomes() {
        final IRegistryWritable<BiomeBase> biomeRegistry = (IRegistryWritable<BiomeBase>)((CraftServer)Bukkit.getServer()).getServer().getCustomRegistry().b(IRegistry.aO);
        final Stream g = biomeRegistry.g();
        final IRegistryWritable<BiomeBase> obj = biomeRegistry;
        Objects.requireNonNull(obj);
        return g.map(obj::getKey).map((Function<? super Object, ?>)CraftNamespacedKey::fromMinecraft).collect((Collector<? super Object, ?, Iterable<NamespacedKey>>)Collectors.toList());
    }
    
    @Override
    public RelighterFactory getRelighterFactory() {
        try {
            Class.forName("com.tuinity.tuinity.config.TuinityConfig");
            if (TuinityRelighter_1_17.isUsable()) {
                return new TuinityRelighterFactory_1_17();
            }
        }
        catch (final ThreadDeath td) {
            throw td;
        }
        catch (final Throwable t) {}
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
        return new PostProcessor_1_17();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
