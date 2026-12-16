// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import org.bukkit.Material;
import org.bukkit.DyeColor;
import java.lang.reflect.Array;
import java.util.Map;
import org.bukkit.Chunk;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import java.lang.reflect.Field;
import javax.annotation.Nullable;
import java.util.Objects;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.lang.invoke.MethodHandle;

public final class NMSExtras
{
    public static final Class<?> EntityLivingClass;
    private static final MethodHandle GET_ENTITY_HANDLE;
    public static final MethodHandle EXP_PACKET;
    public static final MethodHandle ENTITY_PACKET;
    public static final MethodHandle WORLD_HANDLE;
    public static final MethodHandle ENTITY_HANDLE;
    public static final MethodHandle LIGHTNING_ENTITY;
    public static final MethodHandle VEC3D;
    public static final MethodHandle GET_DATA_WATCHER;
    public static final MethodHandle DATA_WATCHER_GET_ITEM;
    public static final MethodHandle DATA_WATCHER_SET_ITEM;
    public static final MethodHandle PACKET_PLAY_OUT_OPEN_SIGN_EDITOR;
    public static final MethodHandle PACKET_PLAY_OUT_BLOCK_CHANGE;
    public static final MethodHandle ANIMATION_PACKET;
    public static final MethodHandle ANIMATION_TYPE;
    public static final MethodHandle ANIMATION_ENTITY_ID;
    public static final MethodHandle PLAY_OUT_MULTI_BLOCK_CHANGE_PACKET;
    public static final MethodHandle MULTI_BLOCK_CHANGE_INFO;
    public static final MethodHandle CHUNK_WRAPPER_SET;
    public static final MethodHandle CHUNK_WRAPPER;
    public static final MethodHandle SHORTS_OR_INFO;
    public static final MethodHandle SET_BLOCK_DATA;
    public static final MethodHandle BLOCK_POSITION;
    public static final MethodHandle PLAY_BLOCK_ACTION;
    public static final MethodHandle GET_BUKKIT_ENTITY;
    public static final MethodHandle GET_BLOCK_TYPE;
    public static final MethodHandle GET_BLOCK;
    public static final MethodHandle GET_IBLOCK_DATA;
    public static final MethodHandle SANITIZE_LINES;
    public static final MethodHandle TILE_ENTITY_SIGN;
    public static final MethodHandle TILE_ENTITY_SIGN__GET_UPDATE_PACKET;
    public static final MethodHandle TILE_ENTITY_SIGN__SET_LINE;
    public static final MethodHandle SIGN_TEXT;
    public static final Class<?> MULTI_BLOCK_CHANGE_INFO_CLASS;
    public static final Class<?> BLOCK_DATA;
    
    private NMSExtras() {
    }
    
