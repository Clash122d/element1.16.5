// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.nms;

import io.netty.buffer.ByteBuf;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectionUtil;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import lombok.Generated;
import io.netty.buffer.Unpooled;
import eu.decentsoftware.holograms.api.actions.ClickType;
import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectMethod;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectConstructor;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectField;

public final class PacketHandlerCommon
{
    private static final Class<?> ENTITY_USE_PACKET_CLASS;
    private static final ReflectField<Integer> ENTITY_USE_PACKET_ID_FIELD;
    private static final Class<?> PACKET_DATA_SERIALIZER_CLASS;
    private static final ReflectConstructor PACKET_DATA_SERIALIZER_CONSTRUCTOR;
    private static final ReflectMethod ENTITY_USE_PACKET_A_METHOD;
    private static final ReflectMethod PACKET_DATA_SERIALIZER_READ_INT_METHOD;
    
    public static boolean handlePacket(final Object packet, final Player player) {
        if (packet == null || !packet.getClass().isAssignableFrom(PacketHandlerCommon.ENTITY_USE_PACKET_CLASS)) {
            return false;
        }
        final int entityId = PacketHandlerCommon.ENTITY_USE_PACKET_ID_FIELD.getValue(packet);
        final ClickType clickType = getClickType(packet, player);
        return DecentHologramsAPI.get().getHologramManager().onClick(player, entityId, clickType);
    }
    
    private static int getEntityUseActionOrdinal(final Object packet) {
        final Object packetDataSerializer = PacketHandlerCommon.PACKET_DATA_SERIALIZER_CONSTRUCTOR.newInstance(Unpooled.buffer());
        PacketHandlerCommon.ENTITY_USE_PACKET_A_METHOD.invoke(packet, packetDataSerializer);
        PacketHandlerCommon.PACKET_DATA_SERIALIZER_READ_INT_METHOD.invoke(packetDataSerializer, new Object[0]);
        return PacketHandlerCommon.PACKET_DATA_SERIALIZER_READ_INT_METHOD.invoke(packetDataSerializer, new Object[0]);
    }
    
    private static ClickType getClickType(final Object packet, final Player player) {
        final int ordinal = getEntityUseActionOrdinal(packet);
        if (ordinal == 1) {
            return player.isSneaking() ? ClickType.SHIFT_LEFT : ClickType.LEFT;
        }
        return player.isSneaking() ? ClickType.SHIFT_RIGHT : ClickType.RIGHT;
    }
    
    @Generated
    private PacketHandlerCommon() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        if (Version.afterOrEqual(17)) {
            ENTITY_USE_PACKET_CLASS = ReflectionUtil.getNMClass("network.protocol.game.PacketPlayInUseEntity");
            PACKET_DATA_SERIALIZER_CLASS = ReflectionUtil.getNMClass("network.PacketDataSerializer");
        }
        else {
            ENTITY_USE_PACKET_CLASS = ReflectionUtil.getNMSClass("PacketPlayInUseEntity");
            PACKET_DATA_SERIALIZER_CLASS = ReflectionUtil.getNMSClass("PacketDataSerializer");
        }
        if (Version.afterOrEqual(Version.v1_20_R4)) {
            ENTITY_USE_PACKET_ID_FIELD = new ReflectField<Integer>(PacketHandlerCommon.ENTITY_USE_PACKET_CLASS, "b");
        }
        else {
            ENTITY_USE_PACKET_ID_FIELD = new ReflectField<Integer>(PacketHandlerCommon.ENTITY_USE_PACKET_CLASS, "a");
        }
        PACKET_DATA_SERIALIZER_CONSTRUCTOR = new ReflectConstructor(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, (Class<?>[])new Class[] { ByteBuf.class });
        if (Version.afterOrEqual(Version.v1_20_R4)) {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "l", (Class<?>[])new Class[0]);
        }
        else if (Version.afterOrEqual(Version.v1_20_R3)) {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "n", (Class<?>[])new Class[0]);
        }
        else if (Version.afterOrEqual(Version.v1_19_R3)) {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "m", (Class<?>[])new Class[0]);
        }
        else if (Version.afterOrEqual(19)) {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "k", (Class<?>[])new Class[0]);
        }
        else if (Version.afterOrEqual(17)) {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "j", (Class<?>[])new Class[0]);
        }
        else if (Version.afterOrEqual(14)) {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "i", (Class<?>[])new Class[0]);
        }
        else if (Version.afterOrEqual(9)) {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "g", (Class<?>[])new Class[0]);
        }
        else {
            PACKET_DATA_SERIALIZER_READ_INT_METHOD = new ReflectMethod(PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS, "e", (Class<?>[])new Class[0]);
        }
        if (Version.afterOrEqual(17)) {
            ENTITY_USE_PACKET_A_METHOD = new ReflectMethod(PacketHandlerCommon.ENTITY_USE_PACKET_CLASS, "a", (Class<?>[])new Class[] { PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS });
        }
        else {
            ENTITY_USE_PACKET_A_METHOD = new ReflectMethod(PacketHandlerCommon.ENTITY_USE_PACKET_CLASS, "b", (Class<?>[])new Class[] { PacketHandlerCommon.PACKET_DATA_SERIALIZER_CLASS });
        }
    }
}
