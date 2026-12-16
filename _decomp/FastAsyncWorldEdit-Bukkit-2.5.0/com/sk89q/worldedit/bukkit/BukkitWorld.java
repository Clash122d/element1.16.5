// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import java.util.HashMap;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.queue.implementation.packet.ChunkPacket;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.blocks.BaseItem;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.sk89q.worldedit.util.SideEffect;
import java.util.Set;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.bukkit.adapter.UnsupportedVersionEditException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import com.sk89q.worldedit.world.weather.WeatherTypes;
import com.sk89q.worldedit.world.weather.WeatherType;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.math.BlockVector2;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.EditSession;
import org.bukkit.inventory.Inventory;
import org.bukkit.block.BlockState;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.inventory.InventoryHolder;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import java.nio.file.Path;
import java.util.Locale;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.bukkit.util.WorldUnloadedException;
import com.google.common.base.Preconditions;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Objects;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import org.bukkit.TreeType;
import com.sk89q.worldedit.util.TreeGenerator;
import java.util.EnumMap;
import com.sk89q.worldedit.internal.wna.WorldNativeAccess;
import org.bukkit.World;
import java.lang.ref.WeakReference;
import org.bukkit.Effect;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import com.sk89q.worldedit.world.AbstractWorld;

public class BukkitWorld extends AbstractWorld
{
    private static final Logger LOGGER;
    private static final boolean HAS_3D_BIOMES;
    public static final boolean HAS_MIN_Y;
    private static final Map<Integer, Effect> effects;
    private WeakReference<org.bukkit.World> worldRef;
    private final String worldNameRef;
    private final WorldNativeAccess<?, ?, ?> worldNativeAccess;
    private static final EnumMap<TreeGenerator.TreeType, TreeType> treeTypeMapping;
    private static volatile boolean hasWarnedImplError;
    