    public static void setExp(final Player player, final float bar, final int lvl, final int exp) {
        try {
            final Object packet = NMSExtras.EXP_PACKET.invoke(bar, lvl, exp);
            ReflectionUtils.sendPacket(player, packet);
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
    }
    
    public static void lightning(final Player player, final Location location, final boolean sound) {
        lightning(Collections.singletonList(player), location, sound);
    }
    
    public static void lightning(final Collection<Player> players, final Location location, final boolean sound) {
        try {
            final Object world = NMSExtras.WORLD_HANDLE.invoke(location.getWorld());
            if (!ReflectionUtils.supports(16)) {
                final Object lightningBolt = NMSExtras.LIGHTNING_ENTITY.invoke(world, location.getX(), location.getY(), location.getZ(), false, false);
                final Object packet = NMSExtras.ENTITY_PACKET.invoke(lightningBolt);
                for (final Player player : players) {
                    if (sound) {
                        XSound.ENTITY_LIGHTNING_BOLT_THUNDER.record().soundPlayer().forPlayers(player).play();
                    }
                    ReflectionUtils.sendPacket(player, packet);
                }
            }
            else {
                final Class<?> nmsEntityType = ReflectionUtils.getNMSClass("world.entity", "EntityTypes");
                final Object lightningType = nmsEntityType.getField(ReflectionUtils.supports(17) ? "U" : "LIGHTNING_BOLT").get(nmsEntityType);
                final Object lightningBolt2 = NMSExtras.LIGHTNING_ENTITY.invoke(lightningType, world);
                final Object lightningBoltID = lightningBolt2.getClass().getMethod("getId", (Class<?>[])new Class[0]).invoke(lightningBolt2, new Object[0]);
                final Object lightningBoltUUID = lightningBolt2.getClass().getMethod("getUniqueID", (Class<?>[])new Class[0]).invoke(lightningBolt2, new Object[0]);
                final Object vec3D = NMSExtras.VEC3D.invoke(0.0, 0.0, 0.0);
                final Object packet2 = NMSExtras.ENTITY_PACKET.invoke(lightningBoltID, lightningBoltUUID, location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f, lightningType, 0, vec3D);
                for (final Player player2 : players) {
                    if (sound) {
                        XSound.ENTITY_LIGHTNING_BOLT_THUNDER.record().soundPlayer().forPlayers(player2).play();
                    }
                    ReflectionUtils.sendPacket(player2, packet2);
                }
            }
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    public static Object getData(final Object dataWatcher, final Object dataWatcherObject) {
        try {
            return NMSExtras.DATA_WATCHER_GET_ITEM.invoke(dataWatcher, dataWatcherObject);
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    @Nullable
    public static Object getEntityHandle(final Entity entity) {
        Objects.requireNonNull(entity, "Cannot get handle of null entity");
        try {
            return NMSExtras.GET_ENTITY_HANDLE.invoke(entity);
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }
    
    public static Object getDataWatcher(final Object handle) {
        try {
            return NMSExtras.GET_DATA_WATCHER.invoke(handle);
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Object setData(final Object dataWatcher, final Object dataWatcherObject, final Object value) {
        try {
            return NMSExtras.DATA_WATCHER_SET_ITEM.invoke(dataWatcher, dataWatcherObject, value);
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Object getStaticFieldIgnored(final Class<?> clazz, final String name) {
        return getStaticField(clazz, name, true);
    }
    
    public static Object getStaticField(final Class<?> clazz, final String name, final boolean silent) {
        try {
            final Field field = clazz.getDeclaredField(name);
            field.setAccessible(true);
            return field.get(null);
        }
        catch (final Throwable e) {
            if (!silent) {
                throw new RuntimeException(e);
            }
            return null;
        }
    }
    
    public static void spinEntity(final LivingEntity entity, final boolean enabled) {
        if (!EntityPose.SPIN_ATTACK.isSupported()) {
            throw new UnsupportedOperationException("Spin attacks are not supported in " + ReflectionUtils.getVersionInformation());
        }
        setLivingEntityFlag((Entity)entity, LivingEntityFlags.SPIN_ATTACK.getBit(), enabled);
    }
    
    public static void setLivingEntityFlag(final Entity entity, final int index, final boolean flag) {
        final Object handle = getEntityHandle(entity);
        final Object dataWatcher = getDataWatcher(handle);
        final Object flagItem = DataWatcherItemType.DATA_LIVING_ENTITY_FLAGS.getId();
        final byte currentFlags = (byte)getData(dataWatcher, flagItem);
        int newFlags;
        if (flag) {
            newFlags = (currentFlags | index);
        }
        else {
            newFlags = (currentFlags & ~index);
        }
        setData(dataWatcher, flagItem, (byte)newFlags);
    }
    
    public static boolean hasLivingEntityFlag(final Entity entity, final int index) {
        final Object handle = getEntityHandle(entity);
        final Object dataWatcher = getDataWatcher(handle);
        final byte flags = (byte)getData(dataWatcher, DataWatcherItemType.DATA_LIVING_ENTITY_FLAGS.getId());
        return (flags & index) != 0x0;
    }
    
    public boolean isAutoSpinAttack(final LivingEntity entity) {
        return hasLivingEntityFlag((Entity)entity, LivingEntityFlags.SPIN_ATTACK.getBit());
    }
    
    public static void animation(final Collection<? extends Player> players, final LivingEntity entity, final Animation animation) {
        try {
            Object packet;
            if (ReflectionUtils.supports(17)) {
                packet = NMSExtras.ANIMATION_PACKET.invoke(NMSExtras.ENTITY_HANDLE.invoke(entity), animation.ordinal());
            }
            else {
                packet = NMSExtras.ANIMATION_PACKET.invoke();
                NMSExtras.ANIMATION_TYPE.invoke(packet, animation.ordinal());
                NMSExtras.ANIMATION_ENTITY_ID.invoke(packet, entity.getEntityId());
            }
            for (final Player player : players) {
                ReflectionUtils.sendPacket(player, packet);
            }
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    public static void chest(final Block chest, final boolean open) {
        final Location location = chest.getLocation();
        try {
            final Object world = NMSExtras.WORLD_HANDLE.invoke(location.getWorld());
            final Object position = ReflectionUtils.v(19, () -> {
                try {
                    return NMSExtras.BLOCK_POSITION.invoke(location.getBlockX(), location.getBlockY(), location.getBlockZ());
                }
                catch (final Throwable e) {
                    throw new RuntimeException(e);
                }
            }).orElse(() -> {
                try {
                    return NMSExtras.BLOCK_POSITION.invoke(location.getX(), location.getY(), location.getZ());
                }
                catch (final Throwable e2) {
                    throw new RuntimeException(e2);
                }
            });
            final Object block = NMSExtras.GET_BLOCK.invoke(NMSExtras.GET_BLOCK_TYPE.invoke(world, position));
            NMSExtras.PLAY_BLOCK_ACTION.invoke(world, position, block, 1, (int)(open ? 1 : 0));
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    @Deprecated
    protected static void sendBlockChange(final Player player, final Chunk chunk, final Map<WorldlessBlockWrapper, Object> blocks) {
        try {
            final Object packet = NMSExtras.PLAY_OUT_MULTI_BLOCK_CHANGE_PACKET.invoke();
            if (ReflectionUtils.supports(16)) {
                final Object wrapper = NMSExtras.CHUNK_WRAPPER.invoke(chunk.getX(), chunk.getZ());
                NMSExtras.CHUNK_WRAPPER_SET.invoke(wrapper);
                final Object dataArray = Array.newInstance(NMSExtras.BLOCK_DATA, blocks.size());
                final Object shortArray = Array.newInstance(Short.TYPE, blocks.size());
                int i = 0;
                for (final Map.Entry<WorldlessBlockWrapper, Object> entry : blocks.entrySet()) {
                    final Block loc = entry.getKey().block;
                    final int x = loc.getX() & 0xF;
                    final int y = loc.getY() & 0xF;
                    final int z = loc.getZ() & 0xF;
                    ++i;
                }
                NMSExtras.SHORTS_OR_INFO.invoke(packet, shortArray);
                NMSExtras.SET_BLOCK_DATA.invoke(packet, dataArray);
            }
            else {
                final Object wrapper = NMSExtras.CHUNK_WRAPPER.invoke(chunk.getX(), chunk.getZ());
                NMSExtras.CHUNK_WRAPPER_SET.invoke(wrapper);
                final Object array = Array.newInstance(NMSExtras.MULTI_BLOCK_CHANGE_INFO_CLASS, blocks.size());
                int j = 0;
                for (final Map.Entry<WorldlessBlockWrapper, Object> entry2 : blocks.entrySet()) {
                    final Block loc2 = entry2.getKey().block;
                    final int x2 = loc2.getX() & 0xF;
                    final int z2 = loc2.getZ() & 0xF;
                    ++j;
                }
                NMSExtras.SHORTS_OR_INFO.invoke(packet, array);
            }
            ReflectionUtils.sendPacketSync(player, packet);
        }
        catch (final Throwable throwable) {
            throwable.printStackTrace();
        }
    }
    
    public static void openSign(final Player player, final DyeColor textColor, final String[] lines, final boolean frontSide) {
        try {
            final Location loc = player.getLocation();
            final Object position = NMSExtras.BLOCK_POSITION.invoke(loc.getBlockX(), 1, loc.getBlockY());
            final Object signBlockData = NMSExtras.GET_IBLOCK_DATA.invoke(Material.OAK_SIGN, (byte)0);
            final Object blockChangePacket = NMSExtras.PACKET_PLAY_OUT_BLOCK_CHANGE.invoke(position, signBlockData);
            final Object components = NMSExtras.SANITIZE_LINES.invoke((Object[])lines);
            final Object tileSign = NMSExtras.TILE_ENTITY_SIGN.invoke(position, signBlockData);
            if (ReflectionUtils.supports(20)) {
                final Class<?> EnumColor = ReflectionUtils.getNMSClass("world.item.EnumColor");
                Object enumColor = null;
                for (final Field field : EnumColor.getFields()) {
                    final Object color = field.get(null);
                    final String colorName = (String)EnumColor.getDeclaredMethod("b", (Class<?>[])new Class[0]).invoke(color, new Object[0]);
                    if (textColor.name().equalsIgnoreCase(colorName)) {
                        enumColor = color;
                        break;
                    }
                }
                final Object signText = NMSExtras.SIGN_TEXT.invoke(components, components, enumColor, frontSide);
                NMSExtras.TILE_ENTITY_SIGN__SET_LINE.invoke(signText, true);
            }
            else {
                for (int i = 0; i < lines.length; ++i) {
                    final Object component = Array.get(components, i);
                    NMSExtras.TILE_ENTITY_SIGN__SET_LINE.invoke(tileSign, i, component, component);
                }
            }
            final Object signLinesUpdatePacket = NMSExtras.TILE_ENTITY_SIGN__GET_UPDATE_PACKET.invoke(tileSign);
            final Object signPacket = ReflectionUtils.v(20, NMSExtras.PACKET_PLAY_OUT_OPEN_SIGN_EDITOR.invoke(position, true)).orElse(NMSExtras.PACKET_PLAY_OUT_OPEN_SIGN_EDITOR.invoke(position));
            ReflectionUtils.sendPacket(player, blockChangePacket, signLinesUpdatePacket, signPacket);
        }
        catch (final Throwable x) {
            x.printStackTrace();
        }
    }
    
    static {
        EntityLivingClass = ReflectionUtils.getNMSClass("world.entity", "EntityLiving");
        MULTI_BLOCK_CHANGE_INFO_CLASS = null;
        BLOCK_DATA = ReflectionUtils.getNMSClass("world.level.block.state", "IBlockData");
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        MethodHandle expPacket = null;
        MethodHandle entityPacket = null;
        MethodHandle worldHandle = null;
        MethodHandle entityHandle = null;
        MethodHandle lightning = null;
        MethodHandle vec3D = null;
        MethodHandle signEditorPacket = null;
        MethodHandle packetPlayOutBlockChange = null;
        MethodHandle animationPacket = null;
        MethodHandle animationType = null;
        MethodHandle animationEntityId = null;
        MethodHandle getBukkitEntity = null;
        MethodHandle blockPosition = null;
        MethodHandle playBlockAction = null;
        MethodHandle getBlockType = null;
        MethodHandle getBlock = null;
        MethodHandle getIBlockData = null;
        MethodHandle sanitizeLines = null;
        MethodHandle tileEntitySign = null;
        MethodHandle tileEntitySign_getUpdatePacket = null;
        MethodHandle tileEntitySign_setLine = null;
        MethodHandle signText = null;
        final MethodHandle playOutMultiBlockChange = null;
        final MethodHandle multiBlockChangeInfo = null;
        MethodHandle chunkWrapper = null;
        final MethodHandle chunkWrapperSet = null;
        final MethodHandle shortsOrInfo = null;
        final MethodHandle setBlockData = null;
        MethodHandle getDataWatcher = null;
        MethodHandle dataWatcherGetItem = null;
        MethodHandle dataWatcherSetItem = null;
        MethodHandle getHandle = null;
        try {
            final Class<?> CraftEntityClass = ReflectionUtils.getCraftClass("entity.CraftEntity");
            final Class<?> nmsEntityType = ReflectionUtils.getNMSClass("world.entity", "EntityTypes");
            final Class<?> nmsEntity = ReflectionUtils.getNMSClass("world.entity", "Entity");
            final Class<?> craftEntity = ReflectionUtils.getCraftClass("entity.CraftEntity");
            final Class<?> nmsVec3D = ReflectionUtils.getNMSClass("world.phys", "Vec3D");
            final Class<?> world = ReflectionUtils.getNMSClass("world.level", "World");
            final Class<?> signOpenPacket = ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutOpenSignEditor");
            final Class<?> packetPlayOutBlockChangeClass = ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutBlockChange");
            final Class<?> CraftMagicNumbers = ReflectionUtils.getCraftClass("util.CraftMagicNumbers");
            final Class<?> CraftSign = ReflectionUtils.getCraftClass("block.CraftSign");
            final Class<?> IChatBaseComponent = ReflectionUtils.getNMSClass("network.chat", "IChatBaseComponent");
            final Class<?> TileEntitySign = ReflectionUtils.getNMSClass("world.level.block.entity", "TileEntitySign");
            final Class<?> PacketPlayOutTileEntityData = ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutTileEntityData");
            final Class<?> DataWatcherClass = ReflectionUtils.getNMSClass("network.syncher", "DataWatcher");
            final Class<?> DataWatcherItemClass = ReflectionUtils.getNMSClass("network.syncher", "DataWatcher$Item");
            final Class<?> DataWatcherObjectClass = ReflectionUtils.getNMSClass("network.syncher", "DataWatcherObject");
            getHandle = lookup.findVirtual(CraftEntityClass, "getHandle", MethodType.methodType(nmsEntity));
            getDataWatcher = lookup.findVirtual(nmsEntity, ReflectionUtils.v(20, 5, "ap").v(20, 4, "an").v(20, 2, "al").v(19, "aj").v(18, "ai").orElse("getDataWatcher"), MethodType.methodType(DataWatcherClass));
            dataWatcherGetItem = lookup.findVirtual(DataWatcherClass, ReflectionUtils.v(20, 5, "a").v(20, "b").v(18, "a").orElse("get"), MethodType.methodType(Object.class, DataWatcherObjectClass));
            dataWatcherSetItem = lookup.findVirtual(DataWatcherClass, ReflectionUtils.v(20, 5, "a").v(18, "b").orElse("set"), MethodType.methodType(Void.TYPE, DataWatcherObjectClass, Object.class));
            getBukkitEntity = lookup.findVirtual(nmsEntity, "getBukkitEntity", MethodType.methodType(craftEntity));
            entityHandle = lookup.findVirtual(craftEntity, "getHandle", MethodType.methodType(nmsEntity));
            expPacket = lookup.findConstructor(ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutExperience"), MethodType.methodType(Void.TYPE, Float.TYPE, Integer.TYPE, Integer.TYPE));
            if (!ReflectionUtils.supports(16)) {
                entityPacket = lookup.findConstructor(ReflectionUtils.getNMSClass("PacketPlayOutSpawnEntityWeather"), MethodType.methodType(Void.TYPE, nmsEntity));
            }
            else {
                vec3D = lookup.findConstructor(nmsVec3D, MethodType.methodType(Void.TYPE, Double.TYPE, Double.TYPE, Double.TYPE));
                final List<Class<?>> spawnTypes = new ArrayList<Class<?>>(Arrays.asList(Integer.TYPE, UUID.class, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE, Float.TYPE, nmsEntityType, Integer.TYPE, nmsVec3D));
                if (ReflectionUtils.supports(19)) {
                    spawnTypes.add(Double.TYPE);
                }
                entityPacket = lookup.findConstructor(ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutSpawnEntity"), MethodType.methodType(Void.TYPE, spawnTypes));
            }
            worldHandle = lookup.findVirtual(ReflectionUtils.getCraftClass("CraftWorld"), "getHandle", MethodType.methodType(ReflectionUtils.getNMSClass("server.level", "WorldServer")));
            if (!ReflectionUtils.supports(16)) {
                lightning = lookup.findConstructor(ReflectionUtils.getNMSClass("world.entity", "EntityLightning"), MethodType.methodType(Void.TYPE, world, Double.TYPE, Double.TYPE, Double.TYPE, Boolean.TYPE, Boolean.TYPE));
            }
            else {
                lightning = lookup.findConstructor(ReflectionUtils.getNMSClass("world.entity", "EntityLightning"), MethodType.methodType(Void.TYPE, nmsEntityType, world));
            }
            final Class<?> playOutMultiBlockChangeClass = ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutMultiBlockChange");
            final Class<?> chunkCoordIntPairClass = ReflectionUtils.getNMSClass("world.level", "ChunkCoordIntPair");
            try {
                if (!ReflectionUtils.supports(16)) {
                    chunkWrapper = lookup.findConstructor(chunkCoordIntPairClass, MethodType.methodType(Void.TYPE, Integer.TYPE, Integer.TYPE));
                }
            }
            catch (final NoSuchMethodException | IllegalAccessException e) {
                e.printStackTrace();
            }
            final Class<?> animation = ReflectionUtils.getNMSClass("network.protocol.game", "PacketPlayOutAnimation");
            animationPacket = lookup.findConstructor(animation, ReflectionUtils.supports(17) ? MethodType.methodType(Void.TYPE, nmsEntity, Integer.TYPE) : MethodType.methodType(Void.TYPE));
            if (!ReflectionUtils.supports(17)) {
                Field field = animation.getDeclaredField("a");
                field.setAccessible(true);
                animationEntityId = lookup.unreflectSetter(field);
                field = animation.getDeclaredField("b");
                field.setAccessible(true);
                animationType = lookup.unreflectSetter(field);
            }
            final Class<?> blockPos = ReflectionUtils.getNMSClass("core", "BlockPosition");
            final Class<?> block = ReflectionUtils.getNMSClass("world.level.block", "Block");
            blockPosition = lookup.findConstructor(blockPos, ReflectionUtils.v(19, MethodType.methodType(Void.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE)).orElse(MethodType.methodType(Void.TYPE, Double.TYPE, Double.TYPE, Double.TYPE)));
            getBlockType = lookup.findVirtual(world, ReflectionUtils.v(18, "a_").orElse("getType"), MethodType.methodType(NMSExtras.BLOCK_DATA, blockPos));
            getBlock = lookup.findVirtual(NMSExtras.BLOCK_DATA, ReflectionUtils.v(18, "b").orElse("getBlock"), MethodType.methodType(block));
            playBlockAction = lookup.findVirtual(world, ReflectionUtils.v(18, "a").orElse("playBlockAction"), MethodType.methodType(Void.TYPE, blockPos, block, Integer.TYPE, Integer.TYPE));
            signEditorPacket = lookup.findConstructor(signOpenPacket, ReflectionUtils.v(20, MethodType.methodType(Void.TYPE, blockPos, Boolean.TYPE)).orElse(MethodType.methodType(Void.TYPE, blockPos)));
            if (ReflectionUtils.supports(17)) {
                packetPlayOutBlockChange = lookup.findConstructor(packetPlayOutBlockChangeClass, MethodType.methodType(Void.TYPE, blockPos, NMSExtras.BLOCK_DATA));
                getIBlockData = lookup.findStatic(CraftMagicNumbers, "getBlock", MethodType.methodType(NMSExtras.BLOCK_DATA, Material.class, Byte.TYPE));
                sanitizeLines = lookup.findStatic(CraftSign, ReflectionUtils.v(17, "sanitizeLines").orElse("SANITIZE_LINES"), MethodType.methodType(ReflectionUtils.toArrayClass(IChatBaseComponent), String[].class));
                tileEntitySign = lookup.findConstructor(TileEntitySign, MethodType.methodType(Void.TYPE, blockPos, NMSExtras.BLOCK_DATA));
                tileEntitySign_getUpdatePacket = lookup.findVirtual(TileEntitySign, ReflectionUtils.v(20, 5, "l").v(20, 4, "m").v(20, "j").v(19, "f").v(18, "c").orElse("getUpdatePacket"), MethodType.methodType(PacketPlayOutTileEntityData));
                if (ReflectionUtils.supports(20)) {
                    final Class<?> SignText = ReflectionUtils.getNMSClass("world.level.block.entity.SignText");
                    tileEntitySign_setLine = lookup.findVirtual(TileEntitySign, "a", MethodType.methodType(Boolean.TYPE, SignText, Boolean.TYPE));
                    final Class<?> EnumColor = ReflectionUtils.getNMSClass("world.item.EnumColor");
                    signText = lookup.findConstructor(SignText, MethodType.methodType(Void.TYPE, IChatBaseComponent.arrayType(), IChatBaseComponent.arrayType(), EnumColor, Boolean.TYPE));
                }
                else {
                    tileEntitySign_setLine = lookup.findVirtual(TileEntitySign, "a", MethodType.methodType(Void.TYPE, Integer.TYPE, IChatBaseComponent, IChatBaseComponent));
                }
            }
        }
        catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException ex) {
            ex.printStackTrace();
        }
        GET_ENTITY_HANDLE = getHandle;
        GET_DATA_WATCHER = getDataWatcher;
        DATA_WATCHER_GET_ITEM = dataWatcherGetItem;
        DATA_WATCHER_SET_ITEM = dataWatcherSetItem;
        EXP_PACKET = expPacket;
        ENTITY_PACKET = entityPacket;
        WORLD_HANDLE = worldHandle;
        ENTITY_HANDLE = entityHandle;
        LIGHTNING_ENTITY = lightning;
        VEC3D = vec3D;
        PACKET_PLAY_OUT_OPEN_SIGN_EDITOR = signEditorPacket;
        PACKET_PLAY_OUT_BLOCK_CHANGE = packetPlayOutBlockChange;
        ANIMATION_PACKET = animationPacket;
        ANIMATION_TYPE = animationType;
        ANIMATION_ENTITY_ID = animationEntityId;
        BLOCK_POSITION = blockPosition;
        PLAY_BLOCK_ACTION = playBlockAction;
        GET_BLOCK_TYPE = getBlockType;
        GET_BLOCK = getBlock;
        GET_IBLOCK_DATA = getIBlockData;
        SANITIZE_LINES = sanitizeLines;
        TILE_ENTITY_SIGN = tileEntitySign;
        TILE_ENTITY_SIGN__GET_UPDATE_PACKET = tileEntitySign_getUpdatePacket;
        TILE_ENTITY_SIGN__SET_LINE = tileEntitySign_setLine;
        GET_BUKKIT_ENTITY = getBukkitEntity;
        PLAY_OUT_MULTI_BLOCK_CHANGE_PACKET = playOutMultiBlockChange;
        MULTI_BLOCK_CHANGE_INFO = multiBlockChangeInfo;
        CHUNK_WRAPPER = chunkWrapper;
        CHUNK_WRAPPER_SET = chunkWrapperSet;
        SHORTS_OR_INFO = shortsOrInfo;
        SET_BLOCK_DATA = setBlockData;
        SIGN_TEXT = signText;
    }
    
    public enum EntityPose
    {
        STANDING("a"), 
        FALL_FLYING("b"), 
        SLEEPING("c"), 
        SWIMMING("d"), 
        SPIN_ATTACK("e"), 
        CROUCHING("f"), 
        LONG_JUMPING("g"), 
        DYING("h"), 
        CROAKING("i"), 
        USING_TONGUE("j"), 
        SITTING("k"), 
        ROARING("l"), 
        SNIFFING("m"), 
        EMERGING("n"), 
        DIGGING("o");
        
        public final Object enumValue;
        private final boolean supported;
        
        private EntityPose(final String fieldName) {
            boolean supported = true;
            Object enumValue = null;
            try {
                final Class<?> entityPose = ReflectionUtils.getNMSClass("world.entity", "EntityPose");
                enumValue = entityPose.getDeclaredField(ReflectionUtils.v(17, fieldName).orElse(this.name())).get(null);
            }
            catch (final Throwable e) {
                supported = false;
            }
            this.supported = supported;
            this.enumValue = enumValue;
        }
        
        public boolean isSupported() {
            return this.supported;
        }
        
        public Object getEnumValue() {
            return this.enumValue;
        }
    }
    
    public enum DataWatcherItemType
    {
        DATA_LIVING_ENTITY_FLAGS(NMSExtras.getStaticFieldIgnored(NMSExtras.EntityLivingClass, "t"));
        
        private final Object id;
        private final boolean supported;
        
        private DataWatcherItemType(final Object DataWatcherObject) {
            boolean supported = true;
            Object id = null;
            try {
                id = DataWatcherObject;
            }
            catch (final Throwable e) {
                supported = false;
            }
            this.supported = supported;
            this.id = id;
        }
        
        public boolean isSupported() {
            return this.supported;
        }
        
        public Object getId() {
            return this.id;
        }
    }
    
    public enum LivingEntityFlags
    {
        SPIN_ATTACK(4);
        
        private final byte bit;
        
        private LivingEntityFlags(final int bit) {
            this.bit = (byte)bit;
        }
        
        public byte getBit() {
            return this.bit;
        }
    }
    
    public enum Animation
    {
        SWING_MAIN_ARM, 
        HURT, 
        LEAVE_BED, 
        SWING_OFF_HAND, 
        CRITICAL_EFFECT, 
        MAGIC_CRITICAL_EFFECT;
    }
    
    public static class WorldlessBlockWrapper
    {
        public final Block block;
        
        public WorldlessBlockWrapper(final Block block) {
            this.block = block;
        }
        
        @Override
        public int hashCode() {
            return (this.block.getY() + this.block.getZ() * 31) * 31 + this.block.getX();
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Block)) {
                return false;
            }
            final Block other = (Block)obj;
            return this.block.getX() == other.getX() && this.block.getY() == other.getY() && this.block.getZ() == other.getZ();
        }
    }
}
