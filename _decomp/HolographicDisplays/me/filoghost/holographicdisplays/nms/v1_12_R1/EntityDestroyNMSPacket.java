// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_12_R1;

import net.minecraft.server.v1_12_R1.PacketPlayOutEntityDestroy;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.server.v1_12_R1.Packet;

class EntityDestroyNMSPacket extends VersionNMSPacket
{
    private final Packet<?> rawPacket;
    
    EntityDestroyNMSPacket(final EntityID entityID) {
        this.rawPacket = (Packet<?>)new PacketPlayOutEntityDestroy(new int[] { entityID.getNumericID() });
    }
    
    EntityDestroyNMSPacket(final EntityID entityID1, final EntityID entityID2) {
        this.rawPacket = (Packet<?>)new PacketPlayOutEntityDestroy(new int[] { entityID1.getNumericID(), entityID2.getNumericID() });
    }
    
    @Override
    Packet<?> getRawPacket() {
        return this.rawPacket;
    }
}
