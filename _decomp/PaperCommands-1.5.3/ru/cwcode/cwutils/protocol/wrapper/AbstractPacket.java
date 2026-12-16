// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.protocol.wrapper;

import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.entity.Player;
import com.google.common.base.Objects;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.PacketContainer;

public abstract class AbstractPacket
{
    protected PacketContainer handle;
    
    protected AbstractPacket(final PacketContainer handle, final PacketType type) {
        if (handle == null) {
            throw new IllegalArgumentException("Packet handle cannot be NULL.");
        }
        if (!Objects.equal((Object)handle.getType(), (Object)type)) {
            throw new IllegalArgumentException(handle.getHandle() + " is not a packet of type " + type);
        }
        this.handle = handle;
    }
    
    public PacketContainer getHandle() {
        return this.handle;
    }
    
    public void sendPacket(final Player receiver) {
        ProtocolLibrary.getProtocolManager().sendServerPacket(receiver, this.getHandle());
    }
    
    public void broadcastPacket() {
        ProtocolLibrary.getProtocolManager().broadcastServerPacket(this.getHandle());
    }
    
    @Deprecated
    public void recievePacket(final Player sender) {
        try {
            ProtocolLibrary.getProtocolManager().receiveClientPacket(sender, this.getHandle());
        }
        catch (final Exception e) {
            throw new RuntimeException("Cannot recieve packet.", e);
        }
    }
    
    public void receivePacket(final Player sender) {
        try {
            ProtocolLibrary.getProtocolManager().receiveClientPacket(sender, this.getHandle());
        }
        catch (final Exception e) {
            throw new RuntimeException("Cannot receive packet.", e);
        }
    }
}
