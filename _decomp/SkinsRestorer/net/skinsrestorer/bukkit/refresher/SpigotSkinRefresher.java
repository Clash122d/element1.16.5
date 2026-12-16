// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.refresher;

import java.lang.reflect.Method;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.List;
import net.skinsrestorer.bukkit.utils.OPRefreshUtil;
import net.skinsrestorer.bukkit.mappings.ViaPacketData;
import java.util.HashSet;
import net.skinsrestorer.shared.utils.SRHelpers;
import net.skinsrestorer.shared.utils.FluentList;
import net.skinsrestorer.bukkit.utils.HandleReflection;
import org.bukkit.entity.Player;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.utils.ReflectionUtil;
import net.skinsrestorer.bukkit.utils.BukkitReflection;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.bukkit.SRBukkitAdapter;

public final class SpigotSkinRefresher implements SkinRefresher
{
    private final SRBukkitAdapter adapter;
    private final SRLogger logger;
    private final ViaRefreshProvider viaProvider;
    private final Class<?> playOutRespawnClass;
    private final Class<?> playOutPlayerInfoClass;
    private final Class<?> playOutPositionClass;
    private final Class<?> packetClass;
    private final Class<?> playOutHeldItemSlotClass;
    private final Enum<?> removePlayerEnum;
    private final Enum<?> addPlayerEnum;
    
    @Inject
    public SpigotSkinRefresher(final SRBukkitAdapter adapter, final SRLogger logger, final ViaRefreshProvider viaProvider) {
        this.adapter = adapter;
        this.logger = logger;
        this.viaProvider = viaProvider;
        try {
            this.packetClass = BukkitReflection.getNMSClass("Packet", "net.minecraft.network.protocol.Packet");
            this.playOutHeldItemSlotClass = BukkitReflection.getNMSClass("PacketPlayOutHeldItemSlot", "net.minecraft.network.protocol.game.PacketPlayOutHeldItemSlot");
            this.playOutPositionClass = BukkitReflection.getNMSClass("PacketPlayOutPosition", "net.minecraft.network.protocol.game.PacketPlayOutPosition");
            this.playOutPlayerInfoClass = BukkitReflection.getNMSClass("PacketPlayOutPlayerInfo", "net.minecraft.network.protocol.game.PacketPlayOutPlayerInfo");
            this.playOutRespawnClass = BukkitReflection.getNMSClass("PacketPlayOutRespawn", "net.minecraft.network.protocol.game.PacketPlayOutRespawn");
            Enum<?> removePlayerEnum;
            Enum<?> addPlayerEnum;
            try {
                removePlayerEnum = ReflectionUtil.getEnum(this.playOutPlayerInfoClass, "EnumPlayerInfoAction", "REMOVE_PLAYER");
                addPlayerEnum = ReflectionUtil.getEnum(this.playOutPlayerInfoClass, "EnumPlayerInfoAction", "ADD_PLAYER");
            }
            catch (final ReflectiveOperationException e1) {
                try {
                    final Class<?> enumPlayerInfoActionClass = Class.forName("net.minecraft.network.protocol.game.PacketPlayOutPlayerInfo$EnumPlayerInfoAction");
                    removePlayerEnum = ReflectionUtil.getEnum(enumPlayerInfoActionClass, 4);
                    addPlayerEnum = ReflectionUtil.getEnum(enumPlayerInfoActionClass, 0);
                }
                catch (final ReflectiveOperationException e2) {
                    try {
                        removePlayerEnum = ReflectionUtil.getEnum(this.playOutPlayerInfoClass, "Action", "REMOVE_PLAYER");
                        addPlayerEnum = ReflectionUtil.getEnum(this.playOutPlayerInfoClass, "Action", "ADD_PLAYER");
                    }
                    catch (final ReflectiveOperationException e3) {
                        try {
                            final Class<?> enumPlayerInfoAction = BukkitReflection.getNMSClass("EnumPlayerInfoAction", null);
                            removePlayerEnum = ReflectionUtil.getEnum(enumPlayerInfoAction, "REMOVE_PLAYER");
                            addPlayerEnum = ReflectionUtil.getEnum(enumPlayerInfoAction, "ADD_PLAYER");
                        }
                        catch (final ReflectiveOperationException e4) {
                            removePlayerEnum = null;
                            addPlayerEnum = null;
                        }
                    }
                }
            }
            this.removePlayerEnum = removePlayerEnum;
            this.addPlayerEnum = addPlayerEnum;
        }
        catch (final ReflectiveOperationException e5) {
            throw new RuntimeException("Failed to initialize SpigotSkinRefresher", e5);
        }
    }
    
