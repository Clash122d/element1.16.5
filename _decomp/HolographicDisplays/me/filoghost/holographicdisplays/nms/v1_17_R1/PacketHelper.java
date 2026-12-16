// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_17_R1;

import java.lang.reflect.Field;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;
import net.minecraft.network.protocol.game.PacketPlayOutEntityDestroy;
import me.filoghost.holographicdisplays.nms.common.PacketGroup;
import me.filoghost.holographicdisplays.nms.common.EntityID;

class PacketHelper
{
    private static final boolean USE_ENTITY_LIST_DESTROY_PACKET;
    
    static PacketGroup newDestroyPackets(final EntityID entityID) {
        if (PacketHelper.USE_ENTITY_LIST_DESTROY_PACKET) {
            return new EntityListDestroyNMSPacket(entityID);
        }
        return new EntityDestroyNMSPacket(entityID);
    }
    
    static PacketGroup newDestroyPackets(final EntityID entityID1, final EntityID entityID2) {
        if (PacketHelper.USE_ENTITY_LIST_DESTROY_PACKET) {
            return new EntityListDestroyNMSPacket(entityID1, entityID2);
        }
        return PacketGroup.of(new EntityDestroyNMSPacket(entityID1), new EntityDestroyNMSPacket(entityID2));
    }
    
    private static boolean useEntityListDestroyPacket() {
        try {
            for (final Field field : PacketPlayOutEntityDestroy.class.getDeclaredFields()) {
                if (field.getType().getSimpleName().equals("IntList")) {
                    return true;
                }
            }
            return false;
        }
        catch (final Throwable t) {
            Log.warning("Could not detect PacketPlayOutEntityDestroy details, error can be ignored if on Minecraft 1.17.1+", t);
            return true;
        }
    }
    
    static {
        USE_ENTITY_LIST_DESTROY_PACKET = useEntityListDestroyPacket();
    }
}
