// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import java.util.HashMap;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.WorldEditException;
import org.bukkit.inventory.ItemStack;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import javax.annotation.Nonnull;
import org.bukkit.entity.EntityType;
import com.sk89q.worldedit.world.biome.BiomeType;
import org.bukkit.block.Biome;
import org.bukkit.GameMode;
import org.bukkit.entity.Entity;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.Extent;
import com.google.common.base.Preconditions;
import org.bukkit.Location;
import com.sk89q.worldedit.util.Direction;
import javax.annotation.Nullable;
import org.bukkit.block.BlockFace;
import com.sk89q.worldedit.extension.platform.PlayerProxy;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.extension.platform.Actor;
import org.bukkit.command.CommandSender;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import java.util.function.Supplier;
import java.util.Objects;
import com.fastasyncworldedit.bukkit.adapter.SimpleBukkitAdapter;
import org.bukkit.block.data.BlockData;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectMap;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.world.block.BlockType;
import org.bukkit.Material;
import java.util.EnumMap;
import com.sk89q.worldedit.extension.input.ParserContext;
import com.fastasyncworldedit.bukkit.adapter.IBukkitAdapter;

public enum BukkitAdapter
{
    INSTANCE;
    
    private final IBukkitAdapter adapter;
    private static final ParserContext TO_BLOCK_CONTEXT;
    private static final EnumMap<Material, BlockType> materialBlockTypeCache;
    private static final EnumMap<Material, ItemType> materialItemTypeCache;
    private static final Int2ObjectMap<BlockState> blockStateCache;
    private static final Map<String, BlockState> blockStateStringCache;
    private static final Int2ObjectMap<BlockData> blockDataCache;
    
    private BukkitAdapter() {
        final BukkitImplAdapter tmp = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        this.adapter = Objects.requireNonNullElseGet(tmp, (Supplier<? extends BukkitImplAdapter>)SimpleBukkitAdapter::new);
    }
    
    private static IBukkitAdapter getAdapter() {
        return BukkitAdapter.INSTANCE.adapter;
    }
    
    public static boolean equals(final BlockType blockType, final Material type) {
        return getAdapter().equals(blockType, type);
    }
    
    public static BukkitWorld asBukkitWorld(final World world) {
        return getAdapter().asBukkitWorld(world);
    }
    
    public static World adapt(final org.bukkit.World world) {
        return getAdapter().adapt(world);
    }
    
    public static Actor adapt(final CommandSender sender) {
        return WorldEditPlugin.getInstance().wrapCommandSender(sender);
    }
    
    public static BukkitPlayer adapt(final Player player) {
        return WorldEditPlugin.getInstance().wrapPlayer(player);
    }
    
    public static CommandSender adapt(final Actor actor) {
        if (actor instanceof final com.sk89q.worldedit.entity.Player player) {
            return (CommandSender)adapt(player);
        }
        if (actor instanceof final BukkitBlockCommandSender bukkitBlockCommandSender) {
            return (CommandSender)bukkitBlockCommandSender.getSender();
        }
        return ((BukkitCommandSender)actor).getSender();
    }
    
    public static Player adapt(com.sk89q.worldedit.entity.Player player) {
        player = PlayerProxy.unwrap(player);
        return (player == null) ? null : ((BukkitPlayer)player).getPlayer();
    }
    
    public static Direction adapt(@Nullable final BlockFace face) {
        if (face == null) {
            return null;
        }
        switch (face) {
            case NORTH: {
                return Direction.NORTH;
            }
            case SOUTH: {
                return Direction.SOUTH;
            }
            case WEST: {
                return Direction.WEST;
            }
            case EAST: {
                return Direction.EAST;
            }
            case DOWN: {
                return Direction.DOWN;
            }
            default: {
                return Direction.UP;
            }
        }
    }
    
    public static org.bukkit.World adapt(final World world) {
        return getAdapter().adapt(world);
    }
    
