// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.refresher;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viabackwards.protocol.protocol1_15_2to1_16.Protocol1_15_2To1_16;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.protocol1_15to1_14_4.ClientboundPackets1_15;
import net.skinsrestorer.bukkit.mappings.ViaPacketData;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.Via;

public final class ViaWorkaround
{
    private ViaWorkaround() {
    }
    
    public static boolean isProtocolNewer() {
        return Via.getManager().getProtocolManager().getServerProtocolVersion().lowestSupportedVersion() >= ProtocolVersion.v1_16.getVersion();
    }
    
    public static boolean sendCustomPacketVia(final ViaPacketData packetData) {
        final UserConnection connection = Via.getManager().getConnectionManager().getConnectedClient(packetData.player().getUniqueId());
        if (connection == null || connection.getProtocolInfo() == null || connection.getProtocolInfo().getProtocolVersion() >= ProtocolVersion.v1_16.getVersion()) {
            return true;
        }
        final PacketWrapper packet = PacketWrapper.create((PacketType)ClientboundPackets1_15.RESPAWN, connection);
        packet.write((Type)Type.INT, (Object)packetData.player().getWorld().getEnvironment().getId());
        packet.write((Type)Type.LONG, (Object)packetData.seed());
        packet.write((Type)Type.UNSIGNED_BYTE, (Object)(short)packetData.gamemodeId());
        packet.write(Type.STRING, (Object)(packetData.isFlat() ? "flat" : "default"));
        try {
            packet.send((Class)Protocol1_15_2To1_16.class);
            return false;
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
}