    public BukkitWorld(final org.bukkit.World world) {
        this.worldRef = new WeakReference<org.bukkit.World>(world);
        this.worldNameRef = world.getName();
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            this.worldNativeAccess = adapter.createWorldNativeAccess(world);
        }
        else {
            this.worldNativeAccess = null;
        }
    }
    
    @Override
    public List<Entity> getEntities(final Region region) {
        final org.bukkit.World world = this.getWorld();
        final TaskManager taskManager = TaskManager.taskManager();
        final org.bukkit.World obj = world;
        Objects.requireNonNull(obj);
        final List<org.bukkit.entity.Entity> ents = taskManager.sync(obj::getEntities);
        final List<Entity> entities = new ArrayList<Entity>();
        for (final org.bukkit.entity.Entity ent : ents) {
            if (region.contains(BukkitAdapter.asBlockVector(ent.getLocation()))) {
                entities.add(BukkitAdapter.adapt(ent));
            }
        }
        return entities;
    }
    
    @Override
    public List<Entity> getEntities() {
        final List<Entity> list = new ArrayList<Entity>();
        final TaskManager taskManager = TaskManager.taskManager();
        final org.bukkit.World world = this.getWorld();
        Objects.requireNonNull(world);
        final List<org.bukkit.entity.Entity> ents = taskManager.sync(world::getEntities);
        for (final org.bukkit.entity.Entity entity : ents) {
            list.add(BukkitAdapter.adapt(entity));
        }
        return list;
    }
    
    public org.bukkit.World getWorld() {
        org.bukkit.World tmp = this.worldRef.get();
        if (tmp == null) {
            tmp = Bukkit.getWorld(this.worldNameRef);
            if (tmp != null) {
                this.worldRef = new WeakReference<org.bukkit.World>(tmp);
            }
        }
        return (org.bukkit.World)Preconditions.checkNotNull((Object)tmp, (Object)"The world was unloaded and the reference is unavailable");
    }
    
    protected org.bukkit.World getWorldChecked() throws WorldEditException {
        org.bukkit.World tmp = this.worldRef.get();
        if (tmp == null) {
            tmp = Bukkit.getWorld(this.worldNameRef);
            if (tmp != null) {
                this.worldRef = new WeakReference<org.bukkit.World>(tmp);
            }
        }
        if (tmp == null) {
            throw new WorldUnloadedException(this.worldNameRef);
        }
        return tmp;
    }
    
    @Override
    public String getName() {
        return this.getWorldChecked().getName();
    }
    
    @Override
    public String getNameUnsafe() {
        return this.worldNameRef;
    }
    
    @Override
    public String getId() {
        return this.getWorld().getName().replace(" ", "_").toLowerCase(Locale.ROOT);
    }
    
    @Override
    public Path getStoragePath() {
        final Path worldFolder = this.getWorld().getWorldFolder().toPath();
        switch (this.getWorld().getEnvironment()) {
            case NETHER: {
                return worldFolder.resolve("DIM-1");
            }
            case THE_END: {
                return worldFolder.resolve("DIM1");
            }
            default: {
                return worldFolder;
            }
        }
    }
    
    @Override
    public int getBlockLightLevel(final BlockVector3 pt) {
        return this.getWorld().getBlockAt(pt.getBlockX(), pt.getBlockY(), pt.getBlockZ()).getLightLevel();
    }
    
    @Override
    public boolean regenerate(final Region region, final Extent extent, final RegenOptions options) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        try {
            if (adapter != null) {
                return adapter.regenerate(this.getWorld(), region, extent, options);
            }
            throw new UnsupportedOperationException("Missing BukkitImplAdapter for this version.");
        }
        catch (final FaweException e) {
            throw e;
        }
        catch (final Exception e2) {
            BukkitWorld.LOGGER.warn("Regeneration via adapter failed.", (Throwable)e2);
            return false;
        }
    }
    
    @Override
    public boolean clearContainerBlockContents(final BlockVector3 pt) {
        Preconditions.checkNotNull((Object)pt);
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            try {
                return adapter.clearContainerBlockContents(this.getWorld(), pt);
            }
            catch (final Exception ex) {}
        }
        if (!this.getBlock(pt).getBlockType().getMaterial().hasContainer()) {
            return false;
        }
        final Block block = this.getWorld().getBlockAt(pt.getBlockX(), pt.getBlockY(), pt.getBlockZ());
        final BlockState state = PaperLib.getBlockState(block, false).getState();
        if (!(state instanceof InventoryHolder)) {
            return false;
        }
        TaskManager.taskManager().sync(() -> {
            final InventoryHolder chest = (InventoryHolder)state;
            Inventory inven = chest.getInventory();
            if (chest instanceof final Chest chest) {
                inven = chest.getBlockInventory();
            }
            inven.clear();
            return null;
        });
        return true;
    }
    
    public static TreeType toBukkitTreeType(final TreeGenerator.TreeType type) {
        return BukkitWorld.treeTypeMapping.get(type);
    }
    
    @Override
    public boolean generateTree(final TreeGenerator.TreeType type, final EditSession editSession, final BlockVector3 pt) {
        return WorldEditPlugin.getInstance().getBukkitImplAdapter().generateTree(type, editSession, pt, this.getWorld());
    }
    
    @Override
    public void dropItem(final Vector3 pt, final BaseItemStack item) {
        final org.bukkit.World world = this.getWorld();
        world.dropItemNaturally(BukkitAdapter.adapt(world, pt), BukkitAdapter.adapt(item));
    }
    
    @Override
    public void checkLoadedChunk(final BlockVector3 pt) {
        final org.bukkit.World world = this.getWorld();
        final int X = pt.getBlockX() >> 4;
        final int Z = pt.getBlockZ() >> 4;
        if (Fawe.isMainThread()) {
            world.getChunkAt(X, Z);
        }
        else if (PaperLib.isPaper()) {
            PaperLib.getChunkAtAsync(world, X, Z, true);
        }
    }
    
    @Override
    public boolean equals(final Object other) {
        final org.bukkit.World ref = this.worldRef.get();
        if (ref == null) {
            return false;
        }
        if (other == null) {
            return false;
        }
        if (other instanceof final BukkitWorld bukkitWorld) {
            final org.bukkit.World otherWorld = bukkitWorld.worldRef.get();
            return ref.equals(otherWorld);
        }
        return other instanceof World && ((World)other).getName().equals(ref.getName());
    }
    
    @Override
    public int hashCode() {
        return this.getWorld().hashCode();
    }
    
    @Override
    public int getMaxY() {
        return this.getWorld().getMaxHeight() - 1;
    }
    
    @Override
    public int getMinY() {
        if (BukkitWorld.HAS_MIN_Y) {
            return this.getWorld().getMinHeight();
        }
        return super.getMinY();
    }
    
    @Override
    public void fixAfterFastMode(final Iterable<BlockVector2> chunks) {
        final org.bukkit.World world = this.getWorld();
        for (final BlockVector2 chunkPos : chunks) {
            world.refreshChunk(chunkPos.getBlockX(), chunkPos.getBlockZ());
        }
    }
    
    @Override
    public boolean playEffect(final Vector3 position, final int type, final int data) {
        final org.bukkit.World world = this.getWorld();
        final Effect effect = BukkitWorld.effects.get(type);
        if (effect == null) {
            return false;
        }
        world.playEffect(BukkitAdapter.adapt(world, position), effect, data);
        return true;
    }
    
    @Override
    public boolean playBlockBreakEffect(final Vector3 position, final BlockType type) {
        final org.bukkit.World world = this.getWorld();
        world.playEffect(BukkitAdapter.adapt(world, position), Effect.STEP_SOUND, (Object)BukkitAdapter.adapt(type));
        return true;
    }
    
    @Override
    public WeatherType getWeather() {
        if (this.getWorld().isThundering()) {
            return WeatherTypes.THUNDER_STORM;
        }
        if (this.getWorld().hasStorm()) {
            return WeatherTypes.RAIN;
        }
        return WeatherTypes.CLEAR;
    }
    
    @Override
    public long getRemainingWeatherDuration() {
        return this.getWorld().getWeatherDuration();
    }
    
    @Override
    public void setWeather(final WeatherType weatherType) {
        if (weatherType == WeatherTypes.THUNDER_STORM) {
            this.getWorld().setThundering(true);
        }
        else if (weatherType == WeatherTypes.RAIN) {
            this.getWorld().setStorm(true);
        }
        else {
            this.getWorld().setStorm(false);
            this.getWorld().setThundering(false);
        }
    }
    
    @Override
    public void setWeather(final WeatherType weatherType, final long duration) {
        if (weatherType == WeatherTypes.THUNDER_STORM) {
            this.getWorld().setThundering(true);
            this.getWorld().setThunderDuration((int)duration);
            this.getWorld().setWeatherDuration((int)duration);
        }
        else if (weatherType == WeatherTypes.RAIN) {
            this.getWorld().setStorm(true);
            this.getWorld().setWeatherDuration((int)duration);
        }
        else {
            this.getWorld().setStorm(false);
            this.getWorld().setThundering(false);
            this.getWorld().setWeatherDuration((int)duration);
        }
    }
    
    @Override
    public BlockVector3 getSpawnPosition() {
        return BukkitAdapter.asBlockVector(this.getWorld().getSpawnLocation());
    }
    
    @Override
    public void simulateBlockMine(final BlockVector3 pt) {
        this.getWorld().getBlockAt(pt.getBlockX(), pt.getBlockY(), pt.getBlockZ()).breakNaturally();
    }
    
    @Override
    public Collection<BaseItemStack> getBlockDrops(final BlockVector3 position) {
        return this.getWorld().getBlockAt(position.getBlockX(), position.getBlockY(), position.getBlockZ()).getDrops().stream().map((Function<? super Object, ?>)BukkitAdapter::adapt).collect((Collector<? super Object, ?, Collection<BaseItemStack>>)Collectors.toList());
    }
    
    @Override
    public boolean canPlaceAt(final BlockVector3 position, final com.sk89q.worldedit.world.block.BlockState blockState) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        return adapter == null || adapter.canPlaceAt(this.getWorld(), position, blockState);
    }
    
    @Override
    public com.sk89q.worldedit.world.block.BlockState getBlock(final BlockVector3 position) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            try {
                return adapter.getBlock(BukkitAdapter.adapt(this.getWorld(), position)).toImmutableState();
            }
            catch (final Exception e) {
                if (!BukkitWorld.hasWarnedImplError) {
                    BukkitWorld.hasWarnedImplError = true;
                    BukkitWorld.LOGGER.warn("Unable to retrieve block via impl adapter", (Throwable)e);
                }
            }
        }
        if (WorldEditPlugin.getInstance().getLocalConfiguration().unsupportedVersionEditing) {
            final Block bukkitBlock = this.getWorld().getBlockAt(position.getBlockX(), position.getBlockY(), position.getBlockZ());
            return BukkitAdapter.adapt(bukkitBlock.getBlockData());
        }
        throw new RuntimeException(new UnsupportedVersionEditException());
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block, final SideEffectSet sideEffects) {
        if (this.worldNativeAccess != null) {
            try {
                return this.worldNativeAccess.setBlock(position, block, sideEffects);
            }
            catch (final Exception e) {
                if (block instanceof BaseBlock && ((BaseBlock)block).getNbt() != null) {
                    BukkitWorld.LOGGER.warn("Tried to set a corrupt tile entity at " + position.toString() + ": " + ((BaseBlock)block).getNbt(), (Throwable)e);
                }
                else {
                    BukkitWorld.LOGGER.warn("Failed to set block via adapter, falling back to generic", (Throwable)e);
                }
            }
        }
        final Block bukkitBlock = this.getWorld().getBlockAt(position.getBlockX(), position.getBlockY(), position.getBlockZ());
        bukkitBlock.setBlockData(BukkitAdapter.adapt(block), sideEffects.doesApplyAny());
        return true;
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            return adapter.getFullBlock(BukkitAdapter.adapt(this.getWorld(), position));
        }
        return this.getBlock(position).toBaseBlock();
    }
    
    @Override
    public Set<SideEffect> applySideEffects(final BlockVector3 position, final com.sk89q.worldedit.world.block.BlockState previousType, final SideEffectSet sideEffectSet) {
        if (this.worldNativeAccess != null) {
            this.worldNativeAccess.applySideEffects(position, previousType, sideEffectSet);
            return (Set<SideEffect>)Sets.intersection((Set)WorldEditPlugin.getInstance().getInternalPlatform().getSupportedSideEffects(), (Set)sideEffectSet.getSideEffectsToApply());
        }
        return (Set<SideEffect>)ImmutableSet.of();
    }
    
    @Override
    public boolean useItem(final BlockVector3 position, final BaseItem item, final Direction face) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        return adapter != null && adapter.simulateItemUse(this.getWorld(), position, item, face);
    }
    
    @Override
    public boolean fullySupports3DBiomes() {
        return (BukkitWorld.HAS_3D_BIOMES && this.getWorld().getEnvironment() != org.bukkit.World.Environment.NORMAL) || PaperLib.isVersion(18);
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        if (BukkitWorld.HAS_3D_BIOMES) {
            return BukkitAdapter.adapt(this.getWorld().getBiome(position.getBlockX(), position.getBlockY(), position.getBlockZ()));
        }
        return BukkitAdapter.adapt(this.getWorld().getBiome(position.getBlockX(), position.getBlockZ()));
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        if (BukkitWorld.HAS_3D_BIOMES) {
            this.getWorld().setBiome(position.getBlockX(), position.getBlockY(), position.getBlockZ(), BukkitAdapter.adapt(biome));
        }
        else {
            this.getWorld().setBiome(position.getBlockX(), position.getBlockZ(), BukkitAdapter.adapt(biome));
        }
        return true;
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return this.setBlock(BlockVector3.at(x, y, z), block);
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tile) throws WorldEditException {
        return false;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        return this.setBiome(BlockVector3.at(x, y, z), biome);
    }
    
    @Override
    public void refreshChunk(final int chunkX, final int chunkZ) {
        this.getWorld().refreshChunk(chunkX, chunkZ);
    }
    
    @Override
    public IChunkGet get(final int chunkX, final int chunkZ) {
        return WorldEditPlugin.getInstance().getBukkitImplAdapter().get(this.getWorldChecked(), chunkX, chunkZ);
    }
    
    @Override
    public void sendFakeChunk(final Player player, final ChunkPacket packet) {
        final org.bukkit.entity.Player bukkitPlayer = BukkitAdapter.adapt(player);
        WorldEditPlugin.getInstance().getBukkitImplAdapter().sendFakeChunk(this.getWorld(), bukkitPlayer, packet);
    }
    
    @Override
    public void flush() {
        if (this.worldNativeAccess != null) {
            this.worldNativeAccess.flush();
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        effects = new HashMap<Integer, Effect>();
        for (final Effect effect : Effect.values()) {
            final int id = effect.getId();
            BukkitWorld.effects.put(id, effect);
        }
        boolean temp;
        try {
            org.bukkit.World.class.getMethod("getBiome", Integer.TYPE, Integer.TYPE, Integer.TYPE);
            temp = true;
        }
        catch (final NoSuchMethodException e) {
            temp = false;
        }
        HAS_3D_BIOMES = temp;
        try {
            org.bukkit.World.class.getMethod("getMinHeight", (Class<?>[])new Class[0]);
            temp = true;
        }
        catch (final NoSuchMethodException e) {
            temp = false;
        }
        HAS_MIN_Y = temp;
        treeTypeMapping = new EnumMap<TreeGenerator.TreeType, TreeType>(TreeGenerator.TreeType.class);
        for (final TreeGenerator.TreeType type : TreeGenerator.TreeType.values()) {
            try {
                final TreeType bukkitType = TreeType.valueOf(type.name());
                BukkitWorld.treeTypeMapping.put(type, bukkitType);
            }
            catch (final IllegalArgumentException ex) {}
        }
        BukkitWorld.treeTypeMapping.put(TreeGenerator.TreeType.SHORT_JUNGLE, TreeType.SMALL_JUNGLE);
        BukkitWorld.treeTypeMapping.put(TreeGenerator.TreeType.RANDOM, TreeType.BROWN_MUSHROOM);
        BukkitWorld.treeTypeMapping.put(TreeGenerator.TreeType.RANDOM_REDWOOD, TreeType.REDWOOD);
        BukkitWorld.treeTypeMapping.put(TreeGenerator.TreeType.PINE, TreeType.REDWOOD);
        BukkitWorld.treeTypeMapping.put(TreeGenerator.TreeType.RANDOM_BIRCH, TreeType.BIRCH);
        BukkitWorld.treeTypeMapping.put(TreeGenerator.TreeType.RANDOM_JUNGLE, TreeType.JUNGLE);
        BukkitWorld.treeTypeMapping.put(TreeGenerator.TreeType.RANDOM_MUSHROOM, TreeType.BROWN_MUSHROOM);
        final TreeGenerator.TreeType[] values3 = TreeGenerator.TreeType.values();
        for (int length3 = values3.length, k = 0; k < length3; ++k) {
            final TreeGenerator.TreeType type = values3[k];
            if (BukkitWorld.treeTypeMapping.get(type) == null) {
                BukkitWorld.LOGGER.error("No TreeType mapping for TreeGenerator.TreeType." + type);
                BukkitWorld.LOGGER.info("The above message is displayed because your FAWE version is newer than {} and contains features of future minecraft versions which do not exist in {} hence the tree type{} is not available. This is not an error. This version will work on your version of Minecraft.This is an informative message only.", (Object)Bukkit.getVersion(), (Object)Bukkit.getVersion(), (Object)type);
            }
        }
        BukkitWorld.hasWarnedImplError = false;
    }
}