    public static com.sk89q.worldedit.util.Location adapt(final Location location) {
        Preconditions.checkNotNull((Object)location);
        final Vector3 position = asVector(location);
        return new com.sk89q.worldedit.util.Location(adapt(location.getWorld()), position, location.getYaw(), location.getPitch());
    }
    
    public static Location adapt(final com.sk89q.worldedit.util.Location location) {
        Preconditions.checkNotNull((Object)location);
        final Vector3 position = location;
        return new Location(adapt((World)location.getExtent()), position.getX(), position.getY(), position.getZ(), location.getYaw(), location.getPitch());
    }
    
    public static Location adapt(final org.bukkit.World world, final Vector3 position) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)position);
        return new Location(world, position.getX(), position.getY(), position.getZ());
    }
    
    public static Location adapt(final org.bukkit.World world, final BlockVector3 position) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)position);
        return new Location(world, (double)position.getX(), (double)position.getY(), (double)position.getZ());
    }
    
    public static Location adapt(final org.bukkit.World world, final com.sk89q.worldedit.util.Location location) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)location);
        return new Location(world, location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
    }
    
    public static Vector3 asVector(final Location location) {
        Preconditions.checkNotNull((Object)location);
        return Vector3.at(location.getX(), location.getY(), location.getZ());
    }
    
    public static BlockVector3 asBlockVector(final Location location) {
        Preconditions.checkNotNull((Object)location);
        return BlockVector3.at(location.getX(), location.getY(), location.getZ());
    }
    
    public static com.sk89q.worldedit.entity.Entity adapt(final Entity entity) {
        return getAdapter().adapt(entity);
    }
    
    public static Material adapt(final ItemType itemType) {
        return getAdapter().adapt(itemType);
    }
    
    public static Material adapt(final BlockType blockType) {
        return getAdapter().adapt(blockType);
    }
    
    public static com.sk89q.worldedit.world.gamemode.GameMode adapt(final GameMode gameMode) {
        return getAdapter().adapt(gameMode);
    }
    
    public static BiomeType adapt(final Biome biome) {
        return getAdapter().adapt(biome);
    }
    
    public static Biome adapt(final BiomeType biomeType) {
        return getAdapter().adapt(biomeType);
    }
    
    public static com.sk89q.worldedit.world.entity.EntityType adapt(final EntityType entityType) {
        return getAdapter().adapt(entityType);
    }
    
    public static EntityType adapt(final com.sk89q.worldedit.world.entity.EntityType entityType) {
        return getAdapter().adapt(entityType);
    }
    
    @Nullable
    public static BlockType asBlockType(final Material material) {
        return getAdapter().asBlockType(material);
    }
    
    @Nullable
    public static ItemType asItemType(final Material material) {
        return getAdapter().asItemType(material);
    }
    
    public static BlockState adapt(@Nonnull final BlockData blockData) {
        return getAdapter().adapt(blockData);
    }
    
    public static BlockData adapt(@Nonnull final BlockStateHolder block) {
        return getAdapter().adapt(block);
    }
    
    public static BlockState asBlockState(final ItemStack itemStack) throws WorldEditException {
        return getAdapter().asBlockState(itemStack);
    }
    
    public static BaseItemStack adapt(final ItemStack itemStack) {
        return getAdapter().adapt(itemStack);
    }
    
    public static ItemStack adapt(final BaseItemStack item) {
        return getAdapter().adapt(item);
    }
    
    static {
        (TO_BLOCK_CONTEXT = new ParserContext()).setRestricted(false);
        materialBlockTypeCache = new EnumMap<Material, BlockType>(Material.class);
        materialItemTypeCache = new EnumMap<Material, ItemType>(Material.class);
        blockStateCache = new Int2ObjectOpenHashMap<BlockState>();
        blockStateStringCache = new HashMap<String, BlockState>();
        blockDataCache = new Int2ObjectOpenHashMap<BlockData>();
    }
}