    private void sendPacket(final Object playerConnection, final Object packet) throws ReflectiveOperationException {
        ReflectionUtil.invokeObjectMethod(playerConnection, "sendPacket", new ReflectionUtil.ParameterPair(this.packetClass, (P)packet));
    }
    
    @Override
    public void refresh(final Player player) {
        try {
            final Object entityPlayer = HandleReflection.getHandle(player, Object.class);
            Object removePlayer;
            Object addPlayer;
            try {
                removePlayer = ReflectionUtil.invokeConstructor(this.playOutPlayerInfoClass, this.removePlayerEnum, FluentList.of(entityPlayer));
                addPlayer = ReflectionUtil.invokeConstructor(this.playOutPlayerInfoClass, this.addPlayerEnum, FluentList.of(entityPlayer));
            }
            catch (final ReflectiveOperationException e) {
                try {
                    final int ping = ReflectionUtil.getObject(entityPlayer, "ping");
                    removePlayer = ReflectionUtil.invokeConstructor(this.playOutPlayerInfoClass, player.getPlayerListName(), false, 9999);
                    addPlayer = ReflectionUtil.invokeConstructor(this.playOutPlayerInfoClass, player.getPlayerListName(), true, ping);
                }
                catch (final ReflectiveOperationException e2) {
                    removePlayer = ReflectionUtil.invokeStaticMethod(this.playOutPlayerInfoClass, "removePlayer", new ReflectionUtil.ParameterPair((P)entityPlayer));
                    addPlayer = ReflectionUtil.invokeStaticMethod(this.playOutPlayerInfoClass, "addPlayer", new ReflectionUtil.ParameterPair((P)entityPlayer));
                }
            }
            final Object world = ReflectionUtil.invokeObjectMethod(entityPlayer, "getWorld", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            Object difficulty;
            try {
                difficulty = ReflectionUtil.invokeObjectMethod(world, "getDifficulty", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            }
            catch (final ReflectiveOperationException e3) {
                difficulty = ReflectionUtil.getObject(world, "difficulty");
            }
            Object worldData;
            try {
                worldData = ReflectionUtil.invokeObjectMethod(world, "getWorldData", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            }
            catch (final ReflectiveOperationException ignored) {
                worldData = ReflectionUtil.getObject(world, "worldData");
            }
            Object worldType;
            try {
                worldType = ReflectionUtil.invokeObjectMethod(worldData, "getType", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            }
            catch (final ReflectiveOperationException ignored2) {
                worldType = ReflectionUtil.invokeObjectMethod(worldData, "getGameType", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            }
            final Object playerIntManager = ReflectionUtil.getFieldByType(entityPlayer, "PlayerInteractManager");
            final Enum<?> enumGamemode = (Enum<?>)ReflectionUtil.invokeObjectMethod(playerIntManager, "getGameMode", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            final int gamemodeId = player.getGameMode().getValue();
            final int dimension = player.getWorld().getEnvironment().getId();
            Object respawn;
            try {
                respawn = ReflectionUtil.invokeConstructor(this.playOutRespawnClass, dimension, difficulty, worldType, enumGamemode);
            }
            catch (final Exception ignored3) {
                final Object worldObject = ReflectionUtil.getFieldByType(entityPlayer, "World");
                final Object dimensionManager = this.getDimensionManager(worldObject, dimension);
                try {
                    respawn = ReflectionUtil.invokeConstructor(this.playOutRespawnClass, dimensionManager, difficulty, worldType, enumGamemode);
                }
                catch (final ReflectiveOperationException ignored4) {
                    try {
                        respawn = ReflectionUtil.invokeConstructor(this.playOutRespawnClass, dimensionManager, worldType, enumGamemode);
                    }
                    catch (final ReflectiveOperationException ignored5) {
                        final long seedEncrypted = SRHelpers.hashSha256String(String.valueOf(player.getWorld().getSeed()));
                        try {
                            respawn = ReflectionUtil.invokeConstructor(this.playOutRespawnClass, dimensionManager, seedEncrypted, worldType, enumGamemode);
                        }
                        catch (final ReflectiveOperationException ignored6) {
                            final Object dimensionKey = ReflectionUtil.invokeObjectMethod(worldObject, "getDimensionKey", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
                            final boolean debug = (boolean)ReflectionUtil.invokeObjectMethod(worldObject, "isDebugWorld", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
                            final boolean flat = (boolean)ReflectionUtil.invokeObjectMethod(worldObject, "isFlatWorld", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
                            final List<Object> gameModeList = ReflectionUtil.getFieldByTypeList(playerIntManager, "EnumGamemode");
                            final Enum<?> enumGamemodePrevious = (Enum<?>)this.getFromListExcluded(gameModeList, enumGamemode);
                            try {
                                final Object typeKey = ReflectionUtil.invokeObjectMethod(worldObject, "getTypeKey", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
                                respawn = ReflectionUtil.invokeConstructor(this.playOutRespawnClass, typeKey, dimensionKey, seedEncrypted, enumGamemode, enumGamemodePrevious, debug, flat, true);
                            }
                            catch (final ReflectiveOperationException ignored7) {
                                respawn = ReflectionUtil.invokeConstructor(this.playOutRespawnClass, dimensionManager, dimensionKey, seedEncrypted, enumGamemode, enumGamemodePrevious, debug, flat, true);
                            }
                        }
                    }
                }
            }
            final Location l = player.getLocation();
            Object pos;
            try {
                pos = ReflectionUtil.invokeConstructor(this.playOutPositionClass, l.getX(), l.getY(), l.getZ(), l.getYaw(), l.getPitch(), new HashSet(), 0, false);
            }
            catch (final ReflectiveOperationException e4) {
                try {
                    pos = ReflectionUtil.invokeConstructor(this.playOutPositionClass, l.getX(), l.getY(), l.getZ(), l.getYaw(), l.getPitch(), new HashSet(), 0);
                }
                catch (final ReflectiveOperationException e5) {
                    try {
                        pos = ReflectionUtil.invokeConstructor(this.playOutPositionClass, l.getX(), l.getY(), l.getZ(), l.getYaw(), l.getPitch(), new HashSet());
                    }
                    catch (final ReflectiveOperationException e6) {
                        pos = ReflectionUtil.invokeConstructor(this.playOutPositionClass, l.getX(), l.getY(), l.getZ(), l.getYaw(), l.getPitch(), false);
                    }
                }
            }
            final Object slot = ReflectionUtil.invokeConstructor(this.playOutHeldItemSlotClass, player.getInventory().getHeldItemSlot());
            final Object playerCon = ReflectionUtil.getFieldByType(entityPlayer, "PlayerConnection");
            this.sendPacket(playerCon, removePlayer);
            this.sendPacket(playerCon, addPlayer);
            boolean sendRespawnPacketDirectly;
            try {
                final Object worldObject2 = ReflectionUtil.getFieldByType(entityPlayer, "World");
                final boolean flat2 = (boolean)ReflectionUtil.invokeObjectMethod(worldObject2, "isFlatWorld", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
                sendRespawnPacketDirectly = this.viaProvider.test(new ViaPacketData(player, SRHelpers.hashSha256String(String.valueOf(player.getWorld().getSeed())), gamemodeId.shortValue(), flat2));
            }
            catch (final ReflectiveOperationException e7) {
                this.logger.warning("Failed to send custom packet via ViaVersion, falling back to default method.");
                this.logger.debug(e7);
                sendRespawnPacketDirectly = true;
            }
            if (sendRespawnPacketDirectly) {
                this.sendPacket(playerCon, respawn);
            }
            ReflectionUtil.invokeObjectMethod(entityPlayer, "updateAbilities", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            this.sendPacket(playerCon, pos);
            this.sendPacket(playerCon, slot);
            ReflectionUtil.invokeObjectMethod(player, "updateScaledHealth", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            player.updateInventory();
            ReflectionUtil.invokeObjectMethod(entityPlayer, "triggerHealthUpdate", (ReflectionUtil.ParameterPair<?>[])new ReflectionUtil.ParameterPair[0]);
            OPRefreshUtil.refreshOP(player, this.adapter);
        }
        catch (final ReflectiveOperationException e8) {
            this.logger.severe("Failed to refresh skin for player " + (Object)player.getName(), e8);
        }
    }
    
    private Object getFromListExcluded(final List<Object> list, final Object... excluded) {
        for (final Object obj : list) {
            if (obj != excluded) {
                return obj;
            }
        }
        return null;
    }
    
    private Object getDimensionManager(final Object worldObject, final int dimension) throws ReflectiveOperationException {
        try {
            return ReflectionUtil.getFieldByType(worldObject, "DimensionManager");
        }
        catch (final ReflectiveOperationException e) {
            try {
                final Class<?> dimensionManagerClass = BukkitReflection.getNMSClass("DimensionManager", "net.minecraft.world.level.dimension.DimensionManager");
                for (final Method m : dimensionManagerClass.getDeclaredMethods()) {
                    if (m.getReturnType() == dimensionManagerClass && m.getParameterCount() == 1 && m.getParameterTypes()[0] == Integer.TYPE) {
                        m.setAccessible(true);
                        return m.invoke(null, dimension);
                    }
                }
            }
            catch (final ReflectiveOperationException e2) {
                this.logger.severe("Failed to get DimensionManager from " + (Object)worldObject.getClass().getSimpleName(), e2);
            }
            throw new ReflectiveOperationException("Could not get DimensionManager from " + (Object)worldObject.getClass().getSimpleName());
        }
    }
}
