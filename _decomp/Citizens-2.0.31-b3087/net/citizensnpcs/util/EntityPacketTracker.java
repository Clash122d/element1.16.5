// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.UUID;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import org.bukkit.entity.Player;

public interface EntityPacketTracker extends Runnable
{
    void link(final Player p0);
    
    void unlink(final Player p0);
    
    void unlinkAll(final Consumer<Player> p0);
    
    public static class PacketAggregator
    {
        private final Set<PlayerConnection> connections;
        private List<Object> packets;
        
        public PacketAggregator() {
            this.connections = Sets.newHashSet();
        }
        
        public void add(final UUID uuid, final Consumer<Object> conn) {
            this.connections.add(new PlayerConnection(uuid, conn));
        }
        
        public void removeConnection(final UUID uuid) {
            this.connections.remove(new PlayerConnection(uuid, null));
        }
        
        public void send(final Object packet) {
            if (this.packets != null) {
                this.packets.add(packet);
                return;
            }
            for (final PlayerConnection conn : this.connections) {
                conn.conn.accept(packet);
            }
        }
        
        public void startBundling() {
            this.packets = Lists.newArrayList();
        }
        
        public void stopBundlingAndSend() {
            final Iterable<Object> packets = NMS.createBundlePacket(this.packets);
            this.packets = null;
            for (final Object packet : packets) {
                for (final PlayerConnection conn : this.connections) {
                    conn.conn.accept(packet);
                }
            }
        }
        
        private static class PlayerConnection
        {
            Consumer<Object> conn;
            UUID uuid;
            
            public PlayerConnection(final UUID uuid, final Consumer<Object> conn) {
                this.uuid = uuid;
                this.conn = conn;
            }
            
            @Override
            public boolean equals(final Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || this.getClass() != obj.getClass()) {
                    return false;
                }
                final PlayerConnection other = (PlayerConnection)obj;
                if (this.uuid == null) {
                    if (other.uuid != null) {
                        return false;
                    }
                }
                else if (!this.uuid.equals(other.uuid)) {
                    return false;
                }
                return true;
            }
            
            @Override
            public int hashCode() {
                return 31 + ((this.uuid == null) ? 0 : this.uuid.hashCode());
            }
        }
    }
}
