// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter.impl.fawe;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.bukkit.adapter.NMSRelighterFactory;
import com.fastasyncworldedit.core.extent.processor.lighting.RelighterFactory;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftNamespacedKey;
import java.util.function.Function;
import java.util.Objects;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import org.bukkit.NamespacedKey;
import net.minecraft.server.v1_16_R3.IRegistryWritable;
import net.minecraft.server.v1_16_R3.BiomeBase;
import org.bukkit.craftbukkit.v1_16_R3.block.CraftBlock;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.sk89q.worldedit.bukkit.adapter.impl.fawe.regen.Regen_v1_16_R3;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.Region;
import java.util.Iterator;
import org.bukkit.Material;
import com.fastasyncworldedit.core.util.TaskManager;
import org.bukkit.craftbukkit.v1_16_R3.block.CraftBlockState;
import org.bukkit.TreeType;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.TreeGenerator;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import com.sk89q.jnbt.Tag;
import net.minecraft.server.v1_16_R3.IMaterial;
import org.bukkit.inventory.ItemStack;
import net.minecraft.server.v1_16_R3.IWorldReader;
import com.sk89q.worldedit.internal.block.BlockStateIdAccess;
import com.sk89q.worldedit.math.BlockVector3;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import java.util.stream.Stream;
import net.minecraft.server.v1_16_R3.PlayerChunk;
import net.minecraft.server.v1_16_R3.Packet;
import com.fastasyncworldedit.core.FaweCache;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.server.v1_16_R3.PacketPlayOutMapChunk;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import net.minecraft.server.v1_16_R3.ChunkCoordIntPair;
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
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import com.sk89q.worldedit.entity.BaseEntity;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.ChunkSection;
import net.minecraft.server.v1_16_R3.NBTTagInt;
import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.blocks.TileEntityBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.craftbukkit.v1_16_R3.CraftChunk;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import net.minecraft.server.v1_16_R3.TileEntity;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.world.block.BaseBlock;
import net.minecraft.server.v1_16_R3.Chunk;
import net.minecraft.server.v1_16_R3.WorldServer;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import com.google.common.base.Preconditions;
import org.bukkit.Location;
import net.minecraft.server.v1_16_R3.IRegistry;
import net.minecraft.server.v1_16_R3.IBlockData;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.block.data.CraftBlockData;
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
import net.minecraft.server.v1_16_R3.BlockStateInteger;
import com.sk89q.worldedit.registry.state.EnumProperty;
import net.minecraft.server.v1_16_R3.BlockStateEnum;
import com.sk89q.worldedit.registry.state.DirectionalProperty;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.util.Direction;
import net.minecraft.server.v1_16_R3.INamable;
import net.minecraft.server.v1_16_R3.BlockStateDirection;
import com.sk89q.worldedit.registry.state.BooleanProperty;
import com.google.common.collect.ImmutableList;
import net.minecraft.server.v1_16_R3.BlockStateBoolean;
import net.minecraft.server.v1_16_R3.IBlockState;
import net.minecraft.server.v1_16_R3.BlockProperties;
import java.util.HashMap;
import net.minecraft.server.v1_16_R3.Block;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import net.minecraft.server.v1_16_R3.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import net.minecraft.server.v1_16_R3.EntityTypes;
import net.minecraft.server.v1_16_R3.Entity;
import com.sk89q.worldedit.registry.state.Property;
import java.util.List;
import java.util.Map;
import com.sk89q.worldedit.bukkit.adapter.impl.Spigot_v1_16_R3;
import org.apache.logging.log4j.Logger;
import net.minecraft.server.v1_16_R3.NBTBase;
import com.fastasyncworldedit.bukkit.adapter.IDelegateBukkitImplAdapter;
import com.fastasyncworldedit.bukkit.adapter.CachedBukkitAdapter;

public final class FAWE_Spigot_v1_16_R3 extends CachedBukkitAdapter implements IDelegateBukkitImplAdapter<NBTBase>
{
    private static final Logger LOGGER;
    private final Spigot_v1_16_R3 parent;
    private final MapChunkUtil_1_16_5 mapUtil;
    private char[] ibdToStateOrdinal;
    private int[] ordinalToIbdID;
    private boolean initialised;
    private Map<String, List<Property<?>>> allBlockProperties;
    
    public FAWE_Spigot_v1_16_R3() throws NoSuchFieldException, NoSuchMethodException {
        this.mapUtil = new MapChunkUtil_1_16_5();
        this.ibdToStateOrdinal = null;
        this.ordinalToIbdID = null;
        this.initialised = false;
        this.allBlockProperties = null;
        this.parent = new Spigot_v1_16_R3();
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
            final BlockMaterial_1_16_5 material = (BlockMaterial_1_16_5)state.getMaterial();
            final int id = Block.REGISTRY_ID.getId((Object)material.getState());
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
        return new BlockMaterial_1_16_5(block);
    }
    
    @Override
    public synchronized BlockMaterial getMaterial(final BlockState state) {
        final IBlockData bs = ((CraftBlockData)Bukkit.createBlockData(state.getAsString())).getState();
        return new BlockMaterial_1_16_5(bs.getBlock(), bs);
    }
    
    public Block getBlock(final BlockType blockType) {
        return (Block)IRegistry.BLOCK.get(new MinecraftKey(blockType.getNamespace(), blockType.getResource()));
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
        final IBlockData blockData = chunk.getType(blockPos);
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
            final TileEntity te = chunk.a(blockPos, Chunk.EnumTileEntityState.CHECK);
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
        final IBlockData blockData = ((BlockMaterial_1_16_5)state.getMaterial()).getState();
        final ChunkSection[] sections = nmsChunk.getSections();
        final int y2 = y >> 4;
        ChunkSection section = sections[y2];
        IBlockData existing;
        if (section == null) {
            existing = ((BlockMaterial_1_16_5)BlockTypes.AIR.getDefaultState().getMaterial()).getState();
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
                    tileEntity.load(tileEntity.getBlock(), tag);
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
        return new FAWEWorldNativeAccess_1_16_R3(this, new WeakReference<World>((World)((CraftWorld)world).getHandle()));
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
        final BlockMaterial_1_16_5 material = (BlockMaterial_1_16_5)state.getMaterial();
        final IBlockData mcState = material.getCraftBlockData().getState();
        return OptionalInt.of(Block.REGISTRY_ID.getId((Object)mcState));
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
        final int id = Block.REGISTRY_ID.getId((Object)ibd);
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
                FAWE_Spigot_v1_16_R3.LOGGER.error("Attempted to convert {} with ID {} to char. ibdToStateOrdinal length: {}. Defaulting to air!", (Object)ibd.getBlock(), (Object)Block.REGISTRY_ID.getId((Object)ibd), (Object)this.ibdToStateOrdinal.length, (Object)e1);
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
        final BlockMaterial_1_16_5 material = (BlockMaterial_1_16_5)state.getMaterial();
        return (BlockData)material.getCraftBlockData();
    }
    
    @Override
    public void sendFakeChunk(final org.bukkit.World world, final Player player, final ChunkPacket packet) {
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final PlayerChunk map = BukkitAdapter_1_16_5.getPlayerChunk(nmsWorld, packet.getChunkX(), packet.getChunkZ());
        if (map != null && map.hasBeenLoaded()) {
            final boolean flag = false;
            final PlayerChunk.d players = map.players;
            final Stream<EntityPlayer> stream = players.a(new ChunkCoordIntPair(packet.getChunkX(), packet.getChunkZ()), flag);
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
                        entityPlayer.playerConnection.sendPacket((Packet)nmsPacket);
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
        final net.minecraft.server.v1_16_R3.ItemStack stack = new net.minecraft.server.v1_16_R3.ItemStack((IMaterial)IRegistry.ITEM.get(MinecraftKey.a(item.getType().getId())), item.getAmount());
        stack.setTag((NBTTagCompound)((IDelegateBukkitImplAdapter<NBTTagCompound>)this).fromNative(item.getNbtData()));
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
        return world.getEntities();
    }
    
    @Override
    public BaseItemStack adapt(final ItemStack itemStack) {
        final net.minecraft.server.v1_16_R3.ItemStack nmsStack = CraftItemStack.asNMSCopy(itemStack);
        final BaseItemStack weStack = new BaseItemStack(BukkitAdapter.asItemType(itemStack.getType()), itemStack.getAmount());
        weStack.setNbt((CompoundBinaryTag)this.toNativeBinary((NBTBase)nmsStack.getTag()));
        return weStack;
    }
    
    @Override
    public Tag toNative(final NBTBase foreign) {
        return this.parent.toNative(foreign);
    }
    
    @Override
    public boolean regenerate(final org.bukkit.World bukkitWorld, final Region region, final Extent target, final RegenOptions options) throws Exception {
        return new Regen_v1_16_R3(bukkitWorld, region, target, options).regenerate();
    }
    
    @Override
    public IChunkGet get(final org.bukkit.World world, final int chunkX, final int chunkZ) {
        return new BukkitGetBlocks_1_16_5(world, chunkX, chunkZ);
    }
    
    @Override
    public int getInternalBiomeId(final BiomeType biome) {
        if (biome.getId().startsWith("minecraft:")) {
            final BiomeBase base = CraftBlock.biomeToBiomeBase((IRegistry)MinecraftServer.getServer().getCustomRegistry().b(IRegistry.ay), BukkitAdapter.adapt(biome));
            return MinecraftServer.getServer().getCustomRegistry().b(IRegistry.ay).a((Object)base);
        }
        final IRegistryWritable<BiomeBase> biomeRegistry = (IRegistryWritable<BiomeBase>)MinecraftServer.getServer().getCustomRegistry().b(IRegistry.ay);
        final MinecraftKey resourceLocation = (MinecraftKey)biomeRegistry.keySet().stream().filter(resource -> resource.toString().equals(biome.getId())).findAny().orElse(null);
        return biomeRegistry.a((Object)biomeRegistry.get(resourceLocation));
    }
    
    @Override
    public Iterable<NamespacedKey> getRegisteredBiomes() {
        final IRegistryWritable<BiomeBase> biomeRegistry = (IRegistryWritable<BiomeBase>)((CraftServer)Bukkit.getServer()).getServer().getCustomRegistry().b(IRegistry.ay);
        final Stream g = biomeRegistry.g();
        final IRegistryWritable<BiomeBase> obj = biomeRegistry;
        Objects.requireNonNull(obj);
        return g.map(obj::getKey).map((Function<? super Object, ?>)CraftNamespacedKey::fromMinecraft).collect((Collector<? super Object, ?, Iterable<NamespacedKey>>)Collectors.toList());
    }
    
    @Override
    public RelighterFactory getRelighterFactory() {
        try {
            Class.forName("com.tuinity.tuinity.config.TuinityConfig");
            if (TuinityRelighter_1_16_5.isUsable()) {
                return new TuinityRelighterFactory_1_16_5();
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
        return new PostProcessor_1_16_5();
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
